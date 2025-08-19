package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bef.effectsdk.EffectSDKUtils;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.scope.LiveRoomScope;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.pushstream.IEffectPerfToolsHelper;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScopeExt;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.follow.FollowUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.IGiftExtraListModel;
import com.bytedance.android.livesdk.message.interceptor.CommonFilterInterceptor;
import com.bytedance.android.livesdk.revenue.external.hybrid.LiveRevenueHybridServiceImpl;
import com.bytedance.android.livesdk.revenue.message.IRevUplinkClient;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.livesdk.revenue.service.broadcast.RevBroadcastServiceImpl;
import com.bytedance.android.livesdk.revenue.service.broadcast.RevGameServiceImpl;
import com.bytedance.android.livesdk.revenue.service.clearscreen.RevClearScreenServiceImpl;
import com.bytedance.android.livesdk.revenue.service.experience.RevLoginGuideServiceImpl;
import com.bytedance.android.livesdk.revenue.service.feature.IRevFeatureService;
import com.bytedance.android.livesdk.revenue.service.feature.RevPortraitServiceImpl;
import com.bytedance.android.livesdk.revenue.service.gift.GiftCompactServiceImpl;
import com.bytedance.android.livesdk.revenue.service.horizontalplayservice.RevPlayOrientationServiceImpl;
import com.bytedance.android.livesdk.revenue.service.hybrid.RevBrowserServiceImpl;
import com.bytedance.android.livesdk.revenue.service.interact.RevInteractServiceImpl;
import com.bytedance.android.livesdk.revenue.service.interactivity.RevInteractivityRoomServiceImpl;
import com.bytedance.android.livesdk.revenue.service.largefont.RevLargeFontService;
import com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl;
import com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl;
import com.bytedance.android.livesdk.revenue.service.message.uplink.UplinkApi;
import com.bytedance.android.livesdk.revenue.service.microom.RevMicRoomServiceImpl;
import com.bytedance.android.livesdk.revenue.service.performance.RevPerformanceStrategyManagerImpl;
import com.bytedance.android.livesdk.revenue.service.performance.RevWTOManagerImpl;
import com.bytedance.android.livesdk.revenue.service.room.RevRoomServiceImpl;
import com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl;
import com.bytedance.android.livesdk.revenue.service.toolbar.RevToolbarManagerProviderImpl;
import com.bytedance.android.livesdk.revenue.service.toolbar.RevToolbarRoomServiceImpl;
import com.bytedance.android.livesdk.revenue.service.ui.IRevFloatingBannerManager;
import com.bytedance.android.livesdk.revenue.service.ui.RevCardWindow;
import com.bytedance.android.livesdk.revenue.service.user.RevUserServiceImpl;
import com.bytedance.android.livesdk.revenue.service.vs.RevVsServiceImpl;
import com.bytedance.android.livesdk.revenue.text.RevRenderConfig;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.imbroadcast.IMBroadcast;
import io.reactivex.Observable;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONObject;

/* renamed from: X.0svy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650150svy implements ModuleManifest, ServiceFactory {
    public static final C1650150svy LIZIZ = new C1650150svy();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(RevMessageManagerServiceImpl.class, Collections.singleton(InterfaceC1628390sMs.class), this, 0), new ServiceDescriptor(RevRoomServiceImpl.class, Collections.singleton(InterfaceC1487320ohL.class), this, 1), new ServiceDescriptor(C21040917Fk.class, Collections.singleton(InterfaceC1650830sx4.class), this, 2), new ServiceDescriptor(C21041317Fo.class, Collections.singleton(InterfaceC20888916hw.class), this, 3), new ServiceDescriptor(C1611110rv0.class, Collections.singleton(InterfaceC1638000scN.class), this, 4), new ServiceDescriptor(LiveRevenueHybridServiceImpl.class, Collections.singleton(InterfaceC1428520nAV.class), this, 5), new ServiceDescriptor(C0ZS2.class, Collections.singleton(InterfaceC926200a6J.class), this, 6), new ServiceDescriptor(C1650840sx5.class, Collections.singleton(InterfaceC1417510msk.class), this, 7), new ServiceDescriptor(C1430990nEU.class, Collections.singleton(InterfaceC21138417h5.class), this, 8), new ServiceDescriptor(C1411010miG.class, Collections.singleton(InterfaceC1417330msS.class), this, 9), new ServiceDescriptor(C1650420swP.class, Collections.singleton(InterfaceC1639870sfO.class), this, 10), new ServiceDescriptor(C1650350swI.class, Collections.singleton(InterfaceC1639920sfT.class), this, 11), new ServiceDescriptor(C1592150rQQ.class, Collections.singleton(InterfaceC1647770ss8.class), this, 12), new ServiceDescriptor(C940990aUA.class, Collections.singleton(InterfaceC1636440sZr.class), this, 13), new ServiceDescriptor(C1486410ofs.class, Collections.singleton(InterfaceC1644960snb.class), this, 14), new ServiceDescriptor(C911950ZjK.class, Collections.singleton(InterfaceC1643200skl.class), this, 15), new ServiceDescriptor(C180Z.class, Collections.singleton(InterfaceC1645750sos.class), this, 16), new ServiceDescriptor(RevBroadcastServiceImpl.class, Collections.singleton(IRevBroadcastService.class), this, 17), new ServiceDescriptor(RevGameServiceImpl.class, Collections.singleton(InterfaceC21088717Xu.class), this, 18), new ServiceDescriptor(C1464640o6l.class, Collections.singleton(InterfaceC1464650o6m.class), this, 19), new ServiceDescriptor(C1460810o0a.class, Collections.singleton(InterfaceC1455260nrd.class), this, 20), new ServiceDescriptor(C1586260rGv.class, Collections.singleton(InterfaceC1647820ssD.class), this, 21), new ServiceDescriptor(RevClearScreenServiceImpl.class, Collections.singleton(InterfaceC1638830sdi.class), this, 22), new ServiceDescriptor(C1486790ogU.class, Collections.singleton(InterfaceC1486780ogT.class), this, 23), new ServiceDescriptor(C1578540r4T.class, Collections.singleton(InterfaceC1605860rmX.class), this, 24), new ServiceDescriptor(C210141175c.class, Collections.singleton(C175Z.class), this, 25), new ServiceDescriptor(C283660AxN.class, Collections.singleton(InterfaceC1645760sot.class), this, 26), new ServiceDescriptor(C1480160oVn.class, Collections.singleton(InterfaceC1480300oW1.class), this, 27), new ServiceDescriptor(C1650930sxE.class, Collections.singleton(InterfaceC1650960sxH.class), this, 28), new ServiceDescriptor(C1650440swR.class, Collections.singleton(InterfaceC1650970sxI.class), this, 29), new ServiceDescriptor(RevLoginGuideServiceImpl.class, Collections.singleton(C07WZ.class), this, 30), new ServiceDescriptor(C1624440sGV.class, Collections.singleton(InterfaceC1624450sGW.class), this, 31), new ServiceDescriptor(RevPortraitServiceImpl.class, Collections.singleton(IRevFeatureService.class), this, 32), new ServiceDescriptor(C1696706du.class, Collections.singleton(InterfaceC21085217Wl.class), this, 33), new ServiceDescriptor(GiftCompactServiceImpl.class, Collections.singleton(InterfaceC20896116j6.class), this, 34), new ServiceDescriptor(RevPlayOrientationServiceImpl.class, Collections.singleton(InterfaceC1638840sdj.class), this, 35), new ServiceDescriptor(C1650940sxF.class, Collections.singleton(InterfaceC1428110n9q.class), this, 36), new ServiceDescriptor(C1621610sBw.class, Collections.singleton(InterfaceC1621560sBr.class), this, 37), new ServiceDescriptor(C2360701HMj.class, Collections.singleton(InterfaceC1418610muW.class), this, 38), new ServiceDescriptor(C0B3K.class, Collections.singleton(InterfaceC1417430msc.class), this, 39), new ServiceDescriptor(C1460410nzw.class, Collections.singleton(InterfaceC1460420nzx.class), this, 40), new ServiceDescriptor(C12JQ.class, Collections.singleton(C12JM.class), this, 41), new ServiceDescriptor(C1486160ofT.class, Collections.singleton(InterfaceC1486170ofU.class), this, 42), new ServiceDescriptor(C2270731DnY.class, Collections.singleton(InterfaceC21215117tS.class), this, 43), new ServiceDescriptor(C1455800nsV.class, Collections.singleton(InterfaceC20992016yZ.class), this, 44), new ServiceDescriptor(C1408990mf0.class, Collections.singleton(InterfaceC1417290msO.class), this, 45), new ServiceDescriptor(C1650490swW.class, Collections.singleton(InterfaceC21191817ph.class), this, 46), new ServiceDescriptor(C1418430muE.class, Collections.singleton(InterfaceC1418440muF.class), this, 47), new ServiceDescriptor(RevBrowserServiceImpl.class, Collections.singleton(InterfaceC21093917Zu.class), this, 48), new ServiceDescriptor(RevInteractServiceImpl.class, Collections.singleton(InterfaceC20938116ps.class), this, 49), new ServiceDescriptor(C1598920rbL.class, Collections.singleton(InterfaceC1636030sZC.class), this, 50), new ServiceDescriptor(C670210QAm.class, Collections.singleton(C17CZ.class), this, 51), new ServiceDescriptor(RevLargeFontService.class, Collections.singleton(InterfaceC1487170oh6.class), this, 52), new ServiceDescriptor(C0P7K.class, Collections.singleton(InterfaceC20871816fB.class), this, 53), new ServiceDescriptor(C1650870sx8.class, Collections.singleton(InterfaceC1650990sxK.class), this, 54), new ServiceDescriptor(C1603200riF.class, Collections.singleton(InterfaceC1645700son.class), this, 55), new ServiceDescriptor(C1628160sMV.class, Collections.singleton(InterfaceC1633170sUa.class), this, 56), new ServiceDescriptor(C1427800n9L.class, Collections.singleton(InterfaceC1427570n8y.class), this, 57), new ServiceDescriptor(C1611540rvh.class, Collections.singleton(InterfaceC926150a6E.class), this, 58), new ServiceDescriptor(RevMicRoomServiceImpl.class, Collections.singleton(InterfaceC1642270sjG.class), this, 59), new ServiceDescriptor(C1430350nDS.class, Collections.singleton(InterfaceC1430390nDW.class), this, 60), new ServiceDescriptor(C639790OwQ.class, Collections.singleton(InterfaceC1638250scm.class), this, 61), new ServiceDescriptor(C1650340swH.class, Collections.singleton(InterfaceC21106717by.class), this, 62), new ServiceDescriptor(C1456290ntI.class, Collections.singleton(InterfaceC1640900sh3.class), this, 63), new ServiceDescriptor(RevPerformanceStrategyManagerImpl.class, Collections.singleton(InterfaceC1640830sgw.class), this, 64), new ServiceDescriptor(RevWTOManagerImpl.class, Collections.singleton(InterfaceC1643720slb.class), this, 65), new ServiceDescriptor(C1605890rma.class, Collections.singleton(InterfaceC1605850rmW.class), this, 66), new ServiceDescriptor(C289900BHt.class, Collections.singleton(C17RQ.class), this, 67), new ServiceDescriptor(C906360ZaJ.class, Collections.singleton(InterfaceC20886316hW.class), this, 68), new ServiceDescriptor(C906410ZaO.class, Collections.singleton(InterfaceC926160a6F.class), this, 69), new ServiceDescriptor(C639060OvF.class, Collections.singleton(InterfaceC20993516yo.class), this, 70), new ServiceDescriptor(C317100COj.class, Collections.singleton(InterfaceC20905216kZ.class), this, 71), new ServiceDescriptor(C1481530oY0.class, Collections.singleton(InterfaceC210131174s.class), this, 72), new ServiceDescriptor(C1485720oel.class, Collections.singleton(C17O1.class), this, 73), new ServiceDescriptor(C1650550swc.class, Collections.singleton(InterfaceC1650920sxD.class), this, 74), new ServiceDescriptor(C923860a2X.class, Collections.singleton(InterfaceC1640850sgy.class), this, 75), new ServiceDescriptor(C1615530s28.class, Collections.singleton(InterfaceC1639050se4.class), this, 76), new ServiceDescriptor(C1932107am.class, Collections.singleton(InterfaceC1644580smz.class), this, 77), new ServiceDescriptor(RevToolbarManagerProviderImpl.class, Collections.singleton(InterfaceC1640520sgR.class), this, 78), new ServiceDescriptor(C1624270sGE.class, Collections.singleton(InterfaceC1624280sGF.class), this, 79), new ServiceDescriptor(C1650450swS.class, Collections.singleton(InterfaceC1644390smg.class), this, 80), new ServiceDescriptor(C1485300oe5.class, Collections.singleton(InterfaceC1485310oe6.class), this, 81), new ServiceDescriptor(RevUserServiceImpl.class, Collections.singleton(C17PT.class), this, 82), new ServiceDescriptor(C1650860sx7.class, Collections.singleton(InterfaceC20902116k4.class), this, 83), new ServiceDescriptor(C908780ZeD.class, Collections.singleton(InterfaceC20897316jI.class), this, 84), new ServiceDescriptor(C276740AmD.class, Collections.singleton(InterfaceC21073017Rt.class), this, 85), new ServiceDescriptor(C1650460swT.class, Collections.singleton(InterfaceC1650980sxJ.class), this, 86), new ServiceDescriptor(C1650570swe.class, Collections.singleton(InterfaceC1649470sus.class), this, 87), new ServiceDescriptor(C1423140n1p.class, Collections.singleton(InterfaceC1423150n1q.class), this, 88), new ServiceDescriptor(C0ZL7.class, Collections.singleton(InterfaceC926210a6K.class), this, 89), new ServiceDescriptor(C1617350s54.class, Collections.singleton(InterfaceC1617460s5F.class), this, 90), new ServiceDescriptor(C1733106jm.class, Collections.singleton(InterfaceC1733306jo.class), this, 91), new ServiceDescriptor(C1409010mf2.class, Collections.singleton(InterfaceC1417320msR.class), this, 92), new ServiceDescriptor(C2591809yz.class, Collections.singleton(InterfaceC261430A6g.class), this, 93), new ServiceDescriptor(C21041017Fl.class, SetsKt__SetsKt.emptySet(), this, 94), new ServiceDescriptor(C1650290swC.class, Collections.singleton(InterfaceC20868916ei.class), this, 95), new ServiceDescriptor(C1650580swf.class, Collections.singleton(InterfaceC1635660sYb.class), this, 96), new ServiceDescriptor(RevInteractivityRoomServiceImpl.class, Collections.singleton(InterfaceC1638400sd1.class), this, 97), new ServiceDescriptor(C1954807eR.class, Collections.singleton(C17NW.class), this, 98), new ServiceDescriptor(C1936607bV.class, Collections.singleton(InterfaceC1650850sx6.class), this, 99), new ServiceDescriptor(C1636150sZO.class, Collections.singleton(InterfaceC1648100ssf.class), this, 100), new ServiceDescriptor(RevWrdsServiceImpl.class, Collections.singleton(InterfaceC1628320sMl.class), this, 101), new ServiceDescriptor(C1950907do.class, Collections.singleton(InterfaceC1644100smD.class), this, 102), new ServiceDescriptor(RevStiServiceImpl.class, Collections.singleton(InterfaceC1634610sWu.class), this, 103), new ServiceDescriptor(C1935407bJ.class, Collections.singleton(InterfaceC1644590sn0.class), this, 104), new ServiceDescriptor(C1935107bG.class, Collections.singleton(InterfaceC1644080smB.class), this, 105), new ServiceDescriptor(RevToolbarRoomServiceImpl.class, Collections.singleton(InterfaceC1644400smh.class), this, 106), new ServiceDescriptor(C1636060sZF.class, Collections.singleton(IRevFloatingBannerManager.class), this, 107), new ServiceDescriptor(RevVsServiceImpl.class, Collections.singleton(InterfaceC1644610sn2.class), this, 108)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{LiveRoomScope.class, LivePlayScope.class, RevenueDataScope.class, RevenueGlobalScope.class, RevenueInstanceScope.class, RevenueInstanceScopeExt.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        ServiceDescriptor serviceDescriptor;
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, LiveRoomScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1]});
        }
        if (Intrinsics.areEqual(scopeCls, LivePlayScope.class)) {
            serviceDescriptor = this.LIZ[2];
        } else if (Intrinsics.areEqual(scopeCls, RevenueDataScope.class)) {
            serviceDescriptor = this.LIZ[3];
        } else {
            if (Intrinsics.areEqual(scopeCls, RevenueGlobalScope.class)) {
                ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
                return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[4], serviceDescriptorArr2[5], serviceDescriptorArr2[6], serviceDescriptorArr2[7], serviceDescriptorArr2[8], serviceDescriptorArr2[9], serviceDescriptorArr2[10], serviceDescriptorArr2[11], serviceDescriptorArr2[12], serviceDescriptorArr2[13], serviceDescriptorArr2[14], serviceDescriptorArr2[15], serviceDescriptorArr2[16], serviceDescriptorArr2[17], serviceDescriptorArr2[18], serviceDescriptorArr2[19], serviceDescriptorArr2[20], serviceDescriptorArr2[21], serviceDescriptorArr2[22], serviceDescriptorArr2[23], serviceDescriptorArr2[24], serviceDescriptorArr2[25], serviceDescriptorArr2[26], serviceDescriptorArr2[27], serviceDescriptorArr2[28], serviceDescriptorArr2[29], serviceDescriptorArr2[30], serviceDescriptorArr2[31], serviceDescriptorArr2[32], serviceDescriptorArr2[33], serviceDescriptorArr2[34], serviceDescriptorArr2[35], serviceDescriptorArr2[36], serviceDescriptorArr2[37], serviceDescriptorArr2[38], serviceDescriptorArr2[39], serviceDescriptorArr2[40], serviceDescriptorArr2[41], serviceDescriptorArr2[42], serviceDescriptorArr2[43], serviceDescriptorArr2[44], serviceDescriptorArr2[45], serviceDescriptorArr2[46], serviceDescriptorArr2[47], serviceDescriptorArr2[48], serviceDescriptorArr2[49], serviceDescriptorArr2[50], serviceDescriptorArr2[51], serviceDescriptorArr2[52], serviceDescriptorArr2[53], serviceDescriptorArr2[54], serviceDescriptorArr2[55], serviceDescriptorArr2[56], serviceDescriptorArr2[57], serviceDescriptorArr2[58], serviceDescriptorArr2[59], serviceDescriptorArr2[60], serviceDescriptorArr2[61], serviceDescriptorArr2[62], serviceDescriptorArr2[63], serviceDescriptorArr2[64], serviceDescriptorArr2[65], serviceDescriptorArr2[66], serviceDescriptorArr2[67], serviceDescriptorArr2[68], serviceDescriptorArr2[69], serviceDescriptorArr2[70], serviceDescriptorArr2[71], serviceDescriptorArr2[72], serviceDescriptorArr2[73], serviceDescriptorArr2[74], serviceDescriptorArr2[75], serviceDescriptorArr2[76], serviceDescriptorArr2[77], serviceDescriptorArr2[78], serviceDescriptorArr2[79], serviceDescriptorArr2[80], serviceDescriptorArr2[81], serviceDescriptorArr2[82], serviceDescriptorArr2[83], serviceDescriptorArr2[84], serviceDescriptorArr2[85], serviceDescriptorArr2[86], serviceDescriptorArr2[87], serviceDescriptorArr2[88], serviceDescriptorArr2[89], serviceDescriptorArr2[90], serviceDescriptorArr2[91], serviceDescriptorArr2[92]});
            }
            if (!Intrinsics.areEqual(scopeCls, RevenueInstanceScope.class)) {
                if (Intrinsics.areEqual(scopeCls, RevenueInstanceScopeExt.class)) {
                    ServiceDescriptor[] serviceDescriptorArr3 = this.LIZ;
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr3[94], serviceDescriptorArr3[95], serviceDescriptorArr3[96], serviceDescriptorArr3[97], serviceDescriptorArr3[98], serviceDescriptorArr3[99], serviceDescriptorArr3[100], serviceDescriptorArr3[101], serviceDescriptorArr3[102], serviceDescriptorArr3[103], serviceDescriptorArr3[104], serviceDescriptorArr3[105], serviceDescriptorArr3[106], serviceDescriptorArr3[107], serviceDescriptorArr3[108]});
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined Scope ");
                sb.append(scopeCls);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            serviceDescriptor = this.LIZ[93];
        }
        return Collections.singletonList(serviceDescriptor);
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        switch (serviceFactoryIndex) {
            case 0:
                return new RevMessageManagerServiceImpl(((LiveRoomScope) C17W8.LIZJ(context, LiveRoomScope.class, "inst")).getRoomInstance());
            case 1:
                return new RevRoomServiceImpl(((LiveRoomScope) C17W8.LIZJ(context, LiveRoomScope.class, "inst")).getRoomInstance(), (C17O1) C17W8.LIZJ(context, C17O1.class, "globalRoomService"));
            case 2:
                return new C21040917Fk(((LivePlayScope) C17W8.LIZJ(context, LivePlayScope.class, "livePlayScopeInstance")).getLivePlayScopeInstance());
            case 3:
                return new C21041317Fo(((RevenueDataScope) C17W8.LIZJ(context, RevenueDataScope.class, "linkDataScopeInstance")).getLinkDataScopeInstance());
            case 4:
                return new C1611110rv0();
            case 5:
                return new LiveRevenueHybridServiceImpl();
            case 6:
                return new C0ZS2();
            case 7:
                return new C1650840sx5();
            case 8:
                return new InterfaceC21138417h5() { // from class: X.0nEU
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC21138417h5
                    public final void zo(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z) {
                        ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).reportCustomV2(view, str, str2, jSONObject, jSONObject2, jSONObject3, null, z ? 1 : 0);
                    }
                };
            case 9:
                return new InterfaceC1417330msS() { // from class: X.0miG
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1417330msS
                    public final Map<String, String> E41() {
                        CommonFilterInterceptor commonFilterInterceptor = CommonFilterInterceptor.a;
                        return CommonFilterInterceptor.b;
                    }
                };
            case 10:
                return new InterfaceC1639870sfO() { // from class: X.0swP
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1639870sfO
                    public final void Mp0() {
                        PlatformMessageHelper.INSTANCE.onMessageFinish();
                    }

                    @Override // X.InterfaceC1639870sfO
                    public final void Ak0(Fragment fragment) {
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        PlatformMessageHelper.INSTANCE.setFollowGuideBarrier("EC_GOOD_LIST_DIALOG", new C1650430swQ(fragment));
                    }

                    @Override // X.InterfaceC1639870sfO
                    public final void AK0(boolean z, boolean z2, EffectMessage effectMessage) {
                        PlatformMessageHelper.INSTANCE.setBigGiftPlayStateEvent(z, z2, effectMessage);
                    }
                };
            case 11:
                return new C1650350swI();
            case 12:
                return new C1592150rQQ();
            case 13:
                return new C940990aUA();
            case 14:
                return new C1486410ofs();
            case 15:
                return new InterfaceC1643200skl() { // from class: X.0ZjK
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1643200skl
                    public final void removeGiftAssetDownloadCallback() {
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null) {
                            iAiService.removeGiftAssetDownloadCallback();
                        }
                    }

                    @Override // X.InterfaceC1643200skl
                    public final void removeGiftAsyncSortCallback() {
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null) {
                            iAiService.removeGiftAsyncSortCallback();
                        }
                    }

                    @Override // X.InterfaceC1643200skl
                    public final void removeGiftListPreloadCallback() {
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null) {
                            iAiService.removeGiftListPreloadCallback();
                        }
                    }

                    @Override // X.InterfaceC1643200skl
                    public final void SF0(final InterfaceC912090ZjY callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null) {
                            iAiService.registerLinkPanelPreloadCallback(new InterfaceC912220Zjl() { // from class: X.0ZjQ
                                @Override // X.InterfaceC912220Zjl
                                public final JSONObject onMessage(JSONObject jSONObject) {
                                    return onMessage("", jSONObject);
                                }

                                @Override // X.InterfaceC912220Zjl
                                public final JSONObject onMessage(String methodName, JSONObject jSONObject) {
                                    Intrinsics.checkNotNullParameter(methodName, "methodName");
                                    return callback.onMessage(methodName, jSONObject);
                                }
                            });
                        }
                    }

                    @Override // X.InterfaceC1643200skl
                    public final void eh0(final InterfaceC912090ZjY callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null) {
                            iAiService.registerGiftAsyncSortCallback(new InterfaceC912220Zjl() { // from class: X.0ZjP
                                @Override // X.InterfaceC912220Zjl
                                public final JSONObject onMessage(JSONObject jSONObject) {
                                    return onMessage("", jSONObject);
                                }

                                @Override // X.InterfaceC912220Zjl
                                public final JSONObject onMessage(String methodName, JSONObject jSONObject) {
                                    Intrinsics.checkNotNullParameter(methodName, "methodName");
                                    return callback.onMessage(methodName, jSONObject);
                                }
                            });
                        }
                    }

                    @Override // X.InterfaceC1643200skl
                    public final void hE(JSONObject params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null) {
                            iAiService.triggerLinkPanelPredict(params);
                        }
                    }

                    @Override // X.InterfaceC1643200skl
                    public final void triggerGiftAsyncSort(JSONObject params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null) {
                            iAiService.triggerGiftAsyncSort(params);
                        }
                    }

                    @Override // X.InterfaceC1643200skl
                    public final void uc0(final C1642360sjP callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null) {
                            iAiService.registerGiftListPreloadCallback(new InterfaceC912220Zjl() { // from class: X.0ZjO
                                @Override // X.InterfaceC912220Zjl
                                public final JSONObject onMessage(JSONObject jSONObject) {
                                    return onMessage("", jSONObject);
                                }

                                @Override // X.InterfaceC912220Zjl
                                public final JSONObject onMessage(String methodName, JSONObject jSONObject) {
                                    Intrinsics.checkNotNullParameter(methodName, "methodName");
                                    return callback.onMessage(methodName, jSONObject);
                                }
                            });
                        }
                    }

                    @Override // X.InterfaceC1643200skl
                    public final void xn0(final C1643190skk callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null) {
                            iAiService.registerGiftAssetDownloadCallback(new InterfaceC912220Zjl() { // from class: X.0ZjN
                                @Override // X.InterfaceC912220Zjl
                                public final JSONObject onMessage(JSONObject jSONObject) {
                                    return onMessage("", jSONObject);
                                }

                                @Override // X.InterfaceC912220Zjl
                                public final JSONObject onMessage(String methodName, JSONObject jSONObject) {
                                    Intrinsics.checkNotNullParameter(methodName, "methodName");
                                    return callback.onMessage(methodName, jSONObject);
                                }
                            });
                        }
                    }

                    /* JADX WARN: Type inference failed for: r1v1, types: [X.0ZjL] */
                    /* JADX WARN: Type inference failed for: r1v2, types: [X.0ZjL] */
                    /* JADX WARN: Type inference failed for: r1v3, types: [X.0ZjL] */
                    /* JADX WARN: Type inference failed for: r1v7, types: [X.0ZjL] */
                    @Override // X.InterfaceC1643200skl
                    public final boolean SG0(final AbstractC912100ZjZ request) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        if (request instanceof C912140Zjd) {
                            IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                            if (iAiService == null) {
                                return false;
                            }
                            String strValueOf = String.valueOf(System.currentTimeMillis());
                            JSONObject jSONObject = ((C912140Zjd) request).LIZIZ;
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            final InterfaceC912080ZjX interfaceC912080ZjX = request.LIZ;
                            return iAiService.predict(new AbstractC911030Zhq(strValueOf, jSONObject, new InterfaceC911610Zim(interfaceC912080ZjX) { // from class: X.0ZjL
                                public final InterfaceC912080ZjX a;

                                {
                                    Intrinsics.checkNotNullParameter(interfaceC912080ZjX, "callback");
                                    this.a = interfaceC912080ZjX;
                                }

                                @Override // X.InterfaceC911610Zim
                                public final void LIZ(InferResponse inferResponse) {
                                    AbstractC912070ZjW c912030ZjS;
                                    if (inferResponse instanceof C911050Zhs) {
                                        C911050Zhs c911050Zhs = (C911050Zhs) inferResponse;
                                        c912030ZjS = new C912060ZjV(c911050Zhs.LIZ, c911050Zhs.LIZJ, c911050Zhs.LJFF);
                                    } else {
                                        c912030ZjS = null;
                                        if (!(inferResponse instanceof C912180Zjh)) {
                                            if (inferResponse instanceof C911070Zhu) {
                                                C911070Zhu c911070Zhu = (C911070Zhu) inferResponse;
                                                c912030ZjS = new C912050ZjU(c911070Zhu.LIZ, c911070Zhu.LIZJ, c911070Zhu.LJFF);
                                            } else if (inferResponse instanceof C911080Zhv) {
                                                C911080Zhv c911080Zhv = (C911080Zhv) inferResponse;
                                                c912030ZjS = new C912040ZjT(c911080Zhv.LIZ, c911080Zhv.LJFF);
                                            } else if (inferResponse instanceof C911060Zht) {
                                                C911060Zht c911060Zht = (C911060Zht) inferResponse;
                                                c912030ZjS = new C912030ZjS(c911060Zht.LIZ, c911060Zht.LJFF);
                                            }
                                        } else {
                                            new C912020ZjR(inferResponse.LIZ, null);
                                            throw null;
                                        }
                                    }
                                    this.a.LIZ(c912030ZjS);
                                }
                            }) { // from class: X.0Zhz
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(strValueOf, callback, "live_charge_preorder", jSONObject);
                                    Intrinsics.checkNotNullParameter(strValueOf, "token");
                                    Intrinsics.checkNotNullParameter(jSONObject, "params");
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                }
                            });
                        }
                        if (request instanceof C912120Zjb) {
                            IAiService iAiService2 = (IAiService) ServiceManager.getService(IAiService.class);
                            if (iAiService2 == null) {
                                return false;
                            }
                            JSONObject jSONObject2 = ((C912120Zjb) request).LIZIZ;
                            if (jSONObject2 == null) {
                                jSONObject2 = new JSONObject();
                            }
                            return iAiService2.triggerInnerPredict(jSONObject2, new InterfaceC910970Zhk() { // from class: X.0ZjM
                                @Override // X.InterfaceC910970Zhk
                                public final void LIZ(JSONObject jSONObject3) {
                                    if (jSONObject3 == null) {
                                        request.LIZ.LIZ(new C912020ZjR(false, new JSONObject()));
                                    } else {
                                        request.LIZ.LIZ(new C912020ZjR(true, jSONObject3));
                                    }
                                }
                            });
                        }
                        if (request instanceof C912110Zja) {
                            IAiService iAiService3 = (IAiService) ServiceManager.getService(IAiService.class);
                            if (iAiService3 == null) {
                                return false;
                            }
                            String strValueOf2 = String.valueOf(System.currentTimeMillis());
                            JSONObject jSONObject3 = ((C912110Zja) request).LIZIZ;
                            if (jSONObject3 == null) {
                                jSONObject3 = new JSONObject();
                            }
                            final InterfaceC912080ZjX interfaceC912080ZjX2 = request.LIZ;
                            return iAiService3.predict(new AbstractC911030Zhq(strValueOf2, jSONObject3, new InterfaceC911610Zim(interfaceC912080ZjX2) { // from class: X.0ZjL
                                public final InterfaceC912080ZjX a;

                                {
                                    Intrinsics.checkNotNullParameter(interfaceC912080ZjX2, "callback");
                                    this.a = interfaceC912080ZjX2;
                                }

                                @Override // X.InterfaceC911610Zim
                                public final void LIZ(InferResponse inferResponse) {
                                    AbstractC912070ZjW c912030ZjS;
                                    if (inferResponse instanceof C911050Zhs) {
                                        C911050Zhs c911050Zhs = (C911050Zhs) inferResponse;
                                        c912030ZjS = new C912060ZjV(c911050Zhs.LIZ, c911050Zhs.LIZJ, c911050Zhs.LJFF);
                                    } else {
                                        c912030ZjS = null;
                                        if (!(inferResponse instanceof C912180Zjh)) {
                                            if (inferResponse instanceof C911070Zhu) {
                                                C911070Zhu c911070Zhu = (C911070Zhu) inferResponse;
                                                c912030ZjS = new C912050ZjU(c911070Zhu.LIZ, c911070Zhu.LIZJ, c911070Zhu.LJFF);
                                            } else if (inferResponse instanceof C911080Zhv) {
                                                C911080Zhv c911080Zhv = (C911080Zhv) inferResponse;
                                                c912030ZjS = new C912040ZjT(c911080Zhv.LIZ, c911080Zhv.LJFF);
                                            } else if (inferResponse instanceof C911060Zht) {
                                                C911060Zht c911060Zht = (C911060Zht) inferResponse;
                                                c912030ZjS = new C912030ZjS(c911060Zht.LIZ, c911060Zht.LJFF);
                                            }
                                        } else {
                                            new C912020ZjR(inferResponse.LIZ, null);
                                            throw null;
                                        }
                                    }
                                    this.a.LIZ(c912030ZjS);
                                }
                            }) { // from class: X.0Zi1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(strValueOf2, callback, "incentive_interface_preloading", jSONObject3, false);
                                    Intrinsics.checkNotNullParameter(strValueOf2, "token");
                                    Intrinsics.checkNotNullParameter(jSONObject3, "params");
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                }
                            });
                        }
                        if (request instanceof C912150Zje) {
                            IAiService iAiService4 = (IAiService) ServiceManager.getService(IAiService.class);
                            if (iAiService4 == null) {
                                return false;
                            }
                            String strValueOf3 = String.valueOf(System.currentTimeMillis());
                            JSONObject jSONObject4 = ((C912150Zje) request).LIZIZ;
                            if (jSONObject4 == null) {
                                jSONObject4 = new JSONObject();
                            }
                            final InterfaceC912080ZjX interfaceC912080ZjX3 = request.LIZ;
                            return iAiService4.predict(new AbstractC911030Zhq(strValueOf3, jSONObject4, new InterfaceC911610Zim(interfaceC912080ZjX3) { // from class: X.0ZjL
                                public final InterfaceC912080ZjX a;

                                {
                                    Intrinsics.checkNotNullParameter(interfaceC912080ZjX3, "callback");
                                    this.a = interfaceC912080ZjX3;
                                }

                                @Override // X.InterfaceC911610Zim
                                public final void LIZ(InferResponse inferResponse) {
                                    AbstractC912070ZjW c912030ZjS;
                                    if (inferResponse instanceof C911050Zhs) {
                                        C911050Zhs c911050Zhs = (C911050Zhs) inferResponse;
                                        c912030ZjS = new C912060ZjV(c911050Zhs.LIZ, c911050Zhs.LIZJ, c911050Zhs.LJFF);
                                    } else {
                                        c912030ZjS = null;
                                        if (!(inferResponse instanceof C912180Zjh)) {
                                            if (inferResponse instanceof C911070Zhu) {
                                                C911070Zhu c911070Zhu = (C911070Zhu) inferResponse;
                                                c912030ZjS = new C912050ZjU(c911070Zhu.LIZ, c911070Zhu.LIZJ, c911070Zhu.LJFF);
                                            } else if (inferResponse instanceof C911080Zhv) {
                                                C911080Zhv c911080Zhv = (C911080Zhv) inferResponse;
                                                c912030ZjS = new C912040ZjT(c911080Zhv.LIZ, c911080Zhv.LJFF);
                                            } else if (inferResponse instanceof C911060Zht) {
                                                C911060Zht c911060Zht = (C911060Zht) inferResponse;
                                                c912030ZjS = new C912030ZjS(c911060Zht.LIZ, c911060Zht.LJFF);
                                            }
                                        } else {
                                            new C912020ZjR(inferResponse.LIZ, null);
                                            throw null;
                                        }
                                    }
                                    this.a.LIZ(c912030ZjS);
                                }
                            }) { // from class: X.0Zi2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(strValueOf3, callback, "live_sheild_incentive_panel", jSONObject4, false);
                                    Intrinsics.checkNotNullParameter(strValueOf3, "token");
                                    Intrinsics.checkNotNullParameter(jSONObject4, "params");
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                }
                            });
                        }
                        if (request instanceof C912130Zjc) {
                            IAiService iAiService5 = (IAiService) ServiceManager.getService(IAiService.class);
                            if (iAiService5 == null) {
                                return false;
                            }
                            String strValueOf4 = String.valueOf(System.currentTimeMillis());
                            JSONObject jSONObject5 = ((C912130Zjc) request).LIZIZ;
                            if (jSONObject5 == null) {
                                jSONObject5 = new JSONObject();
                            }
                            final InterfaceC912080ZjX interfaceC912080ZjX4 = request.LIZ;
                            return iAiService5.predict(new AbstractC911030Zhq(strValueOf4, jSONObject5, new InterfaceC911610Zim(interfaceC912080ZjX4) { // from class: X.0ZjL
                                public final InterfaceC912080ZjX a;

                                {
                                    Intrinsics.checkNotNullParameter(interfaceC912080ZjX4, "callback");
                                    this.a = interfaceC912080ZjX4;
                                }

                                @Override // X.InterfaceC911610Zim
                                public final void LIZ(InferResponse inferResponse) {
                                    AbstractC912070ZjW c912030ZjS;
                                    if (inferResponse instanceof C911050Zhs) {
                                        C911050Zhs c911050Zhs = (C911050Zhs) inferResponse;
                                        c912030ZjS = new C912060ZjV(c911050Zhs.LIZ, c911050Zhs.LIZJ, c911050Zhs.LJFF);
                                    } else {
                                        c912030ZjS = null;
                                        if (!(inferResponse instanceof C912180Zjh)) {
                                            if (inferResponse instanceof C911070Zhu) {
                                                C911070Zhu c911070Zhu = (C911070Zhu) inferResponse;
                                                c912030ZjS = new C912050ZjU(c911070Zhu.LIZ, c911070Zhu.LIZJ, c911070Zhu.LJFF);
                                            } else if (inferResponse instanceof C911080Zhv) {
                                                C911080Zhv c911080Zhv = (C911080Zhv) inferResponse;
                                                c912030ZjS = new C912040ZjT(c911080Zhv.LIZ, c911080Zhv.LJFF);
                                            } else if (inferResponse instanceof C911060Zht) {
                                                C911060Zht c911060Zht = (C911060Zht) inferResponse;
                                                c912030ZjS = new C912030ZjS(c911060Zht.LIZ, c911060Zht.LJFF);
                                            }
                                        } else {
                                            new C912020ZjR(inferResponse.LIZ, null);
                                            throw null;
                                        }
                                    }
                                    this.a.LIZ(c912030ZjS);
                                }
                            }) { // from class: X.0Zi0
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(strValueOf4, callback, "incentive_feedback_management", jSONObject5, false);
                                    Intrinsics.checkNotNullParameter(strValueOf4, "token");
                                    Intrinsics.checkNotNullParameter(jSONObject5, "params");
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                }
                            });
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                };
            case 16:
                return new InterfaceC1645750sos() { // from class: X.180Z
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1645750sos
                    public final boolean Hb() {
                        InterfaceC212557180a interfaceC212557180aLIZ = LIZ();
                        if (interfaceC212557180aLIZ != null && interfaceC212557180aLIZ.Hb()) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1645750sos
                    public final int ca() {
                        InterfaceC212557180a interfaceC212557180aLIZ = LIZ();
                        if (interfaceC212557180aLIZ != null) {
                            return interfaceC212557180aLIZ.ca();
                        }
                        return 0;
                    }

                    @Override // X.InterfaceC1645750sos
                    public final boolean isEnable() {
                        InterfaceC212557180a interfaceC212557180aLIZ = LIZ();
                        if (interfaceC212557180aLIZ != null && interfaceC212557180aLIZ.isEnable()) {
                            return true;
                        }
                        return false;
                    }

                    public static InterfaceC212557180a LIZ() {
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null) {
                            return iAiService.getOhrService();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1645750sos
                    public final int mostUsedHand(boolean z) {
                        InterfaceC212557180a interfaceC212557180aLIZ = LIZ();
                        if (interfaceC212557180aLIZ != null) {
                            return interfaceC212557180aLIZ.Ib();
                        }
                        return 0;
                    }
                };
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new RevBroadcastServiceImpl();
            case 18:
                return new RevGameServiceImpl();
            case 19:
                return new C1464640o6l();
            case 20:
                return new C1460810o0a();
            case 21:
                return new C1586260rGv();
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new RevClearScreenServiceImpl();
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new C1486790ogU();
            case 24:
                return new C1578540r4T();
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new C210141175c();
            case 26:
                return new C283660AxN();
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return new C1480160oVn();
            case 28:
                return new InterfaceC1650960sxH() { // from class: X.0sxE
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }
                };
            case 29:
                return new C1650440swR();
            case 30:
                return new RevLoginGuideServiceImpl();
            case 31:
                return new C1624440sGV();
            case 32:
                return new RevPortraitServiceImpl();
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return new InterfaceC21085217Wl() { // from class: X.06du
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC21085217Wl
                    public final boolean XW(IFollowPair iFollowPair) {
                        if (iFollowPair != null && iFollowPair.getFollowStatus() != 0) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC21085217Wl
                    public final boolean s61(IRoom iRoom) {
                        IBaseUser owner;
                        IFollowInfo followInfo;
                        if (iRoom != null && (owner = iRoom.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
                            long followStatus = followInfo.getFollowStatus();
                            if (followStatus == 1 || followStatus == 2) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC21085217Wl
                    public final void XD0(IBaseUser iBaseUser, String source, IRoom iRoom, boolean z, Function1<? super Boolean, Unit> callback) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        FollowUtil.LIZJ(iBaseUser, source, iRoom, z, callback);
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return new GiftCompactServiceImpl();
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return new RevPlayOrientationServiceImpl();
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return new InterfaceC1428110n9q() { // from class: X.0sxF
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1428110n9q
                    public final void pb1() {
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return new C1621610sBw();
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return new C2360701HMj();
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new C0B3K();
            case 40:
                return new C1460410nzw();
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new C12JQ();
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return new C1486160ofT();
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return new C2270731DnY();
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return new InterfaceC20992016yZ() { // from class: X.0nsV
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final boolean BF() {
                        ClientABTestKey<Boolean> LIVE_REV_LINK_MULTI_ENTER_OPT = InterfaceC1456830nuA.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(LIVE_REV_LINK_MULTI_ENTER_OPT, "LIVE_REV_LINK_MULTI_ENTER_OPT");
                        Object clientABValue = getClientABValue(LIVE_REV_LINK_MULTI_ENTER_OPT);
                        Intrinsics.checkNotNullExpressionValue(clientABValue, "getClientABValue(...)");
                        return ((Boolean) clientABValue).booleanValue();
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final int getAppId() {
                        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                        if (iHostContext != null) {
                            return iHostContext.appId();
                        }
                        return 0;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final String getAppName() {
                        String strAppName = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appName();
                        Intrinsics.checkNotNullExpressionValue(strAppName, "appName(...)");
                        return strAppName;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final String getChannel() {
                        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                        if (iHostContext != null) {
                            return iHostContext.getChannel();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final Activity getCurrentActivity() {
                        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
                        if (iHostApp != null) {
                            return iHostApp.getCurrentActivity();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final Context getHostContext() {
                        Context context2;
                        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                        if (iHostContext == null || (context2 = iHostContext.context()) == null) {
                            Application applicationLIZ = C442650HHg.LIZ();
                            Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
                            return applicationLIZ;
                        }
                        return context2;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final Activity getTopActivity() {
                        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
                        if (iHostApp != null) {
                            return iHostApp.getTopActivity();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final int getUpdateVersionCode() {
                        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                        if (iHostContext != null) {
                            return iHostContext.getUpdateVersionCode();
                        }
                        return 0;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final String getVersionCode() {
                        String versionCode;
                        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                        if (iHostContext == null || (versionCode = iHostContext.getVersionCode()) == null) {
                            return "";
                        }
                        return versionCode;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final boolean isAppInGuestMode() {
                        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                        if (iHostBusiness == null || !iHostBusiness.isAppInGuestMode()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final boolean isBoe() {
                        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IHostContext.class);
                        if (iMiddleWareHostContext != null) {
                            return iMiddleWareHostContext.isBoe();
                        }
                        return false;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final boolean isDeepCleanDowngrade() {
                        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                        if (iHostBusiness != null) {
                            return iHostBusiness.isDeepCleanDowngrade();
                        }
                        return false;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final boolean isNeedProtectUnderage() {
                        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                        if (iHostContext != null) {
                            return iHostContext.isNeedProtectUnderage();
                        }
                        return false;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final boolean isPersonalRecommendOn() {
                        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                        if (iHostBusiness == null || !iHostBusiness.isEnablePersonalRecommend()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final boolean nn0() {
                        ClientABTestKey<Boolean> LIVE_REV_LINK_ENTER_OPT = InterfaceC1456830nuA.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(LIVE_REV_LINK_ENTER_OPT, "LIVE_REV_LINK_ENTER_OPT");
                        Object clientABValue = getClientABValue(LIVE_REV_LINK_ENTER_OPT);
                        Intrinsics.checkNotNullExpressionValue(clientABValue, "getClientABValue(...)");
                        return ((Boolean) clientABValue).booleanValue();
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final int tU() {
                        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                        if (iHostContext != null) {
                            return iHostContext.appId();
                        }
                        return 0;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[PHI: r1
                      0x001b: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:10:0x0019, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.InterfaceC20992016yZ
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C962290b2W getCurrentLocation() {
                        /*
                            r4 = this;
                            java.lang.Class<com.bytedance.android.livehostapi.foundation.IHostContext> r0 = com.bytedance.android.livehostapi.foundation.IHostContext.class
                            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                            com.bytedance.android.livehostapi.foundation.IHostContext r0 = (com.bytedance.android.livehostapi.foundation.IHostContext) r0
                            if (r0 == 0) goto L24
                            X.0aIm r0 = r0.getCurrentLocation()
                        Le:
                            X.0b2W r3 = new X.0b2W
                            java.lang.String r2 = ""
                            if (r0 == 0) goto L18
                            java.lang.String r1 = r0.LIZ
                            if (r1 != 0) goto L1b
                        L18:
                            r1 = r2
                            if (r0 == 0) goto L20
                        L1b:
                            java.lang.String r0 = r0.LIZIZ
                            if (r0 == 0) goto L20
                            r2 = r0
                        L20:
                            r3.<init>(r1, r2)
                            return r3
                        L24:
                            r0 = 0
                            goto Le
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1455800nsV.getCurrentLocation():X.0b2W");
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final <T> T getClientABValue(ClientABTestKey<T> key) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        return (T) C0QEX.LIZ(key);
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final void openWallet(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
                        if (iHostApp != null) {
                            iHostApp.openWallet(activity);
                        }
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final void broadcastPerfDowngrade(boolean z) {
                        Room currentRoom;
                        IHostBusiness iHostBusiness;
                        IMIndustryServiceInfo imIndustryServiceInfo;
                        if (!z) {
                            ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
                            if (iLiveRoomService != null) {
                                currentRoom = iLiveRoomService.getCurrentRoom();
                            } else {
                                currentRoom = null;
                            }
                            if ((currentRoom != null && (imIndustryServiceInfo = currentRoom.getImIndustryServiceInfo()) != null && imIndustryServiceInfo.isEntranceOpen()) || (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) == null) {
                                return;
                            }
                            iHostBusiness.broadcastPerfDowngrade(false);
                            return;
                        }
                        IHostBusiness iHostBusiness2 = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                        if (iHostBusiness2 == null) {
                            return;
                        }
                        iHostBusiness2.broadcastPerfDowngrade(true);
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final void centerIconToast(Context context2, Map<String, ? extends Object> params) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(params, "params");
                        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
                        if (iHostApp != null) {
                            iHostApp.centerIconToast(context2, params);
                        }
                    }

                    @Override // X.InterfaceC20992016yZ
                    public final void checkAndShowGuide(FragmentActivity fragmentActivity, String str, String str2) {
                        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
                        if (iHostApp != null) {
                            iHostApp.checkAndShowGuide(fragmentActivity, "live", str2);
                        }
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return new C1408990mf0();
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return new C1650490swW();
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return new C1418430muE();
            case 48:
                return new RevBrowserServiceImpl((LiveRevenueHybridServiceImpl) C17W8.LIZJ(context, LiveRevenueHybridServiceImpl.class, "liveService"));
            case 49:
                return new RevInteractServiceImpl();
            case 50:
                return new C1598920rbL();
            case 51:
                return new C670210QAm();
            case 52:
                return new RevLargeFontService();
            case 53:
                return new InterfaceC20871816fB() { // from class: X.0P7K
                    public final C0P6F a = new C0P6F();

                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC20871816fB
                    public final C0P6F getFactory() {
                        return this.a;
                    }
                };
            case 54:
                return new C1650870sx8();
            case 55:
                return new C1603200riF();
            case 56:
                return new C1628160sMV();
            case 57:
                return new InterfaceC1427570n8y() { // from class: X.0n9L
                    public final Map<String, InterfaceC1427810n9M> a = new LinkedHashMap();

                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1427570n8y
                    public final void DU0(String method) {
                        WeakContainer weakContainer;
                        Intrinsics.checkNotNullParameter(method, "method");
                        IMBroadcast iMBroadcast = MessagePlatform.LJIIIIZZ;
                        Object obj = ((LinkedHashMap) this.a).get(method);
                        iMBroadcast.getClass();
                        if (obj != null && (weakContainer = iMBroadcast.LIZIZ.get(method)) != null) {
                            weakContainer.remove(obj);
                        }
                    }

                    @Override // X.InterfaceC1427570n8y
                    public final void Gj1(String method, final C1427580n8z c1427580n8z) {
                        Intrinsics.checkNotNullParameter(method, "method");
                        InterfaceC1427810n9M interfaceC1427810n9M = new InterfaceC1427810n9M() { // from class: X.0n91
                            @Override // X.InterfaceC1427810n9M
                            public final void LIZ(Object data, String method2) {
                                Intrinsics.checkNotNullParameter(method2, "method");
                                Intrinsics.checkNotNullParameter(data, "data");
                                InterfaceC1427590n90 interfaceC1427590n90 = c1427580n8z;
                                if (interfaceC1427590n90 != null) {
                                    interfaceC1427590n90.LIZ(data, method2);
                                }
                            }
                        };
                        this.a.put(method, interfaceC1427810n9M);
                        MessagePlatform.LJIIIIZZ.LIZ(method, interfaceC1427810n9M);
                    }
                };
            case 58:
                return new C1611540rvh();
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return new RevMicRoomServiceImpl();
            case 60:
                return new C1430350nDS();
            case 61:
                return new C639790OwQ();
            case BaseNotice.CREATOR /* 62 */:
                return new InterfaceC21106717by() { // from class: X.0swH
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC21106717by
                    public final void GB0() {
                        if (((IEffectPerfToolsHelper) ServiceManager.LJIIJ(IEffectPerfToolsHelper.class)).checkDebug()) {
                            ((IEffectPerfToolsHelper) ServiceManager.LJIIJ(IEffectPerfToolsHelper.class)).setPerfToolsNormalData("data_effect_sdk_version", EffectSDKUtils.getSdkVersion());
                        }
                    }

                    @Override // X.InterfaceC21106717by
                    public final void requestBlockGc(int i) {
                        boolean z = C18CQ.LIZ;
                        C275410Ak4.LIZ(i);
                    }
                };
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return new C1456290ntI();
            case 64:
                return new RevPerformanceStrategyManagerImpl();
            case 65:
                return new RevWTOManagerImpl();
            case 66:
                return new C1605890rma();
            case 67:
                return new C17RQ() { // from class: X.0BHt
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.C17RQ
                    public final void Fn(String key) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        SharedPreferences sharedPreferences = C289910BHu.LIZ;
                        if (C442650HHg.LIZ() != null) {
                            ((HashMap) C289910BHu.LIZIZ).remove(key);
                            C289910BHu.LIZ.edit().remove(key).apply();
                        }
                    }

                    @Override // X.C17RQ
                    public final <T> T ig(String key, Type type) {
                        boolean z;
                        Boolean boolValueOf;
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(type, "type");
                        SharedPreferences sharedPreferences = C289910BHu.LIZ;
                        if (C442650HHg.LIZ() == null) {
                            boolValueOf = Boolean.FALSE;
                        } else {
                            if (!((HashMap) C289910BHu.LIZIZ).containsKey(key) && !C289910BHu.LIZ.contains(key)) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolValueOf = Boolean.valueOf(z);
                        }
                        if (boolValueOf.booleanValue()) {
                            try {
                                T t2 = (T) C289910BHu.LIZJ(new C289860BHp(key, type));
                                if ((t2 instanceof String) && !Intrinsics.areEqual(type, String.class)) {
                                    Object objLIZJ = C289910BHu.LIZJ(new C289860BHp(key, (Type) String.class));
                                    Intrinsics.checkNotNullExpressionValue(objLIZJ, "getValue(...)");
                                    return (T) GsonProtectorUtils.fromJson(C345750DaE.LIZ, (String) objLIZJ, type);
                                }
                                return t2;
                            } catch (ClassCastException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.pre34.plu9", "gva", "java/lang/ClassCastException", ProfileManager.VERSION);
                                Object objLIZJ2 = C289910BHu.LIZJ(new C289860BHp(key, (Type) String.class));
                                Intrinsics.checkNotNullExpressionValue(objLIZJ2, "getValue(...)");
                                return (T) GsonProtectorUtils.fromJson(C345750DaE.LIZ, (String) objLIZJ2, type);
                            }
                        }
                        return null;
                    }

                    @Override // X.C17RQ
                    public final <T> void EI(String key, T t2, Type type) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(type, "type");
                        try {
                            C289910BHu.LJ(new C289860BHp(key, type), t2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.pre34.plu9", "seva", "java/lang/Exception", ProfileManager.VERSION);
                            SharedPreferences sharedPreferences = C289910BHu.LIZ;
                            if (C442650HHg.LIZ() != null) {
                                ((HashMap) C289910BHu.LIZIZ).remove(key);
                                C289910BHu.LIZ.edit().remove(key).apply();
                            }
                            C289910BHu.LJ(new C289860BHp(key, type), t2);
                        }
                    }
                };
            case 68:
                return new C906360ZaJ();
            case 69:
                return new InterfaceC926160a6F() { // from class: X.0ZaO
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC926160a6F
                    public final C906330ZaG getCurrentClient() {
                        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                        if (currentClient != null) {
                            return new C906330ZaG(currentClient);
                        }
                        return null;
                    }
                };
            case 70:
                return new InterfaceC20993516yo() { // from class: X.0OvF
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC20993516yo
                    public final double getRenderFps() {
                        return ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).getRenderFps();
                    }

                    /* JADX WARN: Type inference failed for: r0v4, types: [X.0OvG] */
                    @Override // X.InterfaceC20993516yo
                    public final C639070OvG createStreamSignHelper(IRoom room) {
                        Intrinsics.checkNotNullParameter(room, "room");
                        final InterfaceC316340CLl interfaceC316340CLlCreateStreamSignHelper = ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).createStreamSignHelper(room);
                        return new InterfaceC20993816yr() { // from class: X.0OvG
                            @Override // X.InterfaceC20993816yr
                            public final void release() {
                                interfaceC316340CLlCreateStreamSignHelper.release();
                            }

                            @Override // X.InterfaceC20993816yr
                            public final void LIZ(InterfaceC20989816yD interfaceC20989816yD) {
                                C630860Oi1 c630860Oi1;
                                InterfaceC316340CLl interfaceC316340CLl = interfaceC316340CLlCreateStreamSignHelper;
                                LiveCore liveCoreLIZIZ = null;
                                if ((interfaceC20989816yD instanceof C630860Oi1) && (c630860Oi1 = (C630860Oi1) interfaceC20989816yD) != null) {
                                    liveCoreLIZIZ = c630860Oi1.LIZIZ();
                                }
                                interfaceC316340CLl.LIZIZ(liveCoreLIZIZ);
                            }
                        };
                    }
                };
            case 71:
                return new C317100COj();
            case 72:
                return new C1481530oY0();
            case 73:
                return new C1485720oel();
            case 74:
                return new C1650550swc();
            case 75:
                return new C923860a2X();
            case 76:
                return new InterfaceC1639050se4() { // from class: X.0s28
                    public static final C0T6S b = new C0T6S();
                    public static final ReadOnlyProperty<Object, Boolean> c;
                    public final boolean a;

                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    {
                        C0T6S c0t6s = b;
                        c0t6s.getClass();
                        this.a = c.getValue(c0t6s, C0T6S.LIZ[0]).booleanValue();
                    }

                    static {
                        C0Q60 c0q60 = new C0Q60("revenue_text_piece_parse_opt", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
                        c = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, C0T6S.LIZ[0]);
                    }

                    @Override // X.InterfaceC1639050se4
                    public final CharSequence nG0(IText text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        return C1596160rWt.LJIIJJI(text);
                    }

                    @Override // X.InterfaceC1639050se4
                    public final Spannable JW(IText iText, String str) {
                        Spannable spannableLJII = C1596160rWt.LJII(iText, str, this.a);
                        Intrinsics.checkNotNullExpressionValue(spannableLJII, "parsePatternAndGetSpannable(...)");
                        return spannableLJII;
                    }

                    @Override // X.InterfaceC1639050se4
                    public final void Oy0(IText text, RevRenderConfig rendConfig, final InterfaceC1615550s2A callBack) {
                        InterfaceC1596510rXS c1583040rBj;
                        Intrinsics.checkNotNullParameter(text, "text");
                        Intrinsics.checkNotNullParameter(rendConfig, "rendConfig");
                        Intrinsics.checkNotNullParameter(callBack, "callBack");
                        AnonymousClass0671.LIZ.getClass();
                        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
                        if (rendConfig == RevRenderConfig.SyncDecodeContext) {
                            c1583040rBj = new C15812060x(0.0f);
                        } else {
                            c1583040rBj = new C1583040rBj();
                        }
                        c1596210rWy.LJ(text, null, c1583040rBj, new InterfaceC1596470rXO() { // from class: X.0s29
                            @Override // X.InterfaceC1596470rXO
                            public final void LIZ(IImageModel model) {
                                Intrinsics.checkNotNullParameter(model, "model");
                                callBack.LIZ(model);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v2, types: [X.0s2B] */
                            @Override // X.InterfaceC1596470rXO
                            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                                Intrinsics.checkNotNullParameter(spannable, "spannable");
                                Intrinsics.checkNotNullParameter(info, "info");
                                callBack.LIZIZ(spannable, new Object() { // from class: X.0s2B
                                });
                            }
                        });
                    }
                };
            case 77:
                return new C1932107am();
            case 78:
                return new RevToolbarManagerProviderImpl();
            case 79:
                return new InterfaceC1624280sGF() { // from class: X.0sGE
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1624280sGF
                    public final C1624240sGB BM(int i, Context context2, ConstraintLayout content, C1624250sGC cardConfig, DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(content, "content");
                        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
                        return new C1624240sGB(new RevCardWindow(i, content, cardConfig, dataCenter));
                    }
                };
            case 80:
                return new InterfaceC1644390smg() { // from class: X.0swS
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1644390smg
                    public final C1649570sv2 Uv(int i, Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        C0BVD.LIZ().getClass();
                        return new C1649570sv2(new LiveDialog.Builder(context2, i));
                    }
                };
            case 81:
                return new C1485300oe5();
            case 82:
                return new RevUserServiceImpl();
            case 83:
                return new C1650860sx7();
            case 84:
                return new C908780ZeD();
            case 85:
                return new C276740AmD();
            case 86:
                return new C1650460swT();
            case 87:
                return new C1650570swe();
            case 88:
                return new C1423140n1p();
            case 89:
                return new C0ZL7();
            case 90:
                return new C1617350s54();
            case 91:
                return new C1733106jm();
            case 92:
                return new C1409010mf2();
            case 93:
                return new C2591809yz();
            case 94:
                return new C21041017Fl((InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"));
            case 95:
                return new C1650290swC((InterfaceC1650850sx6) C17W8.LIZJ(context, InterfaceC1650850sx6.class, "livePlayScopeFinder"), (C21041017Fl) C17W8.LIZJ(context, C21041017Fl.class, "linkDataScopeProviderServiceAnchor"));
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return new C1650580swf(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 97:
                return new RevInteractivityRoomServiceImpl((InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), ((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 98:
                return new C1954807eR(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 99:
                return new C1936607bV(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 100:
                final InterfaceC1936107bQ revenueInstanceExt = ((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt();
                return new InterfaceC1648100ssf(revenueInstanceExt) { // from class: X.0sZO
                    public final InterfaceC1936107bQ a;

                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1648100ssf
                    public final IRevUplinkClient get() {
                        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
                        final IMessageManager value;
                        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) this.a.LIZ().LIZJ(C1936007bP.LIZ);
                        if (middlewareRoomContext != null && (interfaceC1702406epLJIIL = middlewareRoomContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
                            return new IRevUplinkClient(value) { // from class: X.12Mt
                                public final IMessageManager LIZ;

                                public final UplinkApi LIZIZ() {
                                    Object objLIZ = new C19785912Ms(this.LIZ).LIZ(UplinkApi.class);
                                    Intrinsics.checkNotNullExpressionValue(objLIZ, "create(...)");
                                    return (UplinkApi) objLIZ;
                                }

                                {
                                    Intrinsics.checkNotNullParameter(value, "messageManager");
                                    this.LIZ = value;
                                }

                                @Override // com.bytedance.android.livesdk.revenue.message.IRevUplinkClient
                                public final Observable<ExtraResponse<C1649740svJ, Extra>> syncPropList(Map<String, String> queryMap) {
                                    Intrinsics.checkNotNullParameter(queryMap, "queryMap");
                                    return LIZIZ().syncPropList(queryMap);
                                }

                                @Override // com.bytedance.android.livesdk.revenue.message.IRevUplinkClient
                                public final Observable<ExtraResponse<IGiftExtraListModel, Extra>> getGiftExtra(Map<String, String> queryMap, Map<String, String> fieldMap) {
                                    Intrinsics.checkNotNullParameter(queryMap, "queryMap");
                                    Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
                                    return LIZIZ().getGiftExtra(queryMap, fieldMap);
                                }

                                @Override // com.bytedance.android.livesdk.revenue.message.IRevUplinkClient
                                public final Observable LIZ(long j, int i, int i2, int i3) {
                                    return LIZIZ().joinChannelV3(j, i, i2, 0L, i3);
                                }
                            };
                        }
                        return null;
                    }

                    {
                        Intrinsics.checkNotNullParameter(revenueInstanceExt, "inst");
                        this.a = revenueInstanceExt;
                    }
                };
            case 101:
                return new RevWrdsServiceImpl(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 102:
                return new C1950907do(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 103:
                return new RevStiServiceImpl(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 104:
                return new C1935407bJ(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 105:
                return new C1935107bG(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 106:
                return new RevToolbarRoomServiceImpl(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 107:
                return new C1636060sZF(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            case 108:
                return new RevVsServiceImpl(((RevenueInstanceScopeExt) C17W8.LIZJ(context, RevenueInstanceScopeExt.class, "inst")).getRevenueInstanceExt());
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
