package com.bytedance.android.live.liveinteract.plantform.widgt;

import X.C04NE;
import X.C04OI;
import X.C05H2;
import X.C0BK6;
import X.C0C07;
import X.C0C3Q;
import X.C0C58;
import X.C0C5M;
import X.C0C6Z;
import X.C0C7H;
import X.C0C8D;
import X.C0C8G;
import X.C0C8O;
import X.C0C8Q;
import X.C0C8S;
import X.C0C8U;
import X.C0C8V;
import X.C0C8X;
import X.C0C8Z;
import X.C0C9E;
import X.C0CAJ;
import X.C0CAN;
import X.C0CAO;
import X.C0CAZ;
import X.C0CB7;
import X.C0CBI;
import X.C0CBK;
import X.C0CCE;
import X.C0CF8;
import X.C0CHK;
import X.C0CHL;
import X.C0CHZ;
import X.C0CJA;
import X.C0CJY;
import X.C0CKR;
import X.C0CL2;
import X.C0CLC;
import X.C0CLP;
import X.C0CLR;
import X.C0CLV;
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
import X.C1946107d2;
import X.C1EPS;
import X.C1GK3;
import X.C1GK9;
import X.C1GKM;
import X.C1I65;
import X.C1I66;
import X.C21248617yr;
import X.C271020Acz;
import X.C289910BHu;
import X.C299980Bib;
import X.C299990Bic;
import X.C300370BjE;
import X.C304610Bq4;
import X.C307250BuK;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309480Bxv;
import X.C309850ByW;
import X.C312850C8a;
import X.C312970C8m;
import X.C315190CHa;
import X.C315200CHb;
import X.C315470CIc;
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
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC267380ATd;
import X.InterfaceC313180C9h;
import X.InterfaceC313210C9k;
import X.InterfaceC313220C9l;
import X.InterfaceC313390CAc;
import X.InterfaceC313400CAd;
import X.InterfaceC315330CHo;
import X.InterfaceC315710CJa;
import X.InterfaceC316240CLb;
import X.InterfaceC316460CLx;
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
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.GuestRtcLinkerContext;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.multilink.external.api.core.scope.MultiLinkRoomScope;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWave;
import com.bytedance.android.livesdk.chatroom.model.AudienceLeaveSourceEnum;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes52.dex */
public abstract class MultiLinkBaseGuestLinkWidget<T extends ILinkUserInfo> extends C0C8D implements InterfaceC313220C9l, C0CL2, InterfaceC316460CLx, C0C3Q {
    public C0C9E a;
    public IRoom b;
    public LinkUserInfoCenterV2 c;
    public InterfaceC316240CLb d;
    public C0CHZ e;
    public C0CHK f;
    public C0CHL g;
    public boolean h;
    public String i;
    public long j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f5943m;
    public long n;
    public long o;
    public String p;
    public String q;
    public C1EPS r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C0CAN f5944t;
    public final CompositeDisposable u;
    public ILinkerBattleConnectContent v;
    public final Lazy w;
    public final C0C8U x;
    public boolean y;

    @Override // X.C0CA4
    public /* bridge */ /* synthetic */ void A2() {
    }

    @Override // X.C0CL2
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // X.InterfaceC313260C9p
    public void Da(C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.C0CL2
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // X.InterfaceC316460CLx
    public void Ea() {
    }

    @Override // X.C0CL2
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // X.InterfaceC313320C9v
    public void Fb(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    public abstract LinkUserInfoCenterV2 Hh();

    @Override // X.InterfaceC313290C9s
    public void Ia(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC313290C9s
    public void Je(IBaseUser user, Throwable th) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJFF() {
    }

    @Override // X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJII(long j, Exception exc) {
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJIIIIZZ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0C9V
    public void LJIILIIL(String userId, Throwable th) {
        Intrinsics.checkNotNullParameter(userId, "userId");
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJIILLIIL(long j) {
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJJ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJJIFFI(String str, TextureView textureView, int i, int i2) {
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) {
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJJIZ(String str, int i, int i2) {
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
    }

    @Override // X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJJ() {
    }

    @Override // X.InterfaceC313350C9y
    public void LJJJJJ(Throwable th) {
    }

    @Override // X.InterfaceC313350C9y
    public void LJJJJZ() {
    }

    @Override // X.C0CL2, X.InterfaceC316450CLw
    public abstract void LJL(C641020OyP c641020OyP);

    @Override // X.InterfaceC313360C9z
    public void LJLIIL(String reqFrom, Throwable th) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
    }

    @Override // X.InterfaceC313310C9u
    public void LJLIL(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC313220C9l
    public void LLIIJLIL(ILinkerMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0CL2, X.C0CL8
    public void LLILIL(long j, Exception exc) {
    }

    @Override // X.C0CL2
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // X.InterfaceC313220C9l
    public void LLJJJJLIIL(ILinkSettingNotifyMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // X.C0CL2
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // X.C0CL2, X.C0CL8
    public void LLLILZJ(String str) {
    }

    @Override // X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.C0CL2
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    public abstract InterfaceC316240CLb Lg(String str, boolean z);

    @Override // X.InterfaceC313240C9n
    public void N(IBaseUser user, List list) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C0CL2
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    public abstract int Oh();

    @Override // X.C0CL2
    public void R1() {
    }

    @Override // X.C0CL2
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // X.C0CA3
    public /* bridge */ /* synthetic */ void W4() {
    }

    @Override // X.InterfaceC313320C9v
    public InterfaceC316240CLb Xa(String liveCoreSetting) {
        Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
        return null;
    }

    @Override // X.C0CL2
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // X.InterfaceC313320C9v
    public void cb(long j, InterfaceC316240CLb client) {
        Intrinsics.checkNotNullParameter(client, "client");
    }

    @Override // X.C0CL2
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public void hi(List invitedList, List list) {
        Intrinsics.checkNotNullParameter(invitedList, "invitedList");
    }

    @Override // X.C0CL2
    public /* bridge */ /* synthetic */ void i4() {
        C0C8Z.LJIJI(this);
    }

    @Override // X.C0CL2
    public void i8() {
    }

    @Override // X.InterfaceC313240C9n
    public void ia(IBaseUser user, Throwable th) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C0CL2
    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    @Override // X.C0CL2
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0C9V
    public void onPermitSuccess(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
    }

    @Override // X.C0CL2, X.C0CL8
    public void onPushStreamQuality(long j, long j2) {
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC316460CLx
    public void t8() {
    }

    public abstract int xh();

    public final String Ah() {
        return this.i;
    }

    public final String Bh() {
        return this.f5943m;
    }

    public final String Ch() {
        return this.l;
    }

    public final long Eh() {
        return this.j;
    }

    public final ILinkerBattleConnectContent Jh() {
        return this.v;
    }

    public final InterfaceC316240CLb Kh() {
        return this.d;
    }

    public final boolean Zh() {
        return this.s;
    }

    public final boolean ai() {
        return this.k;
    }

    public final boolean ci() {
        return this.h;
    }

    @Override // X.C0C3Q
    public InterfaceC316240CLb getLiveVideoClientFactory() {
        return this.d;
    }

    public final C1EPS vh() {
        return this.r;
    }

    public final String wh() {
        return this.q;
    }

    public C0C9E zh() {
        return this.a;
    }

    public final SurfaceView Rh() {
        return Qh();
    }

    public final boolean Xh() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public final boolean ki() {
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

    @Override // X.InterfaceC313270C9q
    public void p4() {
        this.d = null;
        this.j = 0L;
    }

    private final SurfaceView Qh() {
        return (SurfaceView) this.w.getValue();
    }

    private final boolean uh() {
        return C312850C8a.LIZ.getValue().getEnableSwitchStreamOpt();
    }

    public final InterfaceC313400CAd B1() {
        C0C8G c0c8gNh = Nh();
        if (c0c8gNh != null) {
            return c0c8gNh.mw();
        }
        return null;
    }

    public final C0CHL Dh() {
        C0CHL c0chl = this.g;
        if (c0chl != null) {
            return c0chl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkCrossRoomGameDataMergeCenter");
        return null;
    }

    public final C0CHK Fh() {
        C0CHK c0chk = this.f;
        if (c0chk != null) {
            return c0chk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkRoomFightDataMergeCenter");
        return null;
    }

    public final C0CHZ Ih() {
        C0CHZ c0chz = this.e;
        if (c0chz != null) {
            return c0chz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkUserDataMergeCenter");
        return null;
    }

    public final LinkUserInfoCenterV2 Lh() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.c;
        if (linkUserInfoCenterV2 != null) {
            return linkUserInfoCenterV2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mInfoCenter");
        return null;
    }

    public final C0C8G Mh() {
        return (C0C8G) getScopeServiceInMultiLinkRoom(C0C8G.class);
    }

    public final C0C8G Nh() {
        return (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
    }

    public final IRoom getMRoom() {
        IRoom iRoom = this.b;
        if (iRoom != null) {
            return iRoom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoom");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onStart() {
        super.onStart();
        if (!this.f5944t.LIZIZ()) {
            Jg();
        }
    }

    private final void Ig() {
        InterfaceC313400CAd interfaceC313400CAdMw = Mh().mw();
        if (interfaceC313400CAdMw != null) {
            interfaceC313400CAdMw.LJIILLIIL(new C0CLC() { // from class: X.0C8q
                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZ() {
                    return C313020C8r.LJIIJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZIZ() {
                    return C313020C8r.LIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJFF(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
                    return C313020C8r.LIZLLL(iLinkMicMessage);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJII(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJFF(ILinkerMessageBridge iLinkerMessageBridge) {
                    return C313020C8r.LJIIL(iLinkerMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJI() {
                    return C313020C8r.LIZIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJII() {
                    return C313020C8r.LJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j, String str, String str2) {
                    return C313020C8r.LJIIIZ(str, str2);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIJ() {
                    return C313020C8r.LJI();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIJJI() {
                    return C313020C8r.LJIIIIZZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIL() {
                    return C313020C8r.LIZJ();
                }

                @Override // X.C0CLC
                public final Pair<Boolean, String> LJIIIZ() {
                    RxBus.LIZJ().LIZ(new C0C8W("interceptStopEngine"));
                    return TuplesKt.to(Boolean.FALSE, "intercept reason");
                }
            }, true);
        }
    }

    private final boolean Wh() {
        int iLIZLLL = LinkPanelUtilKt.LIZLLL();
        if ((!uh() || iLIZLLL != 63) && iLIZLLL != 62) {
            return false;
        }
        return true;
    }

    public void FK0() {
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        if (strLJJJJZI.length() > 0) {
            PluginProperty<Boolean> pluginProperty = C0C07.LIZ;
            Boolean boolValueOf = Boolean.valueOf(Hh().G(strLJJJJZI));
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
        }
    }

    @Override // X.C0C3Q
    public C0CBI LLZ() {
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null) {
            return c0c8g.LJLJLJ();
        }
        return null;
    }

    public final String Sh() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    public final boolean Yh() {
        C04NE interactFloatWindowService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) == null || !((C0CAZ) interactFloatWindowService).LIZ()) {
            return false;
        }
        return true;
    }

    public final boolean bi() {
        return ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIJI();
    }

    public void ji() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(4));
        }
        C0C7H.LJIIJ().LJIILL(0);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        super.onResume();
        this.s = false;
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null) {
            c0c8g.onResume();
        }
    }

    @Override // X.InterfaceC313270C9q
    public void LLLLLLLZIL() {
        DataCenter dataCenter;
        C05H2.LIZ = false;
        RxBus.LIZJ().LIZ(new C0C8X("MultiLinkBaseGuestLinkWidget onLinkSuccess"));
        if (!Wh() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
        }
        C0C7H.LJIIJ().LJIILL(2);
    }

    @Override // X.InterfaceC313270C9q
    public void B() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        DataCenter dataCenter;
        RxBus.LIZJ().LIZ(new C0C8V("MultiLinkBaseGuestLinkWidget onLinkSuccess"));
        if (!uh() && (interfaceC1702406epLLIIZ = C309360Bxj.LJIIJJI(this).LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && c0c5mLJJIII.LIZJ == 63 && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
        }
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() throws JSONException {
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC313180C9h interfaceC313180C9hGh;
        InterfaceC313210C9k interfaceC313210C9kR1;
        super.onDestroy();
        gi("onDestroy");
        C0C8G c0c8gNh = Nh();
        if (c0c8gNh != null && (interfaceC313210C9kR1 = c0c8gNh.r1()) != null) {
            interfaceC313210C9kR1.LIZJ(this);
        }
        C0C8G c0c8gNh2 = Nh();
        if (c0c8gNh2 != null && (interfaceC313180C9hGh = c0c8gNh2.Gh()) != null) {
            interfaceC313180C9hGh.LJIIJJI(this);
        }
        C0CBI c0cbiLLZ = LLZ();
        if (c0cbiLLZ != null) {
            c0cbiLLZ.LJJLJ(this);
        }
        C0C8G c0c8gNh3 = Nh();
        if (c0c8gNh3 != null && (interfaceC313400CAdMw = c0c8gNh3.mw()) != null) {
            interfaceC313400CAdMw.LJIILJJIL(this.x);
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIIJ = C309360Bxj.LJI(this).LJJIIJ();
        if (interfaceC1162204ZtLJJIIJ != null) {
            interfaceC1162204ZtLJJIIJ.setValue(Boolean.FALSE);
        }
        Hh().detach();
        C1EPS c1eps = this.r;
        if (c1eps != null) {
            c1eps.LIZJ();
        }
        Ih().LJIL();
        Fh().LJIJJLI();
        Dh().LJIJJLI();
        this.u.clear();
    }

    private final void Jg() {
        if (this.y) {
            return;
        }
        this.y = true;
        Ih().LJJI();
        Ih().LJIJJ(new C307250BuK());
        Ih().LJIJJ(new C315190CHa());
        Ih().LJIJJ(new C315690CIy());
        Ih().LJIJJ(new C309480Bxv());
        C0CHZ c0chzIh = Ih();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        c0chzIh.LJIJJ(new C309850ByW(Oh(), dataCenter));
        Ih().LJIJJ(new C315200CHb());
        Ih().LJIJJLI(new C0CBK());
        Ih().LJIJJLI(new C0CAO());
        Ih().LJIJJLI(new C0CJA(Hh()));
        Ih().LJIJJLI(new C315560CIl());
        Ih().LJIJJLI(new C0PO3());
        Ih().LJIJJLI(new PaidLinkMicPlayModeHandler(this, LLZ(), Hh(), this.dataCenter));
        Ih().LJIJJLI(new C315550CIk(LLZ()));
        Fh().LJIJJ();
        Dh().LJIJJ();
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() throws JSONException {
        IRoom value;
        Boolean boolLJJJJLI;
        C0CBI c0cbiLLZ;
        ILinkMediaManager iLinkMediaManagerLIZ;
        C0CBI c0cbiLLZ2;
        LiveCore liveCore;
        InterfaceC313390CAc interfaceC313390CAc;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIIJ;
        C0CBI c0cbiLLZ3;
        ILinkMediaManager iLinkMediaManagerLIZ2;
        InterfaceC316240CLb interfaceC316240CLb;
        LiveCore liveCore2;
        C0CBI c0cbiLLZ4;
        super.onCreate();
        gi("onCreate");
        InterfaceC313210C9k interfaceC313210C9kR1 = Mh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJI(this);
        }
        InterfaceC313180C9h interfaceC313180C9hGh = Mh().Gh();
        if (interfaceC313180C9hGh != null) {
            interfaceC313180C9hGh.LJFF(this);
        }
        C0CBI c0cbiLLZ5 = LLZ();
        if (c0cbiLLZ5 != null) {
            c0cbiLLZ5.LJIILJJIL(this);
        }
        InterfaceC313400CAd interfaceC313400CAdMw = Mh().mw();
        if (interfaceC313400CAdMw != null) {
            interfaceC313400CAdMw.LJIILL(this.x, true);
        }
        DataCenter dataCenter = this.dataCenter;
        InterfaceC316240CLb interfaceC316240CLb2 = null;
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
        Ci(value);
        IRoom mRoom = getMRoom();
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        Ai(new LinkUserInfoCenterV2(mRoom, dataCenter2));
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IMultiPkAudienceLinkOutService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IMultiPkAudienceLinkOutService iMultiPkAudienceLinkOutService = (IMultiPkAudienceLinkOutService) iServiceLJIIJ;
        if (iMultiPkAudienceLinkOutService.isRtcEngineOn()) {
            C0CLP c0clpCreateRtcData = iMultiPkAudienceLinkOutService.createRtcData();
            if (c0clpCreateRtcData != null && (c0cbiLLZ4 = LLZ()) != null) {
                c0cbiLLZ4.LJJI(c0clpCreateRtcData, null);
            }
            Object liveVideoClientFactory = iMultiPkAudienceLinkOutService.getLiveVideoClientFactory();
            if (liveVideoClientFactory instanceof InterfaceC316240CLb) {
                interfaceC316240CLb2 = (InterfaceC316240CLb) liveVideoClientFactory;
            }
            this.d = interfaceC316240CLb2;
            if (C309430Bxq.LJJJJIZL() && (interfaceC316240CLb = this.d) != null && (liveCore2 = interfaceC316240CLb.getLiveCore()) != null) {
                liveCore2.setDisplay(Qh());
            }
            C0CBI c0cbiLLZ6 = LLZ();
            if (c0cbiLLZ6 != null) {
                c0cbiLLZ6.LJJIIJ(zh());
            }
            InterfaceC316240CLb interfaceC316240CLb3 = this.d;
            if (interfaceC316240CLb3 != null && (c0cbiLLZ3 = LLZ()) != null && (iLinkMediaManagerLIZ2 = c0cbiLLZ3.LIZ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(MultiLinkBaseGuestLinkWidget.class.getSimpleName());
                sb.append(" create from pk audience");
                iLinkMediaManagerLIZ2.LLJIJIL(interfaceC316240CLb3, StringBuilderCache.release(sb));
            }
            C0C7H.LJIIJ().LJIILL(2);
        } else {
            String str = LinkmicOnlineFloatWindowManager.W;
            if (C04OI.LIZ().LLI() != null) {
                C0CLP c0clpLLJJIII = C04OI.LIZ().LLJJIII();
                if (c0clpLLJJIII != null) {
                    C0CBI c0cbiLLZ7 = LLZ();
                    if (c0cbiLLZ7 != null) {
                        c0cbiLLZ7.LJJI(c0clpLLJJIII, null);
                    }
                    C04OI.LIZ().LLLZZ(null);
                }
                this.d = C04OI.LIZ().LLI();
                if (C309430Bxq.LJJJJIZL()) {
                    InterfaceC316240CLb interfaceC316240CLb4 = this.d;
                    if ((interfaceC316240CLb4 instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb4) != null) {
                        interfaceC313390CAc.U0();
                    }
                    InterfaceC316240CLb interfaceC316240CLb5 = this.d;
                    if (interfaceC316240CLb5 != null && (liveCore = interfaceC316240CLb5.getLiveCore()) != null) {
                        liveCore.setDisplay(Qh());
                    }
                }
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJJLI = C309360Bxj.LJI(this).LJIJJLI();
                if (interfaceC1162204ZtLJIJJLI != null) {
                    interfaceC1162204ZtLJIJJLI.setValue(Boolean.TRUE);
                }
                C04OI.LIZ().LLLLLLLLLL(null);
                C0C9E c0c9eLJLLILLLL = C04OI.LIZ().LJLLILLLL();
                if (c0c9eLJLLILLLL != null && (c0cbiLLZ2 = LLZ()) != null) {
                    c0cbiLLZ2.LJJIIJ(c0c9eLJLLILLLL);
                }
                InterfaceC316240CLb interfaceC316240CLb6 = this.d;
                if (interfaceC316240CLb6 != null && (c0cbiLLZ = LLZ()) != null && (iLinkMediaManagerLIZ = c0cbiLLZ.LIZ()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(MultiLinkBaseGuestLinkWidget.class.getSimpleName());
                    sb2.append(" create back from linkmic float window");
                    iLinkMediaManagerLIZ.LLJIJIL(interfaceC316240CLb6, StringBuilderCache.release(sb2));
                }
                C0C7H.LJIIJ().LJIILL(2);
                C0CBI c0cbiLLIFFJFJJ = C04OI.LIZ().LLIFFJFJJ();
                if (c0cbiLLIFFJFJJ != null && (boolLJJJJLI = c0cbiLLIFFJFJJ.LJJJJLI()) != null) {
                    this.dataCenter.lambda$put$1("data_self_is_silenced", Boolean.valueOf(boolLJJJJLI.booleanValue()));
                }
            } else {
                C0C7H.LJIIJ().LJIILJJIL();
            }
        }
        C315470CIc c315470CIc = LinkmicApplyFloatWindowManager.y;
        if (C271020Acz.LIZ().LJII(getMRoom().getRoomId()) != null && (interfaceC1162204ZtLJJIIJ = C309360Bxj.LJI(this).LJJIIJ()) != null) {
            interfaceC1162204ZtLJJIIJ.setValue(Boolean.TRUE);
        }
        if (!C0Q6W.LJLJJI().LJIIL()) {
            Hh().LIZIZ();
        }
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        InterfaceC1591810rPs interfaceC1591810rPsLJIIL = C309360Bxj.LJIIL(this, dataCenter3);
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.r = new C1EPS(context, interfaceC1591810rPsLJIIL, LLZ(), this);
        Pair pairLIZ = C183P.LIZ(MultiLinkBaseGuestLinkWidget$onCreate$pair$1.INSTANCE);
        GuestRtcLinkerContext guestRtcLinkerContext = (GuestRtcLinkerContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) guestRtcLinkerContext.b.LIZ(guestRtcLinkerContext, GuestRtcLinkerContext.c[0])).LIZLLL(this);
        C183Q.LIZ("guest_rtc_linker_service", (C1627510sLS) pairLIZ.getFirst());
        this.u.add((Disposable) pairLIZ.getSecond());
        LinkUserInfoCenterV2 linkUserInfoCenterV2Hh = Hh();
        C0CBI c0cbiLLZ8 = LLZ();
        Intrinsics.checkNotNull(c0cbiLLZ8);
        Th(linkUserInfoCenterV2Hh, c0cbiLLZ8);
        if (this.f5944t.LIZIZ()) {
            Jg();
        }
        Ig();
    }

    public final void Di(boolean z) {
        this.s = z;
    }

    public final void Gi(boolean z) {
        this.k = z;
    }

    public final void Hi(boolean z) {
        this.h = z;
    }

    @Override // X.InterfaceC313300C9t
    public void LJLJI(Throwable th) {
        ji();
    }

    public final void li(C1EPS c1eps) {
        this.r = c1eps;
    }

    public final void vi(long j) {
        this.j = j;
    }

    public final void yi(ILinkerBattleConnectContent iLinkerBattleConnectContent) {
        this.v = iLinkerBattleConnectContent;
    }

    public final void zi(InterfaceC316240CLb interfaceC316240CLb) {
        this.d = interfaceC316240CLb;
    }

    public final void Ai(LinkUserInfoCenterV2 linkUserInfoCenterV2) {
        Intrinsics.checkNotNullParameter(linkUserInfoCenterV2, "<set-?>");
        this.c = linkUserInfoCenterV2;
    }

    public final void Ci(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<set-?>");
        this.b = iRoom;
    }

    public final void oi(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.q = str;
    }

    public void pi(C0C9E c0c9e) {
        Intrinsics.checkNotNullParameter(c0c9e, "<set-?>");
        this.a = c0c9e;
    }

    public final void qi(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.i = str;
    }

    public final void si(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f5943m = str;
    }

    public final void ti(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.l = str;
    }

    public final void ui(C0CHL c0chl) {
        Intrinsics.checkNotNullParameter(c0chl, "<set-?>");
        this.g = c0chl;
    }

    public final void wi(C0CHK c0chk) {
        Intrinsics.checkNotNullParameter(c0chk, "<set-?>");
        this.f = c0chk;
    }

    public final void xi(C0CHZ c0chz) {
        Intrinsics.checkNotNullParameter(c0chz, "<set-?>");
        this.e = c0chz;
    }

    @Override // X.InterfaceC313270C9q
    public void LLZLL(C0CLR error) {
        Intrinsics.checkNotNullParameter(error, "error");
        C05H2.LIZ = false;
    }

    @Override // X.C0CL2, X.C0CL8
    public void onUserJoined(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C0C6Z.LIZ("onUserJoined");
    }

    @Override // X.InterfaceC313300C9t
    public void LLLLLJIL(ILeaveChannelResponse iLeaveChannelResponse) {
        this.j = 0L;
        this.q = C0BK6.LIZIZ(AudienceLeaveSourceEnum.AudienceLeave_Leave.getValue(), 0);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0C8U] */
    public MultiLinkBaseGuestLinkWidget(C0C9E dataHolder) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.a = dataHolder;
        this.i = "";
        this.l = "leave_normally";
        this.f5943m = "";
        this.p = "";
        this.q = "";
        this.f5944t = C1946107d2.LIZ.getValue();
        this.u = new CompositeDisposable();
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6((MultiLinkBaseGuestLinkWidget) this, 113));
        this.x = new C0CLV(this) { // from class: X.0C8U
            public final /* synthetic */ MultiLinkBaseGuestLinkWidget<T> LIZ;

            @Override // X.C0CLV
            public final String LIZIZ(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            @Override // X.C0CLV
            public final void LIZJ(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C0CLV
            public final String LIZLLL(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            @Override // X.C0CLV
            public final String LJ(C0CAF params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            @Override // X.C0CLV
            public final String LJFF(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            {
                this.LIZ = this;
            }

            @Override // X.C0CLV
            public final void LIZ(C641020OyP config) {
                Intrinsics.checkNotNullParameter(config, "config");
                this.LIZ.LJL(config);
            }
        };
    }

    @Override // X.InterfaceC313250C9o
    public void C(ILinkerMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C0CF8.LJIJJ("server_sys_kickout", new HashMap(), zh(), true);
        this.q = C0BK6.LIZIZ(AudienceLeaveSourceEnum.AudienceLeave_Kick_Out.getValue(), Integer.valueOf(message.getMLinkerSysKickOutContent().kickOutSource));
        this.l = "sys_kick_out";
        gd("sys_kick_out");
    }

    @Override // X.InterfaceC313260C9p
    public void LJJJJJL(Throwable th) {
        String message;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        C0C6Z.LIZIZ("join channel failed", message);
        C0CF8.LJJI("join_fail", th);
        this.dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(4));
        C0C7H.LJIIJ().LJIILL(0);
    }

    @Override // X.InterfaceC313250C9o
    public void LJLIIIL(ILinkerMessageBridge message) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(message, "message");
        ILinkerKickOutContent mKickOut = message.getMKickOut();
        if (mKickOut != null) {
            numValueOf = Integer.valueOf(mKickOut.getKickOutSource());
        } else {
            numValueOf = null;
        }
        this.q = C0BK6.LIZIZ(AudienceLeaveSourceEnum.AudienceLeave_Kick_Out.getValue(), numValueOf);
    }

    @Override // X.InterfaceC313250C9o
    public void LLJJJ(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (((int) message.getType()) == 3 && !TextUtils.isEmpty(message.getPrompts())) {
            String prompts = message.getPrompts();
            if (prompts == null) {
                prompts = "";
            }
            this.f5943m = prompts;
        }
        this.q = C0BK6.LIZIZ(AudienceLeaveSourceEnum.AudienceLeave_Kick_Out.getValue(), Integer.valueOf(message.getKickOutSource()));
        this.l = "kick_out";
        gd("kick_out");
    }

    public void gd(String reqFrom) {
        C0C8Q c0c8q;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        FK0();
        InterfaceC313180C9h interfaceC313180C9hGh = Mh().Gh();
        if (interfaceC313180C9hGh != null) {
            interfaceC313180C9hGh.LIZLLL(reqFrom, true);
        }
        C1EPS c1eps = this.r;
        if (c1eps != null) {
            c1eps.LIZJ();
        }
        InterfaceC316240CLb interfaceC316240CLb = this.d;
        if ((interfaceC316240CLb instanceof C0C8Q) && (c0c8q = (C0C8Q) interfaceC316240CLb) != null) {
            c0c8q.release();
        }
    }

    @Override // X.C0CL2, X.C0CL8
    public void onFirstRemoteAudioFrame(String str) {
        C1EPS c1eps = this.r;
        if (c1eps != null) {
            c1eps.LIZIZ();
        }
        if (TextUtils.equals(str, zh().LIZ()) && this.o > 0) {
            C0CKR.LJJIII(getScene(), System.currentTimeMillis() - this.o, this.p);
            this.o = 0L;
            this.p = "";
        }
    }

    @Override // X.InterfaceC313250C9o
    public void Hb(ILinkMicMessageBridge msg) {
        String rtcExtInfo;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C668970Q5s.LJII()) {
            ALogger.i("ttlive_multi_advance_link", "received invite msg");
            ILinkmicMediaInfoBridge guestLinkMicInfo = msg.getGuestLinkMicInfo();
            String liveCoreExtInfo = null;
            if (guestLinkMicInfo != null) {
                rtcExtInfo = guestLinkMicInfo.getRtcExtInfo();
            } else {
                rtcExtInfo = null;
            }
            ILinkmicMediaInfoBridge guestLinkMicInfo2 = msg.getGuestLinkMicInfo();
            if (guestLinkMicInfo2 != null) {
                liveCoreExtInfo = guestLinkMicInfo2.getLiveCoreExtInfo();
            }
            if (rtcExtInfo != null && (!StringsKt__StringsKt.isBlank(rtcExtInfo)) && liveCoreExtInfo != null && (!StringsKt__StringsKt.isBlank(liveCoreExtInfo))) {
                C0C58.LJIIL().LJIIJ = rtcExtInfo;
                C0C58.LJIIL().LJIIL = liveCoreExtInfo;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid link mic info ");
                sb.append(msg.getGuestLinkMicInfo());
                ALogger.e("ttlive_multi_advance_link", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC313250C9o
    public void u(ILinkMicMessageBridge message) {
        boolean z;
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
            return;
        }
        this.n = message.getBaseMessage().getCreateTime();
        this.o = message.getBaseMessage().getCreateTime();
        this.p = "apply";
    }

    private final void gi(String str) throws JSONException {
        String str2;
        boolean z;
        Long lValueOf;
        IRoom value;
        MultiLinkRoomScope multiLinkRoomScope = getMultiLinkRoomScope();
        if (multiLinkRoomScope != null) {
            ScopeManager.LIZ.getClass();
            if (ScopeManager.LJFF(multiLinkRoomScope, C0C8G.class) != null) {
                return;
            }
        }
        HashMap map = new HashMap();
        if (getMultiLinkRoomScope() == null) {
            str2 = "scope_null";
        } else {
            str2 = "service_null";
        }
        if (Nh() == null) {
            z = true;
        } else {
            z = false;
        }
        map.put(PushMessageHelper.ERROR_TYPE, str2);
        map.put("get_scope_is_null", String.valueOf(z));
        map.put("source", str);
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJLIIIJILLIZJL(map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": call in room[");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
        if (room != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("] error: ");
        sb.append(str2);
        sb.append(" getScopeIsNull: ");
        sb.append(z);
        sb.append(", stack = ");
        sb.append(Log.getStackTraceString(new Exception(str2)));
        ALogger.e("MultiLinkBaseGuestLinkWidget", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC313260C9p
    public void LJJLIL(C12M5<? extends IJoinChannelResult> response) {
        String token;
        long payCount;
        boolean paidLinkmic;
        List<IAnchorLinkUserBridge> linkedUsers;
        String idString;
        Intrinsics.checkNotNullParameter(response, "response");
        C1EPS c1eps = this.r;
        if (c1eps != null) {
            c1eps.LIZLLL();
        }
        if (!((Boolean) C0Q6W.f0.getValue(null, C0Q6W.LIZ[289])).booleanValue()) {
            C0C7H.LJIIJ().LJIILL(2);
        }
        IJoinChannelResult iJoinChannelResult = (IJoinChannelResult) response.LIZJ;
        if (iJoinChannelResult != null && (linkedUsers = iJoinChannelResult.getLinkedUsers()) != null) {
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
        C0C8S.LIZ(zh().getScene(), this.context);
        IJoinChannelResult iJoinChannelResult2 = (IJoinChannelResult) response.LIZJ;
        if (iJoinChannelResult2 != null && iJoinChannelResult2.getLinkedUsers() != null && C0Q6W.LJIILJJIL().LJI) {
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance((FlexModel) response.LIZJ);
            Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge");
            IJoinChannelResultBridge iJoinChannelResultBridge = (IJoinChannelResultBridge) flexOriginInstance;
            LinkUserInfoCenterV2 linkUserInfoCenterV2Hh = Hh();
            if ((linkUserInfoCenterV2Hh instanceof LinkUserInfoCenterV2) && linkUserInfoCenterV2Hh != null) {
                linkUserInfoCenterV2Hh.LJIL(iJoinChannelResultBridge);
            }
        }
        IJoinChannelResult iJoinChannelResult3 = (IJoinChannelResult) ((IJoinChannelResult) response.LIZJ).castToOrNull(IJoinChannelResult.class);
        IJoinChannelResult iJoinChannelResult4 = (IJoinChannelResult) response.LIZJ;
        if (iJoinChannelResult4 == null || (token = iJoinChannelResult4.getToken()) == null) {
            token = "";
        }
        this.i = token;
        if (iJoinChannelResult3 != null) {
            payCount = iJoinChannelResult3.getPayCount();
        } else {
            payCount = 0;
        }
        this.j = payCount;
        if (iJoinChannelResult3 != null) {
            paidLinkmic = iJoinChannelResult3.getPaidLinkmic();
        } else {
            paidLinkmic = false;
        }
        this.k = paidLinkmic;
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(7);
        Single<C12M5<ILinkmicAudienceSettingResponse>> audienceSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).getAudienceSettings(jSONArray.toString(), getMRoom().getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC1419010mvA) audienceSettings.compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(103), 140), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(104), 140));
        ((InterfaceC918970Zue) ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).fetchInteractEntrances(getMRoom().getId()).compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 307), 140), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(105), 140));
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJJI(long j, Exception exc) {
        C1EPS c1eps = this.r;
        if (c1eps != null) {
            c1eps.LIZJ();
        }
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJJIL(String str, long j) {
        Hh().getClass();
    }

    @Override // X.InterfaceC313360C9z
    public void LLLIIIIL(String reqFrom, boolean z) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        C0C58.LJIIL().LJJIIZI = "";
    }

    @Override // X.InterfaceC313310C9u
    public void e(IAudienceLinkReplyResult iAudienceLinkReplyResult, int i) {
        boolean z;
        InterfaceC267380ATd adventureService;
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
        }
    }

    public final void Uh(String str, boolean z) {
        boolean z2;
        InterfaceC316240CLb interfaceC316240CLb;
        LiveCore liveCore;
        InterfaceC267380ATd adventureService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (adventureService = iInteractService.getAdventureService()) != null && ((C300370BjE) adventureService).LIZIZ(true)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            ALogger.i("ttlive_multi_advance_link", "initLiveVideoClient return, cause: AdventureLinkService.interceptMultiLink");
            return;
        }
        C299980Bib.d.getClass();
        if (C299990Bic.LIZLLL(true)) {
            ALogger.i("ttlive_multi_advance_link", "initLiveVideoClient return, cause: GuestLinkContext.interceptMultiLink");
            return;
        }
        this.d = Lg(str, z);
        if (C309430Bxq.LJJJJIZL() && (interfaceC316240CLb = this.d) != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null) {
            liveCore.setDisplay(Qh());
        }
    }

    private final void Th(ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter, InterfaceC315330CHo interfaceC315330CHo) {
        C0CAJ c0caj = new C0CAJ();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        xi(new C0CHZ(this, iLinkUserInfoCenter, c0caj, interfaceC315330CHo, dataCenter, this));
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        wi(new C0CHK(this, iLinkUserInfoCenter, interfaceC315330CHo, dataCenter2));
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        ui(new C0CHL(this, iLinkUserInfoCenter, interfaceC315330CHo, dataCenter3));
        C665950PxW c665950PxW = new C665950PxW();
        Ih().LJIJJLI(c665950PxW);
        Pair pairLIZ = C183P.LIZ(MultiLinkBaseGuestLinkWidget$initLinkUserDataMergeCenter$pair$1.INSTANCE);
        C0C8O c0c8o = (C0C8O) pairLIZ.getFirst();
        c0c8o.Zk1().LIZLLL(Ih());
        c0c8o.al1().LIZLLL(c665950PxW);
        c0c8o.bl1().LIZLLL(Fh());
        C183Q.LIZ(C0C8O.class, c0c8o);
        this.u.add((Disposable) pairLIZ.getSecond());
        this.dataCenter.lambda$put$1("data_multi_link_data_merge_center_init", Boolean.TRUE);
    }

    @Override // X.InterfaceC313230C9m
    public void Zc(C312970C8m applyParams, long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(applyParams, "applyParams");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC313230C9m
    public void la(C312970C8m applyParams, long j, C12M5<? extends IApplyResult> response) {
        Intrinsics.checkNotNullParameter(applyParams, "applyParams");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    public final void Kg(OperateType operateType, int i, InterfaceC315710CJa<LinkCheckResult> consumer) {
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

    @Override // X.C0CL2, X.C0CL8
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
        C0C8Q c0c8q;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ;
        C0C8Q c0c8q2;
        String str;
        IVoiceWave voiceWave;
        IMicDress micDress;
        IVoiceWave voiceWave2;
        IImageModel mediumImg;
        List<String> urls;
        if (strArr != null && zArr != null) {
            int length = strArr.length;
            String interactId = zh().getInteractId();
            if (interactId == null) {
                interactId = "0";
            }
            for (int i = 0; i < length; i++) {
                if (TextUtils.equals(strArr[i], interactId) && zArr[i]) {
                    LinkUserInfoCenterV2 linkUserInfoCenterV2Hh = Hh();
                    String dressId = null;
                    if ((linkUserInfoCenterV2Hh instanceof LinkUserInfoCenterV2) && linkUserInfoCenterV2Hh != null && (iLinkPlayerInfoBridgeZ = linkUserInfoCenterV2Hh.z("", interactId)) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridgeZ)) {
                        InterfaceC316240CLb interfaceC316240CLb = this.d;
                        if ((interfaceC316240CLb instanceof C0C8Q) && (c0c8q2 = (C0C8Q) interfaceC316240CLb) != null) {
                            if (iLinkPlayerInfoBridgeZ != null && (micDress = iLinkPlayerInfoBridgeZ.getMicDress()) != null && (voiceWave2 = micDress.getVoiceWave()) != null && (mediumImg = voiceWave2.getMediumImg()) != null && (urls = mediumImg.getUrls()) != null) {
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

    @Override // X.C0CL2, X.C0CL8
    public void LJIJI(String str, TextureView textureView, int i, int i2) {
        long j = C0C7H.LJIIJ().LJ;
        if (TextUtils.equals(str, zh().LIZ()) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        if (TextUtils.equals(str, zh().LIZ()) && this.n > 0) {
            C0CB7.LJJJIL(getScene(), System.currentTimeMillis() - this.n);
            this.n = 0L;
        }
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
        long j = C0C7H.LJIIJ().LJ;
        if (TextUtils.equals(str, zh().LIZ()) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        if (TextUtils.equals(str, zh().LIZ()) && this.n > 0) {
            C0CB7.LJJJIL(getScene(), System.currentTimeMillis() - this.n);
            this.n = 0L;
        }
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
        long j = C0C7H.LJIIJ().LJ;
        if (TextUtils.equals(str, zh().LIZ()) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        if (TextUtils.equals(str, zh().LIZ()) && this.n > 0) {
            C0CB7.LJJJIL(getScene(), System.currentTimeMillis() - this.n);
            this.n = 0L;
        }
    }
}
