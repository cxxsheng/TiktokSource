package X;

import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.liveinteract.component.MultiComponentManager;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.spatial.SpatialAudioStrategyManager;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget;
import com.bytedance.android.live.liveinteract.utils.CheckLinkIdUtils;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.livesdk.config.link.VideoCameraABUtils;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.utils.BusinessTaskChain;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0C8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C312870C8c extends MultiLinkBaseAnchorLinkWidget<ILinkPlayerInfoBridge> implements C0C9A, InterfaceC645050PBs {
    public final InterfaceC316240CLb q;
    public final InterfaceC639450Ovs r;
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> s;

    /* renamed from: t, reason: collision with root package name */
    public LiveDialog f1438t;
    public C645040PBr u;
    public int v;
    public C0C95 w;
    public InterfaceC313580CAv x;

    @Override // X.InterfaceC645050PBs
    public List<Integer> A() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313260C9p
    public void Da(C12M5<? extends IJoinChannelResult> response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public int Hh() {
        return 16;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJFF() {
    }

    @Override // X.InterfaceC645050PBs
    public int LJI() {
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJII(long j, Exception exc) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // X.InterfaceC645050PBs
    public int LJJJJLI(List<C641740OzZ> list, Map<String, Integer> posMap) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(posMap, "posMap");
        return 0;
    }

    @Override // X.InterfaceC645050PBs
    public int LJLLILLLL() {
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public void Qh(List invitedList, List list) {
        Intrinsics.checkNotNullParameter(invitedList, "invitedList");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // X.InterfaceC645050PBs
    public int V() {
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.C0C8F
    public int getScene() {
        return 8;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    /* renamed from: if, reason: not valid java name */
    public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    public int ji(String str) {
        return -1;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public boolean oi(String str) {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public /* bridge */ /* synthetic */ boolean pi(String str) {
        return false;
    }

    public final InterfaceC316240CLb B3() {
        return this.q;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJJJJ() {
        super.LJJJJ();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313270C9q
    public void LLLLLLLZIL() {
        super.LLLLLLLZIL();
    }

    public final int ai() {
        return this.v;
    }

    public final InterfaceC313580CAv bi() {
        return this.x;
    }

    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> ci() {
        return this.s;
    }

    public final InterfaceC639450Ovs ei() {
        return this.r;
    }

    public final C0C95 gi() {
        return this.w;
    }

    public final C645040PBr hi() {
        return this.u;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public InterfaceC316240CLb th() {
        return this.q;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public LinkUserInfoCenterV2 Ah() {
        return Ch();
    }

    private final C640880OyB ki() {
        IStreamUrlExtra streamUrlExtraSafely = getMRoom().getStreamUrlExtraSafely();
        Intrinsics.checkNotNullExpressionValue(streamUrlExtraSafely, "getStreamUrlExtraSafely(...)");
        if (streamUrlExtraSafely.getAnchorInteractProfile() > 0) {
            C640880OyB c640880OyB = C640880OyB.LJIIJ;
            Intrinsics.checkNotNull(c640880OyB);
            return c640880OyB;
        }
        C640880OyB c640880OyB2 = C640880OyB.LJIIIZ;
        Intrinsics.checkNotNull(c640880OyB2);
        return c640880OyB2;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313270C9q
    public void p4() {
        CheckLinkIdUtils checkLinkIdUtils;
        super.p4();
        C645040PBr c645040PBr = this.u;
        if (c645040PBr != null && (checkLinkIdUtils = c645040PBr.LJ) != null && !checkLinkIdUtils.LIZ.isDisposed()) {
            checkLinkIdUtils.LIZ.dispose();
        }
    }

    private final void li() {
        Lazy<MultiComponentManager> lazy = MultiComponentManager.e;
        MultiComponentManager multiComponentManagerLIZ = C312660C7h.LIZ();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        multiComponentManagerLIZ.LIZIZ(this, context, this.dataCenter, true);
        if (C668970Q5s.LJJJ()) {
            C0C8G c0c8gEh = Eh();
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            c0c8gEh.init(context2);
        }
    }

    private final void qi() {
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dataCenter.get("data_talk_room_admin_allowed_flag", (String) bool)).booleanValue()) {
            Boolean boolLIZ = C0C07.LLJJJIL.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            TalkRoomLogUtils.LLIL("live_chat", boolLIZ.booleanValue());
            this.dataCenter.lambda$put$1("data_talk_room_admin_allowed_flag", bool);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313350C9y
    public void LJJJJZ() {
        C0CBI anchorRtcManager;
        super.LJJJJZ();
        if (C309430Bxq.LJJIJL() && C309430Bxq.LJJI() && C309430Bxq.LJJIFFI() && (anchorRtcManager = getAnchorRtcManager()) != null) {
            anchorRtcManager.LJJLIIIJ("force open video talk anchor mic", true);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI;
        li();
        super.onCreate();
        ILinkMediaManager iLinkMediaManagerDh = Dh();
        if (iLinkMediaManagerDh != null) {
            InterfaceC316240CLb interfaceC316240CLb = this.q;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C312870C8c.class.getSimpleName());
            sb.append(" create with live stream live client");
            iLinkMediaManagerDh.LLJIJIL(interfaceC316240CLb, StringBuilderCache.release(sb));
        }
        Zh();
        C0CBI anchorRtcManager = getAnchorRtcManager();
        if (anchorRtcManager != null && (interfaceC313450CAiLJJIJIIJI = anchorRtcManager.LJJIJIIJI()) != null) {
            interfaceC313450CAiLJJIJIIJI.LJIILJJIL(this);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        C645040PBr c645040PBr;
        CheckLinkIdUtils checkLinkIdUtils;
        super.onDestroy();
        C645040PBr c645040PBr2 = this.u;
        if (c645040PBr2 != null && (checkLinkIdUtils = c645040PBr2.LJ) != null && !checkLinkIdUtils.LIZ.isDisposed()) {
            checkLinkIdUtils.LIZ.dispose();
        }
        if (C0Q6W.LJJZZI() && (c645040PBr = this.u) != null) {
            Config config = c645040PBr.LIZJ;
            if (config instanceof C641020OyP) {
                ((C641020OyP) config).LJJJLL = null;
            }
        }
        C0PB6.LIZ("mixer destroy", null, this);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void i4() {
        Integer numValueOf;
        C0CBI anchorRtcManager;
        C0CL3 c0cl3LJJJJIZL;
        C0CBI anchorRtcManager2;
        C0CL3 c0cl3LJJJJIZL2;
        Client client;
        Client client2;
        super.i4();
        C0CAV c0cavLJ = C309840ByV.LJ();
        Integer numValueOf2 = null;
        if (c0cavLJ != null) {
            numValueOf = Integer.valueOf(c0cavLJ.LJLLILLLL());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            C0CAV c0cavLJ2 = C309840ByV.LJ();
            if (c0cavLJ2 != null) {
                numValueOf2 = Integer.valueOf(c0cavLJ2.LJLLILLLL());
            }
            Intrinsics.checkNotNull(numValueOf2);
            if (C0PP1.LJ(numValueOf2.intValue())) {
                C314710CFe.LIZ("VideoAnchorLinkWidget", "init enableSpatialAudioRender true");
                C0CBI anchorRtcManager3 = getAnchorRtcManager();
                if (anchorRtcManager3 != null && (client2 = anchorRtcManager3.getClient()) != null) {
                    client2.LIZJ(true);
                }
                C0CBI anchorRtcManager4 = getAnchorRtcManager();
                if (anchorRtcManager4 != null && (client = anchorRtcManager4.getClient()) != null) {
                    client.disableRemoteOrientation();
                }
            }
        }
        if (C309430Bxq.LJJJJJ() && (anchorRtcManager2 = getAnchorRtcManager()) != null && (c0cl3LJJJJIZL2 = anchorRtcManager2.LJJJJIZL()) != null) {
            if (C0CL3.LIZJ()) {
                InterfaceC639450Ovs interfaceC639450Ovs = c0cl3LJJJJIZL2.LIZ;
                if (interfaceC639450Ovs != null) {
                    interfaceC639450Ovs.setPublishPlanarRender(true);
                }
            } else {
                LiveCore liveCore = c0cl3LJJJJIZL2.LIZIZ;
                if (liveCore != null) {
                    liveCore.setPublishPlanarRender(true);
                }
            }
        }
        if (C309430Bxq.LJJJJIZL() && (anchorRtcManager = getAnchorRtcManager()) != null && (c0cl3LJJJJIZL = anchorRtcManager.LJJJJIZL()) != null) {
            c0cl3LJJJJIZL.LJI(true);
        }
    }

    public final void si(int i) {
        this.v = i;
    }

    public final void ti(InterfaceC313580CAv interfaceC313580CAv) {
        this.x = interfaceC313580CAv;
    }

    public final void ui(ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter) {
        this.s = iLinkUserInfoCenter;
    }

    public final void vi(C0C95 c0c95) {
        this.w = c0c95;
    }

    public final void wi(C645040PBr c645040PBr) {
        this.u = c645040PBr;
    }

    public String Ef(String str) {
        IBaseUser iBaseUserO = Ah().O(str);
        if (iBaseUserO != null) {
            return iBaseUserO.getIdString();
        }
        return "";
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313260C9p
    public void LJJJJJL(Throwable th) {
        super.LJJJJJL(th);
        if (this.v == 12) {
            e4("stop_normally");
            this.v = 0;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C9V
    public void onPermitSuccess(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        super.onPermitSuccess(uid);
        xi(false);
        C0C95 c0c95 = this.w;
        if (c0c95 != null) {
            c0c95.onPermitSuccess(uid);
        }
    }

    @Override // X.C0C9A
    public void e4(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_video_talk_dot_with_number_show", "");
        }
        BusinessTaskChain.TaskChain taskChainPostTask = BusinessTaskChain.Companion.postTask("on_end_video_talk_click", null);
        if (taskChainPostTask != null) {
            taskChainPostTask.process();
        }
        uh(wh(), reason);
        qi();
    }

    public final void xi(boolean z) {
        if (z) {
            if (this.f1438t == null) {
                LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 2);
                builder.LJFF(R.string.__res_0x7f11a1cd);
                this.f1438t = builder.LIZ();
            }
            LiveDialog liveDialog = this.f1438t;
            if (liveDialog != null && !liveDialog.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialog);
                return;
            }
            return;
        }
        LiveDialog liveDialog2 = this.f1438t;
        if (liveDialog2 == null || !liveDialog2.isShowing()) {
            return;
        }
        liveDialog2.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313290C9s
    public void Ia(IBaseUser user) {
        String strY;
        IBaseUser user2;
        Intrinsics.checkNotNullParameter(user, "user");
        super.Ia(user);
        String idString = user.getIdString();
        IMiddlewareBaseInteractService iMiddlewareBaseInteractService = (IMiddlewareBaseInteractService) ServiceManager.getService(IInteractService.class);
        if (iMiddlewareBaseInteractService != null && iMiddlewareBaseInteractService.isAnonymousUser(idString)) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a1c7));
            return;
        }
        Object[] objArr = new Object[1];
        ILinkPlayerInfoBridge.Companion companion = ILinkPlayerInfoBridge.Companion;
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = Ch();
        String nickName = null;
        if (linkUserInfoCenterV2Ch != null) {
            LinkUserInfoCenterV2 linkUserInfoCenterV2Ch2 = Ch();
            if (linkUserInfoCenterV2Ch2 != null) {
                strY = linkUserInfoCenterV2Ch2.y(idString);
            } else {
                strY = null;
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = linkUserInfoCenterV2Ch.z(idString, strY);
            if (iLinkPlayerInfoBridgeZ != null && (user2 = iLinkPlayerInfoBridgeZ.getUser()) != null) {
                nickName = user2.getNickName();
            }
        }
        objArr[0] = companion.getUserNameWithCut(nickName);
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a207, objArr));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313260C9p
    public void LJJLIL(C12M5<? extends IJoinChannelResult> response) {
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ah;
        Intrinsics.checkNotNullParameter(response, "response");
        super.LJJLIL(response);
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId() != 0) {
            ToastUtil.centerToast(R.string.__res_0x7f119ae5);
            e4("");
            return;
        }
        InterfaceC313400CAd interfaceC313400CAdMw = Eh().mw();
        if (interfaceC313400CAdMw != null) {
            interfaceC313400CAdMw.LJIJJ(new C0CLA() { // from class: X.0CAU
                @Override // X.C0CA4
                public final /* synthetic */ void A2() {
                }

                @Override // X.C0CLA
                public final void A3(ILinkerMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void B() {
                }

                @Override // X.InterfaceC316060CKj
                public final void C2(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC313320C9v
                public final void Fb(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C0CLA
                public final void K9(ILinkMicMessage msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC316280CLf
                public final void L2(Client client, int i, long j, Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void LJJJJ() {
                }

                @Override // X.InterfaceC316050CKi
                public final void LLFII(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C0CLA
                public final void LLIIII(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC299950BiY
                public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                    C299920BiV.LIZ(operateType, baseCheckException);
                }

                @Override // X.InterfaceC299950BiY
                public final void LLLLLLLLL(long j, OperateType operationType) {
                    Intrinsics.checkNotNullParameter(operationType, "operationType");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void LLLLLLLZIL() {
                }

                @Override // X.C0CLA
                public final void LLLZIL(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CLA
                public final void LLZLL(C0CLR error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                }

                @Override // X.InterfaceC316050CKi
                public final void LLZZ(long j, C12M5 response2) {
                    Intrinsics.checkNotNullParameter(response2, "response");
                }

                @Override // X.InterfaceC316350CLm
                public final void T8(int i, int i2, Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                }

                @Override // X.C0CLA
                public final void W2(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CA3
                public final /* synthetic */ void W4() {
                }

                @Override // X.InterfaceC313320C9v
                public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                    Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                    return null;
                }

                @Override // X.InterfaceC316070CKk
                public final void Z1(long j, C12M5 response2) {
                    Intrinsics.checkNotNullParameter(response2, "response");
                }

                @Override // X.InterfaceC316070CKk
                public final void Z6(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316080CKl
                public final void ab(long j, C12M5 response2) {
                    Intrinsics.checkNotNullParameter(response2, "response");
                }

                @Override // X.InterfaceC313320C9v
                public final void cb(long j, InterfaceC316240CLb client) {
                    Intrinsics.checkNotNullParameter(client, "client");
                }

                @Override // X.InterfaceC316060CKj
                public final void e5(long j, C12M5 response2) {
                    Intrinsics.checkNotNullParameter(response2, "response");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void g1(Client client, String str) {
                    C0C93.LIZIZ(client, str);
                }

                @Override // X.InterfaceC316350CLm
                public final /* synthetic */ void ha(int i, int i2, int i3) {
                }

                @Override // X.InterfaceC316040CKh
                public final void ja(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                    C0C93.LIZ(interfaceC316240CLb, str);
                }

                @Override // X.InterfaceC316040CKh
                public final void n7(long j, C12M5 response2) {
                    Intrinsics.checkNotNullParameter(response2, "response");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void o0() {
                }

                @Override // X.InterfaceC316080CKl
                public final void oe(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316290CLg
                public final void p3(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void q0() {
                }

                @Override // X.C0CLA
                public final /* synthetic */ void q9() {
                }

                @Override // X.C0CLA
                public final void u(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC316280CLf
                public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
                }

                @Override // X.InterfaceC316290CLg
                public final void q1(long j, Client client) {
                    Observable<Boolean> observableOnValueChanged;
                    Observable<Boolean> observableObserveOn;
                    InterfaceC918970Zue interfaceC918970Zue;
                    Intrinsics.checkNotNullParameter(client, "client");
                    C0CBI anchorRtcManager = this.a.getAnchorRtcManager();
                    if (anchorRtcManager != null) {
                        anchorRtcManager.LIZJ(C0PP1.LJ(this.a.LJLLILLLL()));
                    }
                    SpatialAudioStrategyManager.LIZIZ.LIZ();
                    C0CBY.c.getClass();
                    C0CBY c0cbyLIZ = C313910CCc.LIZ();
                    Intrinsics.checkNotNull(c0cbyLIZ);
                    this.a.getCompositeDisposable().add(c0cbyLIZ.al1().onValueChanged().subscribe(new AConsumerS94S0100000_6(this.a, 144)));
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa = C309360Bxj.LJI(this.a).Ka();
                    if (interfaceC1162204ZtKa != null && (observableOnValueChanged = interfaceC1162204ZtKa.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(this.a.autoDispose())) != null) {
                        interfaceC918970Zue.LIZJ(new AConsumerS94S0100000_6(this.a, 143), new Consumer() { // from class: X.04Yb
                            @Override // io.reactivex.functions.Consumer
                            public final /* bridge */ /* synthetic */ void accept(Object obj) {
                            }
                        });
                    }
                }
            }, false);
        }
        xi(false);
        if (Intrinsics.areEqual("2", getMRoom().getAnchorABMap().get("audience_linkmic_continue")) && (linkUserInfoCenterV2Ah = Ah()) != null) {
            linkUserInfoCenterV2Ah.onEnterForeground();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.InterfaceC316450CLw
    public void LJL(C641020OyP c641020OyP) {
        Config.InteractMode interactMode;
        String rtmpPushUrl;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        if (c641020OyP == null) {
            return;
        }
        c641020OyP.LIZIZ = C1606010rmm.LIZ;
        c641020OyP.LIZLLL = vh().getRtcInfo();
        c641020OyP.LJJIIZI = 5;
        c641020OyP.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
        c641020OyP.LJI = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getChannel();
        c641020OyP.LJII = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).appId());
        c641020OyP.LJIIIIZZ = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getVersionCode();
        c641020OyP.LJIIIZ = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getUpdateVersionCode());
        if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).isBoe()) {
            c641020OyP.LJJIL = Config.Env.ENV_BOE;
        }
        if (LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV.INSTANCE.getValue().booleanValue()) {
            c641020OyP.LJJIL = Config.Env.ENV_TEST;
        }
        boolean z = false;
        if (C309430Bxq.LJIIL()) {
            Config.MixStreamType mixStreamType = Config.MixStreamType.SERVER_MIX;
            c641020OyP.LJJIJIIJI = mixStreamType;
            if (C0Q6W.LJJIJIL()) {
                boolean zLJJIFFI = C0Q6W.LJJIFFI();
                c641020OyP.LJJIJIL = false;
                if (zLJJIFFI) {
                    mixStreamType = Config.MixStreamType.RTC_CLIENT_MIX;
                }
                c641020OyP.LJJIJIIJI = mixStreamType;
            }
        }
        if (C0Q6W.LLFII()) {
            c641020OyP.LJJLIIIJJI = 1;
        }
        c641020OyP.LJJLIIIJ = C639550Ow2.LIZ();
        if (C309430Bxq.LJJJJIZL()) {
            c641020OyP.LJJIZ = true;
            C0CB7.LJJJJL(true);
        } else {
            C0CB7.LJJJJL(false);
        }
        this.u = new C645040PBr(this, this);
        if (VideoCameraABUtils.isSupportCamera(true, C0C58.LJIIL().LJJIIZ)) {
            interactMode = Config.InteractMode.VIDEO_TALK_CAMERA;
        } else {
            interactMode = Config.InteractMode.VIDEO_TALK;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJI(this).LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && c0c5mLJJIII.LIZ == 12) {
            interactMode = Config.InteractMode.EQUAL_TALK_ROOM;
        }
        c641020OyP.LJJJLL = this.u;
        IBaseStreamUrl streamUrl = getMRoom().getStreamUrl();
        if (streamUrl != null) {
            rtmpPushUrl = streamUrl.getRtmpPushUrl();
        } else {
            rtmpPushUrl = null;
        }
        c641020OyP.LJJJLIIL = rtmpPushUrl;
        c641020OyP.LJJJLZIJ = "#322542";
        c641020OyP.LJIILJJIL = interactMode;
        c641020OyP.LJIIL = Config.ViewType.TEXTURE_VIEW;
        c641020OyP.LJJ = 300;
        c641020OyP.LJIIJJI = Config.Character.ANCHOR;
        Config.Type type = Config.Type.VIDEO;
        c641020OyP.LJIIJ = type;
        c641020OyP.LJJJJZI = V();
        c641020OyP.LJIIJ(ki());
        c641020OyP.LJIIJ = type;
        ReadOnlyProperty readOnlyProperty = C0Q6W.A;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        c641020OyP.LJJIIJZLJL = (int) ((Number) readOnlyProperty.getValue(null, kPropertyArr[258])).longValue();
        c641020OyP.LJJIIZ = ((Boolean) C0Q6W.C.getValue(null, kPropertyArr[260])).booleanValue();
        C645040PBr c645040PBr = this.u;
        if (c645040PBr != null) {
            c645040PBr.LIZJ = c641020OyP;
            c645040PBr.LJ.LIZLLL("rtc_init");
        }
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        if (c641020OyP.LJJIJIIJI == Config.MixStreamType.CLIENT_MIX) {
            z = true;
        }
        c0c58LJIIL.LJJIZ = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJJIL(String str, long j) {
        super.LJJIL(str, j);
        C0PB6.LIZ("user leaved ", String.valueOf(str), this);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313240C9n
    public void ia(IBaseUser user, Throwable th) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.ia(user, th);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313290C9s
    public void Je(IBaseUser user, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        super.Je(user, th);
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a231);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C9V
    public void LJIILIIL(String uid, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        super.LJIILIIL(uid, th);
        xi(false);
        ExceptionUtils.handleException(this.context, th, R.string.__res_0x7f11a232);
        C0C95 c0c95 = this.w;
        if (c0c95 != null) {
            c0c95.LIZ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LLILIL(long j, Exception exc) {
        CheckLinkIdUtils checkLinkIdUtils;
        super.LLILIL(j, exc);
        C645040PBr c645040PBr = this.u;
        if (c645040PBr != null && (checkLinkIdUtils = c645040PBr.LJ) != null && !checkLinkIdUtils.LIZ.isDisposed()) {
            checkLinkIdUtils.LIZ.dispose();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313240C9n
    public void N(IBaseUser user, List<? extends INoticeInfo> list) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.N(user, list);
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = Ch();
        if (linkUserInfoCenterV2Ch != null) {
            String uid = user.getIdString();
            Intrinsics.checkNotNullParameter(uid, "uid");
            if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(uid)) {
                ((HashMap) linkUserInfoCenterV2Ch.r).put(uid, Long.valueOf(SystemClock.elapsedRealtime()));
            }
        }
    }

    public void yi(String toUserId, String toSecUid) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toSecUid, "toSecUid");
        IBaseUser iBaseUser = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        iBaseUser.setIdString(toUserId);
        iBaseUser.setSecUid(toSecUid);
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJFF(iBaseUser, "anchor_stop_normal");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C312870C8c(InterfaceC316240CLb videoClientFactory, InterfaceC639450Ovs mLiveStream, C0C9E dataHolder) {
        super(dataHolder);
        Intrinsics.checkNotNullParameter(videoClientFactory, "videoClientFactory");
        Intrinsics.checkNotNullParameter(mLiveStream, "mLiveStream");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.q = videoClientFactory;
        this.r = mLiveStream;
    }
}
