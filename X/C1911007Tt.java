package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IPaidLiveDataMessage;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.commonui.VS_PRIVILEGE;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.NewPaidLiveUtils;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ReplayPaidManagerService;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PrivilegeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.SubscribeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.PaidInRoomLiveMessageAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.PaidPlayerListenAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.container.PaidReplayRoomWatchEndView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload.EntBillPreloadAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload.PaidOpenSchemaWithDataAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.PaidCameraTempWatchPlayerTipView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.PrivilegeClarityPlayerTipView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.replay.PaidReplayCameraTempWatchPlayerTipView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.replay.PaidReplayPrivilegeClarityPlayerTipView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.PaidCameraPreviewMaskView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.PrivilegeCameraPreviewMaskView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.replay.PaidReplayLVideoTheaterMaskView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.replay.PaidReplayMLVideoMaskView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.replay.PaidReplayRoomSearchMaskView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.privilegeclarity.PaidCountDownTimerAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.privilegeclarity.PaidReplayCountDownTimerAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.shareticket.PaidShareTicketAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PrivilegeClarityScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PrivilegeMultiCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.SubscribeRoomScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayPrivilegeClarityScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayPrivilegeMultiCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.SubscribeReplayScene;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.message.PaidBusinessData;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveDataMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.PaidLiveCamBaseInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07Tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1911007Tt implements ModuleManifest, ServiceFactory {
    public static final C1911007Tt LIZIZ = new C1911007Tt();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C1894207Nh.class, Collections.singleton(C07NV.class), this, 0), new ServiceDescriptor(C07OC.class, Collections.singleton(C07NQ.class), this, 1), new ServiceDescriptor(ReplayPaidManagerService.class, Collections.singleton(InterfaceC1819206xf.class), this, 2), new ServiceDescriptor(C1911207Tv.class, Collections.singleton(InterfaceC1911407Tx.class), this, 3), new ServiceDescriptor(C07UI.class, Collections.singleton(C07UV.class), this, 4), new ServiceDescriptor(C07UK.class, Collections.singleton(C07UV.class), this, 5), new ServiceDescriptor(PaidRoomTempWatchAbility.class, SetsKt__SetsKt.emptySet(), this, 6), new ServiceDescriptor(PaidRoomTempWatchEndView.class, SetsKt__SetsKt.emptySet(), this, 7), new ServiceDescriptor(C07U4.class, SetsKt__SetsKt.emptySet(), this, 8), new ServiceDescriptor(C1895807Nx.class, SetsKt__SetsKt.emptySet(), this, 9), new ServiceDescriptor(C1916607Vx.class, Collections.singleton(C07UX.class), this, 10), new ServiceDescriptor(PaidRoomAuthenticationAbility.class, Collections.singleton(C07UX.class), this, 11), new ServiceDescriptor(PrivilegeAuthenticationAbility.class, Collections.singleton(C07UX.class), this, 12), new ServiceDescriptor(SubscribeAuthenticationAbility.class, Collections.singleton(C07UX.class), this, 13), new ServiceDescriptor(PaidReplayRoomWatchEndView.class, SetsKt__SetsKt.emptySet(), this, 14), new ServiceDescriptor(C1911107Tu.class, SetsKt__SetsKt.emptySet(), this, 15), new ServiceDescriptor(C07O3.class, SetsKt__SetsKt.emptySet(), this, 16), new ServiceDescriptor(PaidReplayInteractAbility.class, SetsKt__SetsKt.emptySet(), this, 17), new ServiceDescriptor(C1894307Ni.class, SetsKt__SetsKt.emptySet(), this, 18), new ServiceDescriptor(PaidRoomInteractAbility.class, SetsKt__SetsKt.emptySet(), this, 19), new ServiceDescriptor(C1895307Ns.class, SetsKt__SetsKt.emptySet(), this, 20), new ServiceDescriptor(C1895507Nu.class, SetsKt__SetsKt.emptySet(), this, 21), new ServiceDescriptor(C1896007Nz.class, SetsKt__SetsKt.emptySet(), this, 22), new ServiceDescriptor(C07O8.class, SetsKt__SetsKt.emptySet(), this, 23), new ServiceDescriptor(C07O5.class, SetsKt__SetsKt.emptySet(), this, 24), new ServiceDescriptor(C07O6.class, SetsKt__SetsKt.emptySet(), this, 25), new ServiceDescriptor(C07O4.class, SetsKt__SetsKt.emptySet(), this, 26), new ServiceDescriptor(C07O7.class, SetsKt__SetsKt.emptySet(), this, 27), new ServiceDescriptor(C1895007Np.class, SetsKt__SetsKt.emptySet(), this, 28), new ServiceDescriptor(C1894707Nm.class, SetsKt__SetsKt.emptySet(), this, 29), new ServiceDescriptor(C1894807Nn.class, SetsKt__SetsKt.emptySet(), this, 30), new ServiceDescriptor(PaidCameraTempWatchPlayerTipView.class, SetsKt__SetsKt.emptySet(), this, 31), new ServiceDescriptor(C1911607Tz.class, SetsKt__SetsKt.emptySet(), this, 32), new ServiceDescriptor(PrivilegeClarityPlayerTipView.class, SetsKt__SetsKt.emptySet(), this, 33), new ServiceDescriptor(PaidReplayCameraTempWatchPlayerTipView.class, SetsKt__SetsKt.emptySet(), this, 34), new ServiceDescriptor(PaidReplayPrivilegeClarityPlayerTipView.class, SetsKt__SetsKt.emptySet(), this, 35), new ServiceDescriptor(PaidCameraPreviewMaskView.class, SetsKt__SetsKt.emptySet(), this, 36), new ServiceDescriptor(C1914407Vb.class, SetsKt__SetsKt.emptySet(), this, 37), new ServiceDescriptor(C07VZ.class, SetsKt__SetsKt.emptySet(), this, 38), new ServiceDescriptor(C07VY.class, SetsKt__SetsKt.emptySet(), this, 39), new ServiceDescriptor(C1914307Va.class, SetsKt__SetsKt.emptySet(), this, 40), new ServiceDescriptor(C07VW.class, SetsKt__SetsKt.emptySet(), this, 41), new ServiceDescriptor(C1914507Vc.class, SetsKt__SetsKt.emptySet(), this, 42), new ServiceDescriptor(C07VU.class, SetsKt__SetsKt.emptySet(), this, 43), new ServiceDescriptor(PrivilegeCameraPreviewMaskView.class, SetsKt__SetsKt.emptySet(), this, 44), new ServiceDescriptor(C07VX.class, SetsKt__SetsKt.emptySet(), this, 45), new ServiceDescriptor(PaidReplayLVideoTheaterMaskView.class, SetsKt__SetsKt.emptySet(), this, 46), new ServiceDescriptor(PaidReplayMLVideoMaskView.class, SetsKt__SetsKt.emptySet(), this, 47), new ServiceDescriptor(PaidReplayRoomSearchMaskView.class, SetsKt__SetsKt.emptySet(), this, 48), new ServiceDescriptor(PaidCountDownTimerAbility.class, Collections.singleton(C07U3.class), this, 49), new ServiceDescriptor(PaidReplayCountDownTimerAbility.class, Collections.singleton(C07U3.class), this, 50), new ServiceDescriptor(C07VQ.class, SetsKt__SetsKt.emptySet(), this, 51), new ServiceDescriptor(C07NL.class, SetsKt__SetsKt.emptySet(), this, 52), new ServiceDescriptor(PaidShareTicketAbility.class, Collections.singleton(InterfaceC1913407Ur.class), this, 53), new ServiceDescriptor(C07OE.class, SetsKt__SetsKt.emptySet(), this, 54), new ServiceDescriptor(PaidRoomTempWatchCard.class, SetsKt__SetsKt.emptySet(), this, 55), new ServiceDescriptor(C07OD.class, SetsKt__SetsKt.emptySet(), this, 56), new ServiceDescriptor(C07OF.class, SetsKt__SetsKt.emptySet(), this, 57), new ServiceDescriptor(C1893607Nb.class, SetsKt__SetsKt.emptySet(), this, 58), new ServiceDescriptor(C1893707Nc.class, SetsKt__SetsKt.emptySet(), this, 59), new ServiceDescriptor(C07U7.class, SetsKt__SetsKt.emptySet(), this, 60), new ServiceDescriptor(C07PK.class, SetsKt__SetsKt.emptySet(), this, 61), new ServiceDescriptor(C1910307Tm.class, Collections.singleton(C07PA.class), this, 62), new ServiceDescriptor(C07P9.class, Collections.singleton(C07PH.class), this, 63), new ServiceDescriptor(C07P5.class, Collections.singleton(C07V3.class), this, 64), new ServiceDescriptor(PaidInRoomLiveMessageAbility.class, SetsKt__SetsKt.emptySet(), this, 65), new ServiceDescriptor(PaidPlayerListenAbility.class, Collections.singleton(InterfaceC1913207Up.class), this, 66), new ServiceDescriptor(C1910007Tj.class, SetsKt__SetsKt.emptySet(), this, 67), new ServiceDescriptor(C1916007Vr.class, Collections.singleton(InterfaceC1916207Vt.class), this, 68), new ServiceDescriptor(EntBillPreloadAbility.class, Collections.singleton(C07UY.class), this, 69), new ServiceDescriptor(PaidOpenSchemaWithDataAbility.class, Collections.singleton(C07O1.class), this, 70), new ServiceDescriptor(C07UM.class, SetsKt__SetsKt.emptySet(), this, 71), new ServiceDescriptor(PaidCameraScene.class, SetsKt__SetsKt.emptySet(), this, 72), new ServiceDescriptor(PaidRoomScene.class, SetsKt__SetsKt.emptySet(), this, 73), new ServiceDescriptor(PrivilegeClarityScene.class, SetsKt__SetsKt.emptySet(), this, 74), new ServiceDescriptor(PrivilegeMultiCameraScene.class, SetsKt__SetsKt.emptySet(), this, 75), new ServiceDescriptor(SubscribeRoomScene.class, SetsKt__SetsKt.emptySet(), this, 76), new ServiceDescriptor(PaidReplayCameraScene.class, SetsKt__SetsKt.emptySet(), this, 77), new ServiceDescriptor(PaidReplayPrivilegeClarityScene.class, SetsKt__SetsKt.emptySet(), this, 78), new ServiceDescriptor(PaidReplayPrivilegeMultiCameraScene.class, SetsKt__SetsKt.emptySet(), this, 79), new ServiceDescriptor(PaidReplayRoomScene.class, SetsKt__SetsKt.emptySet(), this, 80), new ServiceDescriptor(SubscribeReplayScene.class, SetsKt__SetsKt.emptySet(), this, 81)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{VSApplicationScope.class, IPaidSceneScope.class, IPaidScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, VSApplicationScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3]});
        }
        if (Intrinsics.areEqual(scopeCls, IPaidSceneScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[4], serviceDescriptorArr2[5], serviceDescriptorArr2[6], serviceDescriptorArr2[7], serviceDescriptorArr2[8], serviceDescriptorArr2[9], serviceDescriptorArr2[10], serviceDescriptorArr2[11], serviceDescriptorArr2[12], serviceDescriptorArr2[13], serviceDescriptorArr2[14], serviceDescriptorArr2[15], serviceDescriptorArr2[16], serviceDescriptorArr2[17], serviceDescriptorArr2[18], serviceDescriptorArr2[19], serviceDescriptorArr2[20], serviceDescriptorArr2[21], serviceDescriptorArr2[22], serviceDescriptorArr2[23], serviceDescriptorArr2[24], serviceDescriptorArr2[25], serviceDescriptorArr2[26], serviceDescriptorArr2[27], serviceDescriptorArr2[28], serviceDescriptorArr2[29], serviceDescriptorArr2[30], serviceDescriptorArr2[31], serviceDescriptorArr2[32], serviceDescriptorArr2[33], serviceDescriptorArr2[34], serviceDescriptorArr2[35], serviceDescriptorArr2[36], serviceDescriptorArr2[37], serviceDescriptorArr2[38], serviceDescriptorArr2[39], serviceDescriptorArr2[40], serviceDescriptorArr2[41], serviceDescriptorArr2[42], serviceDescriptorArr2[43], serviceDescriptorArr2[44], serviceDescriptorArr2[45], serviceDescriptorArr2[46], serviceDescriptorArr2[47], serviceDescriptorArr2[48], serviceDescriptorArr2[49], serviceDescriptorArr2[50], serviceDescriptorArr2[51], serviceDescriptorArr2[52], serviceDescriptorArr2[53], serviceDescriptorArr2[54], serviceDescriptorArr2[55], serviceDescriptorArr2[56], serviceDescriptorArr2[57], serviceDescriptorArr2[58], serviceDescriptorArr2[59]});
        }
        if (Intrinsics.areEqual(scopeCls, IPaidScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr3 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr3[60], serviceDescriptorArr3[61], serviceDescriptorArr3[62], serviceDescriptorArr3[63], serviceDescriptorArr3[64], serviceDescriptorArr3[65], serviceDescriptorArr3[66], serviceDescriptorArr3[67], serviceDescriptorArr3[68], serviceDescriptorArr3[69], serviceDescriptorArr3[70], serviceDescriptorArr3[71], serviceDescriptorArr3[72], serviceDescriptorArr3[73], serviceDescriptorArr3[74], serviceDescriptorArr3[75], serviceDescriptorArr3[76], serviceDescriptorArr3[77], serviceDescriptorArr3[78], serviceDescriptorArr3[79], serviceDescriptorArr3[80], serviceDescriptorArr3[81]});
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined Scope ");
        sb.append(scopeCls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        switch (serviceFactoryIndex) {
            case 0:
                return new C1894207Nh((VSApplicationScope) C17W8.LIZJ(context, VSApplicationScope.class, "scope"));
            case 1:
                return new C07OC();
            case 2:
                return new ReplayPaidManagerService();
            case 3:
                return new C1911207Tv();
            case 4:
                return new C07UJ((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope")) { // from class: X.07UI
                    public final IPaidSceneScope h;
                    public IMainVSCameraInfo i;

                    @Override // X.C07UJ
                    public final String LIZIZ() {
                        return this.h.getSceneEnum().name();
                    }

                    @Override // X.C07UJ
                    public final String LIZJ() {
                        return this.h.getPaidSceneViewEntry().name();
                    }

                    @Override // X.C07UJ, X.C07UV
                    public final void release() {
                        super.release();
                        LIZ(null, "release paid in camera refresh stream ability", null);
                    }

                    {
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        this.h = scope;
                    }

                    @Override // X.C07UJ
                    public final void LJIIIZ(PaidSceneEnum paidSceneEnum) {
                        boolean z;
                        if (paidSceneEnum == PaidSceneEnum.PAID_CAMERA) {
                            Disposable disposable = this.b;
                            if (disposable != null && !disposable.isDisposed()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                LIZ(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_TIMER_END, "stop camera infos timer", null);
                            }
                            Disposable disposable2 = this.b;
                            if (disposable2 != null) {
                                disposable2.dispose();
                            }
                            this.b = null;
                        }
                    }

                    @Override // X.C07UJ, X.C07UV
                    public final void A41(Room room) {
                        IMainVSCameraInfo iMainVSCameraInfo;
                        long j;
                        IMainVSCameraInfo iMainVSCameraInfo2;
                        CameraPaidInfo cameraPaidInfo;
                        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
                        VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.h.getPaidScopeDataProvider().getDataCenter());
                        if (vSCameraInfoLJIILLIIL != null) {
                            iMainVSCameraInfo = (IMainVSCameraInfo) vSCameraInfoLJIILLIIL.castToOrNull(IMainVSCameraInfo.class);
                        } else {
                            iMainVSCameraInfo = null;
                        }
                        this.i = iMainVSCameraInfo;
                        if (iMainVSCameraInfo != null && (cameraPaidInfo = iMainVSCameraInfo.getCameraPaidInfo()) != null && (paidLiveCamBaseInfo = cameraPaidInfo.e) != null) {
                            j = paidLiveCamBaseInfo.c;
                        } else {
                            j = 0;
                        }
                        this.g = j;
                        IMainVSCameraInfo iMainVSCameraInfo3 = this.i;
                        boolean z = true;
                        if (iMainVSCameraInfo3 != null && iMainVSCameraInfo3.isPaidCamera() && ((iMainVSCameraInfo2 = this.i) == null || !iMainVSCameraInfo2.viewRight())) {
                            z = false;
                        }
                        this.f = z;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
                    @Override // X.C07UJ, X.C07UV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void Kz0(java.lang.Boolean r13, java.lang.Long r14) {
                        /*
                            r12 = this;
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "onHasViewRight: refresh camera info hasBuyTicket="
                            r1.append(r0)
                            r5 = r12
                            boolean r0 = r5.f
                            r1.append(r0)
                            java.lang.String r0 = ", ticketId="
                            r1.append(r0)
                            r1.append(r14)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            r11 = 0
                            r5.LIZ(r11, r0, r11)
                            boolean r0 = r5.f
                            if (r0 == 0) goto L2b
                            java.lang.Boolean r0 = java.lang.Boolean.TRUE
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
                            if (r0 == 0) goto L75
                        L2b:
                            r9 = 0
                            if (r14 == 0) goto L37
                            long r1 = r14.longValue()
                            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
                            if (r0 == 0) goto L75
                        L37:
                            long r1 = r5.g
                            if (r14 == 0) goto L75
                            long r3 = r14.longValue()
                            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                            if (r0 != 0) goto L75
                            com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope r0 = r5.h
                            X.07PT r0 = r0.getPaidScopeDataProvider()
                            X.07OB r0 = r0.getRoomContext()
                            if (r0 == 0) goto L76
                            X.04Zt r0 = X.C1915807Vp.LIZIZ(r0)
                            if (r0 == 0) goto L76
                            java.lang.Object r1 = r0.getValue()
                            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
                            if (r1 == 0) goto L77
                            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r1.episodeExtra
                            if (r0 == 0) goto L77
                            long r7 = r0.id
                        L63:
                            long r9 = r1.getId()
                        L67:
                            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo r0 = r5.i
                            if (r0 == 0) goto L6f
                            java.lang.String r11 = r0.getCameraIdStr()
                        L6f:
                            r6 = 1
                            r5.LJII(r6, r7, r9, r11)
                            r5.f = r6
                        L75:
                            return
                        L76:
                            r1 = r11
                        L77:
                            r7 = 0
                            if (r1 == 0) goto L67
                            goto L63
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C07UI.Kz0(java.lang.Boolean, java.lang.Long):void");
                    }

                    @Override // X.C07UJ
                    public final void LJIIIIZZ(int i, String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("requestStreamFail for camera, scene=");
                        sb.append(i);
                        sb.append(", reason=");
                        sb.append(str);
                        LIZ(null, StringBuilderCache.release(sb), null);
                        if (i == 1) {
                            this.h.getSceneContext().fl1().setValue(Boolean.TRUE);
                            C07UR.LIZJ(this.h.getSceneContext().il1().getValue(), new C1914007Ux());
                        }
                    }

                    @Override // X.C07UJ
                    public final void LIZLLL(long j, long j2, String str) {
                        if (str != null && !TextUtils.isEmpty(str) && !TextUtils.equals(str, "0")) {
                            LJII(2, j, j2, str);
                        }
                    }

                    @Override // X.C07UJ
                    public final void LJFF(Room room, List<? extends VSCameraInfo> list, int i) {
                        if (i == 1) {
                            this.h.getSceneContext().fl1().setValue(Boolean.FALSE);
                            C07UR.LIZJ(this.h.getSceneContext().il1().getValue(), new C1913707Uu());
                        }
                        if (list != null && (!list.isEmpty())) {
                            Iterator it = ((ArrayList) this.c).iterator();
                            while (it.hasNext()) {
                                IPaidLiveRefreshStreamListener iPaidLiveRefreshStreamListener = (IPaidLiveRefreshStreamListener) it.next();
                                if (i != 1) {
                                    if (i == 2) {
                                        iPaidLiveRefreshStreamListener.requestStream4TempWatch(null, list);
                                    }
                                } else {
                                    iPaidLiveRefreshStreamListener.requestStream4BuyTicket(null, list);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("listener ");
                                sb.append(iPaidLiveRefreshStreamListener);
                                sb.append(" notify request camera info");
                                LIZ(null, StringBuilderCache.release(sb), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("refresh_scene", String.valueOf(i))));
                            }
                        }
                    }

                    @Override // X.C07UJ, X.C07UV
                    public final void vk0(String str, long j, long j2, Long l) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("start camera infos timer, camera id ");
                        sb.append(str);
                        sb.append(", delay time ");
                        sb.append(l);
                        LIZ(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_TIMER_START, StringBuilderCache.release(sb), null);
                        super.vk0(str, j, j2, l);
                    }
                };
            case 5:
                return new C07UJ((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope")) { // from class: X.07UK
                    public final IPaidSceneScope h;

                    @Override // X.C07UJ
                    public final void LJIIIZ(PaidSceneEnum paidSceneEnum) {
                    }

                    @Override // X.C07UJ, X.C07UV
                    public final void vk0(String str, long j, long j2, Long l) {
                    }

                    @Override // X.C07UJ
                    public final String LIZIZ() {
                        return this.h.getSceneEnum().name();
                    }

                    @Override // X.C07UJ
                    public final String LIZJ() {
                        return this.h.getPaidSceneViewEntry().name();
                    }

                    @Override // X.C07UJ, X.C07UV
                    public final void release() {
                        super.release();
                        LIZ(null, "release paid in room refresh stream ability", null);
                    }

                    {
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        this.h = scope;
                    }

                    @Override // X.C07UJ, X.C07UV
                    public final void A41(Room room) {
                        long j;
                        IPaidLiveData paidLiveData;
                        IPaidLiveData paidLiveData2;
                        IMainPaidLiveData iMainPaidLiveData;
                        TicketData ticketSession;
                        if (room != null && (paidLiveData2 = room.getPaidLiveData()) != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData2.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null) {
                            j = ticketSession.ticketId;
                        } else {
                            j = 0;
                        }
                        this.g = j;
                        boolean z = true;
                        if (room != null && room.isPaidRoom() && (paidLiveData = room.getPaidLiveData()) != null && paidLiveData.getViewRight() == 0) {
                            z = false;
                        }
                        this.f = z;
                    }

                    @Override // X.C07UJ, X.C07UV
                    public final void Kz0(Boolean bool, Long l) {
                        Room value;
                        long j;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        EpisodeExtraInfo episodeExtraInfo;
                        if (!this.f || Intrinsics.areEqual(bool, Boolean.TRUE)) {
                            long id = 0;
                            if (l == null || l.longValue() != 0) {
                                long j2 = this.g;
                                if (l != null && l.longValue() == j2) {
                                    C07OB roomContext = this.h.getPaidScopeDataProvider().getRoomContext();
                                    if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
                                        value = interfaceC1162204ZtLIZIZ.getValue();
                                        if (value != null && (episodeExtraInfo = value.episodeExtra) != null) {
                                            j = episodeExtraInfo.id;
                                        }
                                        id = value.getId();
                                        LJII(1, j, id, null);
                                        this.f = true;
                                    }
                                    value = null;
                                    j = 0;
                                    if (value != null) {
                                        id = value.getId();
                                    }
                                    LJII(1, j, id, null);
                                    this.f = true;
                                }
                            }
                        }
                    }

                    @Override // X.C07UJ
                    public final void LJIIIIZZ(int i, String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("requestStreamFail for room, scene=");
                        sb.append(i);
                        sb.append(", reason=");
                        sb.append(str);
                        LIZ(null, StringBuilderCache.release(sb), null);
                        if (i == 1) {
                            this.h.getSceneContext().fl1().setValue(Boolean.TRUE);
                            C07UR.LIZJ(this.h.getSceneContext().il1().getValue(), new C1914007Ux());
                        }
                    }

                    @Override // X.C07UJ, X.C07UV
                    public final void YZ(String reportReason, boolean z) {
                        String string;
                        Pair<String, Long> pair;
                        String first;
                        String str;
                        String first2;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        PaidLiveData paidLiveData;
                        InterfaceC21248217yn interfaceC21248217ynCastToOrNull;
                        String string2;
                        Intrinsics.checkNotNullParameter(reportReason, "reportReason");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkSwitchStreamStatus: switch action=");
                        Pair<String, Long> pair2 = this.h.getSceneContext().s;
                        if (pair2 != null) {
                            string = pair2.toString();
                        } else {
                            string = null;
                        }
                        sb.append(string);
                        sb.append(", hasFirstFrame=");
                        sb.append(z);
                        sb.append(", reportReason=");
                        sb.append(reportReason);
                        ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb));
                        if (!this.h.getPaidSceneViewEntry().isPreview() && (pair = this.h.getSceneContext().s) != null && (first = pair.getFirst()) != null && first.length() != 0) {
                            Pair<String, Long> pair3 = this.h.getSceneContext().s;
                            long jCurrentTimeMillis = 0;
                            if (pair3 != null) {
                                long jLongValue = pair3.getSecond().longValue();
                                if (jLongValue > 0 && z) {
                                    jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                                }
                            }
                            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                            Pair[] pairArr = new Pair[6];
                            pairArr[0] = TuplesKt.to("is_preview", "0");
                            if (z) {
                                str = "success";
                            } else {
                                str = "fail";
                            }
                            pairArr[1] = TuplesKt.to("switch_status", str);
                            pairArr[2] = TuplesKt.to("report_reason", reportReason);
                            Pair<String, Long> pair4 = this.h.getSceneContext().s;
                            String str2 = "";
                            if (pair4 == null || (first2 = pair4.getFirst()) == null) {
                                first2 = "";
                            }
                            pairArr[3] = TuplesKt.to("refresh_action", first2);
                            C07OB roomContext = this.h.getPaidScopeDataProvider().getRoomContext();
                            if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && (paidLiveData = value.paidLiveData) != null && (interfaceC21248217ynCastToOrNull = paidLiveData.castToOrNull(IMainPaidLiveData.class)) != null && (string2 = interfaceC21248217ynCastToOrNull.toString()) != null) {
                                str2 = string2;
                            }
                            pairArr[4] = TuplesKt.to("view_right", str2);
                            pairArr[5] = TuplesKt.to("switch_duration", String.valueOf(jCurrentTimeMillis));
                            iLiveLoggerLIZLLL.sendLog("livesdk_paidlive_switch_stream_status", MapsKt__MapsKt.mutableMapOf(pairArr), C274780Aj3.class, Room.class);
                            this.h.getSceneContext().s = null;
                        }
                    }

                    @Override // X.C07UJ
                    public final void LJFF(Room room, List<? extends VSCameraInfo> list, int i) {
                        if (i == 1) {
                            this.h.getSceneContext().fl1().setValue(Boolean.FALSE);
                            C07UR.LIZJ(this.h.getSceneContext().il1().getValue(), new C1913707Uu());
                        }
                        if (room == null) {
                            return;
                        }
                        Iterator it = ((ArrayList) this.c).iterator();
                        while (it.hasNext()) {
                            IPaidLiveRefreshStreamListener iPaidLiveRefreshStreamListener = (IPaidLiveRefreshStreamListener) it.next();
                            if (i == 1) {
                                iPaidLiveRefreshStreamListener.requestStream4BuyTicket(room, null);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("listener ");
                            sb.append(iPaidLiveRefreshStreamListener);
                            sb.append(" notify request room stream url finish");
                            LIZ(null, StringBuilderCache.release(sb), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("refresh_scene", String.valueOf(i))));
                        }
                    }
                };
            case 6:
                return new PaidRoomTempWatchAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case 7:
                return new PaidRoomTempWatchEndView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case 8:
                return new PaidRoomTempWatchEndView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope")) { // from class: X.07U4
                    public final String r;

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView, X.C07PL
                    public final void bo0() {
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView
                    public int getLayoutId() {
                        return R.layout.__res_0x7f0d42e2;
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView, X.C07PL
                    public final void logTempMaskShow() {
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView
                    public String getLogT() {
                        return this.r;
                    }

                    public final void LJFF() {
                        Object objValueOf;
                        if (getScope().getPaidSceneViewEntry().isPreview() && getHasInitRootView()) {
                            TextView mBtPaidLiveGoBuyTicket = getMBtPaidLiveGoBuyTicket();
                            if (mBtPaidLiveGoBuyTicket != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mBtPaidLiveGoBuyTicket, new ACListenerS41S0100000_3(this, 222));
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("init click in ");
                            sb.append(getScope().getPaidSceneViewEntry());
                            sb.append(", view:");
                            TextView mBtPaidLiveGoBuyTicket2 = getMBtPaidLiveGoBuyTicket();
                            if (mBtPaidLiveGoBuyTicket2 != null) {
                                objValueOf = Integer.valueOf(mBtPaidLiveGoBuyTicket2.hashCode());
                            } else {
                                objValueOf = "null";
                            }
                            sb.append(objValueOf);
                            LIZIZ(StringBuilderCache.release(sb));
                        }
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView, X.C07PL
                    public void setUIInfo(C07UP uiInfo) {
                        Intrinsics.checkNotNullParameter(uiInfo, "uiInfo");
                        super.setUIInfo(uiInfo);
                        LJFF();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scope);
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SubscribeTempWatchEndView[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(scope.getSceneEnum());
                        sb.append("][");
                        sb.append(scope.getPaidSceneViewEntry());
                        sb.append(']');
                        this.r = StringBuilderCache.release(sb);
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.SubscribeTempWatchEndView", "com_bytedance_android_livesdk_vscore_impl_paidlive_ablity_SubscribeTempWatchEndView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView, X.C07PL
                    public final void aL0(IRenderView iRenderView, boolean z) {
                        if (!getHasRender()) {
                            LJFF();
                        }
                        super.aL0(iRenderView, z);
                    }
                };
            case 9:
                final IPaidSceneScope iPaidSceneScope = (IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene");
                return new InterfaceC1910607Tp(iPaidSceneScope) { // from class: X.07Nx
                    public final IPaidSceneScope a;

                    @Override // X.InterfaceC1910607Tp
                    public final void aP0() {
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1910607Tp
                    public final void rk0(Map<String, String> extra, String ticketEntrance, boolean z, Episode episode) {
                        Intrinsics.checkNotNullParameter(extra, "extra");
                        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
                    }

                    @Override // X.InterfaceC1910607Tp
                    public final Map<String, String> r21() {
                        return new LinkedHashMap();
                    }

                    {
                        Intrinsics.checkNotNullParameter(iPaidSceneScope, "attachScene");
                        this.a = iPaidSceneScope;
                    }

                    @Override // X.InterfaceC1910607Tp
                    public final Boolean hg(PaidInteractEntry entry) {
                        Intrinsics.checkNotNullParameter(entry, "entry");
                        if (C1895707Nw.LIZ[entry.ordinal()] == 1) {
                            return Boolean.FALSE;
                        }
                        return null;
                    }
                };
            case 10:
                final IPaidSceneScope iPaidSceneScope2 = (IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene");
                return new PaidRoomAuthenticationAbility(iPaidSceneScope2) { // from class: X.07Vx
                    public final String h;

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility
                    public final String LIZ() {
                        return this.h;
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility, X.C07UX
                    public final void mo() {
                        LIZLLL();
                        super.mo();
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility
                    public final void LIZLLL() {
                        int iHashCode;
                        this.c.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init paidLiveMessageManager[");
                        C07V1 c07v1 = this.c.LJFF;
                        if (c07v1 != null) {
                            iHashCode = c07v1.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        sb.append(iHashCode);
                        sb.append(']');
                        LIZIZ(StringBuilderCache.release(sb));
                        C07V1 c07v12 = this.c.LJFF;
                        if (c07v12 != null) {
                            c07v12.LIZ(this);
                            LIZIZ("add MessageListener");
                        } else {
                            LIZIZ("null paidMessageManager!!!! register failed");
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iPaidSceneScope2);
                        Intrinsics.checkNotNullParameter(iPaidSceneScope2, "attachScene");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PaidReplayRoomAuthenticationAbility[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(iPaidSceneScope2.getSceneEnum());
                        sb.append("][");
                        sb.append(iPaidSceneScope2.getPaidSceneViewEntry());
                        sb.append(']');
                        this.h = StringBuilderCache.release(sb);
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility, com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
                    public final void onPaidLiveDataMessage(IPaidLiveDataMessage iPaidLiveDataMessage) {
                        WebcastPaidLiveDataMessage webcastPaidLiveDataMessage;
                        PaidBusinessData paidBusinessData;
                        if ((iPaidLiveDataMessage instanceof WebcastPaidLiveDataMessage) && (webcastPaidLiveDataMessage = (WebcastPaidLiveDataMessage) iPaidLiveDataMessage) != null && (paidBusinessData = webcastPaidLiveDataMessage.paidLiveData) != null) {
                            boolean zAreEqual = Intrinsics.areEqual(String.valueOf(paidBusinessData.g), this.c.LIZIZ);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPaidLiveDataMessage, start handle change, isActiveMsg = ");
                            sb.append(zAreEqual);
                            sb.append(", idType = ");
                            sb.append(paidBusinessData.f);
                            sb.append(", id = ");
                            sb.append(paidBusinessData.e);
                            sb.append(", ticketId = ");
                            sb.append(paidBusinessData.g);
                            sb.append(", currentPingId = ");
                            sb.append(this.c.LIZIZ);
                            sb.append(',');
                            LIZIZ(StringBuilderCache.release(sb));
                            PaidLivePingV2Response paidLivePingV2Response = new PaidLivePingV2Response();
                            paidLivePingV2Response.LIZ(String.valueOf(paidBusinessData.g));
                            paidLivePingV2Response.setParentTicketId(paidBusinessData.parentTicketId);
                            paidLivePingV2Response.c = paidBusinessData.a;
                            paidLivePingV2Response.d = paidBusinessData.b;
                            paidLivePingV2Response.e = paidBusinessData.c;
                            paidLivePingV2Response.f = paidBusinessData.d;
                            C2513509mM c2513509mM = new C2513509mM();
                            c2513509mM.a = false;
                            paidLivePingV2Response.g = c2513509mM;
                            paidLivePingV2Response.h = -1L;
                            InterfaceC1916807Vz interfaceC1916807Vz = this.d;
                            if (interfaceC1916807Vz != null) {
                                interfaceC1916807Vz.LIZ(paidLivePingV2Response);
                            }
                            if (!zAreEqual) {
                                if (this.a.getSceneEnum() != PaidSceneEnum.PAID_REPLAY_CAMERA) {
                                    return;
                                }
                                if (this.a.getSceneEnum() == PaidSceneEnum.PAID_REPLAY_CAMERA) {
                                    C07UR c07ur = this.c.LIZ;
                                    if (c07ur != null) {
                                        C07UR.LIZJ(c07ur, new C1912707Uk(String.valueOf(paidBusinessData.g), paidLivePingV2Response));
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onPaidLiveDataMessage, PAID_REPLAY_CAMERA other purchase, idType = ");
                                    sb2.append(paidBusinessData.f);
                                    sb2.append(", id = ");
                                    sb2.append(paidBusinessData.e);
                                    sb2.append(", ticketId = ");
                                    sb2.append(paidBusinessData.g);
                                    sb2.append(", currentPingId = ");
                                    sb2.append(this.c.LIZIZ);
                                    sb2.append(',');
                                    LIZIZ(StringBuilderCache.release(sb2));
                                    return;
                                }
                            }
                            LJFF(paidLivePingV2Response);
                        }
                    }
                };
            case 11:
                return new PaidRoomAuthenticationAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case 12:
                return new PrivilegeAuthenticationAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case 13:
                return new SubscribeAuthenticationAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case 14:
                return new PaidReplayRoomWatchEndView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case 15:
                final IPaidSceneScope iPaidSceneScope3 = (IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope");
                return new PaidReplayRoomWatchEndView(iPaidSceneScope3) { // from class: X.07Tu
                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.container.PaidReplayRoomWatchEndView
                    public int getLayoutId() {
                        return R.layout.__res_0x7f0d4185;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iPaidSceneScope3);
                        Intrinsics.checkNotNullParameter(iPaidSceneScope3, "scope");
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.container.PaidReplayRoomWatchEndView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.com.con.SubscribeReplayTempWatchEndView", "com_bytedance_android_livesdk_vscore_impl_paidlive_ablity_common_container_SubscribeReplayTempWatchEndView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
            case 16:
                return new PaidRoomInteractAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene")) { // from class: X.07O3
                    public final String e;

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
                    public final String LIZJ() {
                        return this.e;
                    }

                    public final IMainVSCameraInfo LJIILL() {
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        EpisodeExtraInfo episodeComponentData;
                        List<VSCameraInfo> list;
                        Object next;
                        InterfaceC1162204Zt<Long> cameraId;
                        Long value2;
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext == null || (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) == null || (value = interfaceC1162204ZtLIZIZ.getValue()) == null || (episodeComponentData = value.getEpisodeComponentData()) == null || (list = episodeComponentData.cameraInfos) == null) {
                            return null;
                        }
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                long j = ((VSCameraInfo) next).cameraId;
                                C07OB roomContext2 = this.a.getPaidScopeDataProvider().getRoomContext();
                                if (roomContext2 != null && (cameraId = roomContext2.getCameraId()) != null && (value2 = cameraId.getValue()) != null && j == value2.longValue()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        FlexModelBase flexModelBase = (FlexModelBase) next;
                        if (flexModelBase == null) {
                            return null;
                        }
                        return (IMainVSCameraInfo) flexModelBase.castToOrNull(IMainVSCameraInfo.class);
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
                    public final Map<String, String> r21() {
                        String strHz0;
                        long j;
                        Long lValueOf;
                        CameraPaidInfo cameraPaidInfo;
                        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
                        CameraPaidInfo cameraPaidInfo2;
                        PaidLiveCamBaseInfo paidLiveCamBaseInfo2;
                        Map<String, String> mapR21 = super.r21();
                        HashMap map = (HashMap) mapR21;
                        map.put("from_content_type", "live");
                        map.put("entrance_form", "live_machine_tryend_card");
                        map.put("ticket_entrance", "live_machine_tryend_card");
                        InterfaceC1910507To interfaceC1910507ToLJI = C1915807Vp.LJI(this.a);
                        if (interfaceC1910507ToLJI == null || (strHz0 = interfaceC1910507ToLJI.hz0()) == null) {
                            strHz0 = "";
                        }
                        map.put("ticket_ids", strHz0);
                        IMainVSCameraInfo iMainVSCameraInfoLJIILL = LJIILL();
                        if (iMainVSCameraInfoLJIILL != null && (cameraPaidInfo2 = iMainVSCameraInfoLJIILL.getCameraPaidInfo()) != null && (paidLiveCamBaseInfo2 = cameraPaidInfo2.e) != null) {
                            j = paidLiveCamBaseInfo2.c;
                        } else {
                            j = 0;
                        }
                        map.put("select_ticket_id", String.valueOf(j));
                        IMainVSCameraInfo iMainVSCameraInfoLJIILL2 = LJIILL();
                        if (iMainVSCameraInfoLJIILL2 != null && (cameraPaidInfo = iMainVSCameraInfoLJIILL2.getCameraPaidInfo()) != null && (paidLiveCamBaseInfo = cameraPaidInfo.e) != null) {
                            lValueOf = Long.valueOf(paidLiveCamBaseInfo.d);
                        } else {
                            lValueOf = null;
                        }
                        map.put("pay_num", String.valueOf(lValueOf));
                        C1704906fE.LJI().LJJ(this.a.getPaidScopeDataProvider().getDataCenter(), mapR21);
                        return mapR21;
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
                    public final Boolean hg(PaidInteractEntry entry) {
                        Intrinsics.checkNotNullParameter(entry, "entry");
                        int i = C1895607Nv.LIZ[entry.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                return super.hg(entry);
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.TRUE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(attachScene);
                        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PaidCameraInteractAbility[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(attachScene.getSceneEnum());
                        sb.append("][");
                        sb.append(attachScene.getPaidSceneViewEntry());
                        sb.append(']');
                        this.e = StringBuilderCache.release(sb);
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
                    public final String LJFF(Map<String, String> extra) throws NumberFormatException {
                        long j;
                        CameraPaidInfo cameraPaidInfo;
                        C0A1Y c0a1y;
                        String str;
                        IMainVSCameraInfo iMainVSCameraInfo;
                        CameraPaidInfo cameraPaidInfo2;
                        C0A1Y c0a1y2;
                        String str2;
                        Intrinsics.checkNotNullParameter(extra, "extra");
                        String str3 = extra.get("vs_machine_id");
                        if (str3 != null) {
                            j = Long.parseLong(str3);
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            VSCameraInfo vSCameraInfoLIZLLL = C1704906fE.LJI().LIZLLL(j, this.a.getPaidScopeDataProvider().getDataCenter());
                            if (vSCameraInfoLIZLLL == null || (iMainVSCameraInfo = (IMainVSCameraInfo) vSCameraInfoLIZLLL.castToOrNull(IMainVSCameraInfo.class)) == null || (cameraPaidInfo2 = iMainVSCameraInfo.getCameraPaidInfo()) == null || (c0a1y2 = cameraPaidInfo2.f) == null || (str2 = c0a1y2.d) == null) {
                                return "";
                            }
                            return str2;
                        }
                        IMainVSCameraInfo iMainVSCameraInfoLJIILL = LJIILL();
                        if (iMainVSCameraInfoLJIILL == null || (cameraPaidInfo = iMainVSCameraInfoLJIILL.getCameraPaidInfo()) == null || (c0a1y = cameraPaidInfo.f) == null || (str = c0a1y.d) == null) {
                            return "";
                        }
                        return str;
                    }
                };
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new PaidReplayInteractAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case 18:
                return new PaidReplayInteractAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene")) { // from class: X.07Ni
                    public final String g;

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility, com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
                    public final Boolean hg(PaidInteractEntry entry) {
                        Intrinsics.checkNotNullParameter(entry, "entry");
                        return null;
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility, com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
                    public final String LIZJ() {
                        return this.g;
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility, com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
                    public final Map<String, String> r21() {
                        String string;
                        String strLIZ;
                        C07U1 c07u1;
                        String strAX0;
                        Pair[] pairArr = new Pair[8];
                        pairArr[0] = TuplesKt.to("from_content_type", "live_replay");
                        IMainEpisode iMainEpisodeLJIILL = LJIILL();
                        String str = "";
                        if (iMainEpisodeLJIILL == null || (string = Long.valueOf(iMainEpisodeLJIILL.getId()).toString()) == null) {
                            string = "";
                        }
                        pairArr[1] = TuplesKt.to("from_content_id", string);
                        Episode episodeInvoke = this.a.getPaidScopeDataProvider().getEpisode().invoke();
                        if (episodeInvoke == null) {
                            strLIZ = "";
                        } else {
                            strLIZ = C1708206fl.LIZ(episodeInvoke);
                        }
                        pairArr[2] = TuplesKt.to("from_author_id", strLIZ);
                        pairArr[3] = TuplesKt.to("paid_live_type", "4");
                        String str2 = ProfileManager.VERSION;
                        pairArr[4] = TuplesKt.to("is_creator_anchor", ProfileManager.VERSION);
                        pairArr[5] = TuplesKt.to("action_type", "click");
                        if (!VS_PRIVILEGE.INSTANCE.getValue().LIZ()) {
                            str2 = "0";
                        }
                        pairArr[6] = TuplesKt.to("resolution_free_trial", str2);
                        InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZLLL(this.a.getPaidScopeDataProvider().getDataCenter()).Pg(this.a.getSceneEnum());
                        if (interfaceC1910407TnPg != null && (c07u1 = (C07U1) interfaceC1910407TnPg.getAbility(C07U1.class)) != null && (strAX0 = c07u1.AX0()) != null) {
                            str = strAX0;
                        }
                        pairArr[7] = TuplesKt.to("resolution_info", str);
                        return MapsKt__MapsKt.mutableMapOf(pairArr);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(attachScene);
                        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PaidReplayPrivilegeClarityInteractAbility[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(attachScene.getSceneEnum());
                        sb.append(']');
                        this.g = StringBuilderCache.release(sb);
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility, com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
                    public final void rk0(Map<String, String> extra, String ticketEntrance, boolean z, Episode episode) {
                        InterfaceC1485280oe3 interfaceC1485280oe3User;
                        Map<Integer, C2556109tE> privilegeInfo;
                        C2556109tE c2556109tE;
                        C2452309cU c2452309cU;
                        String str;
                        Map<? extends String, ? extends String> linkedHashMap;
                        Map<? extends String, ? extends String> linkedHashMap2;
                        InterfaceC1910507To interfaceC1910507ToLJI;
                        Uri.Builder builderBuildUpon;
                        Uri.Builder builderAppendQueryParameter;
                        Uri.Builder builderBuildUpon2;
                        Uri.Builder builderAppendQueryParameter2;
                        Map<String, String> mapLIZLLL;
                        Map<String, String> mapLIZLLL2;
                        String queryParameter;
                        Intrinsics.checkNotNullParameter(extra, "extra");
                        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
                        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                        if (iUserService != null) {
                            interfaceC1485280oe3User = iUserService.user();
                        } else {
                            interfaceC1485280oe3User = null;
                        }
                        boolean z2 = false;
                        if (interfaceC1485280oe3User != null && !interfaceC1485280oe3User.isLogin()) {
                            ALogger.d(this.g, "user not login, open login page");
                            interfaceC1485280oe3User.login(this.a.getPaidScopeDataProvider().getActivityContext(), MiddlewareLoginParams.builder().build()).subscribe(new LiveEmptyObserver());
                            return;
                        }
                        IMainEpisode iMainEpisodeLJIILL = LJIILL();
                        if (iMainEpisodeLJIILL != null && (privilegeInfo = iMainEpisodeLJIILL.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(4)) != null && (c2452309cU = c2556109tE.e) != null && (str = c2452309cU.a) != null && str.length() != 0) {
                            Uri uri = Uri.parse(str);
                            if (uri == null) {
                                LJIIIZ("originUrl is null");
                                return;
                            }
                            Uri uri2 = Uri.parse(str);
                            if (uri2 != null && (queryParameter = uri2.getQueryParameter("url")) != null && queryParameter.length() != 0) {
                                str = queryParameter;
                            } else {
                                z2 = true;
                            }
                            boolean z3 = true ^ z2;
                            Uri uriBuild = Uri.parse(str);
                            Map<String, String> mapR21 = r21();
                            InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
                            if (interfaceC1894107NgLJFF == null || (mapLIZLLL2 = interfaceC1894107NgLJFF.LIZLLL(this.a.getPaidScopeDataProvider().getDataCenter(), ReplayEpisodeLog.class)) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLIZLLL2)) == null) {
                                linkedHashMap = new LinkedHashMap<>();
                            }
                            mapR21.putAll(linkedHashMap);
                            InterfaceC1894107Ng interfaceC1894107NgLJFF2 = C1756906nc.LJFF();
                            if (interfaceC1894107NgLJFF2 == null || (mapLIZLLL = interfaceC1894107NgLJFF2.LIZLLL(this.a.getPaidScopeDataProvider().getDataCenter(), C18354070r.class)) == null || (linkedHashMap2 = MapsKt__MapsKt.toMutableMap(mapLIZLLL)) == null) {
                                linkedHashMap2 = new LinkedHashMap<>();
                            }
                            mapR21.putAll(linkedHashMap2);
                            mapR21.putAll(extra);
                            for (String str2 : mapR21.keySet()) {
                                if (uriBuild != null && (builderBuildUpon2 = uriBuild.buildUpon()) != null && (builderAppendQueryParameter2 = builderBuildUpon2.appendQueryParameter(str2, mapR21.get(str2))) != null) {
                                    uriBuild = builderAppendQueryParameter2.build();
                                } else {
                                    uriBuild = null;
                                }
                            }
                            if (z3) {
                                uriBuild = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).appendQueryParameter("url", uriBuild.toString()).build();
                            }
                            for (String str3 : uri.getQueryParameterNames()) {
                                if (!str3.equals("url")) {
                                    if (uriBuild != null && (builderBuildUpon = uriBuild.buildUpon()) != null && (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter(str3, uri.getQueryParameter(str3))) != null) {
                                        uriBuild = builderAppendQueryParameter.build();
                                    } else {
                                        uriBuild = null;
                                    }
                                }
                            }
                            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                            if (iBaseLiveActionHandler != null) {
                                iBaseLiveActionHandler.handle(this.a.getPaidScopeDataProvider().getActivityContext(), uriBuild.toString());
                            }
                            if (z && (interfaceC1910507ToLJI = C1915807Vp.LJI(this.a)) != null) {
                                interfaceC1910507ToLJI.ke1(ticketEntrance, extra);
                                return;
                            }
                            return;
                        }
                        LJIIIZ("jumpUrl is null or empty");
                    }
                };
            case 19:
                return new PaidRoomInteractAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case 20:
                return new C1895307Ns((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case 21:
                return new C1896007Nz((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene")) { // from class: X.07Nu
                    @Override // X.C1896007Nz
                    public final C2556109tE LJIILL() {
                        IMainEpisode iMainEpisode;
                        Map<Integer, C2556109tE> privilegeInfo;
                        Episode episodeInvoke = this.a.getPaidScopeDataProvider().getEpisode().invoke();
                        if (episodeInvoke != null && (iMainEpisode = (IMainEpisode) episodeInvoke.castToOrNull(IMainEpisode.class)) != null && (privilegeInfo = iMainEpisode.getPrivilegeInfo()) != null) {
                            return privilegeInfo.get(101);
                        }
                        return null;
                    }

                    @Override // X.C1896007Nz, com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
                    public final Map<String, String> r21() {
                        Map linkedHashMap;
                        Map linkedHashMap2;
                        Map<String, String> mapLIZLLL;
                        Map<String, String> mapLIZLLL2;
                        Map<String, String> mapR21 = super.r21();
                        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
                        if (interfaceC1894107NgLJFF == null || (mapLIZLLL2 = interfaceC1894107NgLJFF.LIZLLL(this.a.getPaidScopeDataProvider().getDataCenter(), ReplayEpisodeLog.class)) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLIZLLL2)) == null) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        HashMap map = (HashMap) mapR21;
                        map.putAll(linkedHashMap);
                        InterfaceC1894107Ng interfaceC1894107NgLJFF2 = C1756906nc.LJFF();
                        if (interfaceC1894107NgLJFF2 == null || (mapLIZLLL = interfaceC1894107NgLJFF2.LIZLLL(this.a.getPaidScopeDataProvider().getDataCenter(), C18354070r.class)) == null || (linkedHashMap2 = MapsKt__MapsKt.toMutableMap(mapLIZLLL)) == null) {
                            linkedHashMap2 = new LinkedHashMap();
                        }
                        map.putAll(linkedHashMap2);
                        return mapR21;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(attachScene);
                        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
                    }

                    @Override // X.C1896007Nz, com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
                    public final void LJIIJJI(String str) {
                        if (!TextUtils.isEmpty(str)) {
                            ToastUtil.centerToast(str);
                        } else {
                            ToastUtil.centerToast(R.string.__res_0x7f11adbe);
                        }
                    }

                    @Override // X.C1896007Nz, com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
                    public final void LJIILIIL(String str) {
                        if (!TextUtils.isEmpty(str)) {
                            ToastUtil.centerToast(str);
                        } else {
                            ToastUtil.centerToast(R.string.__res_0x7f11adbe);
                        }
                    }

                    @Override // X.C1896007Nz, com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
                    public final Boolean hg(PaidInteractEntry entry) {
                        Intrinsics.checkNotNullParameter(entry, "entry");
                        int i = C1895407Nt.LIZ[entry.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                return super.hg(entry);
                            }
                            return LIZ(null, false, false, false, true, true);
                        }
                        return LIZ("开通会员参与互动", true, false, false, true, true);
                    }
                };
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new C1896007Nz((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new AbstractC1894907No((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, Scene.SCENE_SERVICE)) { // from class: X.07O8
                    public final IPaidSceneScope a;
                    public final HashMap<String, String> b;

                    @Override // X.InterfaceC1910507To
                    public final Map<String, String> getMobExtra() {
                        return this.b;
                    }

                    public final Room LIZ() {
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
                            return interfaceC1162204ZtLIZIZ.getValue();
                        }
                        return null;
                    }

                    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
                    public final void SG() {
                        String str;
                        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtLJI;
                        HashMap map = new HashMap();
                        map.put("buyticket_module_form", "live_machine_try_buyticket_bar");
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (interfaceC1162204ZtLJI = roomContext.LJI()) != null && interfaceC1162204ZtLJI.getValue().booleanValue()) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        map.put("if_clear_mode", str);
                        map.put("ticket_entrance", "live_machine_try_buyticket_bar");
                        for (Map.Entry<String, String> entry : this.b.entrySet()) {
                            if (entry.getValue().length() > 0) {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        }
                        Room roomLIZ = LIZ();
                        if (roomLIZ != null) {
                            map.put("from_content_id", String.valueOf(roomLIZ.getRoomId()));
                            map.put("from_author_id", roomLIZ.getOwnerUserIdString());
                            map.put("from_content_type", "live");
                        }
                        C1704906fE.LJI().LJJ(this.a.getPaidScopeDataProvider().getDataCenter(), map);
                        C2359291HGy.LIZLLL().sendLog("livesdk_paid_machine_buyticket_module_show", map, Room.class, C274780Aj3.class, LiveAdLog.class);
                    }

                    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
                    public final String hz0() {
                        EpisodeExtraInfo episodeComponentData;
                        List<VSCameraInfo> list;
                        Long lValueOf;
                        CameraPaidInfo cameraPaidInfo;
                        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
                        IMainVSCameraInfo iMainVSCameraInfo;
                        CameraPaidInfo cameraPaidInfo2;
                        PaidLiveCamBaseInfo paidLiveCamBaseInfo2;
                        Room roomLIZ = LIZ();
                        if (roomLIZ != null && (episodeComponentData = roomLIZ.getEpisodeComponentData()) != null && (list = episodeComponentData.cameraInfos) != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                VSCameraInfo vSCameraInfo = (VSCameraInfo) obj;
                                if (vSCameraInfo.isPaidCamera() && ((iMainVSCameraInfo = (IMainVSCameraInfo) vSCameraInfo.castToOrNull(IMainVSCameraInfo.class)) == null || (cameraPaidInfo2 = iMainVSCameraInfo.getCameraPaidInfo()) == null || (paidLiveCamBaseInfo2 = cameraPaidInfo2.e) == null || paidLiveCamBaseInfo2.c != 0)) {
                                    arrayList.add(obj);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                IMainVSCameraInfo iMainVSCameraInfo2 = (IMainVSCameraInfo) ((FlexModelBase) it.next()).castToOrNull(IMainVSCameraInfo.class);
                                if (iMainVSCameraInfo2 != null && (cameraPaidInfo = iMainVSCameraInfo2.getCameraPaidInfo()) != null && (paidLiveCamBaseInfo = cameraPaidInfo.e) != null) {
                                    lValueOf = Long.valueOf(paidLiveCamBaseInfo.c);
                                } else {
                                    lValueOf = null;
                                }
                                arrayList2.add(lValueOf);
                            }
                            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
                            if (strJoinToString$default != null) {
                                return strJoinToString$default;
                            }
                        }
                        return "";
                    }

                    @Override // X.InterfaceC1910507To
                    public final void Pk1() {
                        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtLJI;
                        HashMap map = new HashMap();
                        String str = ProfileManager.VERSION;
                        map.put("ticket_sku_id", ProfileManager.VERSION);
                        map.put("buyticket_module_form", "paidlive_live_tryend_card");
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext == null || (interfaceC1162204ZtLJI = roomContext.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
                            str = "0";
                        }
                        map.put("if_clear_mode", str);
                        map.put("ticket_entrance", "live_machine_tryend_card");
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
                        if (filter != null) {
                            String str2 = filter.getMap().get("room_id");
                            String str3 = "";
                            if (str2 == null) {
                                str2 = "";
                            }
                            map.put("from_content_id", str2);
                            String str4 = filter.getMap().get("anchor_id");
                            if (str4 != null) {
                                str3 = str4;
                            }
                            map.put("from_author_id", str3);
                            map.put("from_content_type", "live");
                        }
                        NewPaidLiveUtils newPaidLiveUtils = NewPaidLiveUtils.LIZ;
                        VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter());
                        this.a.getPaidScopeDataProvider().getDataCenter();
                        newPaidLiveUtils.LJIILL(vSCameraInfoLJIILLIIL, map);
                        for (Map.Entry<String, String> entry : this.b.entrySet()) {
                            if (entry.getValue().length() > 0) {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        }
                        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TEMP_WATCH_END, null, null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 6, null);
                        C2359291HGy.LIZLLL().sendLog("livesdk_paid_machine_buyticket_module_show", map, Room.class, C274780Aj3.class, LiveAdLog.class);
                    }

                    {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        this.a = scene;
                        this.b = new HashMap<>();
                    }

                    @Override // X.InterfaceC1910507To
                    public final void NU(Map<String, String> mob) throws JSONException {
                        Intrinsics.checkNotNullParameter(mob, "mob");
                        this.b.clear();
                        this.b.putAll(mob);
                        if (this.a.getPaidSceneViewEntry().isPreview()) {
                            JSONObject jSONObject = this.a.getSceneContext().u;
                            String str = this.b.get("request_id");
                            if (str != null) {
                                jSONObject.put("request_id", str);
                            }
                        }
                    }

                    @Override // X.InterfaceC1910507To
                    public final void ke1(String ticketEntrance, Map<String, String> extraMap) {
                        String str;
                        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtLJI;
                        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
                        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
                        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TICKET_BUTTON_CLICK, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_entrance", ticketEntrance)), null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 4, null);
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        HashMap map = new HashMap();
                        map.put("buyticket_module_form", ticketEntrance);
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (interfaceC1162204ZtLJI = roomContext.LJI()) != null && interfaceC1162204ZtLJI.getValue().booleanValue()) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        map.put("if_clear_mode", str);
                        map.put("ticket_entrance", ticketEntrance);
                        Room roomLIZ = LIZ();
                        if (roomLIZ != null) {
                            map.put("from_content_id", String.valueOf(roomLIZ.getRoomId()));
                            map.put("from_author_id", roomLIZ.getOwnerUserIdString());
                            map.put("from_content_type", "live");
                        }
                        for (Map.Entry<String, String> entry : this.b.entrySet()) {
                            if (entry.getValue().length() > 0) {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        }
                        C1704906fE.LJI().LJJ(this.a.getPaidScopeDataProvider().getDataCenter(), map);
                        map.putAll(extraMap);
                        iLiveLoggerLIZLLL.sendLog("livesdk_paid_machine_buyticket_module_click", map, Room.class, C274780Aj3.class, LiveAdLog.class);
                    }
                };
            case 24:
                return new C07O5((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, Scene.SCENE_SERVICE));
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new AbstractC1894907No((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, Scene.SCENE_SERVICE)) { // from class: X.07O6
                    public final IPaidSceneScope a;
                    public final HashMap<String, String> b;

                    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
                    public final void Qn() {
                    }

                    @Override // X.InterfaceC1910507To
                    public final Map<String, String> getMobExtra() {
                        return this.b;
                    }

                    public final C2556109tE LIZ() {
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        EpisodeExtraInfo episodeExtraInfo;
                        Map<String, C2556109tE> privilegeInfo;
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && (episodeExtraInfo = value.episodeExtra) != null && (privilegeInfo = episodeExtraInfo.getPrivilegeInfo()) != null) {
                            return privilegeInfo.get(String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()));
                        }
                        return null;
                    }

                    public final String LIZIZ() {
                        InterfaceC1162204Zt<Integer> cleanMode;
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (cleanMode = roomContext.getCleanMode()) != null && cleanMode.getValue().intValue() == 3) {
                            return ProfileManager.VERSION;
                        }
                        return "0";
                    }

                    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
                    public final void M81() {
                        String str;
                        String str2;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        PaidSceneEnum sceneEnum = this.a.getSceneEnum();
                        int[] iArr = C07OA.LIZ;
                        int i = iArr[sceneEnum.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                return;
                            } else {
                                str = "livesdk_clarity_buyticket_module_close";
                            }
                        } else {
                            str = "livesdk_paid_machine_buyticket_module_close";
                        }
                        int i2 = iArr[this.a.getSceneEnum().ordinal()];
                        String strLIZ = "";
                        if (i2 != 1) {
                            if (i2 != 2) {
                                str2 = "";
                            } else {
                                str2 = "clarity_go_buy_card";
                            }
                        } else {
                            str2 = "live_machine_go_buy_card";
                        }
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        HashMap map = new HashMap();
                        C2556109tE c2556109tELIZ = LIZ();
                        if (c2556109tELIZ != null) {
                            strLIZ = c2556109tELIZ.LIZ();
                        }
                        map.put("vs_privilege_id", strLIZ);
                        map.put("buyticket_module_form", str2);
                        map.put("if_clear_mode", LIZIZ());
                        map.put("ticket_entrance", str2);
                        for (Map.Entry<String, String> entry : this.b.entrySet()) {
                            if (entry.getValue().length() > 0) {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        }
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
                            map.put("from_content_id", String.valueOf(value.getRoomId()));
                            map.put("from_author_id", value.getOwnerUserIdString());
                            map.put("from_content_type", "live");
                        }
                        C1704906fE.LJI().LJJ(this.a.getPaidScopeDataProvider().getDataCenter(), map);
                        iLiveLoggerLIZLLL.sendLog(str, map, Room.class, C274780Aj3.class, LiveAdLog.class);
                    }

                    @Override // X.InterfaceC1910507To
                    public final void Pk1() {
                        String strLIZ;
                        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtLJI;
                        HashMap map = new HashMap();
                        String str = ProfileManager.VERSION;
                        map.put("ticket_sku_id", ProfileManager.VERSION);
                        map.put("buyticket_module_form", "paidlive_live_tryend_card");
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext == null || (interfaceC1162204ZtLJI = roomContext.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
                            str = "0";
                        }
                        map.put("if_clear_mode", str);
                        map.put("ticket_entrance", "live_machine_tryend_card");
                        C2556109tE c2556109tELIZ = LIZ();
                        String str2 = "";
                        if (c2556109tELIZ == null) {
                            strLIZ = "";
                        } else {
                            strLIZ = c2556109tELIZ.LIZ();
                        }
                        map.put("vs_privilege_id", strLIZ);
                        for (Map.Entry<String, String> entry : this.b.entrySet()) {
                            if (entry.getValue().length() > 0) {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        }
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
                        if (filter != null) {
                            String str3 = filter.getMap().get("room_id");
                            if (str3 == null) {
                                str3 = "";
                            }
                            map.put("from_content_id", str3);
                            String str4 = filter.getMap().get("anchor_id");
                            if (str4 != null) {
                                str2 = str4;
                            }
                            map.put("from_author_id", str2);
                            map.put("from_content_type", "live");
                        }
                        NewPaidLiveUtils newPaidLiveUtils = NewPaidLiveUtils.LIZ;
                        VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter());
                        this.a.getPaidScopeDataProvider().getDataCenter();
                        newPaidLiveUtils.LJIILL(vSCameraInfoLJIILLIIL, map);
                        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TEMP_WATCH_END, null, null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 6, null);
                        C2359291HGy.LIZLLL().sendLog("livesdk_paid_machine_buyticket_module_show", map, Room.class, C274780Aj3.class, LiveAdLog.class);
                    }

                    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
                    public final void SG() {
                        String str;
                        String str2;
                        String strLIZ;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        ITicketData ticketSession;
                        String ticketCategoryLogStr;
                        PaidSceneEnum sceneEnum = this.a.getSceneEnum();
                        int[] iArr = C07OA.LIZ;
                        int i = iArr[sceneEnum.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                return;
                            } else {
                                str = "livesdk_clarity_buyticket_module_show";
                            }
                        } else {
                            str = "livesdk_paid_machine_buyticket_module_show";
                        }
                        int i2 = iArr[this.a.getSceneEnum().ordinal()];
                        String str3 = "";
                        if (i2 != 1) {
                            if (i2 != 2) {
                                str2 = "";
                            } else if (VS_PRIVILEGE.INSTANCE.getValue().LIZ()) {
                                if (this.a.getSceneContext().al1().getValue().isTempWatchEnd()) {
                                    str2 = "clarity_tryend_toast";
                                } else {
                                    str2 = "clarity_try_toast";
                                }
                            } else {
                                str2 = "clarity_ads_toast";
                            }
                        } else {
                            str2 = "live_machine_try_buyticket_bar";
                        }
                        HashMap map = new HashMap();
                        C2556109tE c2556109tELIZ = LIZ();
                        if (c2556109tELIZ == null) {
                            strLIZ = "";
                        } else {
                            strLIZ = c2556109tELIZ.LIZ();
                        }
                        map.put("vs_privilege_id", strLIZ);
                        map.put("buyticket_module_form", str2);
                        map.put("if_clear_mode", LIZIZ());
                        map.put("ticket_entrance", str2);
                        for (Map.Entry<String, String> entry : this.b.entrySet()) {
                            if (entry.getValue().length() > 0) {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        }
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
                            map.put("from_content_id", String.valueOf(value.getRoomId()));
                            map.put("from_author_id", value.getOwnerUserIdString());
                            map.put("from_content_type", "live");
                            PaidLiveData paidLiveData = value.paidLiveData;
                            if (paidLiveData != null && (ticketSession = paidLiveData.getTicketSession()) != null && (ticketCategoryLogStr = ticketSession.getTicketCategoryLogStr()) != null) {
                                str3 = ticketCategoryLogStr;
                            }
                            map.put("ticket_type", str3);
                        }
                        C1704906fE.LJI().LJJ(this.a.getPaidScopeDataProvider().getDataCenter(), map);
                        C2359291HGy.LIZLLL().sendLog(str, map, Room.class, C274780Aj3.class, LiveAdLog.class);
                    }

                    {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        this.a = scene;
                        this.b = new HashMap<>();
                    }

                    @Override // X.InterfaceC1910507To
                    public final void NU(Map<String, String> mob) throws JSONException {
                        Intrinsics.checkNotNullParameter(mob, "mob");
                        this.b.clear();
                        this.b.putAll(mob);
                        if (this.a.getPaidSceneViewEntry().isPreview()) {
                            JSONObject jSONObject = this.a.getSceneContext().u;
                            String str = this.b.get("request_id");
                            if (str != null) {
                                jSONObject.put("request_id", str);
                            }
                        }
                    }

                    @Override // X.InterfaceC1910507To
                    public final void ke1(String ticketEntrance, Map<String, String> extraMap) throws JSONException {
                        String str;
                        String strLIZ;
                        C07OB roomContext;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        String idString;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ2;
                        Room value2;
                        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
                        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
                        int i = C07OA.LIZ[this.a.getSceneEnum().ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                return;
                            } else {
                                str = "livesdk_clarity_buyticket_module_click";
                            }
                        } else {
                            str = "livesdk_paid_machine_buyticket_module_click";
                        }
                        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TICKET_BUTTON_CLICK, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_entrance", ticketEntrance)), null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 4, null);
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        HashMap map = new HashMap();
                        C2556109tE c2556109tELIZ = LIZ();
                        if (c2556109tELIZ != null) {
                            strLIZ = c2556109tELIZ.LIZ();
                        } else {
                            strLIZ = "";
                        }
                        map.put("vs_privilege_id", strLIZ);
                        map.put("buyticket_module_form", ticketEntrance);
                        map.put("if_clear_mode", LIZIZ());
                        for (Map.Entry<String, String> entry : this.b.entrySet()) {
                            if (entry.getValue().length() > 0) {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        }
                        map.put("ticket_entrance", ticketEntrance);
                        C07OB roomContext2 = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext2 != null && (interfaceC1162204ZtLIZIZ2 = C1915807Vp.LIZIZ(roomContext2)) != null && (value2 = interfaceC1162204ZtLIZIZ2.getValue()) != null) {
                            map.put("from_content_id", String.valueOf(value2.getRoomId()));
                            map.put("from_author_id", value2.getOwnerUserIdString());
                            map.put("from_content_type", "live");
                        }
                        C1704906fE.LJI().LJJ(this.a.getPaidScopeDataProvider().getDataCenter(), map);
                        map.putAll(extraMap);
                        iLiveLoggerLIZLLL.sendLog(str, map, Room.class, C274780Aj3.class, LiveAdLog.class);
                        String creativeId = LiveAdLog.inst().getCreativeId();
                        if (creativeId != null && creativeId.length() != 0 && (roomContext = this.a.getPaidScopeDataProvider().getRoomContext()) != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
                            HashMap map2 = new HashMap();
                            map2.put("value", LiveAdLog.inst().getCreativeId());
                            map2.put("log_extra", LiveAdLog.inst().getLogExtra());
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("room_id", value.getIdStr());
                            IUser iUserAuthor = value.author();
                            if (iUserAuthor != null) {
                                idString = iUserAuthor.getIdString();
                            } else {
                                idString = null;
                            }
                            jSONObject.put("anchor_id", idString);
                            jSONObject.put("ticket_session_id", String.valueOf(NewPaidLiveUtils.LIZ.LJIJJLI(0L, this.a.getPaidScopeDataProvider().getDataCenter())));
                            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                            Mob.Extra extraObtain = Mob.Extra.obtain();
                            extraObtain.put("refer", "tryend_card");
                            extraObtain.putAdExtra(jSONObject);
                            extraObtain.putAll(map2);
                            iLiveDouPlusService.logEvent(true, "live_ad", "tryend_card_click", extraObtain.map());
                        }
                    }
                };
            case 26:
                final IPaidSceneScope iPaidSceneScope4 = (IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, Scene.SCENE_SERVICE);
                return new C1894807Nn(iPaidSceneScope4) { // from class: X.07O4
                    public final IPaidSceneScope e;
                    public final String f;

                    @Override // X.C1894807Nn
                    public final String LIZJ() {
                        return this.f;
                    }

                    @Override // X.C1894807Nn, X.InterfaceC1910507To
                    public final void Pk1() {
                        String str;
                        String str2;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtLJI;
                        String str3 = "";
                        if (this.e.getPaidSceneViewEntry().isInRoom()) {
                            str = "livesdk_live_paidlive_tryend_show";
                        } else if (!this.e.getPaidSceneViewEntry().isPreview()) {
                            str = "";
                        } else {
                            str = "livesdk_live_window_paidlive_tryend_show";
                        }
                        HashMap map = new HashMap();
                        String str4 = ProfileManager.VERSION;
                        map.put("ticket_sku_id", ProfileManager.VERSION);
                        map.put("buyticket_module_form", "paidlive_live_tryend_card");
                        C07OB roomContext = this.e.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext == null || (interfaceC1162204ZtLJI = roomContext.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
                            str4 = "0";
                        }
                        map.put("if_clear_mode", str4);
                        map.put("ticket_entrance", "paidlive_live_tryend_card");
                        map.put("paid_scene_entry", this.e.getPaidSceneViewEntry().name());
                        if (this.e.getPaidSceneViewEntry().isPreview()) {
                            str2 = "live_cell";
                        } else {
                            str2 = "live";
                        }
                        map.put("request_page", str2);
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
                        if (filter != null) {
                            String str5 = filter.getMap().get("room_id");
                            if (str5 == null) {
                                str5 = "";
                            }
                            map.put("from_content_id", str5);
                            String str6 = filter.getMap().get("anchor_id");
                            if (str6 != null) {
                                str3 = str6;
                            }
                            map.put("from_author_id", str3);
                            map.put("from_content_type", "live_replay");
                        }
                        C07OB roomContext2 = this.e.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext2 != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext2)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && value.isMergeVSRoom()) {
                            LiveVSLog.p.getClass();
                            map.putAll(C930870aDq.LIZIZ(value).LIZ());
                        }
                        map.putAll(this.c);
                        C2359291HGy.LIZLLL().sendLog(str, map, Room.class, C274780Aj3.class, LiveAdLog.class);
                        C2359291HGy.LIZLLL().sendLog("livesdk_livevip_vipcard_show", map, Room.class, C274780Aj3.class, LiveAdLog.class);
                    }

                    @Override // X.C1894807Nn, X.AbstractC1894907No, X.InterfaceC1910507To
                    public final Map<String, String> aI() {
                        String string;
                        String strLIZ;
                        String string2;
                        String ticketCategoryLogStr;
                        String string3;
                        Long lValueOf;
                        Map<Integer, C2556109tE> privilegeInfo;
                        C2556109tE c2556109tE;
                        ReplayPaidInfo replayPaidInfo;
                        TicketData ticketData;
                        String str;
                        ReplayPaidInfo replayPaidInfo2;
                        TicketData ticketData2;
                        ReplayPaidInfo replayPaidInfo3;
                        TicketData ticketData3;
                        ReplayPaidInfo replayPaidInfo4;
                        TicketData ticketData4;
                        Pair[] pairArr = new Pair[9];
                        pairArr[0] = TuplesKt.to("from_content_type", "live_replay");
                        IMainEpisode iMainEpisodeLIZLLL = LIZLLL();
                        String strLIZ2 = "";
                        if (iMainEpisodeLIZLLL == null || (string = Long.valueOf(iMainEpisodeLIZLLL.getId()).toString()) == null) {
                            string = "";
                        }
                        pairArr[1] = TuplesKt.to("from_content_id", string);
                        Episode episodeInvoke = this.e.getPaidScopeDataProvider().getEpisode().invoke();
                        if (episodeInvoke == null) {
                            strLIZ = "";
                        } else {
                            strLIZ = C1708206fl.LIZ(episodeInvoke);
                        }
                        pairArr[2] = TuplesKt.to("from_author_id", strLIZ);
                        IMainEpisode iMainEpisodeLIZLLL2 = LIZLLL();
                        if (iMainEpisodeLIZLLL2 == null || (replayPaidInfo4 = iMainEpisodeLIZLLL2.getReplayPaidInfo()) == null || (ticketData4 = replayPaidInfo4.getTicketData()) == null || (string2 = Long.valueOf(ticketData4.ticketId).toString()) == null) {
                            string2 = "";
                        }
                        pairArr[3] = TuplesKt.to("ticket_id", string2);
                        IMainEpisode iMainEpisodeLIZLLL3 = LIZLLL();
                        if (iMainEpisodeLIZLLL3 == null || (replayPaidInfo3 = iMainEpisodeLIZLLL3.getReplayPaidInfo()) == null || (ticketData3 = replayPaidInfo3.getTicketData()) == null || (ticketCategoryLogStr = ticketData3.getTicketCategoryLogStr()) == null) {
                            ticketCategoryLogStr = "";
                        }
                        pairArr[4] = TuplesKt.to("ticket_type", ticketCategoryLogStr);
                        IMainEpisode iMainEpisodeLIZLLL4 = LIZLLL();
                        if (iMainEpisodeLIZLLL4 == null || (replayPaidInfo2 = iMainEpisodeLIZLLL4.getReplayPaidInfo()) == null || (ticketData2 = replayPaidInfo2.getTicketData()) == null || (string3 = Long.valueOf(ticketData2.ticketId).toString()) == null) {
                            string3 = "";
                        }
                        pairArr[5] = TuplesKt.to("select_ticket_id", string3);
                        pairArr[6] = TuplesKt.to("ticket_ids", this.e.getSceneContext().Zk1().getValue());
                        IMainEpisode iMainEpisodeLIZLLL5 = LIZLLL();
                        if (iMainEpisodeLIZLLL5 != null && (replayPaidInfo = iMainEpisodeLIZLLL5.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo.getTicketData()) != null && (str = ticketData.price) != null) {
                            lValueOf = Long.valueOf((long) (Float.parseFloat(str) * 100));
                        } else {
                            lValueOf = null;
                        }
                        pairArr[7] = TuplesKt.to("pay_num", String.valueOf(lValueOf));
                        IMainEpisode iMainEpisodeLIZLLL6 = LIZLLL();
                        if (iMainEpisodeLIZLLL6 != null && (privilegeInfo = iMainEpisodeLIZLLL6.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(101)) != null) {
                            strLIZ2 = c2556109tE.LIZ();
                        }
                        pairArr[8] = TuplesKt.to("vs_privilege_id", strLIZ2);
                        return MapsKt__MapsKt.mutableMapOf(pairArr);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iPaidSceneScope4);
                        Intrinsics.checkNotNullParameter(iPaidSceneScope4, "scene");
                        this.e = iPaidSceneScope4;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SubscribeTeaLogAbility[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(iPaidSceneScope4.getSceneEnum());
                        sb.append("][");
                        sb.append(iPaidSceneScope4.getPaidSceneViewEntry());
                        sb.append(']');
                        this.f = StringBuilderCache.release(sb);
                    }

                    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
                    public final void CH0(long j, Map map) {
                        C07OB roomContext;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        String str;
                        Map map2;
                        if (j > 0 && (roomContext = this.e.getPaidScopeDataProvider().getRoomContext()) != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
                            if (this.e.getPaidSceneViewEntry().isPreview()) {
                                str = "livesdk_live_window_paidlive_tryend_duration";
                            } else {
                                str = "livesdk_live_paidlive_tryend_duration";
                            }
                            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                            HashMap map3 = new HashMap();
                            map3.put("duration", String.valueOf(j));
                            map3.put("action_type", "click");
                            map3.put("anchor_id", value.getOwnerUserIdString());
                            map3.put("room_id", String.valueOf(value.getId()));
                            if (value.isMergeVSRoom()) {
                                LiveVSLog.p.getClass();
                                map3.putAll(C930870aDq.LIZIZ(value).LIZ());
                            }
                            map3.putAll(this.c);
                            if (map != null && (map2 = MapsKt__MapsKt.toMap(map)) != null) {
                                map3.putAll(map2);
                            }
                            iLiveLoggerLIZLLL.sendLog(str, map3, Room.class, C274780Aj3.class, LiveAdLog.class);
                        }
                    }

                    @Override // X.C1894807Nn, X.InterfaceC1910507To
                    public final void ke1(String ticketEntrance, Map<String, String> extraMap) {
                        String str;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
                        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
                        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TICKET_BUTTON_CLICK, null, null, null, null, 30, null);
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        HashMap map = new HashMap();
                        map.put("buyticket_module_form", "paidlive_live_tryend_card");
                        map.put("ticket_entrance", ticketEntrance);
                        if (this.e.getPaidSceneViewEntry().isPreview()) {
                            str = "live_cell";
                        } else {
                            str = "live";
                        }
                        map.put("request_page", str);
                        C07OB roomContext = this.e.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
                            map.put("from_content_id", String.valueOf(value.getRoomId()));
                            map.put("from_author_id", value.getOwnerUserIdString());
                            map.put("from_content_type", "live_replay");
                        }
                        map.putAll(this.c);
                        map.putAll(extraMap);
                        iLiveLoggerLIZLLL.sendLog("livesdk_livevip_vipcard_click", map, Room.class, C274780Aj3.class, LiveAdLog.class);
                    }
                };
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                final IPaidSceneScope iPaidSceneScope5 = (IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, Scene.SCENE_SERVICE);
                return new C07O5(iPaidSceneScope5) { // from class: X.07O7
                    public final IPaidSceneScope d;
                    public final String e;

                    @Override // X.C07O5
                    public final String LIZIZ() {
                        return this.e;
                    }

                    @Override // X.C07O5, X.AbstractC1894907No, X.InterfaceC1910507To
                    public final String Ei0() {
                        C2556109tE c2556109tE;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        PaidLiveData paidLiveData;
                        Map<String, C2556109tE> privilegeInfo;
                        C2556709tK c2556709tK;
                        C2555909tC c2555909tC;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ2;
                        Room value2;
                        PaidLiveData paidLiveData2;
                        Map<String, C2556109tE> privilegeInfo2;
                        C07OB roomContext = this.d.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext == null || (interfaceC1162204ZtLIZIZ2 = C1915807Vp.LIZIZ(roomContext)) == null || (value2 = interfaceC1162204ZtLIZIZ2.getValue()) == null || (paidLiveData2 = value2.paidLiveData) == null || (privilegeInfo2 = paidLiveData2.getPrivilegeInfo()) == null || (c2556109tE = privilegeInfo2.get(String.valueOf(this.d.getSceneEnum().getPaidLiveTypeInt()))) == null) {
                            C07OB roomContext2 = this.d.getPaidScopeDataProvider().getRoomContext();
                            if (roomContext2 != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext2)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && (paidLiveData = value.paidLiveData) != null && (privilegeInfo = paidLiveData.getPrivilegeInfo()) != null) {
                                c2556109tE = privilegeInfo.get("0");
                            } else {
                                c2556109tE = null;
                            }
                        }
                        boolean z = false;
                        if (c2556109tE != null && (c2556709tK = c2556109tE.h) != null && (c2555909tC = c2556709tK.f1336m) != null && c2555909tC.a != 0) {
                            z = true;
                        }
                        PaidSceneState paidSceneStateLIZIZ = this.d.getSceneContext().il1().getValue().LIZIZ();
                        if (z) {
                            return "regular";
                        }
                        if (!paidSceneStateLIZIZ.isTempWatching()) {
                            if (paidSceneStateLIZIZ.isTempWatchEnd()) {
                                return "try_end";
                            }
                            if (paidSceneStateLIZIZ.hasBuyTicket()) {
                                return "regular";
                            }
                        }
                        return "try";
                    }

                    @Override // X.C07O5, X.AbstractC1894907No, X.InterfaceC1910507To
                    public final void wH0() {
                        AbstractC1816306xC abstractC1816306xC;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        String str;
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
                        if (filter instanceof C921690Zz2) {
                            abstractC1816306xC = (AbstractC1816306xC) filter;
                        } else {
                            abstractC1816306xC = null;
                        }
                        C07OB roomContext = this.d.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext == null || (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) == null || (value = interfaceC1162204ZtLIZIZ.getValue()) == null || abstractC1816306xC == null || value.getId() == 0) {
                            return;
                        }
                        if (value.isPaidSubscribeRoom()) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        String strEi0 = Ei0();
                        Map<String, String> map = abstractC1816306xC.LIZ;
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                        map.put("is_member_live", str);
                        Map<String, String> map2 = abstractC1816306xC.LIZ;
                        Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
                        map2.put("watch_member_live_status", strEi0);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateDataToFilter to Filter: is_member_live:");
                        sb.append(str);
                        sb.append(", status=");
                        sb.append(strEi0);
                        String msg = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ALogger.i(LIZIZ(), msg);
                    }

                    @Override // X.C07O5, X.InterfaceC1910507To
                    public final void Pk1() {
                        String str;
                        String str2;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtLJI;
                        String str3 = "";
                        if (this.d.getPaidSceneViewEntry().isInRoom()) {
                            str = "livesdk_live_paidlive_tryend_show";
                        } else if (!this.d.getPaidSceneViewEntry().isPreview()) {
                            str = "";
                        } else {
                            str = "livesdk_live_window_paidlive_tryend_show";
                        }
                        HashMap map = new HashMap();
                        String str4 = ProfileManager.VERSION;
                        map.put("ticket_sku_id", ProfileManager.VERSION);
                        map.put("buyticket_module_form", "paidlive_live_tryend_card");
                        C07OB roomContext = this.d.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext == null || (interfaceC1162204ZtLJI = roomContext.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
                            str4 = "0";
                        }
                        map.put("if_clear_mode", str4);
                        map.put("ticket_entrance", "paidlive_live_tryend_card");
                        map.put("paid_scene_entry", this.d.getPaidSceneViewEntry().name());
                        if (!this.d.getPaidSceneViewEntry().isPreview()) {
                            str2 = "live";
                        } else {
                            str2 = "live_cell";
                        }
                        map.put("request_page", str2);
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
                        if (filter != null) {
                            String str5 = filter.getMap().get("room_id");
                            if (str5 == null) {
                                str5 = "";
                            }
                            map.put("from_content_id", str5);
                            String str6 = filter.getMap().get("anchor_id");
                            if (str6 != null) {
                                str3 = str6;
                            }
                            map.put("from_author_id", str3);
                            map.put("from_content_type", "live");
                        }
                        C07OB roomContext2 = this.d.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext2 != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext2)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && value.isMergeVSRoom()) {
                            LiveVSLog.p.getClass();
                            map.putAll(C930870aDq.LIZIZ(value).LIZ());
                        }
                        for (Map.Entry<String, String> entry : this.c.entrySet()) {
                            if (entry.getValue().length() > 0) {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        }
                        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TEMP_WATCH_END, null, null, this.d.getPaidSceneViewEntry().name(), this.d.getSceneEnum().name(), 6, null);
                        C2359291HGy.LIZLLL().sendLog(str, map, Room.class, C274780Aj3.class, LiveAdLog.class);
                        C2359291HGy.LIZLLL().sendLog("livesdk_livevip_vipcard_show", map, Room.class, C274780Aj3.class, LiveAdLog.class);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iPaidSceneScope5);
                        Intrinsics.checkNotNullParameter(iPaidSceneScope5, "scene");
                        this.d = iPaidSceneScope5;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SubscribeTeaLogAbility[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(iPaidSceneScope5.getSceneEnum());
                        sb.append("][");
                        sb.append(iPaidSceneScope5.getPaidSceneViewEntry());
                        sb.append(']');
                        this.e = StringBuilderCache.release(sb);
                    }

                    @Override // X.C07O5, X.AbstractC1894907No, X.InterfaceC1910507To
                    public final void CH0(long j, Map map) {
                        C07OB roomContext;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        String str;
                        Map map2;
                        if (j > 0 && (roomContext = this.d.getPaidScopeDataProvider().getRoomContext()) != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
                            if (this.d.getPaidSceneViewEntry().isPreview()) {
                                str = "livesdk_live_window_paidlive_tryend_duration";
                            } else {
                                str = "livesdk_live_paidlive_tryend_duration";
                            }
                            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                            HashMap map3 = new HashMap();
                            map3.put("duration", String.valueOf(j));
                            map3.put("action_type", "click");
                            map3.put("anchor_id", value.getOwnerUserIdString());
                            map3.put("room_id", String.valueOf(value.getId()));
                            if (value.isMergeVSRoom()) {
                                LiveVSLog.p.getClass();
                                map3.putAll(C930870aDq.LIZIZ(value).LIZ());
                            }
                            for (Map.Entry<String, String> entry : this.c.entrySet()) {
                                if (entry.getValue().length() > 0) {
                                    map3.put(entry.getKey(), entry.getValue());
                                }
                            }
                            if (map != null && (map2 = MapsKt__MapsKt.toMap(map)) != null) {
                                map3.putAll(map2);
                            }
                            iLiveLoggerLIZLLL.sendLog(str, map3, Room.class, C274780Aj3.class, LiveAdLog.class);
                        }
                    }

                    @Override // X.C07O5, X.InterfaceC1910507To
                    public final void ke1(String ticketEntrance, Map<String, String> extraMap) {
                        String str;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
                        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
                        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TICKET_BUTTON_CLICK, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_entrance", ticketEntrance)), null, this.d.getPaidSceneViewEntry().name(), this.d.getSceneEnum().name(), 4, null);
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        HashMap map = new HashMap();
                        map.put("buyticket_module_form", ticketEntrance);
                        map.put("if_clear_mode", LIZ());
                        map.put("ticket_entrance", ticketEntrance);
                        if (!this.d.getPaidSceneViewEntry().isPreview()) {
                            str = "live";
                        } else {
                            str = "live_cell";
                        }
                        map.put("request_page", str);
                        C07OB roomContext = this.d.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
                            map.put("from_content_id", String.valueOf(value.getRoomId()));
                            map.put("from_author_id", value.getOwnerUserIdString());
                            map.put("from_content_type", "live");
                        }
                        for (Map.Entry<String, String> entry : this.c.entrySet()) {
                            if (entry.getValue().length() > 0) {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        }
                        map.putAll(extraMap);
                        iLiveLoggerLIZLLL.sendLog("livesdk_livevip_vipcard_click", map, Room.class, C274780Aj3.class, LiveAdLog.class);
                    }
                };
            case 28:
                final IPaidSceneScope iPaidSceneScope6 = (IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, Scene.SCENE_SERVICE);
                return new C1894807Nn(iPaidSceneScope6) { // from class: X.07Np
                    public final IPaidSceneScope e;

                    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
                    public final void SG() {
                        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
                        if (interfaceC1894107NgLJFF != null) {
                            DataCenter dataCenter = getDataCenter();
                            Map<String, String> mapAI = aI();
                            mapAI.put("buyticket_module_form", "live_machine_try_buyticket_bar");
                            mapAI.put("ticket_entrance", "live_machine_try_buyticket_bar");
                            interfaceC1894107NgLJFF.LIZIZ(dataCenter, "livesdk_paid_machine_buyticket_module_show", mapAI, new Object[0]);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iPaidSceneScope6);
                        Intrinsics.checkNotNullParameter(iPaidSceneScope6, "scene");
                        this.e = iPaidSceneScope6;
                    }
                };
            case 29:
                return new C1894807Nn((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, Scene.SCENE_SERVICE)) { // from class: X.07Nm
                    public final IPaidSceneScope e;

                    @Override // X.C1894807Nn, X.AbstractC1894907No, X.InterfaceC1910507To
                    public final Map<String, String> aI() {
                        Map<Integer, C2556109tE> privilegeInfo;
                        C2556109tE c2556109tE;
                        IMainEpisode iMainEpisodeLIZLLL = LIZLLL();
                        if (iMainEpisodeLIZLLL != null && (privilegeInfo = iMainEpisodeLIZLLL.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(4)) != null) {
                            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("vs_privilege_id", c2556109tE.LIZ()), TuplesKt.to("ticket_entrance", "clarity_panel"));
                        }
                        return new LinkedHashMap();
                    }

                    @Override // X.AbstractC1894907No, X.InterfaceC1910507To
                    public final void SG() {
                        String str;
                        if (VS_PRIVILEGE.INSTANCE.getValue().LIZ()) {
                            if (this.e.getSceneContext().il1().getValue().LIZIZ().isTempWatchEnd()) {
                                str = "clarity_tryend_toast";
                            } else {
                                str = "clarity_try_toast";
                            }
                        } else {
                            str = "clarity_ads_toast";
                        }
                        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
                        if (interfaceC1894107NgLJFF != null) {
                            DataCenter dataCenter = getDataCenter();
                            Map<String, String> mapLJII = LJII();
                            mapLJII.put("buyticket_module_form", "live_machine_try_buyticket_bar");
                            mapLJII.put("ticket_entrance", str);
                            interfaceC1894107NgLJFF.LIZIZ(dataCenter, "livesdk_clarity_buyticket_module_show", mapLJII, new Object[0]);
                        }
                    }

                    public final Map<String, String> LJII() {
                        String strLIZ;
                        String strAX0;
                        Map<Integer, C2556109tE> privilegeInfo;
                        C2556109tE c2556109tE;
                        C07U1 c07u1;
                        IMainEpisode iMainEpisodeLIZLLL = LIZLLL();
                        if (iMainEpisodeLIZLLL == null) {
                            return new LinkedHashMap();
                        }
                        Pair[] pairArr = new Pair[9];
                        pairArr[0] = TuplesKt.to("from_content_type", "live_replay");
                        pairArr[1] = TuplesKt.to("from_content_id", String.valueOf(iMainEpisodeLIZLLL.getId()));
                        Episode episodeInvoke = this.e.getPaidScopeDataProvider().getEpisode().invoke();
                        String strLIZ2 = "";
                        if (episodeInvoke == null) {
                            strLIZ = "";
                        } else {
                            strLIZ = C1708206fl.LIZ(episodeInvoke);
                        }
                        pairArr[2] = TuplesKt.to("from_author_id", strLIZ);
                        pairArr[3] = TuplesKt.to("paid_live_type", "4");
                        String str = ProfileManager.VERSION;
                        pairArr[4] = TuplesKt.to("is_creator_anchor", ProfileManager.VERSION);
                        pairArr[5] = TuplesKt.to("action_type", "click");
                        if (!VS_PRIVILEGE.INSTANCE.getValue().LIZ()) {
                            str = "0";
                        }
                        pairArr[6] = TuplesKt.to("resolution_free_trial", str);
                        InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZLLL(getDataCenter()).Pg(this.e.getSceneEnum());
                        if (interfaceC1910407TnPg == null || (c07u1 = (C07U1) interfaceC1910407TnPg.getAbility(C07U1.class)) == null || (strAX0 = c07u1.AX0()) == null) {
                            strAX0 = "";
                        }
                        pairArr[7] = TuplesKt.to("resolution_info", strAX0);
                        IMainEpisode iMainEpisodeLIZLLL2 = LIZLLL();
                        if (iMainEpisodeLIZLLL2 != null && (privilegeInfo = iMainEpisodeLIZLLL2.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(4)) != null) {
                            strLIZ2 = c2556109tE.LIZ();
                        }
                        pairArr[8] = TuplesKt.to("vs_privilege_id", strLIZ2);
                        return MapsKt__MapsKt.mutableMapOf(pairArr);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scene);
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        this.e = scene;
                    }

                    @Override // X.C1894807Nn, X.InterfaceC1910507To
                    public final void ke1(String ticketEntrance, Map<String, String> extraMap) {
                        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
                        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
                        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
                        if (interfaceC1894107NgLJFF != null) {
                            DataCenter dataCenter = getDataCenter();
                            Map<String, String> mapLJII = LJII();
                            mapLJII.put("buyticket_module_form", "live_machine_try_buyticket_bar");
                            mapLJII.put("ticket_entrance", ticketEntrance);
                            interfaceC1894107NgLJFF.LIZIZ(dataCenter, "livesdk_clarity_buyticket_module_click", mapLJII, new Object[0]);
                        }
                    }
                };
            case 30:
                return new C1894807Nn((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, Scene.SCENE_SERVICE));
            case 31:
                return new PaidCameraTempWatchPlayerTipView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case 32:
                return new InterfaceC1913507Us((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope")) { // from class: X.07Tz
                    public final IPaidSceneScope a;
                    public C07U0 b;

                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1913507Us
                    public final void Z61() {
                        C07U0 c07u0 = this.b;
                        if (c07u0 != null) {
                            c07u0.ji0();
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        this.a = scope;
                    }

                    @Override // X.InterfaceC1913507Us
                    public final void hA0(C1912407Uh uiInfo, boolean z) {
                        C07U0 c07u0;
                        Intrinsics.checkNotNullParameter(uiInfo, "uiInfo");
                        C07U0 c07u02 = this.b;
                        if (c07u02 == null) {
                            if (this.a.getSceneEnum().isReplay()) {
                                IPaidSceneScope iPaidSceneScope7 = this.a;
                                ScopeManager.LIZ.getClass();
                                c07u0 = (C07U0) ScopeManager.LJFF(iPaidSceneScope7, PaidReplayPrivilegeClarityPlayerTipView.class);
                            } else {
                                IPaidSceneScope iPaidSceneScope8 = this.a;
                                ScopeManager.LIZ.getClass();
                                c07u0 = (C07U0) ScopeManager.LJFF(iPaidSceneScope8, PrivilegeClarityPlayerTipView.class);
                            }
                            if (c07u0 != null) {
                                c07u0.JP(uiInfo);
                            } else {
                                c07u0 = null;
                            }
                            this.b = c07u0;
                        } else {
                            c07u02.JP(uiInfo);
                        }
                        C07U0 c07u03 = this.b;
                        if (c07u03 != null) {
                            c07u03.fC0(z);
                        }
                        C07U0 c07u04 = this.b;
                        if (c07u04 != null) {
                            c07u04.mf(10L);
                        }
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return new PrivilegeClarityPlayerTipView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return new PaidReplayCameraTempWatchPlayerTipView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return new PaidReplayPrivilegeClarityPlayerTipView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return new PaidCameraPreviewMaskView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return new C1914407Vb((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return new C07VV((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope")) { // from class: X.07VZ
                    public final String k;
                    public ViewGroup l;

                    /* renamed from: m, reason: collision with root package name */
                    public ViewGroup f1266m;
                    public ViewGroup n;
                    public TextView o;
                    public TextView p;
                    public TextView q;
                    public TextView r;

                    @Override // X.C07VV
                    public final Integer LIZ() {
                        return Integer.valueOf(R.layout.__res_0x7f0d3f2c);
                    }

                    @Override // X.C07VV, X.C07PL
                    public final void uM() {
                        super.uM();
                        LJIIJ();
                    }

                    public final void LJIIJ() {
                        ViewGroup viewGroup = this.c;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(8);
                        }
                        ViewGroup viewGroup2 = this.l;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(8);
                        }
                        ViewGroup viewGroup3 = this.f1266m;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(8);
                        }
                        ViewGroup viewGroup4 = this.n;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(8);
                        }
                    }

                    public final void LJIIIZ() {
                        if (!this.a.getSceneContext().x) {
                            return;
                        }
                        TextView textView = this.o;
                        if (textView != null) {
                            textView.setTextSize(2, 15.0f);
                        }
                        TextView textView2 = this.p;
                        if (textView2 != null) {
                            textView2.setTextSize(2, 13.0f);
                        }
                        TextView textView3 = this.q;
                        if (textView3 != null) {
                            textView3.setTextSize(2, 13.0f);
                        }
                    }

                    @Override // X.C07VV
                    public final void LJII() throws Throwable {
                        HSImageView hSImageView;
                        HSImageView hSImageView2;
                        ViewGroup viewGroup;
                        ViewGroup viewGroup2;
                        ViewGroup viewGroup3;
                        TextView textView;
                        TextView textView2;
                        TextView textView3;
                        super.LJII();
                        ViewGroup viewGroup4 = this.c;
                        TextView textView4 = null;
                        if (viewGroup4 != null) {
                            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.b1r);
                        } else {
                            hSImageView = null;
                        }
                        this.f = hSImageView;
                        ViewGroup viewGroup5 = this.c;
                        if (viewGroup5 != null) {
                            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.b1p);
                        } else {
                            hSImageView2 = null;
                        }
                        this.g = hSImageView2;
                        ViewGroup viewGroup6 = this.c;
                        if (viewGroup6 != null) {
                            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.j_x_res_0x7f0a45ea);
                        } else {
                            viewGroup = null;
                        }
                        this.l = viewGroup;
                        ViewGroup viewGroup7 = this.c;
                        if (viewGroup7 != null) {
                            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.j_o_res_0x7f0a4590);
                        } else {
                            viewGroup2 = null;
                        }
                        this.f1266m = viewGroup2;
                        ViewGroup viewGroup8 = this.c;
                        if (viewGroup8 != null) {
                            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.j_5_res_0x7f0a45f2);
                        } else {
                            viewGroup3 = null;
                        }
                        this.n = viewGroup3;
                        ViewGroup viewGroup9 = this.c;
                        if (viewGroup9 != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id._3ky_res_0x7f0ac015);
                        } else {
                            textView = null;
                        }
                        this.o = textView;
                        ViewGroup viewGroup10 = this.c;
                        if (viewGroup10 != null) {
                            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.cfc);
                        } else {
                            textView2 = null;
                        }
                        this.p = textView2;
                        ViewGroup viewGroup11 = this.c;
                        if (viewGroup11 != null) {
                            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.cfb);
                        } else {
                            textView3 = null;
                        }
                        this.q = textView3;
                        ViewGroup viewGroup12 = this.c;
                        if (viewGroup12 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.n_z_res_0x7f0a5f46);
                        }
                        ViewGroup viewGroup13 = this.c;
                        if (viewGroup13 != null) {
                            textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup13, R.id.xcd);
                        }
                        this.r = textView4;
                        LJIIJ();
                        LJIIIZ();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scope);
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PaidRoomMLVideoMaskView[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(scope.getSceneEnum());
                        sb.append("][");
                        sb.append(scope.getPaidSceneViewEntry());
                        sb.append(']');
                        this.k = StringBuilderCache.release(sb);
                    }

                    @Override // X.C07PL
                    public final void aL0(IRenderView iRenderView, boolean z) {
                        boolean z2;
                        String string;
                        boolean z3;
                        ViewGroup viewGroup;
                        if (this.i) {
                            ViewGroup viewGroup2 = this.c;
                            if ((viewGroup2 == null || viewGroup2.getVisibility() != 0) && (viewGroup = this.c) != null) {
                                viewGroup.setVisibility(0);
                            }
                            ALogger.d(this.k, "render has rendered, skip");
                            return;
                        }
                        LJIIIZ();
                        LJIIIIZZ();
                        TextView textView = this.q;
                        if (textView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0100000_3(this, 225));
                        }
                        TextView textView2 = this.r;
                        if (textView2 != null) {
                            String strLJJIII = this.b.LJ;
                            if (strLJJIII == null) {
                                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a343);
                            }
                            textView2.setText(strLJJIII);
                        }
                        TextView textView3 = this.q;
                        if (textView3 != null) {
                            String strLJJIII2 = this.b.LJII;
                            if (strLJJIII2 == null) {
                                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a33c);
                            }
                            textView3.setText(strLJJIII2);
                        }
                        TextView textView4 = this.p;
                        if (textView4 != null) {
                            NewPaidLiveUtils newPaidLiveUtils = NewPaidLiveUtils.LIZ;
                            Room roomLIZLLL = LIZLLL();
                            if (roomLIZLLL != null && roomLIZLLL.isMergeFirstShow()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            textView4.setText(newPaidLiveUtils.LJJII(null, z3, false));
                        }
                        TextView textView5 = this.q;
                        if (textView5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS41S0100000_3(this, 226));
                        }
                        ViewGroup viewGroup3 = this.l;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(0);
                        }
                        ViewGroup viewGroup4 = this.f1266m;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(8);
                        }
                        ViewGroup viewGroup5 = this.n;
                        if (viewGroup5 != null) {
                            viewGroup5.setVisibility(0);
                        }
                        ViewGroup viewGroup6 = this.c;
                        if (viewGroup6 != null) {
                            viewGroup6.setVisibility(0);
                        }
                        C07W3 c07w3LJFF = LJFF();
                        if (c07w3LJFF != null && c07w3LJFF.LIZ()) {
                            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_GRAP_BUTTON_SHOW, null, null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 6, null);
                            TextView textView6 = this.q;
                            if (textView6 != null) {
                                Context contextLIZIZ = LIZIZ();
                                if (contextLIZIZ != null) {
                                    string = contextLIZIZ.getString(R.string.__res_0x7f11a993);
                                } else {
                                    string = null;
                                }
                                textView6.setText(string);
                            }
                            TextView textView7 = this.p;
                            if (textView7 != null) {
                                NewPaidLiveUtils newPaidLiveUtils2 = NewPaidLiveUtils.LIZ;
                                Room roomLIZLLL2 = LIZLLL();
                                if (roomLIZLLL2 != null && roomLIZLLL2.isMergeFirstShow()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                textView7.setText(newPaidLiveUtils2.LJJIFFI(z2, false));
                            }
                        }
                        logTempMaskShow();
                        ViewGroup viewGroup7 = this.c;
                        if (viewGroup7 != null) {
                            viewGroup7.setVisibility(0);
                        }
                        this.i = true;
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new C07VV((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope")) { // from class: X.07VY
                    public final String k;
                    public ViewGroup l;

                    /* renamed from: m, reason: collision with root package name */
                    public ViewGroup f1265m;
                    public ViewGroup n;
                    public TextView o;
                    public TextView p;
                    public TextView q;

                    @Override // X.C07VV
                    public final Integer LIZ() {
                        return Integer.valueOf(R.layout.__res_0x7f0d4017);
                    }

                    @Override // X.C07VV, X.C07PL
                    public final void uM() {
                        super.uM();
                        LJIIIZ();
                    }

                    public final void LJIIIZ() {
                        ViewGroup viewGroup = this.c;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(8);
                        }
                        ViewGroup viewGroup2 = this.l;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(8);
                        }
                        ViewGroup viewGroup3 = this.f1265m;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(8);
                        }
                        ViewGroup viewGroup4 = this.n;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(8);
                        }
                    }

                    @Override // X.C07VV, X.C07PL
                    public final void logTempMaskShow() {
                        this.a.getSceneContext().el1().setValue(Long.valueOf(System.currentTimeMillis()));
                        InterfaceC1910507To interfaceC1910507ToLJI = C1915807Vp.LJI(this.a);
                        if (interfaceC1910507ToLJI != null) {
                            interfaceC1910507ToLJI.Pk1();
                        }
                    }

                    @Override // X.C07VV
                    public final void LJII() throws Throwable {
                        HSImageView hSImageView;
                        HSImageView hSImageView2;
                        ViewGroup viewGroup;
                        ViewGroup viewGroup2;
                        ViewGroup viewGroup3;
                        TextView textView;
                        TextView textView2;
                        super.LJII();
                        ViewGroup viewGroup4 = this.c;
                        TextView textView3 = null;
                        if (viewGroup4 != null) {
                            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.b1r);
                        } else {
                            hSImageView = null;
                        }
                        this.f = hSImageView;
                        ViewGroup viewGroup5 = this.c;
                        if (viewGroup5 != null) {
                            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.b1p);
                        } else {
                            hSImageView2 = null;
                        }
                        this.g = hSImageView2;
                        ViewGroup viewGroup6 = this.c;
                        if (viewGroup6 != null) {
                            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.qa__res_0x7f0a6c8a);
                        } else {
                            viewGroup = null;
                        }
                        this.l = viewGroup;
                        ViewGroup viewGroup7 = this.c;
                        if (viewGroup7 != null) {
                            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.qap);
                        } else {
                            viewGroup2 = null;
                        }
                        this.f1265m = viewGroup2;
                        ViewGroup viewGroup8 = this.c;
                        if (viewGroup8 != null) {
                            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.qbc);
                        } else {
                            viewGroup3 = null;
                        }
                        this.n = viewGroup3;
                        ViewGroup viewGroup9 = this.c;
                        if (viewGroup9 != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.qag);
                        } else {
                            textView = null;
                        }
                        this.o = textView;
                        ViewGroup viewGroup10 = this.c;
                        if (viewGroup10 != null) {
                            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.qah);
                        } else {
                            textView2 = null;
                        }
                        this.p = textView2;
                        ViewGroup viewGroup11 = this.c;
                        if (viewGroup11 != null) {
                            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.qaz);
                        }
                        this.q = textView3;
                        LJIIIZ();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scope);
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PaidRoomLynxMaskView[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(scope.getSceneEnum());
                        sb.append("][");
                        sb.append(scope.getPaidSceneViewEntry());
                        sb.append(']');
                        this.k = StringBuilderCache.release(sb);
                    }

                    @Override // X.C07PL
                    public final void aL0(IRenderView iRenderView, boolean z) {
                        boolean z2;
                        String string;
                        boolean z3;
                        ViewGroup viewGroup;
                        if (this.i) {
                            ViewGroup viewGroup2 = this.c;
                            if ((viewGroup2 == null || viewGroup2.getVisibility() != 0) && (viewGroup = this.c) != null) {
                                viewGroup.setVisibility(0);
                            }
                            ALogger.d(this.k, "render has rendered, skip");
                            return;
                        }
                        LJIIIIZZ();
                        TextView textView = this.o;
                        if (textView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0100000_3(this, 227));
                        }
                        TextView textView2 = this.q;
                        if (textView2 != null) {
                            String strLJJIII = this.b.LJ;
                            if (strLJJIII == null) {
                                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a343);
                            }
                            textView2.setText(strLJJIII);
                        }
                        TextView textView3 = this.o;
                        if (textView3 != null) {
                            String strLJJIII2 = this.b.LJII;
                            if (strLJJIII2 == null) {
                                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a33c);
                            }
                            textView3.setText(strLJJIII2);
                        }
                        TextView textView4 = this.p;
                        if (textView4 != null) {
                            String strLJJII = this.b.LJFF;
                            if (strLJJII == null) {
                                NewPaidLiveUtils newPaidLiveUtils = NewPaidLiveUtils.LIZ;
                                Room roomLIZLLL = LIZLLL();
                                if (roomLIZLLL != null && roomLIZLLL.isMergeFirstShow()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                strLJJII = newPaidLiveUtils.LJJII(null, z3, false);
                            }
                            textView4.setText(strLJJII);
                        }
                        ViewGroup viewGroup3 = this.l;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(0);
                        }
                        ViewGroup viewGroup4 = this.f1265m;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(8);
                        }
                        ViewGroup viewGroup5 = this.n;
                        if (viewGroup5 != null) {
                            viewGroup5.setVisibility(0);
                        }
                        ViewGroup viewGroup6 = this.c;
                        if (viewGroup6 != null) {
                            viewGroup6.setVisibility(0);
                        }
                        C07W3 c07w3LJFF = LJFF();
                        if (c07w3LJFF != null && c07w3LJFF.LIZ()) {
                            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_GRAP_BUTTON_SHOW, null, null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 6, null);
                            TextView textView5 = this.o;
                            if (textView5 != null) {
                                Context contextLIZIZ = LIZIZ();
                                if (contextLIZIZ != null) {
                                    string = contextLIZIZ.getString(R.string.__res_0x7f11a993);
                                } else {
                                    string = null;
                                }
                                textView5.setText(string);
                            }
                            TextView textView6 = this.p;
                            if (textView6 != null) {
                                NewPaidLiveUtils newPaidLiveUtils2 = NewPaidLiveUtils.LIZ;
                                Room roomLIZLLL2 = LIZLLL();
                                if (roomLIZLLL2 != null && roomLIZLLL2.isMergeFirstShow()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                textView6.setText(newPaidLiveUtils2.LJJIFFI(z2, false));
                            }
                        }
                        logTempMaskShow();
                        ViewGroup viewGroup7 = this.c;
                        if (viewGroup7 != null) {
                            viewGroup7.setVisibility(0);
                        }
                        this.i = true;
                    }
                };
            case 40:
                return new C07VV((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope")) { // from class: X.07Va
                    public final String k;
                    public ViewGroup l;

                    /* renamed from: m, reason: collision with root package name */
                    public ViewGroup f1267m;
                    public ViewGroup n;
                    public TextView o;
                    public TextView p;
                    public TextView q;

                    @Override // X.C07VV
                    public final Integer LIZ() {
                        return Integer.valueOf(R.layout.__res_0x7f0d3f89);
                    }

                    @Override // X.C07VV, X.C07PL
                    public final void uM() {
                        super.uM();
                        LJIIIZ();
                    }

                    public final void LJIIIZ() {
                        ViewGroup viewGroup = this.c;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(8);
                        }
                        ViewGroup viewGroup2 = this.l;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(8);
                        }
                        ViewGroup viewGroup3 = this.f1267m;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(8);
                        }
                        ViewGroup viewGroup4 = this.n;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(8);
                        }
                    }

                    @Override // X.C07VV
                    public final void LJII() throws Throwable {
                        HSImageView hSImageView;
                        HSImageView hSImageView2;
                        ViewGroup viewGroup;
                        ViewGroup viewGroup2;
                        ViewGroup viewGroup3;
                        TextView textView;
                        TextView textView2;
                        super.LJII();
                        ViewGroup viewGroup4 = this.c;
                        TextView textView3 = null;
                        if (viewGroup4 != null) {
                            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.b1r);
                        } else {
                            hSImageView = null;
                        }
                        this.f = hSImageView;
                        ViewGroup viewGroup5 = this.c;
                        if (viewGroup5 != null) {
                            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.b1p);
                        } else {
                            hSImageView2 = null;
                        }
                        this.g = hSImageView2;
                        ViewGroup viewGroup6 = this.c;
                        if (viewGroup6 != null) {
                            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.j_x_res_0x7f0a45ea);
                        } else {
                            viewGroup = null;
                        }
                        this.l = viewGroup;
                        ViewGroup viewGroup7 = this.c;
                        if (viewGroup7 != null) {
                            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.j_o_res_0x7f0a4590);
                        } else {
                            viewGroup2 = null;
                        }
                        this.f1267m = viewGroup2;
                        ViewGroup viewGroup8 = this.c;
                        if (viewGroup8 != null) {
                            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.j_5_res_0x7f0a45f2);
                        } else {
                            viewGroup3 = null;
                        }
                        this.n = viewGroup3;
                        ViewGroup viewGroup9 = this.c;
                        if (viewGroup9 != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.cfb);
                        } else {
                            textView = null;
                        }
                        this.o = textView;
                        ViewGroup viewGroup10 = this.c;
                        if (viewGroup10 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.n_z_res_0x7f0a5f46);
                        }
                        ViewGroup viewGroup11 = this.c;
                        if (viewGroup11 != null) {
                            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.cfc);
                        } else {
                            textView2 = null;
                        }
                        this.p = textView2;
                        ViewGroup viewGroup12 = this.c;
                        if (viewGroup12 != null) {
                            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.xcd);
                        }
                        this.q = textView3;
                        LJIIIZ();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scope);
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PaidRoomMLVideoMaskView[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(scope.getSceneEnum());
                        sb.append("][");
                        sb.append(scope.getPaidSceneViewEntry());
                        sb.append(']');
                        this.k = StringBuilderCache.release(sb);
                    }

                    @Override // X.C07PL
                    public final void aL0(IRenderView iRenderView, boolean z) {
                        boolean z2;
                        String string;
                        boolean z3;
                        ViewGroup viewGroup;
                        if (this.i) {
                            ViewGroup viewGroup2 = this.c;
                            if ((viewGroup2 == null || viewGroup2.getVisibility() != 0) && (viewGroup = this.c) != null) {
                                viewGroup.setVisibility(0);
                            }
                            ALogger.d(this.k, "render has rendered, skip");
                            return;
                        }
                        LJIIIIZZ();
                        TextView textView = this.o;
                        if (textView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0100000_3(this, 228));
                        }
                        TextView textView2 = this.q;
                        if (textView2 != null) {
                            String strLJJIII = this.b.LJ;
                            if (strLJJIII == null) {
                                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a343);
                            }
                            textView2.setText(strLJJIII);
                        }
                        TextView textView3 = this.o;
                        if (textView3 != null) {
                            String strLJJIII2 = this.b.LJII;
                            if (strLJJIII2 == null) {
                                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a33c);
                            }
                            textView3.setText(strLJJIII2);
                        }
                        TextView textView4 = this.p;
                        if (textView4 != null) {
                            NewPaidLiveUtils newPaidLiveUtils = NewPaidLiveUtils.LIZ;
                            Room roomLIZLLL = LIZLLL();
                            if (roomLIZLLL != null && roomLIZLLL.isMergeFirstShow()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            textView4.setText(newPaidLiveUtils.LJJII(null, z3, false));
                        }
                        TextView textView5 = this.o;
                        if (textView5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS41S0100000_3(this, 229));
                        }
                        ViewGroup viewGroup3 = this.l;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(0);
                        }
                        ViewGroup viewGroup4 = this.f1267m;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(8);
                        }
                        ViewGroup viewGroup5 = this.n;
                        if (viewGroup5 != null) {
                            viewGroup5.setVisibility(0);
                        }
                        ViewGroup viewGroup6 = this.c;
                        if (viewGroup6 != null) {
                            viewGroup6.setVisibility(0);
                        }
                        C07W3 c07w3LJFF = LJFF();
                        if (c07w3LJFF != null && c07w3LJFF.LIZ()) {
                            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_GRAP_BUTTON_SHOW, null, null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 6, null);
                            TextView textView6 = this.o;
                            if (textView6 != null) {
                                Context contextLIZIZ = LIZIZ();
                                if (contextLIZIZ != null) {
                                    string = contextLIZIZ.getString(R.string.__res_0x7f11a993);
                                } else {
                                    string = null;
                                }
                                textView6.setText(string);
                            }
                            TextView textView7 = this.p;
                            if (textView7 != null) {
                                NewPaidLiveUtils newPaidLiveUtils2 = NewPaidLiveUtils.LIZ;
                                Room roomLIZLLL2 = LIZLLL();
                                if (roomLIZLLL2 != null && roomLIZLLL2.isMergeFirstShow()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                textView7.setText(newPaidLiveUtils2.LJJIFFI(z2, false));
                            }
                        }
                        logTempMaskShow();
                        ViewGroup viewGroup7 = this.c;
                        if (viewGroup7 != null) {
                            viewGroup7.setVisibility(0);
                        }
                        this.i = true;
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new C07VW((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return new C07VV((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope")) { // from class: X.07Vc
                    public final String k;
                    public TextView l;

                    /* renamed from: m, reason: collision with root package name */
                    public TextView f1269m;

                    @Override // X.C07VV
                    public final Integer LIZ() {
                        return Integer.valueOf(R.layout.__res_0x7f0d4018);
                    }

                    @Override // X.C07VV
                    public final void LJII() throws Throwable {
                        HSImageView hSImageView;
                        HSImageView hSImageView2;
                        TextView textView;
                        super.LJII();
                        ViewGroup viewGroup = this.c;
                        TextView textView2 = null;
                        if (viewGroup != null) {
                            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uvq);
                        } else {
                            hSImageView = null;
                        }
                        this.f = hSImageView;
                        ViewGroup viewGroup2 = this.c;
                        if (viewGroup2 != null) {
                            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.uvp);
                        } else {
                            hSImageView2 = null;
                        }
                        this.g = hSImageView2;
                        ViewGroup viewGroup3 = this.c;
                        if (viewGroup3 != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.uzc);
                        } else {
                            textView = null;
                        }
                        this.l = textView;
                        ViewGroup viewGroup4 = this.c;
                        if (viewGroup4 != null) {
                            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.uzb);
                        }
                        this.f1269m = textView2;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scope);
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PaidRoomProfileMaskView[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(scope.getSceneEnum());
                        sb.append("][");
                        sb.append(scope.getPaidSceneViewEntry());
                        sb.append(']');
                        this.k = StringBuilderCache.release(sb);
                    }

                    @Override // X.C07PL
                    public final void aL0(IRenderView iRenderView, boolean z) {
                        boolean z2;
                        boolean z3;
                        ViewGroup viewGroup;
                        if (this.i) {
                            ViewGroup viewGroup2 = this.c;
                            if ((viewGroup2 == null || viewGroup2.getVisibility() != 0) && (viewGroup = this.c) != null) {
                                viewGroup.setVisibility(0);
                            }
                            ALogger.d(this.k, "render has rendered, skip");
                            return;
                        }
                        LJIIIIZZ();
                        TextView textView = this.l;
                        if (textView != null) {
                            String strLJJIII = this.b.LJ;
                            if (strLJJIII == null) {
                                NewPaidLiveUtils newPaidLiveUtils = NewPaidLiveUtils.LIZ;
                                Room roomLIZLLL = LIZLLL();
                                if (roomLIZLLL != null && roomLIZLLL.isMergeFirstShow()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                newPaidLiveUtils.getClass();
                                if (z3) {
                                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a32d);
                                    Intrinsics.checkNotNull(strLJJIII);
                                } else {
                                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a33d);
                                    Intrinsics.checkNotNull(strLJJIII);
                                }
                            }
                            textView.setText(strLJJIII);
                        }
                        TextView textView2 = this.f1269m;
                        if (textView2 != null) {
                            String strLJJIII2 = this.b.LJFF;
                            if (strLJJIII2 == null) {
                                NewPaidLiveUtils newPaidLiveUtils2 = NewPaidLiveUtils.LIZ;
                                Room roomLIZLLL2 = LIZLLL();
                                if (roomLIZLLL2 != null && roomLIZLLL2.isMergeFirstShow()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                newPaidLiveUtils2.getClass();
                                if (z2) {
                                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a32e);
                                    Intrinsics.checkNotNull(strLJJIII2);
                                } else {
                                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a342);
                                    Intrinsics.checkNotNull(strLJJIII2);
                                }
                            }
                            textView2.setText(strLJJIII2);
                        }
                        logTempMaskShow();
                        ViewGroup viewGroup3 = this.c;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(0);
                        }
                        this.i = true;
                        Integer value = new SSettingKey<Integer>() { // from class: X.01jD
                        }.getValue();
                        if (value != null && value.intValue() == 1) {
                            TextView textView3 = this.l;
                            if (textView3 != null) {
                                textView3.setTextSize(2, 15.0f);
                            }
                            TextView textView4 = this.f1269m;
                            if (textView4 != null) {
                                textView4.setTextSize(2, 12.0f);
                                return;
                            }
                            return;
                        }
                        TextView textView5 = this.l;
                        if (textView5 != null) {
                            textView5.setTextSize(0, C1621630sBy.LIZJ(15.0f));
                        }
                        TextView textView6 = this.f1269m;
                        if (textView6 == null) {
                            return;
                        }
                        textView6.setTextSize(0, C1621630sBy.LIZJ(12.0f));
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return new C07VV((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope")) { // from class: X.07VU
                    public final String k;
                    public ViewGroup l;

                    /* renamed from: m, reason: collision with root package name */
                    public ViewGroup f1260m;
                    public ViewGroup n;
                    public TextView o;
                    public TextView p;
                    public TextView q;

                    @Override // X.C07VV
                    public final Integer LIZ() {
                        return Integer.valueOf(R.layout.__res_0x7f0d4019);
                    }

                    @Override // X.C07VV, X.C07PL
                    public final void uM() {
                        super.uM();
                        LJIIIZ();
                    }

                    public final void LJIIIZ() {
                        ViewGroup viewGroup = this.c;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(8);
                        }
                        ViewGroup viewGroup2 = this.l;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(8);
                        }
                        ViewGroup viewGroup3 = this.f1260m;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(8);
                        }
                        ViewGroup viewGroup4 = this.n;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(8);
                        }
                    }

                    @Override // X.C07VV, X.C07PL
                    public final void logTempMaskShow() {
                        this.a.getSceneContext().el1().setValue(Long.valueOf(System.currentTimeMillis()));
                    }

                    @Override // X.C07VV
                    public final void LJII() throws Throwable {
                        HSImageView hSImageView;
                        HSImageView hSImageView2;
                        ViewGroup viewGroup;
                        ViewGroup viewGroup2;
                        ViewGroup viewGroup3;
                        TextView textView;
                        TextView textView2;
                        super.LJII();
                        ViewGroup viewGroup4 = this.c;
                        TextView textView3 = null;
                        if (viewGroup4 != null) {
                            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.b1r);
                        } else {
                            hSImageView = null;
                        }
                        this.f = hSImageView;
                        ViewGroup viewGroup5 = this.c;
                        if (viewGroup5 != null) {
                            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.b1p);
                        } else {
                            hSImageView2 = null;
                        }
                        this.g = hSImageView2;
                        ViewGroup viewGroup6 = this.c;
                        if (viewGroup6 != null) {
                            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.j_x_res_0x7f0a45ea);
                        } else {
                            viewGroup = null;
                        }
                        this.l = viewGroup;
                        ViewGroup viewGroup7 = this.c;
                        if (viewGroup7 != null) {
                            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.j_o_res_0x7f0a4590);
                        } else {
                            viewGroup2 = null;
                        }
                        this.f1260m = viewGroup2;
                        ViewGroup viewGroup8 = this.c;
                        if (viewGroup8 != null) {
                            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.j_5_res_0x7f0a45f2);
                        } else {
                            viewGroup3 = null;
                        }
                        this.n = viewGroup3;
                        ViewGroup viewGroup9 = this.c;
                        if (viewGroup9 != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.cfb);
                        } else {
                            textView = null;
                        }
                        this.o = textView;
                        ViewGroup viewGroup10 = this.c;
                        if (viewGroup10 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.n_z_res_0x7f0a5f46);
                        }
                        ViewGroup viewGroup11 = this.c;
                        if (viewGroup11 != null) {
                            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.cfc);
                        } else {
                            textView2 = null;
                        }
                        this.p = textView2;
                        ViewGroup viewGroup12 = this.c;
                        if (viewGroup12 != null) {
                            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.xcd);
                        }
                        this.q = textView3;
                        LJIIIZ();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scope);
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PaidRoomSearchMaskView[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(scope.getSceneEnum());
                        sb.append("][");
                        sb.append(scope.getPaidSceneViewEntry());
                        sb.append(']');
                        this.k = StringBuilderCache.release(sb);
                    }

                    @Override // X.C07PL
                    public final void aL0(IRenderView iRenderView, boolean z) {
                        boolean z2;
                        String string;
                        boolean z3;
                        boolean z4;
                        ViewGroup viewGroup;
                        if (this.i) {
                            ViewGroup viewGroup2 = this.c;
                            if ((viewGroup2 == null || viewGroup2.getVisibility() != 0) && (viewGroup = this.c) != null) {
                                viewGroup.setVisibility(0);
                            }
                            ALogger.d(this.k, "render has rendered, skip");
                            return;
                        }
                        LJIIIIZZ();
                        TextView textView = this.o;
                        if (textView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0100000_3(this, 231));
                        }
                        TextView textView2 = this.q;
                        if (textView2 != null) {
                            String strLJJIII = this.b.LJ;
                            if (strLJJIII == null) {
                                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a343);
                            }
                            textView2.setText(strLJJIII);
                        }
                        TextView textView3 = this.o;
                        if (textView3 != null) {
                            String strLJJIII2 = this.b.LJII;
                            if (strLJJIII2 == null) {
                                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a33c);
                            }
                            textView3.setText(strLJJIII2);
                        }
                        TextView textView4 = this.p;
                        if (textView4 != null) {
                            String strLJJII = this.b.LJFF;
                            if (strLJJII == null) {
                                NewPaidLiveUtils newPaidLiveUtils = NewPaidLiveUtils.LIZ;
                                Room roomLIZLLL = LIZLLL();
                                if (roomLIZLLL != null && roomLIZLLL.isMergeFirstShow()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                strLJJII = newPaidLiveUtils.LJJII(null, z4, false);
                            }
                            textView4.setText(strLJJII);
                        }
                        TextView textView5 = this.o;
                        if (textView5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS41S0100000_3(this, 232));
                        }
                        ViewGroup viewGroup3 = this.l;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(0);
                        }
                        ViewGroup viewGroup4 = this.f1260m;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(8);
                        }
                        ViewGroup viewGroup5 = this.n;
                        if (viewGroup5 != null) {
                            viewGroup5.setVisibility(0);
                        }
                        ViewGroup viewGroup6 = this.c;
                        if (viewGroup6 != null) {
                            viewGroup6.setVisibility(0);
                        }
                        TextView textView6 = this.p;
                        if (textView6 != null) {
                            String strLJJII2 = this.b.LJII;
                            if (strLJJII2 == null) {
                                NewPaidLiveUtils newPaidLiveUtils2 = NewPaidLiveUtils.LIZ;
                                Room roomLIZLLL2 = LIZLLL();
                                if (roomLIZLLL2 != null && roomLIZLLL2.isMergeFirstShow()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                strLJJII2 = newPaidLiveUtils2.LJJII(null, z3, false);
                            }
                            textView6.setText(strLJJII2);
                        }
                        C07W3 c07w3LJFF = LJFF();
                        if (c07w3LJFF != null && c07w3LJFF.LIZ()) {
                            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_GRAP_BUTTON_SHOW, null, null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 6, null);
                            TextView textView7 = this.o;
                            if (textView7 != null) {
                                Context contextLIZIZ = LIZIZ();
                                if (contextLIZIZ != null) {
                                    string = contextLIZIZ.getString(R.string.__res_0x7f11a993);
                                } else {
                                    string = null;
                                }
                                textView7.setText(string);
                            }
                            TextView textView8 = this.p;
                            if (textView8 != null) {
                                NewPaidLiveUtils newPaidLiveUtils3 = NewPaidLiveUtils.LIZ;
                                Room roomLIZLLL3 = LIZLLL();
                                if (roomLIZLLL3 != null && roomLIZLLL3.isMergeFirstShow()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                textView8.setText(newPaidLiveUtils3.LJJIFFI(z2, false));
                            }
                        }
                        logTempMaskShow();
                        ViewGroup viewGroup7 = this.c;
                        if (viewGroup7 != null) {
                            viewGroup7.setVisibility(0);
                        }
                        this.i = true;
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return new PrivilegeCameraPreviewMaskView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return new C07VX((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return new PaidReplayLVideoTheaterMaskView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return new PaidReplayMLVideoMaskView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case 48:
                return new PaidReplayRoomSearchMaskView((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case 49:
                return new PaidCountDownTimerAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case 50:
                return new PaidReplayCountDownTimerAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case 51:
                return new C07VQ((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case 52:
                return new C07NL((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "scope"));
            case 53:
                return new PaidShareTicketAbility((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case 54:
                return new PaidRoomTempWatchCard((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene")) { // from class: X.07OE
                    public final String j;

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard
                    public final String LIZ() {
                        return this.j;
                    }

                    public final IMainVSCameraInfo LJFF() {
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        EpisodeExtraInfo episodeComponentData;
                        List<VSCameraInfo> list;
                        Object next;
                        InterfaceC1162204Zt<Long> cameraId;
                        Long value2;
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext == null || (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) == null || (value = interfaceC1162204ZtLIZIZ.getValue()) == null || (episodeComponentData = value.getEpisodeComponentData()) == null || (list = episodeComponentData.cameraInfos) == null) {
                            return null;
                        }
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                long j = ((VSCameraInfo) next).cameraId;
                                C07OB roomContext2 = this.a.getPaidScopeDataProvider().getRoomContext();
                                if (roomContext2 != null && (cameraId = roomContext2.getCameraId()) != null && (value2 = cameraId.getValue()) != null && j == value2.longValue()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        FlexModelBase flexModelBase = (FlexModelBase) next;
                        if (flexModelBase == null) {
                            return null;
                        }
                        return (IMainVSCameraInfo) flexModelBase.castToOrNull(IMainVSCameraInfo.class);
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard
                    public final Map<String, String> LIZJ() {
                        String strHz0;
                        long j;
                        Long lValueOf;
                        CameraPaidInfo cameraPaidInfo;
                        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
                        CameraPaidInfo cameraPaidInfo2;
                        PaidLiveCamBaseInfo paidLiveCamBaseInfo2;
                        HashMap map = new HashMap();
                        map.putAll(super.LIZJ());
                        map.put("ticket_entrance", "live_machine_go_buy_card");
                        InterfaceC1910507To interfaceC1910507ToLJI = C1915807Vp.LJI(this.a);
                        if (interfaceC1910507ToLJI == null || (strHz0 = interfaceC1910507ToLJI.hz0()) == null) {
                            strHz0 = "";
                        }
                        map.put("ticket_ids", strHz0);
                        IMainVSCameraInfo iMainVSCameraInfoLJFF = LJFF();
                        if (iMainVSCameraInfoLJFF != null && (cameraPaidInfo2 = iMainVSCameraInfoLJFF.getCameraPaidInfo()) != null && (paidLiveCamBaseInfo2 = cameraPaidInfo2.e) != null) {
                            j = paidLiveCamBaseInfo2.c;
                        } else {
                            j = 0;
                        }
                        map.put("select_ticket_id", String.valueOf(j));
                        IMainVSCameraInfo iMainVSCameraInfoLJFF2 = LJFF();
                        if (iMainVSCameraInfoLJFF2 != null && (cameraPaidInfo = iMainVSCameraInfoLJFF2.getCameraPaidInfo()) != null && (paidLiveCamBaseInfo = cameraPaidInfo.e) != null) {
                            lValueOf = Long.valueOf(paidLiveCamBaseInfo.d);
                        } else {
                            lValueOf = null;
                        }
                        map.put("pay_num", String.valueOf(lValueOf));
                        C1704906fE.LJI().LJJ(this.a.getPaidScopeDataProvider().getDataCenter(), map);
                        map.put("enable_opt_live_bill_fmp", String.valueOf(((C1695840u7f) this.i.getValue()).LIZ()));
                        return map;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(attachScene);
                        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PaidCameraWatchCard[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(attachScene.getSceneEnum());
                        sb.append("][");
                        sb.append(attachScene.getPaidSceneViewEntry());
                        sb.append(']');
                        this.j = StringBuilderCache.release(sb);
                    }
                };
            case 55:
                return new PaidRoomTempWatchCard((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case 56:
                return new PaidRoomTempWatchCard((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene")) { // from class: X.07OD
                    public final String j;

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard
                    public final String LIZ() {
                        return this.j;
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard
                    public final Map<String, String> LIZJ() {
                        C2556109tE c2556109tE;
                        String strLIZ;
                        String str;
                        C07U1 c07u1;
                        String strAX0;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        EpisodeExtraInfo episodeExtraInfo;
                        Map<String, C2556109tE> privilegeInfo;
                        HashMap map = new HashMap();
                        map.putAll(super.LIZJ());
                        map.put("ticket_buy_state", "2");
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && (episodeExtraInfo = value.episodeExtra) != null && (privilegeInfo = episodeExtraInfo.getPrivilegeInfo()) != null) {
                            c2556109tE = privilegeInfo.get(String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()));
                        } else {
                            c2556109tE = null;
                        }
                        String str2 = "";
                        if (c2556109tE == null) {
                            strLIZ = "";
                        } else {
                            strLIZ = c2556109tE.LIZ();
                        }
                        map.put("vs_privilege_id", strLIZ);
                        map.put("paid_live_type", String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()));
                        if (this.a.getSceneEnum() == PaidSceneEnum.PAID_PRIVILEGE_CLARITY) {
                            if (VS_PRIVILEGE.INSTANCE.getValue().LIZ()) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            map.put("resolution_free_trial", str);
                            InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZLLL(this.a.getPaidScopeDataProvider().getDataCenter()).Pg(this.a.getSceneEnum());
                            if (interfaceC1910407TnPg != null && (c07u1 = (C07U1) interfaceC1910407TnPg.getAbility(C07U1.class)) != null && (strAX0 = c07u1.AX0()) != null) {
                                str2 = strAX0;
                            }
                            map.put("resolution_info", str2);
                        }
                        return map;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(attachScene);
                        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PrivilegeTempWatchCard[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(attachScene.getSceneEnum());
                        sb.append("][");
                        sb.append(attachScene.getPaidSceneViewEntry());
                        sb.append(']');
                        this.j = StringBuilderCache.release(sb);
                    }
                };
            case 57:
                final IPaidSceneScope iPaidSceneScope7 = (IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene");
                return new PaidRoomTempWatchCard(iPaidSceneScope7) { // from class: X.07OF
                    public final String j;

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard
                    public final String LIZ() {
                        return this.j;
                    }

                    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard
                    public final Map<String, String> LIZJ() {
                        String strLIZ;
                        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
                        Room value;
                        PaidLiveData paidLiveData;
                        Map<String, C2556109tE> privilegeInfo;
                        C2556109tE c2556109tE;
                        HashMap map = new HashMap();
                        map.putAll(super.LIZJ());
                        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && (paidLiveData = value.paidLiveData) != null && (privilegeInfo = paidLiveData.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()))) != null) {
                            strLIZ = c2556109tE.LIZ();
                        } else {
                            strLIZ = "";
                        }
                        map.put("vs_privilege_id", strLIZ);
                        map.put("paid_live_type", String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()));
                        return map;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iPaidSceneScope7);
                        Intrinsics.checkNotNullParameter(iPaidSceneScope7, "attachScene");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SubscribeRoomTempWatchCard[");
                        sb.append(hashCode());
                        sb.append("][");
                        sb.append(iPaidSceneScope7.getSceneEnum());
                        sb.append("][");
                        sb.append(iPaidSceneScope7.getPaidSceneViewEntry());
                        sb.append(']');
                        this.j = StringBuilderCache.release(sb);
                    }
                };
            case 58:
                return new C1893607Nb((IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene"));
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                final IPaidSceneScope iPaidSceneScope8 = (IPaidSceneScope) C17W8.LIZJ(context, IPaidSceneScope.class, "attachScene");
                return new C1893607Nb(iPaidSceneScope8) { // from class: X.07Nc
                    public final String h;

                    @Override // X.C1893607Nb
                    public final String LIZ() {
                        return this.h;
                    }

                    @Override // X.C1893607Nb
                    public final Map<String, String> LJFF() {
                        String strLIZ;
                        IMainEpisode iMainEpisode;
                        Map<Integer, C2556109tE> privilegeInfo;
                        C2556109tE c2556109tE;
                        HashMap map = new HashMap();
                        map.putAll(super.LJFF());
                        Episode episodeInvoke = this.a.getPaidScopeDataProvider().getEpisode().invoke();
                        if (episodeInvoke != null && (iMainEpisode = (IMainEpisode) episodeInvoke.castToOrNull(IMainEpisode.class)) != null && (privilegeInfo = iMainEpisode.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(101)) != null) {
                            strLIZ = c2556109tE.LIZ();
                        } else {
                            strLIZ = "";
                        }
                        map.put("vs_privilege_id", strLIZ);
                        map.put("paid_live_type", "101");
                        return map;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iPaidSceneScope8);
                        Intrinsics.checkNotNullParameter(iPaidSceneScope8, "attachScene");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SubscribeReplayTempWatchCard[");
                        sb.append(hashCode());
                        sb.append(']');
                        this.h = StringBuilderCache.release(sb);
                    }
                };
            case 60:
                return new C07U7((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 61:
                return new C07PK((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case BaseNotice.CREATOR /* 62 */:
                return new C1910307Tm((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return new C07P9((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 64:
                return new C07P5((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 65:
                return new PaidInRoomLiveMessageAbility((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 66:
                return new PaidPlayerListenAbility((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 67:
                return new C1910007Tj((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 68:
                return new C1916007Vr((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 69:
                return new EntBillPreloadAbility((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 70:
                return new PaidOpenSchemaWithDataAbility((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 71:
                return new C07UM((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 72:
                return new PaidCameraScene((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 73:
                return new PaidRoomScene((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 74:
                return new PrivilegeClarityScene((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 75:
                return new PrivilegeMultiCameraScene((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 76:
                return new SubscribeRoomScene((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 77:
                return new PaidReplayCameraScene((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 78:
                return new PaidReplayPrivilegeClarityScene((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 79:
                return new PaidReplayPrivilegeMultiCameraScene((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 80:
                return new PaidReplayRoomScene((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            case 81:
                return new SubscribeReplayScene((IPaidScope) C17W8.LIZJ(context, IPaidScope.class, "scope"));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
