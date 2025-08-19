package com.bytedance.android.live.liveinteract.plantform.widgt;

import X.C04NE;
import X.C04OI;
import X.C05H2;
import X.C07P4;
import X.C0C3Q;
import X.C0C58;
import X.C0C6Z;
import X.C0C77;
import X.C0C7H;
import X.C0C8D;
import X.C0C8O;
import X.C0C8Q;
import X.C0C8S;
import X.C0C9D;
import X.C0C9E;
import X.C0CAJ;
import X.C0CAO;
import X.C0CAZ;
import X.C0CB7;
import X.C0CBI;
import X.C0CF8;
import X.C0CHK;
import X.C0CHL;
import X.C0CHZ;
import X.C0CJA;
import X.C0CJY;
import X.C0CKR;
import X.C0CKT;
import X.C0CL8;
import X.C0CLP;
import X.C0CP7;
import X.C0CP9;
import X.C0PAR;
import X.C0PO3;
import X.C0Q6W;
import X.C12M5;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C1EPS;
import X.C1GK3;
import X.C1GK9;
import X.C1GKM;
import X.C1I65;
import X.C1I66;
import X.C21248617yr;
import X.C299980Bib;
import X.C299990Bic;
import X.C300370BjE;
import X.C304610Bq4;
import X.C307250BuK;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309480Bxv;
import X.C309850ByW;
import X.C315190CHa;
import X.C315550CIk;
import X.C315560CIl;
import X.C315690CIy;
import X.C641020OyP;
import X.C665950PxW;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702506eq;
import X.InterfaceC267380ATd;
import X.InterfaceC270600AcJ;
import X.InterfaceC315330CHo;
import X.InterfaceC315710CJa;
import X.InterfaceC316240CLb;
import X.InterfaceC316460CLx;
import X.InterfaceC639450Ovs;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.plantform.GuestRtcLinkerContext;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.core.RtcManager;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWave;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLowBalanceForPaidLinkmicContent;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public abstract class BaseGuestLinkWidget<T extends ILinkUserInfo> extends C0C8D implements C0C9D, C0CL8, InterfaceC316460CLx, C0C3Q {
    public C0C9E a;
    public IRoom b;
    public GuestLinkManager c;
    public InterfaceC316240CLb d;
    public RtcManager e;
    public C0CHZ f;
    public C0CHK g;
    public C0CHL h;
    public boolean i;
    public String j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f5940m;
    public String n;
    public long o;
    public long p;
    public String q;
    public C1EPS r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f5941t;
    public ILinkerBattleConnectContent u;
    public final Lazy v;
    public boolean w;

    public static void uh(InterfaceC639450Ovs interfaceC639450Ovs, String str) {
        if (HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
            interfaceC639450Ovs.LJJJJL(str);
            return;
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.LJJJJL(str);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(-1017876715);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.LJJJJL(str);
    }

    public void B0(IApplyResult applyResult, int i, int i2) {
        Intrinsics.checkNotNullParameter(applyResult, "applyResult");
    }

    public void B7(ILinkMicGuideMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public /* bridge */ /* synthetic */ void C7() {
    }

    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    public void Ea() {
    }

    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // X.C0CL8
    public void LJIIIIZZ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CL8
    public void LJIILLIIL(long j) {
    }

    @Override // X.C0CL8
    public void LJJ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CL8
    public void LJJIFFI(String str, TextureView textureView, int i, int i2) {
    }

    @Override // X.C0CL8
    public void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) {
    }

    @Override // X.C0CL8
    public void LJJIZ(String str, int i, int i2) {
    }

    @Override // X.C0CL8
    public void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
    }

    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // X.C0C9F
    public void LJJJJJ(Throwable th) {
    }

    @Override // X.C0C9F
    public void LJJJJZ() {
    }

    public abstract void LJL(C641020OyP c641020OyP);

    public void LJLIIL(String reqFrom, Throwable th) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
    }

    public abstract /* synthetic */ void LLIIJLIL(ILinkerMessageBridge iLinkerMessageBridge);

    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    public abstract /* synthetic */ void LLJJJJLIIL(ILinkSettingNotifyMessage iLinkSettingNotifyMessage);

    public void LLJL(Throwable th) {
    }

    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    public void LLLIIIIL(String reqFrom, boolean z) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
    }

    @Override // X.C0CL8
    public void LLLILZJ(String str) {
    }

    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    public abstract int Nh();

    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    public abstract /* synthetic */ void U6(ILinkerMessageBridge iLinkerMessageBridge);

    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public abstract ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserCenter();

    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo6if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CL8
    public void onPushStreamQuality(long j, long j2) {
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC316460CLx
    public void t8() {
    }

    public abstract InterfaceC316240CLb vh(String str, boolean z);

    public abstract int zh();

    public C0C9E Ah() {
        return this.a;
    }

    public final String Bh() {
        return this.j;
    }

    public final String Ch() {
        return this.n;
    }

    public final String Dh() {
        return this.f5940m;
    }

    public final GuestLinkManager Fh() {
        return this.c;
    }

    public final long Hh() {
        return this.k;
    }

    public final ILinkerBattleConnectContent Kh() {
        return this.u;
    }

    @Override // X.C0C3Q
    public C0CBI LLZ() {
        return this.e;
    }

    public final InterfaceC316240CLb Lh() {
        return this.d;
    }

    public final RtcManager Mh() {
        return this.e;
    }

    public final boolean Xh() {
        return this.l;
    }

    public final boolean Yh() {
        return this.i;
    }

    @Override // X.C0C3Q
    public InterfaceC316240CLb getLiveVideoClientFactory() {
        return this.d;
    }

    public final C1EPS xh() {
        return this.r;
    }

    public final SurfaceView Qh() {
        return Oh();
    }

    public final boolean ci() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        super.onPause();
        this.s = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        super.onResume();
        this.s = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onStart() {
        super.onStart();
        Ig();
    }

    private final SurfaceView Oh() {
        return (SurfaceView) this.v.getValue();
    }

    public final C0CHL Eh() {
        C0CHL c0chl = this.h;
        if (c0chl != null) {
            return c0chl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkCrossRoomGameDataMergeCenter");
        return null;
    }

    public final C0CHK Ih() {
        C0CHK c0chk = this.g;
        if (c0chk != null) {
            return c0chk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkRoomFightDataMergeCenter");
        return null;
    }

    public final C0CHZ Jh() {
        C0CHZ c0chz = this.f;
        if (c0chz != null) {
            return c0chz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkUserDataMergeCenter");
        return null;
    }

    public final IRoom getRoom() {
        IRoom iRoom = this.b;
        if (iRoom != null) {
            return iRoom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("room");
        return null;
    }

    public final boolean Ai() {
        return ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIJI();
    }

    public void LJJJJ() throws JSONException {
        GuestLinkManager guestLinkManager;
        if (!Ai() && !Wh() && (guestLinkManager = this.c) != null) {
            guestLinkManager.LJFF(this.f5940m);
        }
        this.d = null;
        this.k = 0L;
    }

    public final String Rh() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    public final boolean Wh() {
        C04NE interactFloatWindowService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) == null || !((C0CAZ) interactFloatWindowService).LIZ()) {
            return false;
        }
        return true;
    }

    public void bi() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(4));
        }
        C0C7H.LJIIJ().LJIILL(0);
    }

    public void LJFF() {
        C05H2.LIZ = false;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
        }
        C0C7H.LJIIJ().LJIILL(2);
        GuestLinkManager guestLinkManager = this.c;
        if (guestLinkManager != null) {
            guestLinkManager.LJI(this.j);
        }
    }

    private final void ai() throws JSONException {
        RtcManager rtcManager;
        if (C668970Q5s.LJII() && (rtcManager = this.e) != null && rtcManager.o) {
            ALogger.d("ttlive_multi_advance_link", "reset advance link");
            Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reset_trace", Log.getStackTraceString(new Throwable()));
            C0CKT.LJIJJ(LinkMonitorData.ResetAdvanceLink, jSONObject, 0, null, false, 28);
            RtcManager rtcManager2 = this.e;
            if (rtcManager2 != null) {
                if (C668970Q5s.LJII()) {
                    rtcManager2.o = false;
                } else {
                    rtcManager2.o = false;
                }
            }
            RtcManager rtcManager3 = this.e;
            if (rtcManager3 != null) {
                rtcManager3.LJLILLLLZI();
            }
            InterfaceC316240CLb interfaceC316240CLb = this.d;
            if (interfaceC316240CLb != null) {
                interfaceC316240CLb.release();
            }
            this.d = null;
        }
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        if (C0Q6W.LJLJJI().LJIIL()) {
            getLinkUserCenter().I();
        } else {
            getLinkUserCenter().detach();
        }
        if (!Ai() && !Wh()) {
            RtcManager rtcManager = this.e;
            if (rtcManager != null) {
                rtcManager.onDestroy();
            }
            this.e = null;
            this.f5941t.dispose();
        }
        GuestLinkManager guestLinkManager = this.c;
        if (guestLinkManager != null) {
            guestLinkManager.LIZJ();
        }
        super.onDestroy();
        C1EPS c1eps = this.r;
        if (c1eps != null) {
            c1eps.LIZJ();
        }
        Jh().LJIL();
        Ih().LJIJJLI();
        Eh().LJIJJLI();
    }

    private final void Ig() {
        if (this.w) {
            return;
        }
        this.w = true;
        Jh().LJJI();
        Jh().LJIJJ(new C307250BuK());
        Jh().LJIJJ(new C315190CHa());
        Jh().LJIJJ(new C315690CIy());
        Jh().LJIJJ(new C309480Bxv());
        C0CHZ c0chzJh = Jh();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        c0chzJh.LJIJJ(new C309850ByW(16, dataCenter));
        Jh().LJIJJLI(new C0CAO());
        Jh().LJIJJLI(new C0CJA(getLinkUserCenter()));
        Jh().LJIJJLI(new C315560CIl());
        Jh().LJIJJLI(new C0PO3());
        C0CHZ c0chzJh2 = Jh();
        C0CBI c0cbiLLZ = LLZ();
        Intrinsics.checkNotNull(c0cbiLLZ);
        c0chzJh2.LJIJJLI(new PaidLinkMicPlayModeHandler(this, c0cbiLLZ, getLinkUserCenter(), this.dataCenter));
        C0CHZ c0chzJh3 = Jh();
        C0CBI c0cbiLLZ2 = LLZ();
        Intrinsics.checkNotNull(c0cbiLLZ2);
        c0chzJh3.LJIJJLI(new C315550CIk(c0cbiLLZ2));
        Ih().LJIJJ();
        Eh().LJIJJ();
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        IRoom value;
        Boolean boolLJJJJLI;
        RtcManager rtcManager;
        InterfaceC316240CLb interfaceC316240CLb;
        LiveCore liveCore;
        InterfaceC316240CLb interfaceC316240CLb2;
        InterfaceC316240CLb interfaceC316240CLb3;
        LiveCore liveCore2;
        super.onCreate();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class)) != null) {
            Object obj = this.dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
            Intrinsics.checkNotNull(obj);
            value = (IRoom) obj;
        } else {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
            if (room == null || (value = room.getValue()) == null) {
                value = (IRoom) C21248617yr.LIZLLL(IRoom.class);
            }
        }
        xi(value);
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        this.c = new GuestLinkManager(dataCenter2, Ah());
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IMultiPkAudienceLinkOutService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IMultiPkAudienceLinkOutService iMultiPkAudienceLinkOutService = (IMultiPkAudienceLinkOutService) iServiceLJIIJ;
        boolean zIsRtcEngineOn = iMultiPkAudienceLinkOutService.isRtcEngineOn();
        this.e = new RtcManager(getRoom(), Ah(), this, false);
        if (zIsRtcEngineOn) {
            Object liveVideoClientFactory = iMultiPkAudienceLinkOutService.getLiveVideoClientFactory();
            if (liveVideoClientFactory instanceof InterfaceC316240CLb) {
                interfaceC316240CLb2 = (InterfaceC316240CLb) liveVideoClientFactory;
            } else {
                interfaceC316240CLb2 = null;
            }
            this.d = interfaceC316240CLb2;
            C0CLP c0clpCreateRtcData = iMultiPkAudienceLinkOutService.createRtcData();
            if (c0clpCreateRtcData != null) {
                c0clpCreateRtcData.LJFF = this.d;
                RtcManager rtcManager2 = this.e;
                if (rtcManager2 != null) {
                    rtcManager2.LJJI(c0clpCreateRtcData, null);
                }
            }
            if (C309430Bxq.LJJJJIZL() && (interfaceC316240CLb3 = this.d) != null && (liveCore2 = interfaceC316240CLb3.getLiveCore()) != null) {
                liveCore2.setDisplay(Oh());
            }
            RtcManager rtcManager3 = this.e;
            if (rtcManager3 != null) {
                C0C9E c0c9eAh = Ah();
                Intrinsics.checkNotNullParameter(c0c9eAh, "<set-?>");
                rtcManager3.b = c0c9eAh;
            }
            RtcManager rtcManager4 = this.e;
            if (rtcManager4 != null) {
                rtcManager4.g = this;
            }
            RtcManager rtcManager5 = this.e;
            if (rtcManager5 != null) {
                rtcManager5.LJLIIL(this.d);
            }
            C0C7H.LJIIJ().LJIILL(2);
        } else {
            String str = LinkmicOnlineFloatWindowManager.W;
            if (C04OI.LIZ().LLI() != null) {
                this.d = C04OI.LIZ().LLI();
                C0CLP c0clpLLJJIII = C04OI.LIZ().LLJJIII();
                if (c0clpLLJJIII != null) {
                    c0clpLLJJIII.LJFF = this.d;
                    RtcManager rtcManager6 = this.e;
                    if (rtcManager6 != null) {
                        rtcManager6.LJJI(c0clpLLJJIII, null);
                    }
                    C04OI.LIZ().LLLZZ(null);
                }
                if (C309430Bxq.LJJJJIZL() && (interfaceC316240CLb = this.d) != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null) {
                    liveCore.setDisplay(Oh());
                }
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJJLI = C309360Bxj.LJI(this).LJIJJLI();
                if (interfaceC1162204ZtLJIJJLI != null) {
                    interfaceC1162204ZtLJIJJLI.setValue(Boolean.TRUE);
                }
                C04OI.LIZ().LLLLLLLLLL(null);
                C0C9E c0c9eLJLLILLLL = C04OI.LIZ().LJLLILLLL();
                if (c0c9eLJLLILLLL != null && (rtcManager = this.e) != null) {
                    rtcManager.b = c0c9eLJLLILLLL;
                }
                RtcManager rtcManager7 = this.e;
                if (rtcManager7 != null) {
                    rtcManager7.g = this;
                }
                RtcManager rtcManager8 = this.e;
                if (rtcManager8 != null) {
                    rtcManager8.LJLIIL(this.d);
                }
                C0C7H.LJIIJ().LJIILL(2);
                C0CBI c0cbiLLIFFJFJJ = C04OI.LIZ().LLIFFJFJJ();
                if (c0cbiLLIFFJFJJ != null && (boolLJJJJLI = c0cbiLLIFFJFJJ.LJJJJLI()) != null) {
                    this.dataCenter.lambda$put$1("data_self_is_silenced", Boolean.valueOf(boolLJJJJLI.booleanValue()));
                }
            } else if (!C0C7H.LJIIJ().LJIILJJIL()) {
                C0C7H.LJIIJ().LJIILL(0);
            }
        }
        if (!C0Q6W.LJLJJI().LJIIL()) {
            getLinkUserCenter().LIZIZ();
        }
        GuestLinkManager guestLinkManager = this.c;
        if (guestLinkManager != null) {
            IMessageManager iMessageManager = guestLinkManager.c;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.LINK_MIC.getKey(), guestLinkManager);
            }
            IMessageManager iMessageManager2 = guestLinkManager.c;
            if (iMessageManager2 != null) {
                iMessageManager2.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getKey(), guestLinkManager);
            }
            IMessageManager iMessageManager3 = guestLinkManager.c;
            if (iMessageManager3 != null) {
                iMessageManager3.addMessageListener(MessageType.LINKER.getKey(), guestLinkManager);
            }
            IMessageManager iMessageManager4 = guestLinkManager.c;
            if (iMessageManager4 != null) {
                iMessageManager4.addMessageListener(MessageType.LINK_SETTING_NOTIFY_MESSAGE.getKey(), guestLinkManager);
            }
            IMessageManager iMessageManager5 = guestLinkManager.c;
            if (iMessageManager5 != null) {
                iMessageManager5.addMessageListener(MessageType.CONTROL.getKey(), guestLinkManager);
            }
        }
        GuestLinkManager guestLinkManager2 = this.c;
        if (guestLinkManager2 != null) {
            guestLinkManager2.e.add(this);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.r = new C1EPS(context, interfaceC1591810rPsLJIIJJI, this.e, this);
        Pair pairLIZ = C183P.LIZ(BaseGuestLinkWidget$onCreate$pair$1.INSTANCE);
        GuestRtcLinkerContext guestRtcLinkerContext = (GuestRtcLinkerContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) guestRtcLinkerContext.b.LIZ(guestRtcLinkerContext, GuestRtcLinkerContext.c[0])).LIZLLL(this);
        C183Q.LIZ("guest_rtc_linker_service", (C1627510sLS) pairLIZ.getFirst());
        this.f5941t.add((Disposable) pairLIZ.getSecond());
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter = getLinkUserCenter();
        RtcManager rtcManager9 = this.e;
        Intrinsics.checkNotNull(rtcManager9);
        Vh(linkUserCenter, rtcManager9);
    }

    public void LJLIL(Throwable th) throws JSONException {
        ai();
    }

    public void LJLJI(Throwable th) {
        bi();
    }

    public final void gi(C1EPS c1eps) {
        this.r = c1eps;
    }

    public final void pi(GuestLinkManager guestLinkManager) {
        this.c = guestLinkManager;
    }

    public final void qi(long j) {
        this.k = j;
    }

    public final void ui(ILinkerBattleConnectContent iLinkerBattleConnectContent) {
        this.u = iLinkerBattleConnectContent;
    }

    public final void vi(InterfaceC316240CLb interfaceC316240CLb) {
        this.d = interfaceC316240CLb;
    }

    public final void wi(boolean z) {
        this.l = z;
    }

    public final void yi(RtcManager rtcManager) {
        this.e = rtcManager;
    }

    public final void zi(boolean z) {
        this.i = z;
    }

    public void LJLIIIL(ILinkerMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public void LLLLLJIL(ILeaveChannelResponse iLeaveChannelResponse) {
        this.k = 0L;
        bi();
    }

    public final void Uh(String str) {
        Sh(str, true, true);
    }

    public void hi(C0C9E c0c9e) {
        Intrinsics.checkNotNullParameter(c0c9e, "<set-?>");
        this.a = c0c9e;
    }

    public final void ji(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.j = str;
    }

    public final void ki(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.n = str;
    }

    public final void li(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f5940m = str;
    }

    public final void oi(C0CHL c0chl) {
        Intrinsics.checkNotNullParameter(c0chl, "<set-?>");
        this.h = c0chl;
    }

    public final void si(C0CHK c0chk) {
        Intrinsics.checkNotNullParameter(c0chk, "<set-?>");
        this.g = c0chk;
    }

    public final void ti(C0CHZ c0chz) {
        Intrinsics.checkNotNullParameter(c0chz, "<set-?>");
        this.f = c0chz;
    }

    public final void xi(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<set-?>");
        this.b = iRoom;
    }

    @Override // X.C0CL8
    public void onUserJoined(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C0C6Z.LIZ("onUserJoined");
    }

    public void C(ILinkerMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C0CF8.LJIJJ("server_sys_kickout", new HashMap(), Ah(), true);
        this.f5940m = "sys_kick_out";
        gd("sys_kick_out");
    }

    public BaseGuestLinkWidget(C0C9E dataHolder) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.a = dataHolder;
        this.j = "";
        this.f5940m = "leave_normally";
        this.n = "";
        this.q = "";
        this.f5941t = new CompositeDisposable();
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6((BaseGuestLinkWidget) this, 112));
    }

    public void LJJJJJL(Throwable th) throws JSONException {
        String message;
        if (!(th instanceof ApiServerException) && C0Q6W.LJLLJ()) {
            this.f5940m = "join_channel_fail";
            gd("join_channel_fail");
        }
        ai();
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        C0C6Z.LIZIZ("join channel failed", message);
        C0CF8.LJJI("join_fail", th);
    }

    public void LLJJJ(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (((int) message.getType()) == 3 && !TextUtils.isEmpty(message.getPrompts())) {
            String prompts = message.getPrompts();
            if (prompts == null) {
                prompts = "";
            }
            this.n = prompts;
        }
        this.f5940m = "kick_out";
        gd("kick_out");
    }

    public void gd(String reqFrom) {
        C0C8Q c0c8q;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        RtcManager rtcManager = this.e;
        if (rtcManager != null && rtcManager.p) {
            this.f5940m = reqFrom;
            if (rtcManager != null) {
                rtcManager.LJLILLLLZI();
            }
            C1EPS c1eps = this.r;
            if (c1eps != null) {
                c1eps.LIZJ();
            }
        } else {
            GuestLinkManager guestLinkManager = this.c;
            if (guestLinkManager != null) {
                guestLinkManager.LJFF(reqFrom);
            }
        }
        InterfaceC316240CLb interfaceC316240CLb = this.d;
        if ((interfaceC316240CLb instanceof C0C8Q) && (c0c8q = (C0C8Q) interfaceC316240CLb) != null) {
            c0c8q.release();
        }
    }

    @Override // X.C0CL8
    public void onFirstRemoteAudioFrame(String str) {
        C1EPS c1eps = this.r;
        if (c1eps != null) {
            c1eps.LIZIZ();
        }
        if (TextUtils.equals(str, Ah().LIZ()) && this.p > 0) {
            C0CKR.LJJIII(getScene(), System.currentTimeMillis() - this.p, this.q);
            this.p = 0L;
            this.q = "";
        }
    }

    @Override // X.C0C9D
    public void x9(ILinkerMessageBridge message) {
        String toast;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMLowBalanceForPaidLinkContent() != null) {
            long messageId = message.getMessageId();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("msg_id", Long.valueOf(messageId));
            C0CB7.LJLJJL("low_balance_for_paid_link", linkedHashMap);
            GuestLinkManager guestLinkManager = this.c;
            if (guestLinkManager != null) {
                guestLinkManager.LIZIZ(null, true, "low_balance_for_paid_link");
            }
            ILinkerLowBalanceForPaidLinkmicContent mLowBalanceForPaidLinkContent = message.getMLowBalanceForPaidLinkContent();
            if (mLowBalanceForPaidLinkContent != null) {
                toast = mLowBalanceForPaidLinkContent.getToast();
            } else {
                toast = null;
            }
            ToastUtil.centerToast(toast);
        }
    }

    public void q3(ILinkMicMessageBridge message) {
        String rtcExtInfo;
        Intrinsics.checkNotNullParameter(message, "message");
        if (C668970Q5s.LJII()) {
            ALogger.i("ttlive_multi_advance_link", "received invite msg");
            ILinkmicMediaInfoBridge guestLinkMicInfo = message.getGuestLinkMicInfo();
            String liveCoreExtInfo = null;
            if (guestLinkMicInfo != null) {
                rtcExtInfo = guestLinkMicInfo.getRtcExtInfo();
            } else {
                rtcExtInfo = null;
            }
            ILinkmicMediaInfoBridge guestLinkMicInfo2 = message.getGuestLinkMicInfo();
            if (guestLinkMicInfo2 != null) {
                liveCoreExtInfo = guestLinkMicInfo2.getLiveCoreExtInfo();
            }
            if (rtcExtInfo != null && (!StringsKt__StringsKt.isBlank(rtcExtInfo)) && liveCoreExtInfo != null && (!StringsKt__StringsKt.isBlank(liveCoreExtInfo))) {
                C0C58.LJIIL().LJIIJ = rtcExtInfo;
                C0C58.LJIIL().LJIIL = liveCoreExtInfo;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid link mic info ");
                sb.append(message.getGuestLinkMicInfo());
                ALogger.e("ttlive_multi_advance_link", StringBuilderCache.release(sb));
            }
        }
    }

    public void q2(ILinkMicMessageBridge message) {
        boolean z;
        String rtcExtInfo;
        InterfaceC267380ATd adventureService;
        Intrinsics.checkNotNullParameter(message, "message");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (adventureService = iInteractService.getAdventureService()) != null && ((C300370BjE) adventureService).LIZIZ(true)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ALogger.i("ttlive_multi_advance_link", "onReceivePermit return, cause: AdventureLinkService.interceptMultiLink");
            return;
        }
        C299980Bib.d.getClass();
        if (C299990Bic.LIZLLL(true)) {
            ALogger.i("ttlive_multi_advance_link", "onReceivePermit return, cause: GuestLinkContext.interceptMultiLink");
        }
        this.o = message.getBaseMessage().getCreateTime();
        this.p = message.getBaseMessage().getCreateTime();
        this.q = "apply";
        GuestLinkManager guestLinkManager = this.c;
        if (guestLinkManager != null) {
            guestLinkManager.LJ();
        }
        if (C668970Q5s.LJII() && C309430Bxq.LJ() != 4) {
            ALogger.i("ttlive_multi_advance_link", "received permit msg");
            ILinkmicMediaInfoBridge guestLinkMicInfo = message.getGuestLinkMicInfo();
            String liveCoreExtInfo = null;
            if (guestLinkMicInfo != null) {
                rtcExtInfo = guestLinkMicInfo.getRtcExtInfo();
            } else {
                rtcExtInfo = null;
            }
            ILinkmicMediaInfoBridge guestLinkMicInfo2 = message.getGuestLinkMicInfo();
            if (guestLinkMicInfo2 != null) {
                liveCoreExtInfo = guestLinkMicInfo2.getLiveCoreExtInfo();
            }
            if (rtcExtInfo != null && (!StringsKt__StringsKt.isBlank(rtcExtInfo)) && liveCoreExtInfo != null && (!StringsKt__StringsKt.isBlank(liveCoreExtInfo))) {
                C0C58.LJIIL().LJIIJ = rtcExtInfo;
                C0C58.LJIIL().LJIIL = liveCoreExtInfo;
                ALogger.i("ttlive_multi_advance_link", "advance link on apply");
                Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
                C0CKT.LJIJJ(LinkMonitorData.AdvanceStartOnApply, new JSONObject(), 0, null, false, 28);
                Uh(liveCoreExtInfo);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid link mic info ");
            sb.append(message.getGuestLinkMicInfo());
            ALogger.e("ttlive_multi_advance_link", StringBuilderCache.release(sb));
        }
    }

    public void LJJLIL(C12M5<IJoinChannelResultBridge> response) throws JSONException {
        String token;
        long payCount;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        List<IAnchorLinkUserBridge> linkedUsers;
        String idString;
        Intrinsics.checkNotNullParameter(response, "response");
        C1EPS c1eps = this.r;
        if (c1eps != null) {
            c1eps.LIZLLL();
        }
        String liveCoreSettings = null;
        if (!((Boolean) C0Q6W.f0.getValue(null, C0Q6W.LIZ[289])).booleanValue()) {
            C0C7H.LJIIJ().LJIILL(2);
        }
        IJoinChannelResultBridge iJoinChannelResultBridge = response.LIZJ;
        if (iJoinChannelResultBridge != null && (linkedUsers = iJoinChannelResultBridge.getLinkedUsers()) != null) {
            for (IAnchorLinkUserBridge iAnchorLinkUserBridge : linkedUsers) {
                IBaseUser user = iAnchorLinkUserBridge.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                String strLJJJJZI = C309430Bxq.LJJJJZI();
                strLJJJJZI.toString();
                if (Intrinsics.areEqual(idString, strLJJJJZI) && iAnchorLinkUserBridge.getSilenceStatus() == 1) {
                    C0C58.LJIIL().LJJIIJ = true;
                }
            }
        }
        C0C58.LJIIL().LJJIIJZLJL = this.s;
        C0C8S.LIZ(Ah().getScene(), this.context);
        IJoinChannelResultBridge iJoinChannelResultBridge2 = response.LIZJ;
        if (iJoinChannelResultBridge2 != null && iJoinChannelResultBridge2.getLinkedUsers() != null && C0Q6W.LJIILJJIL().LJI) {
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter = getLinkUserCenter();
            if ((linkUserCenter instanceof LinkUserInfoCenterV2) && (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserCenter) != null) {
                IJoinChannelResultBridge iJoinChannelResultBridge3 = response.LIZJ;
                Intrinsics.checkNotNull(iJoinChannelResultBridge3, "null cannot be cast to non-null type com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge");
                linkUserInfoCenterV2.LJIL(iJoinChannelResultBridge3);
            }
        }
        boolean paidLinkmic = false;
        if (C668970Q5s.LJII()) {
            ALogger.i("ttlive_multi_advance_link", "server join channel success");
            RtcManager rtcManager = this.e;
            if (rtcManager != null && rtcManager.o) {
                InteractLinkFullLinkMonitor.LJJIFFI();
                RtcManager rtcManager2 = this.e;
                if (rtcManager2 != null && rtcManager2.p) {
                    rtcManager2.LJLI();
                } else {
                    ALogger.w("ttlive_multi_advance_link", "wait rtc to finish join");
                }
            } else {
                ALogger.e("ttlive_multi_advance_link", "fallback to normal start");
                IJoinChannelResult iJoinChannelResult = (IJoinChannelResult) response.LIZJ.castToOrNull(IJoinChannelResult.class);
                if (iJoinChannelResult != null) {
                    liveCoreSettings = iJoinChannelResult.getLiveCoreSettings();
                }
                Th(this, liveCoreSettings, false, true, 2, null);
            }
        } else {
            ALogger.i("ttlive_multi_advance_link", "normal start");
            IJoinChannelResult iJoinChannelResult2 = (IJoinChannelResult) response.LIZJ.castToOrNull(IJoinChannelResult.class);
            if (iJoinChannelResult2 != null) {
                liveCoreSettings = iJoinChannelResult2.getLiveCoreSettings();
            }
            Th(this, liveCoreSettings, false, true, 2, null);
        }
        IJoinChannelResultBridge iJoinChannelResultBridge4 = response.LIZJ;
        if (iJoinChannelResultBridge4 == null || (token = iJoinChannelResultBridge4.getToken()) == null) {
            token = "";
        }
        this.j = token;
        IJoinChannelResult iJoinChannelResult3 = (IJoinChannelResult) response.LIZJ.castToOrNull(IJoinChannelResult.class);
        if (iJoinChannelResult3 != null) {
            payCount = iJoinChannelResult3.getPayCount();
        } else {
            payCount = 0;
        }
        this.k = payCount;
        IJoinChannelResult iJoinChannelResult4 = (IJoinChannelResult) response.LIZJ.castToOrNull(IJoinChannelResult.class);
        if (iJoinChannelResult4 != null) {
            paidLinkmic = iJoinChannelResult4.getPaidLinkmic();
        }
        this.l = paidLinkmic;
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(7);
        Single<C12M5<ILinkmicAudienceSettingResponse>> audienceSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).getAudienceSettings(jSONArray.toString(), getRoom().getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC1419010mvA) audienceSettings.compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(97), 141), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(98), 141));
        ((InterfaceC918970Zue) ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).fetchInteractEntrances(getRoom().getId()).compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 305), 141), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(99), 141));
    }

    public void Ci(int i, C0C77 c0c77) {
        if (c0c77 != null) {
            c0c77.onConfirm();
        }
    }

    public void LJJIL(String str, long j) {
        getLinkUserCenter().M(str);
    }

    private final InterfaceC316240CLb ei(String str, boolean z) {
        if (this.d == null) {
            this.d = vh(str, z);
        }
        return this.d;
    }

    public void LJII(long j, Exception exc) throws JSONException {
        C05H2.LIZ = false;
        GuestLinkManager guestLinkManager = this.c;
        if (guestLinkManager != null) {
            guestLinkManager.LJFF("leave_on_rtc_error");
        }
    }

    public void LJJI(long j, Exception exc) {
        RtcManager rtcManager = this.e;
        if (rtcManager != null) {
            rtcManager.LJLILLLLZI();
        }
        C1EPS c1eps = this.r;
        if (c1eps != null) {
            c1eps.LIZJ();
        }
    }

    @Override // X.C0CL8
    public void LLILIL(long j, Exception exc) throws JSONException {
        GuestLinkManager guestLinkManager = this.c;
        if (guestLinkManager != null) {
            guestLinkManager.LJFF("leave_on_rtc_error");
        }
    }

    private final void Vh(ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter, InterfaceC315330CHo interfaceC315330CHo) {
        C0CAJ c0caj = new C0CAJ();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        ti(new C0CHZ(this, iLinkUserInfoCenter, c0caj, interfaceC315330CHo, dataCenter, this));
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        si(new C0CHK(this, iLinkUserInfoCenter, interfaceC315330CHo, dataCenter2));
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        oi(new C0CHL(this, iLinkUserInfoCenter, interfaceC315330CHo, dataCenter3));
        C665950PxW c665950PxW = new C665950PxW();
        Jh().LJIJJ(c665950PxW);
        Pair pairLIZ = C183P.LIZ(BaseGuestLinkWidget$initLinkUserDataMergeCenter$pair$1.INSTANCE);
        C0C8O c0c8o = (C0C8O) pairLIZ.getFirst();
        c0c8o.Zk1().LIZLLL(Jh());
        c0c8o.al1().LIZLLL(c665950PxW);
        c0c8o.bl1().LIZLLL(Ih());
        C183Q.LIZ(C0C8O.class, c0c8o);
        this.f5941t.add((Disposable) pairLIZ.getSecond());
    }

    public void e(IAudienceLinkReplyResult result, int i) {
        boolean z;
        GuestLinkManager guestLinkManager;
        InterfaceC267380ATd adventureService;
        Intrinsics.checkNotNullParameter(result, "result");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (adventureService = iInteractService.getAdventureService()) != null && ((C300370BjE) adventureService).LIZIZ(true)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ALogger.i("ttlive_multi_advance_link", "onReplySuccess return, cause: AdventureLinkService.interceptMultiLink");
            return;
        }
        C299980Bib.d.getClass();
        if (C299990Bic.LIZLLL(true)) {
            ALogger.i("ttlive_multi_advance_link", "onReplySuccess return, cause: GuestLinkContext.interceptMultiLink");
        } else if (i == ReplyType.Agree.ordinal() && (guestLinkManager = this.c) != null) {
            guestLinkManager.LJ();
        }
    }

    public final void th(OperateType operateType, int i, InterfaceC315710CJa<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0CP9.LIZ(operateType, i));
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        arrayList.add(new C1GK9(context, operateType, i));
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        arrayList.add(new C1I66(context2, operateType, i));
        Context context3 = this.context;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        arrayList.add(new C1GKM(context3));
        Context context4 = this.context;
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        arrayList.add(new C1GK3(context4, operateType, i));
        Context context5 = this.context;
        Intrinsics.checkNotNullExpressionValue(context5, "context");
        arrayList.add(new C1I65(context5, operateType, i));
        Context context6 = this.context;
        Intrinsics.checkNotNullExpressionValue(context6, "context");
        arrayList.add(new C0CP7(context6, operateType));
        C0CJY.LIZ(arrayList).LIZIZ(consumer);
    }

    private final void Sh(String str, boolean z, boolean z2) {
        InterfaceC639450Ovs liveStream;
        InterfaceC316240CLb interfaceC316240CLb;
        LiveCore liveCore;
        InterfaceC267380ATd adventureService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAndStartEngine isAdvanceStart ");
        sb.append(z);
        ALogger.i("ttlive_multi_advance_link", StringBuilderCache.release(sb));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (adventureService = iInteractService.getAdventureService()) != null && ((C300370BjE) adventureService).LIZIZ(true)) {
            ALogger.i("ttlive_multi_advance_link", "initAndStartEngine return, cause: AdventureLinkService.interceptMultiLink");
            return;
        }
        C299980Bib.d.getClass();
        if (C299990Bic.LIZLLL(true)) {
            ALogger.i("ttlive_multi_advance_link", "initAndStartEngine return, cause: GuestLinkContext.interceptMultiLink");
            return;
        }
        RtcManager rtcManager = this.e;
        if (rtcManager != null) {
            if (C668970Q5s.LJII()) {
                rtcManager.o = z;
            } else {
                rtcManager.o = false;
            }
        }
        if (((Boolean) C0Q6W.u2.getValue(null, C0Q6W.LIZ[408])).booleanValue()) {
            this.d = ei(str, z2);
        } else {
            this.d = vh(str, z2);
        }
        if (C309430Bxq.LJJJJIZL() && (interfaceC316240CLb = this.d) != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null) {
            liveCore.setDisplay(Oh());
        }
        InterfaceC316240CLb interfaceC316240CLb2 = this.d;
        if (interfaceC316240CLb2 != null && (liveStream = interfaceC316240CLb2.getLiveStream()) != null) {
            uh(liveStream, "start multi link");
        }
        RtcManager rtcManager2 = this.e;
        if (rtcManager2 != null) {
            if (rtcManager2.o) {
                RtcManager.LJLIL(rtcManager2, this.d, this, 8);
            } else {
                RtcManager.LJLIL(rtcManager2, this.d, this, 12);
            }
        }
    }

    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
        C0C8Q c0c8q;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ;
        C0C8Q c0c8q2;
        String str;
        IVoiceWave voiceWave;
        IVoiceWave voiceWave2;
        IImageModel mediumImg;
        List<String> urls;
        if (strArr != null && zArr != null) {
            int length = strArr.length;
            String interactId = Ah().getInteractId();
            if (interactId == null) {
                interactId = "0";
            }
            for (int i = 0; i < length; i++) {
                if (TextUtils.equals(strArr[i], interactId) && zArr[i]) {
                    ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter = getLinkUserCenter();
                    String dressId = null;
                    if ((linkUserCenter instanceof LinkUserInfoCenterV2) && (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserCenter) != null && (iLinkPlayerInfoBridgeZ = linkUserInfoCenterV2.z("", interactId)) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridgeZ)) {
                        InterfaceC316240CLb interfaceC316240CLb = this.d;
                        if ((interfaceC316240CLb instanceof C0C8Q) && (c0c8q2 = (C0C8Q) interfaceC316240CLb) != null) {
                            IMicDress micDress = iLinkPlayerInfoBridgeZ.getMicDress();
                            if (micDress != null && (voiceWave2 = micDress.getVoiceWave()) != null && (mediumImg = voiceWave2.getMediumImg()) != null && (urls = mediumImg.getUrls()) != null) {
                                str = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0);
                            } else {
                                str = null;
                            }
                            IMicDress micDress2 = iLinkPlayerInfoBridgeZ.getMicDress();
                            if (micDress2 != null && (voiceWave = micDress2.getVoiceWave()) != null) {
                                dressId = voiceWave.getDressId();
                            }
                            c0c8q2.r7(str, dressId);
                            return;
                        }
                        return;
                    }
                    InterfaceC316240CLb interfaceC316240CLb2 = this.d;
                    if (!(interfaceC316240CLb2 instanceof C0C8Q) || (c0c8q = (C0C8Q) interfaceC316240CLb2) == null) {
                        return;
                    }
                    c0c8q.F();
                    return;
                }
            }
        }
    }

    public void LJIJI(String str, TextureView textureView, int i, int i2) throws JSONException {
        long j = C0C7H.LJIIJ().LJ;
        if (TextUtils.equals(str, Ah().LIZ()) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        if (TextUtils.equals(str, Ah().LIZ()) && this.o > 0) {
            C0CB7.LJJJIL(getScene(), System.currentTimeMillis() - this.o);
            this.o = 0L;
        }
    }

    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) throws JSONException {
        long j = C0C7H.LJIIJ().LJ;
        if (TextUtils.equals(str, Ah().LIZ()) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        if (TextUtils.equals(str, Ah().LIZ()) && this.o > 0) {
            C0CB7.LJJJIL(getScene(), System.currentTimeMillis() - this.o);
            this.o = 0L;
        }
    }

    public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) throws JSONException {
        long j = C0C7H.LJIIJ().LJ;
        if (TextUtils.equals(str, Ah().LIZ()) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        if (TextUtils.equals(str, Ah().LIZ()) && this.o > 0) {
            C0CB7.LJJJIL(getScene(), System.currentTimeMillis() - this.o);
            this.o = 0L;
        }
    }

    public static /* synthetic */ InterfaceC316240CLb wh(BaseGuestLinkWidget baseGuestLinkWidget, String str, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "";
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return baseGuestLinkWidget.vh(str, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLiveClient");
    }

    public void Lg(final long j, final String secToUserId, final String toUserIdString, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        if (i == ReplyType.Reject.ordinal()) {
            GuestLinkManager guestLinkManager = this.c;
            if (guestLinkManager != null) {
                guestLinkManager.LJII(j, secToUserId, toUserIdString, i, i2, Nh(), Boolean.TRUE);
                return;
            }
            return;
        }
        th(OperateType.REPLY, i2, new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0C8J
            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                InteractLinkFullLinkMonitor.LJFF(OperateType.REPLY.ordinal(), i2);
                final BaseGuestLinkWidget<T> baseGuestLinkWidget = this;
                final int i3 = i2;
                final long j2 = j;
                final String str = secToUserId;
                final String str2 = toUserIdString;
                final int i4 = i;
                baseGuestLinkWidget.Ci(i3, new C0C77() { // from class: X.0C8I
                    @Override // X.C0C77
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.C0C77
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.C0C77
                    public final void LIZJ() {
                    }

                    @Override // X.C0C77
                    public final String getCancelText() {
                        return "";
                    }

                    @Override // X.C0C77
                    public final String getConfirmText() {
                        return "";
                    }

                    @Override // X.C0C77
                    public final void onCancel() {
                        GuestLinkManager guestLinkManagerFh = baseGuestLinkWidget.Fh();
                        if (guestLinkManagerFh != null) {
                            guestLinkManagerFh.LJII(j2, str, str2, ReplyType.Reject.ordinal(), i3, baseGuestLinkWidget.Nh(), Boolean.TRUE);
                        }
                    }

                    @Override // X.C0C77
                    public final void onConfirm() {
                        baseGuestLinkWidget.p = System.currentTimeMillis();
                        BaseGuestLinkWidget<ILinkUserInfo> baseGuestLinkWidget2 = baseGuestLinkWidget;
                        baseGuestLinkWidget2.q = "invite";
                        GuestLinkManager guestLinkManagerFh = baseGuestLinkWidget2.Fh();
                        if (guestLinkManagerFh != null) {
                            guestLinkManagerFh.LJII(j2, str, str2, i4, i3, baseGuestLinkWidget.Nh(), Boolean.TRUE);
                        }
                        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                        TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                        C0CB7.LJJJJIZL();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
                    @Override // X.C0C77
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C20993716yq getSurfaceView() {
                        /*
                            r11 = this;
                            com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget<com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo> r2 = r5
                            r1 = 3
                            r0 = 0
                            r4 = 0
                            X.0CLb r2 = com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget.wh(r2, r0, r4, r1, r0)
                            if (r2 == 0) goto L53
                            X.0Ovs r7 = r2.getLiveStream()
                            if (r7 == 0) goto L4e
                            r3 = 9200013(0x8c618d, float:1.2891964E-38)
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
                            java.lang.String r1 = "open beauty dialog"
                            if (r0 != 0) goto L54
                            r0 = 1
                            java.lang.Object[] r8 = new java.lang.Object[r0]
                            r8[r4] = r1
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
                            if (r0 != 0) goto L54
                            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                            r3.<init>()
                            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                            java.lang.String r0 = "(Ljava/lang/String;)V"
                            r10.<init>(r4, r0)
                            r0 = 1860648674(0x6ee73ee2, float:3.578353E28)
                            r10.setHashTokenValue(r0)
                            r10.psm = r4
                            r4 = 9200013(0x8c618d, float:1.2891964E-38)
                            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
                            java.lang.String r6 = "stopAudioCapture"
                            java.lang.String r9 = "void"
                            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                            boolean r0 = r0.isIntercept()
                            if (r0 == 0) goto L54
                        L4e:
                            X.16yq r0 = new X.16yq
                            r0.<init>(r2)
                        L53:
                            return r0
                        L54:
                            r7.LJJJJLI(r1)
                            goto L4e
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0C8I.getSurfaceView():X.16yq");
                    }
                });
            }

            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                GuestLinkManager guestLinkManagerFh = this.Fh();
                if (guestLinkManagerFh != null) {
                    guestLinkManagerFh.LJII(j, secToUserId, toUserIdString, ReplyType.Reject.ordinal(), i2, this.Nh(), Boolean.TRUE);
                }
                InteractLinkFullLinkMonitor.LJ(OperateType.REPLY.ordinal(), i2, exception);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJLL(exception);
                C0CB7.LJJJJI(exception);
            }
        });
    }

    @Override // X.C0C9D
    public void xf(long j, String secToUserId, int i, int i2, int i3) {
        boolean z;
        String str;
        InterfaceC267380ATd adventureService;
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (adventureService = iInteractService.getAdventureService()) != null && ((C300370BjE) adventureService).LIZIZ(true)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ALogger.i("ttlive_multi_advance_link", "onStartReply return, cause: AdventureLinkService.interceptMultiLink");
            return;
        }
        C299980Bib.d.getClass();
        if (C299990Bic.LIZLLL(true)) {
            ALogger.i("ttlive_multi_advance_link", "onStartReply return, cause: GuestLinkContext.interceptMultiLink");
            return;
        }
        if (C668970Q5s.LJII() && i == ReplyType.Agree.ordinal() && C309430Bxq.LJ() != 4) {
            if (C0C58.LJIIL().LJIIL != null && (!StringsKt__StringsKt.isBlank(r0)) && (str = C0C58.LJIIL().LJIIJ) != null && (!StringsKt__StringsKt.isBlank(str))) {
                ALogger.i("ttlive_multi_advance_link", "advance start on reply");
                Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
                C0CKT.LJIJJ(LinkMonitorData.AdvanceStartOnReply, new JSONObject(), 0, null, false, 28);
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS837S0100000_6((BaseGuestLinkWidget) this, 111));
                return;
            }
            ALogger.e("ttlive_multi_advance_link", "invalid advance reply link mic info");
        }
    }

    public static /* synthetic */ void Th(BaseGuestLinkWidget baseGuestLinkWidget, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            baseGuestLinkWidget.Sh(str, z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initAndStartEngine");
    }

    public void Jg(final int i, final int i2, final int i3, final LinkApplyType applyType, final String fromSource, final Integer num, final Integer num2, Integer num3, final boolean z, final boolean z2, final int i4, InterfaceC270600AcJ interfaceC270600AcJ, final PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        if (C0Q6W.LJLILLLLZI() && ci() && C07P4.LJ(getRoom(), null) && !C07P4.LIZIZ(getRoom())) {
            ToastUtil.centerToast(R.string.__res_0x7f11a98b);
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            boolean zLJ = C07P4.LJ(getRoom(), null);
            boolean zLIZIZ = C07P4.LIZIZ(getRoom());
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJL(zLJ, zLIZIZ);
            return;
        }
        th(OperateType.APPLY, i, new InterfaceC315710CJa<LinkCheckResult>(this) { // from class: X.0C7u
            public final /* synthetic */ BaseGuestLinkWidget<T> LIZ;

            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJLL(exception);
                C0CB7.LJJJJI(exception);
                InteractLinkFullLinkMonitor.LJ(OperateType.APPLY.ordinal(), i, exception);
            }

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                GuestLinkManager guestLinkManagerFh = this.LIZ.Fh();
                if (guestLinkManagerFh != null) {
                    GuestLinkManager.LIZ(guestLinkManagerFh, i, i2, i3, applyType, false, fromSource, num, num2, null, z, z2, i4, null, paidLinkMicApplyPaidLinkmicDiscountInfo, 4368);
                }
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                C0CB7.LJJJJIZL();
                InteractLinkFullLinkMonitor.LJFF(OperateType.APPLY.ordinal(), i);
            }

            {
                this.LIZ = this;
            }
        });
    }

    public static /* synthetic */ void Kg(BaseGuestLinkWidget baseGuestLinkWidget, int i, int i2, int i3, LinkApplyType linkApplyType, String str, Integer num, Integer num2, Integer num3, boolean z, boolean z2, int i4, InterfaceC270600AcJ interfaceC270600AcJ, PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo, int i5, Object obj) throws JSONException {
        InterfaceC270600AcJ interfaceC270600AcJ2 = interfaceC270600AcJ;
        int i6 = i4;
        boolean z3 = z2;
        boolean z4 = z;
        Integer num4 = num3;
        LinkApplyType linkApplyType2 = linkApplyType;
        Integer num5 = num;
        Integer num6 = num2;
        if (obj == null) {
            if ((i5 & 8) != 0) {
                linkApplyType2 = LinkApplyType.NORMAL;
            }
            PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo2 = null;
            if ((i5 & 32) != 0) {
                num5 = null;
            }
            if ((i5 & 64) != 0) {
                num6 = null;
            }
            if ((i5 & 128) != 0) {
                num4 = null;
            }
            if ((i5 & 256) != 0) {
                z4 = false;
            }
            if ((i5 & 512) != 0) {
                z3 = false;
            }
            if ((i5 & 1024) != 0) {
                i6 = 0;
            }
            if ((i5 & 2048) != 0) {
                interfaceC270600AcJ2 = null;
            }
            if ((i5 & 4096) == 0) {
                paidLinkMicApplyPaidLinkmicDiscountInfo2 = paidLinkMicApplyPaidLinkmicDiscountInfo;
            }
            baseGuestLinkWidget.Jg(i, i2, i3, linkApplyType2, str, num5, num6, num4, z4, z3, i6, interfaceC270600AcJ2, paidLinkMicApplyPaidLinkmicDiscountInfo2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkAndApply");
    }
}
