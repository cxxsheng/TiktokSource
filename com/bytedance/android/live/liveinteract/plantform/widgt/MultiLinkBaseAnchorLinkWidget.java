package com.bytedance.android.live.liveinteract.plantform.widgt;

import X.C0BYY;
import X.C0C58;
import X.C0C7H;
import X.C0C8D;
import X.C0C8G;
import X.C0C8N;
import X.C0C8O;
import X.C0C8S;
import X.C0C8T;
import X.C0C8V;
import X.C0C8W;
import X.C0C8X;
import X.C0C8Z;
import X.C0C9E;
import X.C0CAJ;
import X.C0CAO;
import X.C0CB7;
import X.C0CBI;
import X.C0CHK;
import X.C0CHL;
import X.C0CHZ;
import X.C0CJA;
import X.C0CJY;
import X.C0CKR;
import X.C0CL2;
import X.C0CLR;
import X.C0CLV;
import X.C0PAR;
import X.C0PO3;
import X.C0Q6W;
import X.C0Q6Z;
import X.C12M5;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C1GKM;
import X.C21248617yr;
import X.C304610Bq4;
import X.C307250BuK;
import X.C309360Bxj;
import X.C309480Bxv;
import X.C309850ByW;
import X.C314530CEm;
import X.C315190CHa;
import X.C315200CHb;
import X.C315550CIk;
import X.C315560CIl;
import X.C315690CIy;
import X.C316830CNi;
import X.C641020OyP;
import X.C665950PxW;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1702506eq;
import X.InterfaceC304490Bps;
import X.InterfaceC313210C9k;
import X.InterfaceC313280C9r;
import X.InterfaceC313400CAd;
import X.InterfaceC315330CHo;
import X.InterfaceC315710CJa;
import X.InterfaceC316240CLb;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.AnchorRtcLinkerContext;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.multilink.external.api.core.scope.MultiLinkRoomScope;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.ILayerControl;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes52.dex */
public abstract class MultiLinkBaseAnchorLinkWidget<T extends ILinkUserInfo> extends C0C8D implements C0CL2, InterfaceC313280C9r, InterfaceC304490Bps {
    public C0C9E a;
    public IRoom b;
    public LinkUserInfoCenterV2 c;
    public C0CHZ d;
    public C0CHK e;
    public C0CHL f;
    public int g;
    public final C0C8T h;
    public String i;
    public final ArrayList<IBaseUser> j;
    public C0C8N k;
    public final HashMap<Long, Long> l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<String, Long> f5942m;
    public String n;
    public CompositeDisposable o;
    public boolean p;

    public abstract LinkUserInfoCenterV2 Ah();

    public /* bridge */ /* synthetic */ void C7() {
    }

    public void Da(C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    public abstract int Hh();

    public void Ia(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    public void Je(IBaseUser user, Throwable th) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    public /* bridge */ /* synthetic */ void LJFF() {
    }

    public /* bridge */ /* synthetic */ void LJII(long j, Exception exc) {
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJIIIIZZ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
    }

    public void LJIILIIL(String uid, Throwable th) {
        Intrinsics.checkNotNullParameter(uid, "uid");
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

    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // X.InterfaceC313350C9y
    public void LJJJJJ(Throwable th) {
    }

    public void LJJJJJL(Throwable th) {
    }

    public void LJJJJZ() {
    }

    public abstract void LJL(C641020OyP c641020OyP);

    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // X.C0CL2, X.C0CL8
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

    public void Qh(List invitedList, List list) {
        Intrinsics.checkNotNullParameter(invitedList, "invitedList");
    }

    @Override // X.C0CL2
    public void R1() {
    }

    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public /* bridge */ /* synthetic */ void i4() {
        C0C8Z.LJIJI(this);
    }

    @Override // X.C0CL2
    public void i8() {
    }

    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public void onPermitSuccess(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // X.C0CL2, X.C0CL8
    public void onPushStreamQuality(long j, long j2) {
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0CL2, X.C0CL8
    public void onUserJoined(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public abstract InterfaceC316240CLb th();

    public final CompositeDisposable getCompositeDisposable() {
        return this.o;
    }

    public final C0C9E vh() {
        return this.a;
    }

    public final int wh() {
        return this.g;
    }

    private final boolean Nh() {
        return C0Q6Z.LIZ();
    }

    public final void Lg() {
        this.j.clear();
    }

    public final boolean Mh() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onStart() {
        super.onStart();
        Jg();
    }

    @Override // X.InterfaceC313270C9q
    public void B() {
        RxBus.LIZJ().LIZ(new C0C8V("MultiLinkBaseAnchorLinkWidget onLinkSuccess"));
    }

    public final C0CHZ Bh() {
        C0CHZ c0chz = this.d;
        if (c0chz != null) {
            return c0chz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkUserDataMergeCenter");
        return null;
    }

    public final LinkUserInfoCenterV2 Ch() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.c;
        if (linkUserInfoCenterV2 != null) {
            return linkUserInfoCenterV2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mInfoCenter");
        return null;
    }

    public final C0C8G Eh() {
        return (C0C8G) getScopeServiceInMultiLinkRoom(C0C8G.class);
    }

    public final C0C8G Fh() {
        return (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
    }

    public void LJJJJ() {
        RxBus.LIZJ().LIZ(new C0C8W("MultiLinkBaseAnchorLinkWidget onEndSuccess"));
    }

    public void LLLLLLLZIL() {
        RxBus.LIZJ().LIZ(new C0C8X("MultiLinkBaseAnchorLinkWidget onLinkSuccess"));
    }

    public final void Zh() {
        C0CBI anchorRtcManager = getAnchorRtcManager();
        if (anchorRtcManager != null) {
            anchorRtcManager.LJIILJJIL(this);
        }
    }

    @Override // X.InterfaceC304490Bps
    public C0CBI getAnchorRtcManager() {
        C0C8G c0c8gFh = Fh();
        if (c0c8gFh != null) {
            return c0c8gFh.LJLJLJ();
        }
        return null;
    }

    public IRoom getMRoom() {
        IRoom iRoom = this.b;
        if (iRoom != null) {
            return iRoom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoom");
        return null;
    }

    public final C0CHL xh() {
        C0CHL c0chl = this.f;
        if (c0chl != null) {
            return c0chl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkCrossRoomGameDataMergeCenter");
        return null;
    }

    public final C0CHK zh() {
        C0CHK c0chk = this.e;
        if (c0chk != null) {
            return c0chk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkRoomFightDataMergeCenter");
        return null;
    }

    private final void Lh() {
        IRoom mRoom = getMRoom();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Xh(new LinkUserInfoCenterV2(mRoom, dataCenter));
        Ah().LIZIZ();
    }

    public final ILinkMediaManager Dh() {
        InterfaceC313400CAd interfaceC313400CAdMw = Eh().mw();
        if (interfaceC313400CAdMw != null) {
            return interfaceC313400CAdMw.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        super.onResume();
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null) {
            c0c8g.onResume();
        }
    }

    public void p4() {
        C0C7H.LJIIJ().LJIILL(0);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
        }
        RxBus.LIZJ().LIZ(new C0BYY(1));
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC313210C9k interfaceC313210C9kR1;
        super.onDestroy();
        Oh("onDestroy");
        C0C8G c0c8gFh = Fh();
        if (c0c8gFh != null && (interfaceC313210C9kR1 = c0c8gFh.r1()) != null) {
            interfaceC313210C9kR1.LIZJ(this);
        }
        C0C8G c0c8gFh2 = Fh();
        if (c0c8gFh2 != null && (interfaceC313400CAdMw = c0c8gFh2.mw()) != null) {
            interfaceC313400CAdMw.LJIILJJIL(this.h);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this.k);
        }
        Ah().detach();
        this.o.dispose();
        Bh().LJIL();
        zh().LJIJJLI();
        xh().LJIJJLI();
        C0C58.LJIIL().LJIILIIL(Boolean.FALSE);
    }

    private final void Jg() {
        if (this.p) {
            return;
        }
        this.p = true;
        Bh().LJJI();
        Bh().LJIJJ(new C307250BuK());
        Bh().LJIJJ(new C315190CHa());
        Bh().LJIJJ(new C315690CIy());
        Bh().LJIJJ(new C309480Bxv());
        C0CHZ c0chzBh = Bh();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        c0chzBh.LJIJJ(new C309850ByW(this.g, dataCenter));
        Bh().LJIJJ(new C315200CHb());
        Bh().LJIJJLI(new C0CAO());
        Bh().LJIJJLI(new C0CJA(Ah()));
        Bh().LJIJJLI(new C315560CIl());
        Bh().LJIJJLI(new C0PO3());
        C0CHZ c0chzBh2 = Bh();
        C0CBI anchorRtcManager = getAnchorRtcManager();
        Intrinsics.checkNotNull(anchorRtcManager);
        c0chzBh2.LJIJJLI(new PaidLinkMicPlayModeHandler(this, anchorRtcManager, Ah(), this.dataCenter));
        C0CHZ c0chzBh3 = Bh();
        C0CBI anchorRtcManager2 = getAnchorRtcManager();
        Intrinsics.checkNotNull(anchorRtcManager2);
        c0chzBh3.LJIJJLI(new C315550CIk(anchorRtcManager2));
        zh().LJIJJ();
        xh().LJIJJ();
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() throws JSONException {
        C316830CNi c316830CNiCreateRevRtcData;
        C0CBI anchorRtcManager;
        super.onCreate();
        Oh("onCreate");
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJI(this);
        }
        InterfaceC313400CAd interfaceC313400CAdMw = Eh().mw();
        if (interfaceC313400CAdMw != null) {
            interfaceC313400CAdMw.LJIILL(this.h, true);
        }
        Object obj = this.dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Yh((IRoom) obj);
        Lh();
        if (!C0Q6W.LIZ() && (c316830CNiCreateRevRtcData = ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).createRevRtcData()) != null && (anchorRtcManager = getAnchorRtcManager()) != null) {
            anchorRtcManager.LJJJJ(c316830CNiCreateRevRtcData.LIZIZ);
        }
        this.g = Hh();
        C0C8N c0c8n = new C0C8N(getAnchorRtcManager());
        this.k = c0c8n;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("data_interact_anchor_param_change", c0c8n);
        }
        Pair pairLIZ = C183P.LIZ(MultiLinkBaseAnchorLinkWidget$onCreate$pair$1.INSTANCE);
        AnchorRtcLinkerContext anchorRtcLinkerContext = (AnchorRtcLinkerContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) anchorRtcLinkerContext.b.LIZ(anchorRtcLinkerContext, AnchorRtcLinkerContext.c[0])).LIZLLL(this);
        C183Q.LIZ("rtc_anchor_linker_service", (C1627510sLS) pairLIZ.getFirst());
        this.o.add((Disposable) pairLIZ.getSecond());
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ah = Ah();
        C0CBI anchorRtcManager2 = getAnchorRtcManager();
        Intrinsics.checkNotNull(anchorRtcManager2);
        Kh(linkUserInfoCenterV2Ah, anchorRtcManager2);
    }

    public final void Th(int i) {
        this.g = i;
    }

    public final void Rh(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.o = compositeDisposable;
    }

    public final void Sh(C0C9E c0c9e) {
        Intrinsics.checkNotNullParameter(c0c9e, "<set-?>");
        this.a = c0c9e;
    }

    public final void Uh(C0CHL c0chl) {
        Intrinsics.checkNotNullParameter(c0chl, "<set-?>");
        this.f = c0chl;
    }

    public final void Vh(C0CHK c0chk) {
        Intrinsics.checkNotNullParameter(c0chk, "<set-?>");
        this.e = c0chk;
    }

    public final void Wh(C0CHZ c0chz) {
        Intrinsics.checkNotNullParameter(c0chz, "<set-?>");
        this.d = c0chz;
    }

    public final void Xh(LinkUserInfoCenterV2 linkUserInfoCenterV2) {
        Intrinsics.checkNotNullParameter(linkUserInfoCenterV2, "<set-?>");
        this.c = linkUserInfoCenterV2;
    }

    public void Yh(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<set-?>");
        this.b = iRoom;
    }

    public void LLZLL(C0CLR error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.j.clear();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0C8T] */
    public MultiLinkBaseAnchorLinkWidget(C0C9E dataHolder) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.a = dataHolder;
        this.h = new C0CLV(this) { // from class: X.0C8T
            public final /* synthetic */ MultiLinkBaseAnchorLinkWidget<T> LIZ;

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
        this.i = "";
        this.j = new ArrayList<>();
        this.l = new HashMap<>();
        this.f5942m = new HashMap<>();
        this.n = "";
        this.o = new CompositeDisposable();
    }

    public final void Kg(final IJoinChannelResult iJoinChannelResult) {
        ALogger.d("ttlive_link", "check anchor bluetooth permission");
        ArrayList arrayList = new ArrayList();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        arrayList.add(new C1GKM(context));
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>(this) { // from class: X.0C8R
            public final /* synthetic */ MultiLinkBaseAnchorLinkWidget<T> LIZ;

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) {
                ALogger.d("ttlive_link", "check anchor bluetooth permission!");
                this.LIZ.Jh(iJoinChannelResult);
            }

            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                ALogger.d("ttlive_link", "check anchor bluetooth permission failed skip");
                this.LIZ.Jh(iJoinChannelResult);
            }

            {
                this.LIZ = this;
            }
        });
    }

    public void LJJLIL(C12M5<? extends IJoinChannelResult> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (C0Q6W.LLIFFJFJJ() && Build.VERSION.SDK_INT >= 31) {
            Kg((IJoinChannelResult) response.LIZJ);
        } else {
            Jh((IJoinChannelResult) response.LIZJ);
        }
    }

    @Override // X.C0CL2, X.C0CL8
    public void onFirstRemoteAudioFrame(String str) {
        String idString;
        IBaseUser iBaseUserO = Ah().O(str);
        if (iBaseUserO != null && (idString = iBaseUserO.getIdString()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.f5942m.get(idString);
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    C0CKR.LJJII(getScene(), jCurrentTimeMillis - jLongValue, this.n);
                }
                this.f5942m.remove(idString);
                this.n = "";
            }
        }
    }

    private final void Ig(IBaseUser iBaseUser) {
        IBaseUser next;
        Iterator<IBaseUser> it = this.j.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                IBaseUser iBaseUser2 = next;
                if (Intrinsics.areEqual(iBaseUser2.getIdString(), iBaseUser.getIdString()) && Intrinsics.areEqual(iBaseUser2.getSecUid(), iBaseUser.getSecUid())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IBaseUser iBaseUser3 = next;
        if (iBaseUser3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("user already in permitting list ");
            sb.append(iBaseUser3.getIdString());
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        this.j.add(iBaseUser);
    }

    private final void Ih(String str) throws JSONException {
        String idString;
        IBaseUser iBaseUserO = Ah().O(str);
        if (iBaseUserO != null && (idString = iBaseUserO.getIdString()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.l.get(StringsKt__StringNumberConversionsKt.toLongOrNull(idString));
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    C0CB7.LJJIJ(getScene(), jCurrentTimeMillis - jLongValue);
                }
                TypeIntrinsics.asMutableMap(this.l).remove(StringsKt__StringNumberConversionsKt.toLongOrNull(idString));
            }
            this.i = idString;
            C0C58.LJIIL().LJIJI.remove(this.i);
        }
    }

    private final void Oh(String str) throws JSONException {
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
        if (Fh() == null) {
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
        ALogger.e("MultiLinkBaseAnchorLinkWidget", StringBuilderCache.release(sb));
    }

    public final void Jh(IJoinChannelResult iJoinChannelResult) {
        List<? extends IAnchorLinkUserBridge> arrayList;
        this.dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(7));
        C0C8S.LIZ(this.a.getScene(), this.context);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(7);
        Single<C12M5<ILinkmicAudienceSettingResponse>> audienceSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).getAudienceSettings(jSONArray.toString(), getMRoom().getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC1419010mvA) audienceSettings.compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(100), 139), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(101), 139));
        ((InterfaceC918970Zue) ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).fetchInteractEntrances(getMRoom().getId()).compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 306), 139), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(102), 139));
        if (iJoinChannelResult != null && C0Q6W.LJIILJJIL().LJI) {
            List<IAnchorLinkUserBridge> linkedUsers = iJoinChannelResult.getLinkedUsers();
            if (linkedUsers != null) {
                arrayList = ModelXCastToKt.castToRealModelList(linkedUsers);
            } else {
                arrayList = null;
            }
            LinkUserInfoCenterV2 linkUserInfoCenterV2Ah = Ah();
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            linkUserInfoCenterV2Ah.A(arrayList, iJoinChannelResult.getClientUiInfo(), iJoinChannelResult.getVersion(), "joinChannel");
        }
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJJI(long j, Exception exc) {
        uh(this.g, "stop_on_rtc_error");
    }

    public void N(IBaseUser user, List<? extends INoticeInfo> list) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    public void ia(IBaseUser user, Throwable th) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    public final void uh(int i, String requestFrom) {
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        C314530CEm.LJIIIZ();
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LIZLLL(requestFrom);
        }
        this.j.clear();
    }

    public void LLILIL(long j, Exception exc) {
        C0C7H.LJIIJ().LJIILL(0);
        this.dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
        RxBus.LIZJ().LIZ(new C0BYY(1));
    }

    public void LJJIL(String str, long j) {
        String idString;
        InterfaceC313210C9k interfaceC313210C9kR1;
        if (j == 1 && C0Q6W.LJIIJJI()) {
            String str2 = "";
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = Ah().z("", str);
            if (iLinkPlayerInfoBridgeZ != null) {
                IBaseUser user = iLinkPlayerInfoBridgeZ.getUser();
                if (user != null && (interfaceC313210C9kR1 = Eh().r1()) != null) {
                    interfaceC313210C9kR1.LJFF(user, "rtc_user_lost");
                }
                IBaseUser user2 = iLinkPlayerInfoBridgeZ.getUser();
                if (user2 != null && (idString = user2.getIdString()) != null) {
                    str2 = idString;
                }
            }
            C0CB7.LJJIII(str2);
        }
        Ah().getClass();
    }

    private final void Kh(ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter, InterfaceC315330CHo interfaceC315330CHo) {
        C0CAJ c0caj = new C0CAJ();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Wh(new C0CHZ(this, iLinkUserInfoCenter, c0caj, interfaceC315330CHo, dataCenter, this));
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        Vh(new C0CHK(this, iLinkUserInfoCenter, interfaceC315330CHo, dataCenter2));
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        Uh(new C0CHL(this, iLinkUserInfoCenter, interfaceC315330CHo, dataCenter3));
        C665950PxW c665950PxW = new C665950PxW();
        Bh().LJIJJLI(c665950PxW);
        Pair pairLIZ = C183P.LIZ(MultiLinkBaseAnchorLinkWidget$initLinkUserDataMergeCenter$pair$1.INSTANCE);
        C0C8O c0c8o = (C0C8O) pairLIZ.getFirst();
        c0c8o.Zk1().LIZLLL(Bh());
        c0c8o.al1().LIZLLL(c665950PxW);
        c0c8o.bl1().LIZLLL(zh());
        C183Q.LIZ(C0C8O.class, c0c8o);
        this.o.add((Disposable) pairLIZ.getSecond());
        this.dataCenter.lambda$put$1("data_multi_link_data_merge_center_init", Boolean.TRUE);
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJIJI(String str, TextureView textureView, int i, int i2) {
        Ih(str);
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) throws JSONException {
        Ih(str);
    }

    @Override // X.C0CL2, X.C0CL8
    public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
        Ih(str);
    }
}
