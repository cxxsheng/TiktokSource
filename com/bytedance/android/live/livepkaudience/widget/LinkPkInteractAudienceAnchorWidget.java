package com.bytedance.android.live.livepkaudience.widget;

import X.C04YG;
import X.C0C07;
import X.C0C7H;
import X.C0CAB;
import X.C0CAD;
import X.C0CAE;
import X.C0CB7;
import X.C0CKO;
import X.C0CKP;
import X.C0CMU;
import X.C0CMY;
import X.C0CN0;
import X.C0CN2;
import X.C0CN4;
import X.C0CN6;
import X.C0CNM;
import X.C0CNQ;
import X.C0CNR;
import X.C0COH;
import X.C0COK;
import X.C0COR;
import X.C1479660oUz;
import X.C1486650ogG;
import X.C1503405np;
import X.C1621630sBy;
import X.C183P;
import X.C183Q;
import X.C20951116ry;
import X.C210024170p;
import X.C21058017Lz;
import X.C2359291HGy;
import X.C265050AKe;
import X.C270180Abd;
import X.C274780Aj3;
import X.C280530AsK;
import X.C300230Bj0;
import X.C307070Bu2;
import X.C312600C7b;
import X.C313780CBp;
import X.C316560CMh;
import X.C316620CMn;
import X.C316640CMp;
import X.C316690CMu;
import X.C316770CNc;
import X.C316850CNk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1663606Wp;
import X.InterfaceC1702506eq;
import X.InterfaceC20897416jJ;
import X.InterfaceC21047317Hw;
import X.InterfaceC21048517Ii;
import X.InterfaceC311670C3m;
import X.InterfaceC316240CLb;
import X.InterfaceC316670CMs;
import X.InterfaceC316780CNd;
import X.InterfaceC316810CNg;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS146S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.interact.LiveInRoomVideoChangeEvent;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.live.liveinteract.plantform.utils.PkLinkRole;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager;
import com.bytedance.android.live.livepkaudience.context.LinkPkInteractAnchorContext;
import com.bytedance.android.live.livepkaudience.dialog.RevLinkDialog;
import com.bytedance.android.live.livepkaudience.presenter.LinkPkAudioManagerPresenter;
import com.bytedance.android.live.livepkaudience.vm.LinkPkSwitchCameraManager;
import com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceAnchorWidget;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.config.INETRACT_GUEST_FRAME_OPT;
import com.bytedance.android.livesdk.config.LIVE_PK_GUEST_MESSAGE_LATE_FIX;
import com.bytedance.android.livesdk.config.LIVE_PK_SINGLE_VIEW_OVERLAP_CHECK;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.CircleInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class LinkPkInteractAudienceAnchorWidget extends C0CAD implements Observer<KVData>, InterfaceC316670CMs, OnMessageListener, C0COK, InterfaceC316810CNg {
    public boolean A;
    public boolean B;
    public final InterfaceC316780CNd C;
    public final AObjectS146S0100000_6 D;
    public final InterfaceC316240CLb l;

    /* renamed from: m, reason: collision with root package name */
    public final C316640CMp f5995m;
    public final String n;
    public final String o;
    public LinkPkUserInfoCenter p;
    public RevLinkDialog q;
    public C0CN0 r;
    public final CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public LinkPkAudioManagerPresenter f5996t;
    public final InterfaceC311670C3m u;
    public final C0CMU v;
    public int w;
    public final C0CMY x;
    public IMessageManager y;
    public LinkPkSwitchCameraManager z;

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
    }

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJIJI(String str, TextureView textureView, int i, int i2) {
    }

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
    }

    @Override // X.InterfaceC316810CNg
    public final void LJIL(int i) {
    }

    @Override // X.C0COK
    public final boolean LLLLIILLL() {
        return true;
    }

    @Override // X.InterfaceC2400371IrA
    public final void LLLZL(int i, int i2, String str, Object obj) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d428d;
    }

    @Override // X.C0CAD, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0COK
    public final void x8(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, C0COR c0cor) {
    }

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJFF() {
        super.LJFF();
    }

    @Override // X.InterfaceC316670CMs
    public final C0CAB LLLLIIIILLL() {
        return Jg();
    }

    @Override // X.InterfaceC316670CMs
    public final int LLILLIZIL() {
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.p;
        if (linkPkUserInfoCenter != null) {
            return linkPkUserInfoCenter.LIZJ();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        getLinkUserCenter().LJJIIJZLJL();
    }

    @Override // X.C0CAD
    public final int Kg() {
        if (C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 32)) {
            return 16;
        }
        return 1;
    }

    @Override // X.C0CAD, X.InterfaceC316670CMs
    public final LinkPkUserInfoCenter getLinkUserCenter() {
        if (this.p == null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            this.p = new LinkPkUserInfoCenter(dataCenter);
        }
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.p;
        Intrinsics.checkNotNull(linkPkUserInfoCenter, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
        return linkPkUserInfoCenter;
    }

    public final int Ch() {
        Context context;
        Reference reference;
        View view;
        int height;
        DataCenter dataCenter = this.dataCenter;
        int iLIZ = 0;
        if (dataCenter == null || (reference = (Reference) dataCenter.get("data_broadcast_preview_surface_view", (String) null)) == null || (view = (View) reference.get()) == null || (height = view.getHeight()) <= 0) {
            int screenHeight = ScreenUtils.getScreenHeight();
            if (C1503405np.LIZIZ && C1503405np.LIZJ() && (context = this.context) != null) {
                iLIZ = C1503405np.LIZ(context);
            }
            return screenHeight - iLIZ;
        }
        return height;
    }

    public final void Ah() {
        String ownerUserIdString;
        MutableLiveData<String> mutableLiveData;
        InterfaceC316780CNd multiDataHolder;
        String strLJJJJZ;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Pair<List<LinkPlayerInfo>, List<LinkPlayerInfo>> pairLJIIIZ = getLinkUserCenter().LJIIIZ();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        String str = "";
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (multiDataHolder = iLinkServiceExternal.getMultiDataHolder()) != null && (strLJJJJZ = multiDataHolder.LJJJJZ()) != null) {
            str = strLJJJJZ;
        }
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null && (mutableLiveData = c316640CMpLIZ.q) != null) {
            mutableLiveData.setValue(C265050AKe.LIZ(ownerUserIdString, str, pairLJIIIZ.getFirst(), pairLJIIIZ.getSecond()));
        }
    }

    @Override // X.C0CAD, X.C0CAA
    public final void LJJJJZ() {
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList;
        String idString;
        LinkPkUserInfoCenter linkUserCenter = getLinkUserCenter();
        if (linkUserCenter != null && (copyOnWriteArrayList = linkUserCenter.d) != null) {
            Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                IBaseUser user = it.next().getUser();
                if (user != null && (idString = user.getIdString()) != null && C280530AsK.LIZIZ(idString) && linkUserCenter.LJJIII(idString)) {
                    ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService().Ac(idString, "");
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null && interfaceC21048517Ii.isEngineOn() && !this.A) {
            boolean z = false;
            Integer num = (Integer) this.dataCenter.get("data_link_state", (String) 0);
            if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkService().LJFF() == 1) {
                z = true;
            }
            Intrinsics.checkNotNull(num);
            if (C270180Abd.LIZ(num.intValue(), 4) && z) {
                getLinkUserCenter().LJJIIJ();
            } else {
                return;
            }
        }
        super.onPause();
    }

    public final void xh() {
        C316640CMp c316640CMp;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        if (this.v.LJII() == RevPkState.PK) {
            C316640CMp c316640CMp2 = this.f5995m;
            if (c316640CMp2 != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c316640CMp2.k.LIZ(c316640CMp2, C316640CMp.s[0])) != null) {
                interfaceC1162304Zu2.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (this.v.LJII() != RevPkState.PENAL || (c316640CMp = this.f5995m) == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c316640CMp.n.LIZ(c316640CMp, C316640CMp.s[3])) == null) {
            return;
        }
        interfaceC1162304Zu.setValue(Boolean.TRUE);
    }

    public final void Dh() throws JSONException {
        Map<String, Object> mapEmptyMap;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean bool;
        Boolean bool2;
        LinkPlayerInfo guestInfo;
        C316560CMh c316560CMhQ5;
        C20951116ry c20951116ryLJJIFFI;
        Map<Long, RoomLinkerContent> map;
        C316560CMh c316560CMhQ52;
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.p;
        Map<Long, RoomLinkerContent> map2 = null;
        if (linkPkUserInfoCenter != null) {
            C0CNM.w2.getClass();
            C0CNM c0cnmLIZ = C316690CMu.LIZ();
            if (c0cnmLIZ != null && (c316560CMhQ52 = c0cnmLIZ.q5()) != null) {
                map = c316560CMhQ52.LIZ;
            } else {
                map = null;
            }
            linkPkUserInfoCenter.LJJIJLIJ(map);
        }
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii == null || (c20951116ryLJJIFFI = interfaceC21048517Ii.LJJIFFI()) == null || (mapEmptyMap = c20951116ryLJJIFFI.LIZJ()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        String strLIZ = this.C.LIZ();
        String str = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateFirstvideoFrame linkerContentMap = ");
        C0CNM.w2.getClass();
        C0CNM c0cnmLIZ2 = C316690CMu.LIZ();
        if (c0cnmLIZ2 != null && (c316560CMhQ5 = c0cnmLIZ2.q5()) != null) {
            map2 = c316560CMhQ5.LIZ;
        }
        sb.append(map2);
        sb.append(", remoteView = ");
        sb.append(mapEmptyMap.size());
        sb.append(", linkmicId = ");
        sb.append(strLIZ);
        ALogger.i(str, StringBuilderCache.release(sb));
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0CNj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC21048517Ii interfaceC21048517Ii2 = this.a.c;
                    if (interfaceC21048517Ii2 != null) {
                        interfaceC21048517Ii2.LIZLLL();
                    }
                }
            }, 2000L);
        }
        LinkPkUserInfoCenter linkPkUserInfoCenter2 = this.p;
        if (linkPkUserInfoCenter2 != null && (guestInfo = linkPkUserInfoCenter2.getGuestInfo("0", strLIZ)) != null && guestInfo.silenceStatus == 1) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118f54));
        }
        String strRelease = "";
        for (Map.Entry<String, Object> entry : mapEmptyMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!wh(key) && !TextUtils.equals(key, strLIZ)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(' ');
                sb2.append(key);
                sb2.append(", ");
                strRelease = StringBuilderCache.release(sb2);
                if (value instanceof SurfaceView) {
                    LJJIIZ(key, (SurfaceView) value, 0, 0);
                } else if (value instanceof ILayerControl.ILayer) {
                    LJJJ(key, (ILayerControl.ILayer) value, 0, 0);
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter != null && (bool2 = (Boolean) dataCenter.get("cmd_what_audience_join_self_link", (String) Boolean.FALSE)) != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    uh(true, zBooleanValue, true);
                    DataCenter dataCenter2 = this.dataCenter;
                    if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("cmd_what_audience_join_guest_link", (String) Boolean.FALSE)) != null) {
                        zBooleanValue2 = bool.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    uh(false, zBooleanValue2, true);
                } else if (value instanceof TextureView) {
                    LJJIFFI(key, (TextureView) value, 0, 0);
                }
            }
        }
        C316620CMn.LJJIJIL(mapEmptyMap.size(), strLIZ, strRelease, true);
    }

    @Override // X.C0CAD, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        C312600C7b.LJ(this.dataCenter, this.e, this.f, getRoom().circleInfo, 32);
        IMessageManager iMessageManager = this.y;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        super.onDestroy();
        IPkAudienceLinkOutService iPkAudienceLinkOutService = (IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class);
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.onPKInteractBizEnd();
        }
        this.s.dispose();
        C0CN0 c0cn0 = this.r;
        if (c0cn0 != null) {
            c0cn0.n = false;
            LinkPkUserInfoCenter linkPkUserInfoCenter = c0cn0.i;
            if (linkPkUserInfoCenter != null) {
                linkPkUserInfoCenter.LJJIJL(c0cn0);
            }
            C0CN4 c0cn4 = c0cn0.l;
            if (c0cn4 != null) {
                c0cn4.a.LJJIJL(c0cn4);
            }
            Iterator it = ((ArrayList) c0cn0.h).iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c0cn0.f, (View) it.next());
            }
            Iterator it2 = ((ArrayList) c0cn0.g).iterator();
            while (it2.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c0cn0.f, (View) it2.next());
            }
            ((ArrayList) c0cn0.g).clear();
            C0CNQ c0cnq = c0cn0.q;
            if (c0cnq != null) {
                c0cnq.LIZJ();
            }
            c0cn0.q = null;
            if (Intrinsics.areEqual("default", "default")) {
                RxBus.LIZJ().LIZ(new LiveInRoomVideoChangeEvent(false, 0));
                DataCenter dataCenter = c0cn0.p;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_interact_player_view_change", new LiveInRoomVideoChangeEvent(false, 0));
                }
                DataCenter dataCenter2 = c0cn0.p;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("cmd_what_is_single_view_mode", Boolean.FALSE);
                }
                DataCenter dataCenter3 = c0cn0.p;
                if (dataCenter3 != null) {
                    dataCenter3.lambda$put$1("cmd_what_audience_join_self_link", Boolean.FALSE);
                }
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null) {
                    iLinkServiceExternal.onAudienceJoinSelfLink(false);
                }
                DataCenter dataCenter4 = c0cn0.p;
                if (dataCenter4 != null) {
                    dataCenter4.lambda$put$1("cmd_what_audience_join_guest_link", Boolean.FALSE);
                }
                ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal2 != null) {
                    iLinkServiceExternal2.onAudienceJoinGuestLink(false);
                }
            }
            DataCenter dataCenter5 = c0cn0.p;
            if (dataCenter5 != null) {
                dataCenter5.removeObserver(c0cn0);
            }
            DataCenter dataCenter6 = c0cn0.p;
            if (dataCenter6 != null) {
                dataCenter6.removeObserver("data_audio_chat_support_send_gift_to_linker", c0cn0.D);
            }
            C0CN6 c0cn6 = c0cn0.A;
            if (c0cn6 != null) {
                ((LinkedHashMap) c0cn6.LIZ).clear();
            }
            c0cn0.C.LIZJ(c0cn0.F);
            c0cn0.C.LJIIIIZZ(c0cn0.E);
            ((ArrayList) c0cn0.h).clear();
            C0CNQ c0cnq2 = c0cn0.q;
            if (c0cnq2 != null) {
                c0cnq2.LIZJ();
            }
            c0cn0.q = null;
        }
        if (this.u != null) {
            C0CKO.c.getClass();
            if (C0CKP.LIZ() != null) {
                C0CKP.LIZ().LJIIJJI();
            }
        }
        LinkPkSwitchCameraManager linkPkSwitchCameraManager = this.z;
        if (linkPkSwitchCameraManager != null) {
            linkPkSwitchCameraManager.e.dispose();
            IMessageManager iMessageManager2 = linkPkSwitchCameraManager.f;
            if (iMessageManager2 != null) {
                iMessageManager2.removeMessageListener(linkPkSwitchCameraManager);
            }
        }
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null) {
            interfaceC21048517Ii.LIZIZ(this);
        }
        this.A = false;
        DataCenter dataCenter7 = this.dataCenter;
        if (dataCenter7 != null) {
            dataCenter7.lambda$put$1("data_pk_anchor_silence_status_change", Boolean.FALSE);
        }
        ILinkServiceExternal iLinkServiceExternal3 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal3 != null) {
            iLinkServiceExternal3.notifyPkAnchorSilenceStatus(false);
        }
        DataCenter dataCenter8 = this.dataCenter;
        if (dataCenter8 != null) {
            dataCenter8.removeObserver(this);
        }
        C0CNM.w2.getClass();
        C0CNM c0cnmLIZ = C316690CMu.LIZ();
        if (c0cnmLIZ != null) {
            c0cnmLIZ.hideInteractDialog();
        }
        RevLinkDialog revLinkDialog = this.q;
        if (revLinkDialog != null) {
            revLinkDialog.dismiss();
        }
        DataCenter dataCenter9 = this.dataCenter;
        if (dataCenter9 != null) {
            Boolean bool = Boolean.FALSE;
            if (((Boolean) dataCenter9.get("data_talk_room_admin_allowed_flag", (String) bool)).booleanValue()) {
                dataCenter9.lambda$put$1("data_talk_room_admin_allowed_flag", bool);
            }
        }
        this.v.LJIIIIZZ(this.D);
        C0C7H.LJIIJ().LJIILL(0);
        LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = this.f5996t;
        if (linkPkAudioManagerPresenter != null) {
            linkPkAudioManagerPresenter.detachView();
        }
    }

    public final void th() throws JSONException {
        InterfaceC21048517Ii interfaceC21048517Ii;
        C20951116ry c20951116ryLJJIFFI;
        Map<String, Object> mapLIZJ;
        ILayerControl.ILayer iLayer;
        if (LIVE_PK_GUEST_MESSAGE_LATE_FIX.INSTANCE.getValue().booleanValue() && (interfaceC21048517Ii = this.c) != null && (c20951116ryLJJIFFI = interfaceC21048517Ii.LJJIFFI()) != null && (mapLIZJ = c20951116ryLJJIFFI.LIZJ()) != null) {
            for (Map.Entry entry : ((HashMap) mapLIZJ).entrySet()) {
                if (!TextUtils.equals((CharSequence) entry.getKey(), this.C.LIZ()) && !TextUtils.equals((CharSequence) entry.getKey(), this.C.LJJJLL()) && !wh((String) entry.getKey())) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    Float fValueOf = null;
                    if (value instanceof ILayerControl.ILayer) {
                        iLayer = (ILayerControl.ILayer) value;
                    } else {
                        iLayer = null;
                    }
                    LinkPkUserInfoCenter linkPkUserInfoCenter = this.p;
                    Intrinsics.checkNotNull(linkPkUserInfoCenter, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
                    boolean zLJIL = linkPkUserInfoCenter.LJIL(str);
                    LinkPkUserInfoCenter linkPkUserInfoCenter2 = this.p;
                    Intrinsics.checkNotNull(linkPkUserInfoCenter2, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
                    String strLJIJ = linkPkUserInfoCenter2.LJIJ(str);
                    LinkPkUserInfoCenter linkPkUserInfoCenter3 = this.p;
                    Intrinsics.checkNotNull(linkPkUserInfoCenter3, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
                    int iLIZLLL = linkPkUserInfoCenter3.LIZLLL(strLJIJ);
                    RectF rectFBh = Bh((float) (C0CNQ.LJIIIIZZ / C0CNQ.LJII), zLJIL ? iLIZLLL + 1 : iLIZLLL - 1);
                    VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
                    videoMixerDescription.left = rectFBh.left;
                    videoMixerDescription.top = rectFBh.top;
                    videoMixerDescription.right = rectFBh.right;
                    videoMixerDescription.bottom = rectFBh.bottom;
                    videoMixerDescription.zOrder = 0;
                    videoMixerDescription.setVisibility(true);
                    videoMixerDescription.setMode(2);
                    if (iLayer != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("adjustGuestSingleView tryUpdateLayerDescription, linkId = ");
                        sb.append(str);
                        sb.append(", top = ");
                        sb.append(videoMixerDescription.top);
                        sb.append(", botoom = ");
                        sb.append(videoMixerDescription.bottom);
                        sb.append(", left = ");
                        sb.append(videoMixerDescription.left);
                        sb.append(", surfaceHeight: ");
                        sb.append(Ch());
                        sb.append(',');
                        String strRelease = StringBuilderCache.release(sb);
                        ALogger.e(this.n, strRelease);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.n);
                        sb2.append("_tryUpdateLayerDescription");
                        C316620CMn.LJJIJIIJIL(StringBuilderCache.release(sb2), strRelease);
                        VideoMixer.VideoMixerDescription layerDescription = iLayer.getLayerDescription();
                        if (layerDescription != null) {
                            fValueOf = Float.valueOf(layerDescription.left);
                        }
                        if (!Intrinsics.areEqual(fValueOf, videoMixerDescription.left) || layerDescription.top != videoMixerDescription.top || layerDescription.right != videoMixerDescription.right || layerDescription.bottom != videoMixerDescription.bottom || layerDescription.isVisible() != videoMixerDescription.isVisible() || layerDescription.getMode() != videoMixerDescription.getMode() || layerDescription.zOrder != videoMixerDescription.zOrder) {
                            iLayer.updateDescription(videoMixerDescription);
                        }
                    }
                }
            }
        }
    }

    @Override // X.C0CAD, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws JSONException {
        String strFa;
        String idStr;
        InterfaceC1162204Zt<Integer> ktvComponentStatusChangedObservable;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        C300230Bj0 c300230Bj0;
        C316560CMh c316560CMhQ5;
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        boolean zBooleanValue;
        Boolean bool;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(179));
        LinkPkInteractAnchorContext linkPkInteractAnchorContext = (LinkPkInteractAnchorContext) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        C183Q.LIZ("linkpk_interact_anchor_service", linkPkInteractAnchorContext);
        ((InterfaceC1702506eq) linkPkInteractAnchorContext.b.LIZ(linkPkInteractAnchorContext, LinkPkInteractAnchorContext.c[0])).LIZLLL(this);
        this.s.add(disposable);
        this.dataCenter.observe("cmd_force_close_linkin", this);
        this.dataCenter.observe("cmd_force_close_linkin_before_videotalk", this);
        this.dataCenter.observe("cmd_what_audience_join_self_link", this);
        this.dataCenter.observe("cmd_what_audience_join_guest_link", this);
        this.dataCenter.observe("data_anchor_video_talk_room_init_source", this);
        this.dataCenter.observe("data_observe_pk_id_start", this);
        this.dataCenter.observe("cmd_pk_state_change", this);
        getLinkUserCenter().LIZ(this.x);
        IPkAudienceLinkOutService iPkAudienceLinkOutService = (IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class);
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.onPKInteractBizStart();
        }
        Ah();
        InterfaceC311670C3m interfaceC311670C3m = this.u;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.s.add(((C313780CBp) interfaceC311670C3m).LIZ(dataCenter));
        Room room2 = getRoom();
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.p;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4y0_res_0x7f0ac897);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C0CN0 c0cn0 = new C0CN0(room2, (FrameLayout) view, linkPkUserInfoCenter, (FragmentActivity) context, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.f5995m);
        this.r = c0cn0;
        c0cn0.j = new ACListenerS40S0100000_2(this, 444);
        if (this.u != null) {
            Intrinsics.checkNotNull(c0cn0, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.animation.BaseSeatInfoProvider");
            C0CKO.c.getClass();
            if (C0CKP.LIZ() != null) {
                C0CKP.LIZ().LJI(c0cn0);
            }
        }
        C0CN0 c0cn02 = this.r;
        if (c0cn02 != null) {
            DataCenter dataCenter2 = this.dataCenter;
            c0cn02.p = dataCenter2;
            if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            c0cn02.o = zBooleanValue;
            DataCenter dataCenter3 = c0cn02.p;
            if (dataCenter3 != null) {
                dataCenter3.observe("data_intimate_chat_support_send_gift_to_linker", c0cn02.D);
            }
            DataCenter dataCenter4 = c0cn02.p;
            if (dataCenter4 != null) {
                dataCenter4.observe("data_big_party_support_send_gift_to_linker", c0cn02.D);
            }
        }
        C0CN0 c0cn03 = this.r;
        if (c0cn03 != null) {
            c0cn03.r = this.l.getLiveCore();
        }
        C0CN0 c0cn04 = this.r;
        if (c0cn04 != null) {
            c0cn04.n = true;
            LinkPkUserInfoCenter linkPkUserInfoCenter2 = c0cn04.i;
            if (linkPkUserInfoCenter2 != null) {
                linkPkUserInfoCenter2.LIZ(c0cn04);
            }
            C0CN4 c0cn4 = c0cn04.l;
            if (c0cn4 != null) {
                c0cn4.a.LIZ(c0cn4);
            }
            DataCenter dataCenter5 = c0cn04.p;
            if (dataCenter5 != null) {
                dataCenter5.observeForever("data_link_state", c0cn04);
            }
            FragmentActivity fragmentActivity = c0cn04.e;
            if (fragmentActivity != null) {
                ((ArrayList) c0cn04.h).add(new C0CN2(fragmentActivity, null, c0cn04, c0cn04.p, null));
                ((ArrayList) c0cn04.h).add(new C0CN2(fragmentActivity, null, c0cn04, c0cn04.p, null));
            }
        }
        C0CNM.w2.getClass();
        C0CNM c0cnmLIZ = C316690CMu.LIZ();
        if (c0cnmLIZ != null) {
            strFa = c0cnmLIZ.Fa();
        } else {
            strFa = null;
        }
        if (!TextUtils.isEmpty(strFa)) {
            m3(true);
        }
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        DataCenter dataCenter6 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter6, "dataCenter");
        LinkPkSwitchCameraManager linkPkSwitchCameraManager = new LinkPkSwitchCameraManager(context2, dataCenter6, getLinkUserCenter(), this);
        this.z = linkPkSwitchCameraManager;
        linkPkSwitchCameraManager.LJIIIZ();
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        this.y = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_OFFICIAL_KICK_OUT.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.y;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
        IMessageManager iMessageManager3 = this.y;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManager4 = this.y;
        if (iMessageManager4 != null) {
            iMessageManager4.addMessageListener(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getIntType(), this);
        }
        this.f5996t = new LinkPkAudioManagerPresenter(true, this.dataCenter);
        this.v.LJI(this.D);
        LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = this.f5996t;
        if (linkPkAudioManagerPresenter != null) {
            linkPkAudioManagerPresenter.attachView(this);
        }
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null) {
            interfaceC21048517Ii.LJ(this);
        }
        C0CN0 c0cn05 = this.r;
        if (c0cn05 != null) {
            c0cn05.v = this.c;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null) {
            idStr = owner.getIdStr();
        } else {
            idStr = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.o);
        sb.append(idStr);
        String strRelease = StringBuilderCache.release(sb);
        PluginProperty<Map<String, Boolean>> pluginProperty = LivePluginProperties.LIVE_LINK_PK_RED_DOT_SHOW;
        Boolean bool2 = pluginProperty.LIZ().get(strRelease);
        if (bool2 == null || !bool2.booleanValue()) {
            this.dataCenter.lambda$put$1("data_link_pk_interact_show_red_dot", Boolean.FALSE);
            Map<String, Boolean> mapLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
            mapLIZ.put(strRelease, Boolean.TRUE);
        }
        C0CNM c0cnmLIZ2 = C316690CMu.LIZ();
        if (c0cnmLIZ2 != null && (c316560CMhQ5 = c0cnmLIZ2.q5()) != null && c316560CMhQ5.LIZ != null) {
            Dh();
        } else {
            this.dataCenter.observe("cmd_what_receive_apply", this);
        }
        C0C7H.LJIIJ().LJIILL(2);
        DataCenter dataCenter7 = this.dataCenter;
        if (dataCenter7 != null && (c300230Bj0 = (C300230Bj0) dataCenter7.get("data_gift_message_board_linkmic_event", (String) new C300230Bj0(0))) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(c300230Bj0.LIZ)) {
            RxBus.LIZJ().LIZ(c300230Bj0);
            this.dataCenter.lambda$put$1("data_gift_message_board_linkmic_event", null);
        }
        if (ServiceManager.getService(IKtvService.class) != null && (ktvComponentStatusChangedObservable = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvComponentStatusChangedObservable()) != null && (observableOnValueChanged = ktvComponentStatusChangedObservable.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 505), 244))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.s);
        }
    }

    @Override // X.InterfaceC316670CMs
    public final void markSwitchToMulti(boolean z) {
        this.A = z;
    }

    @Override // X.C0CAD, X.C0CAA
    public final void Q5(LinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.Q5(message);
    }

    @Override // X.C0CAD, X.C0CAA
    public final void onPermitSuccess(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null) {
            interfaceC21048517Ii.LJ(this);
        }
    }

    @Override // X.C0CAD, X.C0CAA
    public final void M5(LinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        User user = new User();
        user.setIdStr(message.getFromUserIdStr());
        user.setSecUid(message.secFromUserId);
        He(user);
    }

    @Override // X.InterfaceC316670CMs
    public final void finishInteract(String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        this.dataCenter.lambda$put$1("data_interact_number_dot_show", "");
        Ig(this.d, reqFrom);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Boolean bool = Boolean.FALSE;
            if (((Boolean) dataCenter.get("data_talk_room_admin_allowed_flag", (String) bool)).booleanValue()) {
                dataCenter.lambda$put$1("data_talk_room_admin_allowed_flag", bool);
            }
        }
    }

    @Override // X.InterfaceC316670CMs
    public final void m3(boolean z) {
        RevLinkDialog revLinkDialogLIZ = RevLinkDialog.builder(this.dataCenter, this).LIZ(0, -1, getRoom(), "pk", z);
        this.q = revLinkDialogLIZ;
        Context context = this.context;
        if (context instanceof FragmentActivity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            revLinkDialogLIZ.show(supportFragmentManager, "RevLinkDialog");
        }
    }

    public final void vh(String str) {
        boolean zBooleanValue;
        Boolean bool;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("cmd_what_audience_join_self_link", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (TextUtils.equals(str, this.C.LJJJLL()) && zBooleanValue) {
            Eh("first_update_with_audience", true);
        }
    }

    @Override // X.InterfaceC316670CMs
    public final void He(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Boolean value = INETRACT_GUEST_FRAME_OPT.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue()) {
            C0CAB c0cabJg = Jg();
            String idString = user.getIdString();
            Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
            c0cabJg.LJ(idString, user.getSecUid());
            return;
        }
        this.i.put(user.getIdStr(), Long.valueOf(System.currentTimeMillis()));
        this.j = "apply";
        C0CAB c0cabJg2 = Jg();
        String idString2 = user.getIdString();
        Intrinsics.checkNotNullExpressionValue(idString2, "<get-idString>(...)");
        c0cabJg2.LJ(idString2, user.getSecUid());
    }

    @Override // X.InterfaceC316810CNg
    public final void onSilenceSuccess(String userId) {
        LinkPkUserInfoCenter linkPkUserInfoCenter;
        User userLJIIZILJ;
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (!Intrinsics.areEqual(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr(), userId) && (linkPkUserInfoCenter = this.p) != null && (userLJIIZILJ = linkPkUserInfoCenter.LJIIZILJ(userId)) != null) {
            if (!TextUtils.isEmpty(userLJIIZILJ.getNickName()) && userLJIIZILJ.getNickName().length() > 10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) userLJIIZILJ.getNickName().subSequence(0, 10));
                sb.append("...");
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b256, StringBuilderCache.release(sb)));
                return;
            }
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b256, userLJIIZILJ.getNickName()));
        }
    }

    @Override // X.InterfaceC316810CNg
    public final void onUnSilenceSuccess(String userId) {
        User userLJIIZILJ;
        Intrinsics.checkNotNullParameter(userId, "userId");
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.p;
        if (linkPkUserInfoCenter != null && (userLJIIZILJ = linkPkUserInfoCenter.LJIIZILJ(userId)) != null) {
            if (!TextUtils.isEmpty(userLJIIZILJ.getNickName()) && userLJIIZILJ.getNickName().length() > 10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) userLJIIZILJ.getNickName().subSequence(0, 10));
                sb.append("...");
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b25d, StringBuilderCache.release(sb)));
                return;
            }
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b25d, userLJIIZILJ.getNickName()));
        }
    }

    public final boolean wh(String str) {
        if (!TextUtils.equals(str, this.C.LIZ()) && !TextUtils.equals(str, this.C.LJJJLL())) {
            Integer value = new SSettingKey<Integer>() { // from class: X.04UO
            }.getValue();
            List<AnchorLinkUser> listLJFF = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiAnchorService().LJFF();
            if (value.intValue() > 0 && listLJFF != null && !listLJFF.isEmpty()) {
                Iterator<T> it = listLJFF.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((AnchorLinkUser) next).getLinkmicIdStr(), str)) {
                        if (next != null) {
                            return true;
                        }
                    }
                }
                if (getLinkUserCenter().LJIJJ(str) != null) {
                    return false;
                }
            }
            if (value.intValue() == 1 && str != null && StringsKt__StringsJVMKt.startsWith$default(str, "1_", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    public final void zh(String str) throws JSONException {
        InterfaceC21048517Ii interfaceC21048517Ii;
        String str2;
        Boolean bool = (Boolean) this.dataCenter.get("data_pk_anchor_silence_status_change", (String) Boolean.FALSE);
        LinkPkUserInfoCenter linkUserCenter = getLinkUserCenter();
        Boolean boolValueOf = null;
        if ((linkUserCenter instanceof LinkPkUserInfoCenter) && linkUserCenter != null && linkUserCenter.LJIL(str) && (interfaceC21048517Ii = this.c) != null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            Intrinsics.checkNotNull(bool);
            interfaceC21048517Ii.LJIIIZ(str2, bool.booleanValue(), "pkGuestmuteAudio");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteAudio isMute = ");
        sb.append(bool);
        sb.append(", linkId = ");
        sb.append(str);
        sb.append(", isNotSelfGuest = ");
        LinkPkUserInfoCenter linkUserCenter2 = getLinkUserCenter();
        if ((linkUserCenter2 instanceof LinkPkUserInfoCenter) && linkUserCenter2 != null) {
            boolValueOf = Boolean.valueOf(linkUserCenter2.LJIL(str));
        }
        sb.append(boolValueOf);
        String strRelease = StringBuilderCache.release(sb);
        ALogger.i(this.n, strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.n);
        sb2.append("_muteAudio");
        C316620CMn.LJJIJIIJIL(StringBuilderCache.release(sb2), strRelease);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        InterfaceC21048517Ii interfaceC21048517Ii;
        C20951116ry c20951116ryLJJIFFI;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Object obj2;
        String str;
        String str2;
        String str3;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            CircleInfo circleInfo = null;
            boolean zBooleanValue3 = false;
            int i = 0;
            switch (key.hashCode()) {
                case -1540323875:
                    if (key.equals("cmd_pk_state_change")) {
                        LinkCrossRoomEvent linkCrossRoomEvent = (LinkCrossRoomEvent) kVData.getData();
                        if ((linkCrossRoomEvent == null || this.w != linkCrossRoomEvent.streamBottom) && new SettingKey<Boolean>() { // from class: X.080I
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            if (linkCrossRoomEvent != null) {
                                i = linkCrossRoomEvent.streamBottom;
                            }
                            this.w = i;
                            th();
                            break;
                        }
                    }
                    break;
                case -1205238432:
                    if (key.equals("data_anchor_video_talk_room_init_source")) {
                        this.e = System.currentTimeMillis();
                        break;
                    }
                    break;
                case -1018269700:
                    if (key.equals("cmd_what_receive_apply")) {
                        Dh();
                        break;
                    }
                    break;
                case -95319361:
                    if (key.equals("cmd_force_close_linkin")) {
                        Ig(this.d, "forbidden_notice");
                        break;
                    }
                    break;
                case 725404490:
                    if (key.equals("data_observe_pk_id_start")) {
                        this.C.LJJJJLL();
                        if (C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 32) && !this.B) {
                            this.e = System.currentTimeMillis();
                            this.B = true;
                            DataCenter dataCenter = this.dataCenter;
                            if (dataCenter == null || (obj2 = dataCenter.get("data_anchor_video_talk_room_init_source", "")) == null) {
                                obj2 = "";
                            }
                            Room room = getRoom();
                            if (room != null) {
                                circleInfo = room.circleInfo;
                            }
                            HashMap map = new HashMap();
                            map.put("live_type", "video_live");
                            map.put("function_type", C312600C7b.LIZLLL());
                            map.put("function_type2", C312600C7b.LIZLLL());
                            map.put("shoot_way", "null");
                            map.put("source", "");
                            map.put("request_page", obj2);
                            if (circleInfo != null && (str3 = circleInfo.circleName) != null) {
                                map.put("circle_name", str3);
                            }
                            if (C0C07.LLIIIILZ.LIZ().booleanValue()) {
                                str = "on";
                            } else {
                                str = "off";
                            }
                            map.put("is_camera_allow", str);
                            if (C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
                                str2 = ProfileManager.VERSION;
                            } else {
                                str2 = "0";
                            }
                            map.put("is_invite_only", str2);
                            C312600C7b.LIZJ(map);
                            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_open_success", map, C274780Aj3.class, Room.class);
                            break;
                        }
                    }
                    break;
                case 1080946897:
                    if (key.equals("cmd_what_audience_join_guest_link")) {
                        Boolean bool = (Boolean) kVData.getData();
                        if (bool != null) {
                            zBooleanValue2 = bool.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        uh(false, zBooleanValue2, false);
                        break;
                    }
                    break;
                case 1715701863:
                    if (key.equals("cmd_force_close_linkin_before_videotalk")) {
                        Ig(this.d, "stop_intimate_before_big_party");
                        break;
                    }
                    break;
                case 2140954685:
                    if (key.equals("cmd_what_audience_join_self_link") && (interfaceC21048517Ii = this.c) != null && (c20951116ryLJJIFFI = interfaceC21048517Ii.LJJIFFI()) != null && c20951116ryLJJIFFI.LJ(this.C.LJJJLL()) != null) {
                        Boolean bool2 = (Boolean) kVData.getData();
                        if (bool2 != null) {
                            zBooleanValue = bool2.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        uh(true, zBooleanValue, false);
                        Boolean bool3 = (Boolean) kVData.getData();
                        if (bool3 != null) {
                            zBooleanValue3 = bool3.booleanValue();
                        }
                        Eh("with_audience_change", zBooleanValue3);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010c  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r28) {
        /*
            Method dump skipped, instructions count: 1068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceAnchorWidget.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJII(long j, Exception exc) {
        super.LJII(j, exc);
        ToastUtil.systemToast(getContext(), R.string.__res_0x7f11a232);
    }

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJJI(long j, Exception exc) {
        super.LJJI(j, exc);
        ToastUtil.centerToast(R.string.__res_0x7f11a2a0);
    }

    @Override // X.InterfaceC316810CNg
    public final void onSilenceFailed(String toUserId, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        ExceptionUtils.handleException(this.context, th, R.string.__res_0x7f11a233);
    }

    @Override // X.InterfaceC316670CMs
    public final void s1(String toUserId, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = this.f5996t;
        if (linkPkAudioManagerPresenter != null) {
            linkPkAudioManagerPresenter.LJJJJLL(toUserId);
        }
    }

    @Override // X.InterfaceC316670CMs
    public final void t1(String toUserId, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = this.f5996t;
        if (linkPkAudioManagerPresenter != null) {
            linkPkAudioManagerPresenter.LJJJJLI(0, toUserId);
        }
    }

    @Override // X.C0CAD, X.C0CAA
    public final void LJIILIIL(String uid, Throwable th) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
    }

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJJIL(String str, long j) {
        if (wh(str)) {
            return;
        }
        super.LJJIL(str, j);
        if (str != null) {
            LinkPkUserInfoCenter linkPkUserInfoCenter = this.p;
            if (linkPkUserInfoCenter != null) {
                linkPkUserInfoCenter.LJJIIZI(str);
            }
            C0CN0 c0cn0 = this.r;
            if (c0cn0 != null) {
                c0cn0.LJIIIIZZ("0", str);
            }
        }
    }

    @Override // X.C0CAD, X.C0CAA
    public final void LLJJLIIIJLLLLLLLZ(String uid, Throwable th) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
    }

    @Override // X.C0CAD, X.C0CAA
    public final void Q7(String uid, LinkInviteResult result) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(result, "result");
        super.Q7(uid, result);
        ToastUtil.centerToast(R.string.__res_0x7f119cf7);
    }

    @Override // X.InterfaceC316810CNg
    public final void onUnSilenceFailed(String toUserId, Throwable th) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
    }

    public final RectF Bh(float f, int i) {
        C1479660oUz c1479660oUzBc;
        int i2;
        int i3;
        C0CMU pkService;
        int iCh = Ch();
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (pkService = iLinkServiceExternal.getPkService()) != null) {
            c1479660oUzBc = pkService.Bc();
        } else {
            c1479660oUzBc = null;
        }
        int i4 = 0;
        if (c1479660oUzBc != null) {
            i2 = c1479660oUzBc.LIZ;
            i3 = c1479660oUzBc.LIZJ;
        } else {
            i2 = 0;
            i3 = 0;
        }
        float f2 = i2 + i3;
        float f3 = iCh;
        float f4 = f2 / f3;
        if (c1479660oUzBc != null) {
            i4 = c1479660oUzBc.LIZJ;
        }
        return new RectF(i * 0.25f, f4 - ((i4 * f) / f3), (i + 1) * 0.25f, f4);
    }

    @Override // X.C0CAD, X.C0CAA
    public final void s0(String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if ((str != null && str.length() != 0) || C280530AsK.LIZIZ(uid)) {
            InterfaceC1663606Wp pkService = ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService();
            if (str == null) {
                str = "";
            }
            pkService.Ac(uid, str);
        }
    }

    public final void Eh(String str, boolean z) {
        MultiAnchorLinkmicRtcInfo multiAnchorLinkmicRtcInfo;
        Map<Long, String> map;
        InterfaceC21048517Ii interfaceC21048517Ii;
        String str2;
        MultiAnchorLinkmicLiveCoreInfo multiAnchorLinkmicLiveCoreInfo;
        Map<Long, String> map2;
        InterfaceC21048517Ii interfaceC21048517Ii2;
        String str3;
        C0CMU pkServiceExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal();
        MultiLiveCoreInfo multiLiveCoreInfoLLLLLLIL = pkServiceExternal.LLLLLLIL();
        if (multiLiveCoreInfoLLLLLLIL != null && (multiAnchorLinkmicLiveCoreInfo = multiLiveCoreInfoLLLLLLIL.multiAnchorLiveCoreInfo) != null && (map2 = multiAnchorLinkmicLiveCoreInfo.liveCoreExtInfoMap) != null && (interfaceC21048517Ii2 = this.c) != null) {
            if (z) {
                str3 = map2.get(3L);
            } else {
                str3 = map2.get(2L);
            }
            interfaceC21048517Ii2.LJIJJLI(str3, str);
        }
        MultiRtcInfo multiRtcInfoT2 = pkServiceExternal.T2();
        if (multiRtcInfoT2 != null && (multiAnchorLinkmicRtcInfo = multiRtcInfoT2.mMultiAnchorLinkmicRtcInfo) != null && (map = multiAnchorLinkmicRtcInfo.rtcInfoMap) != null && (interfaceC21048517Ii = this.c) != null) {
            if (z) {
                str2 = map.get(3L);
            } else {
                str2 = map.get(2L);
            }
            interfaceC21048517Ii.LJIJJ(str2, str);
        }
    }

    @Override // X.InterfaceC316670CMs
    public final void kickOut(String uid, String str, String reqFrom) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (reqFrom.length() == 0) {
            reqFrom = "anchor_stop_normal";
        }
        Jg().LIZLLL(uid, str, reqFrom);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0CMY] */
    public LinkPkInteractAudienceAnchorWidget(InterfaceC316240CLb videoClientFactory, C316640CMp linkPkInteractDataContext, C0CAE c0cae) {
        Intrinsics.checkNotNullParameter(videoClientFactory, "videoClientFactory");
        Intrinsics.checkNotNullParameter(linkPkInteractDataContext, "linkPkInteractDataContext");
        this.l = videoClientFactory;
        this.f5995m = linkPkInteractDataContext;
        this.n = "LinkPkInteractAudienceAnchorWidget";
        this.o = "show_bubble_tag_anchor";
        this.s = new CompositeDisposable();
        this.u = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAnimationController();
        this.v = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal();
        this.x = new C316770CNc() { // from class: X.0CMY
            @Override // X.C316770CNc, X.C0AZ8
            public final void LJIIJ(List<? extends LinkPlayerInfo> list) throws JSONException {
                int size;
                this.a.dataCenter.lambda$put$1("data_online_changed_list", new ArrayList(list));
                InterfaceC21048517Ii interfaceC21048517Ii = this.a.c;
                if (interfaceC21048517Ii != null) {
                    interfaceC21048517Ii.LIZLLL();
                }
                LinkPkInteractAudienceAnchorWidget linkPkInteractAudienceAnchorWidget = this.a;
                int i = linkPkInteractAudienceAnchorWidget.f;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                linkPkInteractAudienceAnchorWidget.f = Math.max(i, size);
                this.a.th();
                this.a.Ah();
            }

            @Override // X.C316770CNc, X.C0AZ8
            public final void LJIIJJI(String userId, String str, boolean z) {
                Intrinsics.checkNotNullParameter(userId, "userId");
                InterfaceC21048517Ii interfaceC21048517Ii = this.a.c;
                if (interfaceC21048517Ii != null) {
                    interfaceC21048517Ii.LIZLLL();
                }
            }
        };
        this.C = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder();
        this.D = new AObjectS146S0100000_6(this, 51);
    }

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJJIZ(String str, int i, int i2) {
        String strLIZJ;
        C0CN0 c0cn0 = this.r;
        if (c0cn0 != null) {
            Iterator it = ((ArrayList) c0cn0.g).iterator();
            while (it.hasNext()) {
                C0CN2 c0cn2 = (C0CN2) it.next();
                C0CNR presenter = c0cn2.getPresenter();
                if (presenter != null) {
                    strLIZJ = presenter.LIZJ();
                } else {
                    strLIZJ = null;
                }
                if (Intrinsics.areEqual(strLIZJ, str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append(" x ");
                    sb.append(i2);
                    c0cn2.setDebugText(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final void uh(boolean z, boolean z2, boolean z3) throws JSONException {
        Map<String, Object> mapEmptyMap;
        int i;
        int i2;
        int i3;
        C0CMU pkService;
        LiveCore liveCore;
        ILayerControl layerControl;
        ILayerControl.ILayer localOriginLayer;
        int i4;
        int i5;
        float f;
        int i6;
        C0CMU pkService2;
        C20951116ry c20951116ryLJJIFFI;
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii == null || (c20951116ryLJJIFFI = interfaceC21048517Ii.LJJIFFI()) == null || (mapEmptyMap = c20951116ryLJJIFFI.LIZJ()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Object obj = mapEmptyMap.get(this.C.LJJJLL());
        float f2 = (float) (C0CNQ.LJIIIIZZ / C0CNQ.LJII);
        InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustPkSingleView myLayer = ");
        sb.append(obj);
        sb.append(", bottom = ");
        sb.append(1.0f - f2);
        sb.append(", skipCheck = ");
        sb.append(z3);
        sb.append(", adjust = ");
        sb.append(z2);
        sb.append(", guestLinkMicId = ");
        sb.append(multiDataHolderExternal.LJJJLL());
        String strRelease = StringBuilderCache.release(sb);
        ALogger.i(this.n, strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.n);
        sb2.append("_adjustPkSingleView");
        C316620CMn.LJJIJIIJIL(StringBuilderCache.release(sb2), strRelease);
        boolean z4 = obj instanceof ILayerControl.ILayer;
        if ((!z4 && !z3) || C210024170p.LIZ.getValue().booleanValue()) {
            return;
        }
        float f3 = 0.0f;
        C1479660oUz c1479660oUzBc = null;
        if (z) {
            InterfaceC21048517Ii interfaceC21048517Ii2 = this.c;
            if (interfaceC21048517Ii2 != null && (liveCore = interfaceC21048517Ii2.getLiveCore()) != null && (layerControl = liveCore.getLayerControl()) != null && (localOriginLayer = layerControl.getLocalOriginLayer()) != null) {
                VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
                int iCh = Ch();
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null && (pkService2 = iLinkServiceExternal.getPkService()) != null && (c1479660oUzBc = pkService2.Bc()) != null) {
                    i4 = c1479660oUzBc.LIZ;
                } else {
                    i4 = 0;
                }
                float f4 = iCh;
                float f5 = i4 / f4;
                if (c1479660oUzBc != null) {
                    i5 = c1479660oUzBc.LIZJ;
                } else {
                    i5 = 0;
                }
                float f6 = i5;
                if (z2) {
                    if (c1479660oUzBc != null) {
                        i6 = c1479660oUzBc.LIZJ;
                    } else {
                        i6 = 0;
                    }
                    f = i6 * f2;
                } else {
                    f = 0.0f;
                }
                RectF rectF = new RectF(0.0f, f5, 0.5f, ((f6 - f) / f4) + f5);
                videoMixerDescription.left = rectF.left;
                videoMixerDescription.top = rectF.top;
                videoMixerDescription.right = rectF.right;
                videoMixerDescription.bottom = rectF.bottom;
                videoMixerDescription.zOrder = 0;
                videoMixerDescription.setVisibility(true);
                videoMixerDescription.setMode(2);
                localOriginLayer.updateDescription(videoMixerDescription);
                return;
            }
            return;
        }
        if (!z4) {
            return;
        }
        ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
        VideoMixer.VideoMixerDescription videoMixerDescription2 = new VideoMixer.VideoMixerDescription();
        int iCh2 = Ch();
        ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal2 != null && (pkService = iLinkServiceExternal2.getPkService()) != null && (c1479660oUzBc = pkService.Bc()) != null) {
            i = c1479660oUzBc.LIZ;
        } else {
            i = 0;
        }
        float f7 = i;
        float f8 = iCh2;
        float f9 = f7 / f8;
        if (c1479660oUzBc != null) {
            i2 = c1479660oUzBc.LIZJ;
        } else {
            i2 = 0;
        }
        float f10 = i2;
        if (z2) {
            if (c1479660oUzBc != null) {
                i3 = c1479660oUzBc.LIZJ;
            } else {
                i3 = 0;
            }
            f3 = i3 * f2;
        }
        RectF rectF2 = new RectF(0.5f, f9, 1.0f, ((f10 - f3) / f8) + f9);
        videoMixerDescription2.left = rectF2.left;
        videoMixerDescription2.top = rectF2.top;
        videoMixerDescription2.right = rectF2.right;
        videoMixerDescription2.bottom = rectF2.bottom;
        videoMixerDescription2.zOrder = 0;
        videoMixerDescription2.setVisibility(true);
        videoMixerDescription2.setMode(2);
        iLayer.updateDescription(videoMixerDescription2);
    }

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJJIFFI(String str, TextureView textureView, int i, int i2) throws JSONException {
        if (wh(str)) {
            return;
        }
        xh();
        zh(str);
        vh(str);
        C0CN0 c0cn0 = this.r;
        if (c0cn0 != null) {
            if (str == null) {
                str = "";
            }
            c0cn0.LJIILJJIL(textureView, str);
        }
    }

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) throws JSONException {
        if (wh(str)) {
            return;
        }
        xh();
        zh(str);
        vh(str);
        C0CN0 c0cn0 = this.r;
        if (c0cn0 != null) {
            if (str == null) {
                str = "";
            }
            c0cn0.LJIILJJIL(surfaceView, str);
        }
    }

    @Override // X.InterfaceC316670CMs
    public final void switchAudioByClient(boolean z, List<? extends AnchorLinkUser> linkedUsers, long j, Map<Long, ? extends RoomLinkerContent> map) {
        String str;
        Intrinsics.checkNotNullParameter(linkedUsers, "linkedUsers");
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null) {
            interfaceC21048517Ii.LJJI(!z);
        }
        LinkPkUserInfoCenter linkUserCenter = getLinkUserCenter();
        if (z) {
            str = "silence";
        } else {
            str = "unSilence";
        }
        linkUserCenter.LJJIJIL(j, str, linkedUsers, map);
    }

    @Override // X.C0CAD, X.InterfaceC2400371IrA
    public final void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2) throws JSONException {
        String str2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean z;
        Map<String, Object> mapEmptyMap;
        boolean z2;
        boolean z3;
        String strRelease;
        LiveCore liveCore;
        ILayerControl layerControl;
        ILayerControl.ILayer localOriginLayer;
        C20951116ry c20951116ryLJJIFFI;
        Boolean bool;
        Boolean bool2;
        String str3;
        if (wh(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept first frame ");
            sb.append(str);
            sb.append(" from other anchor");
            String strRelease2 = StringBuilderCache.release(sb);
            ALogger.i(this.n, strRelease2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.n);
            sb2.append("_onFirstRemoteVideoFrameRender");
            C316620CMn.LJJIJIIJIL(StringBuilderCache.release(sb2), strRelease2);
            return;
        }
        xh();
        zh(str);
        vh(str);
        C0CN0 c0cn0 = this.r;
        String strRelease3 = "";
        if (c0cn0 != null) {
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            c0cn0.LJIILJJIL(null, str3);
        }
        PkLinkRole linkRole = PkLinkRole.ANCHOR;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Intrinsics.checkNotNullParameter(linkRole, "linkRole");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("role", linkRole);
        linkedHashMap.put("link_id", str2);
        linkedHashMap.put("request_source", "onFirstRemoteVideoFrameRender");
        C0CB7.LIZ(linkedHashMap);
        C0CB7.LJLJJL("link_pk_with_audience_check_linkmic_id", linkedHashMap);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool2 = (Boolean) dataCenter.get("cmd_what_audience_join_self_link", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("cmd_what_audience_join_guest_link", (String) Boolean.FALSE)) != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        boolean zLJJIJL = ((C307070Bu2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService()).LJJIJL();
        if (!TextUtils.equals(str, this.C.LIZ()) && !TextUtils.equals(str, this.C.LJJJLL())) {
            LinkPkUserInfoCenter linkPkUserInfoCenter = this.p;
            Intrinsics.checkNotNull(linkPkUserInfoCenter, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
            boolean zLJIL = linkPkUserInfoCenter.LJIL(str);
            LinkPkUserInfoCenter linkPkUserInfoCenter2 = this.p;
            Intrinsics.checkNotNull(linkPkUserInfoCenter2, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
            String strLJIJ = linkPkUserInfoCenter2.LJIJ(str);
            LinkPkUserInfoCenter linkPkUserInfoCenter3 = this.p;
            Intrinsics.checkNotNull(linkPkUserInfoCenter3, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter");
            int iLIZLLL = linkPkUserInfoCenter3.LIZLLL(strLJIJ);
            int i3 = zLJIL ? iLIZLLL + 1 : iLIZLLL - 1;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onFirstRemoteVideoFrameRender ILayerControl linkId = ");
            sb3.append(str);
            sb3.append(", isLinkWithAudience = ");
            sb3.append(zLJJIJL);
            sb3.append(", isNotSelfGuest = ");
            sb3.append(zLJIL);
            sb3.append(", guestPos = ");
            sb3.append(iLIZLLL);
            sb3.append(", realPos = ");
            sb3.append(i3);
            String strRelease4 = StringBuilderCache.release(sb3);
            ALogger.e(this.n, strRelease4);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.n);
            sb4.append("_onFirstRemoteVideoFrameRender");
            C316620CMn.LJJIJIIJIL(StringBuilderCache.release(sb4), strRelease4);
            if (iLayer != null) {
                VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
                RectF rectFBh = Bh((float) (C0CNQ.LJIIIIZZ / C0CNQ.LJII), i3);
                videoMixerDescription.left = rectFBh.left;
                videoMixerDescription.top = rectFBh.top;
                videoMixerDescription.right = rectFBh.right;
                videoMixerDescription.bottom = rectFBh.bottom;
                videoMixerDescription.zOrder = 0;
                videoMixerDescription.setVisibility(true);
                videoMixerDescription.setMode(2);
                iLayer.updateDescription(videoMixerDescription);
            }
            uh(!zLJIL, true, false);
            if (LIVE_PK_SINGLE_VIEW_OVERLAP_CHECK.INSTANCE.getValue().booleanValue()) {
                InterfaceC21048517Ii interfaceC21048517Ii = this.c;
                if (interfaceC21048517Ii == null || (c20951116ryLJJIFFI = interfaceC21048517Ii.LJJIFFI()) == null || (mapEmptyMap = c20951116ryLJJIFFI.LIZJ()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                if (mapEmptyMap.get(this.C.LJJJLL()) != null) {
                    List layers = CollectionsKt___CollectionsKt.toMutableList((Collection) mapEmptyMap.values());
                    InterfaceC21048517Ii interfaceC21048517Ii2 = this.c;
                    if (interfaceC21048517Ii2 != null && (liveCore = interfaceC21048517Ii2.getLiveCore()) != null && (layerControl = liveCore.getLayerControl()) != null && (localOriginLayer = layerControl.getLocalOriginLayer()) != null) {
                        layers.add(localOriginLayer);
                    }
                    Intrinsics.checkNotNullParameter(layers, "layers");
                    int size = layers.size();
                    int i4 = 0;
                    while (i4 < size) {
                        int i5 = i4 + 1;
                        int size2 = layers.size();
                        for (int i6 = i5; i6 < size2; i6++) {
                            Object obj = layers.get(i4);
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.avframework.livestreamv2.core.ILayerControl.ILayer");
                            VideoMixer.VideoMixerDescription layerDescription = ((ILayerControl.ILayer) obj).getLayerDescription();
                            Object obj2 = layers.get(i6);
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.avframework.livestreamv2.core.ILayerControl.ILayer");
                            VideoMixer.VideoMixerDescription layerDescription2 = ((ILayerControl.ILayer) obj2).getLayerDescription();
                            Intrinsics.checkNotNull(layerDescription);
                            if (!C316620CMn.LJJIFFI(layerDescription)) {
                                Intrinsics.checkNotNull(layerDescription2);
                                if (C316620CMn.LJJIFFI(layerDescription2)) {
                                    continue;
                                } else {
                                    if (layerDescription.left < layerDescription2.right && layerDescription.right > layerDescription2.left) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (layerDescription.top < layerDescription2.bottom && layerDescription.bottom > layerDescription2.top) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z2 && z3) {
                                        if (!layers.isEmpty()) {
                                            for (Object obj3 : layers) {
                                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.avframework.livestreamv2.core.ILayerControl.ILayer");
                                                VideoMixer.VideoMixerDescription layerDescription3 = ((ILayerControl.ILayer) obj3).getLayerDescription();
                                                if (layerDescription3 != null) {
                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                    sb5.append("【l = ");
                                                    sb5.append(layerDescription3.left);
                                                    sb5.append(", r = ");
                                                    sb5.append(layerDescription3.right);
                                                    sb5.append(", t = ");
                                                    sb5.append(layerDescription3.top);
                                                    sb5.append(", b = ");
                                                    sb5.append(layerDescription3.bottom);
                                                    sb5.append((char) 12305);
                                                    strRelease = StringBuilderCache.release(sb5);
                                                } else {
                                                    strRelease = null;
                                                }
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append(strRelease3);
                                                sb6.append(' ');
                                                sb6.append(strRelease);
                                                sb6.append(',');
                                                strRelease3 = StringBuilderCache.release(sb6);
                                            }
                                            JSONObject jSONObject = new JSONObject();
                                            BaseMonitor.LJIILJJIL(jSONObject, "business_api_name", "single_view_layer_overlap");
                                            BaseMonitor.LJIILJJIL(jSONObject, "layers", strRelease3);
                                            C316620CMn.LJIIZILJ(jSONObject);
                                            HashMap map = new HashMap();
                                            map.put("business_api_name", "single_view_layer_overlap");
                                            map.put("role_type", C316620CMn.LJIJJLI());
                                            map.put("android_event_key", "single_view_layer_overlap");
                                            C21058017Lz.LJ("ttlive_pk_business_api_call", LiveTracingMonitor.EventModule.PK, map, jSONObject);
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                        i4 = i5;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (TextUtils.equals(str, this.C.LIZ())) {
            if (!zBooleanValue && !zLJJIJL) {
                z = false;
            } else {
                z = true;
            }
            uh(true, z, false);
            return;
        }
        uh(false, zBooleanValue2, false);
    }

    @Override // X.InterfaceC316670CMs
    public final void invite(long j, String uid, String secUid, int i, long j2) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        PkAdminLinkManager.LIZJ(Jg(), j, uid, secUid, i, -1, j2, 32);
    }
}
