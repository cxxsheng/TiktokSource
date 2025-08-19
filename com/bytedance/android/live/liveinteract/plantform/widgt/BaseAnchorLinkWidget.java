package com.bytedance.android.live.liveinteract.plantform.widgt;

import X.C0BYY;
import X.C0C58;
import X.C0C6Z;
import X.C0C7H;
import X.C0C85;
import X.C0C8D;
import X.C0C8N;
import X.C0C8O;
import X.C0C8S;
import X.C0C9E;
import X.C0C9I;
import X.C0CAJ;
import X.C0CAO;
import X.C0CB7;
import X.C0CHK;
import X.C0CHL;
import X.C0CHZ;
import X.C0CJA;
import X.C0CJY;
import X.C0CKR;
import X.C0CL8;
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
import X.C309430Bxq;
import X.C309480Bxv;
import X.C309850ByW;
import X.C314530CEm;
import X.C315190CHa;
import X.C315550CIk;
import X.C315560CIl;
import X.C315690CIy;
import X.C316830CNi;
import X.C641020OyP;
import X.C665950PxW;
import X.C945080aal;
import X.InterfaceC1419010mvA;
import X.InterfaceC1702506eq;
import X.InterfaceC304490Bps;
import X.InterfaceC315330CHo;
import X.InterfaceC315710CJa;
import X.InterfaceC316240CLb;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.AnchorRtcLinkerContext;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.RtcManager;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.ILayerControl;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes52.dex */
public abstract class BaseAnchorLinkWidget<T extends ILinkUserInfo> extends C0C8D implements C0CL8, C0C9I, InterfaceC304490Bps {
    public C0C9E a;
    public IRoom b;
    public C0C85 c;
    public RtcManager d;
    public C0CHZ e;
    public C0CHK f;
    public C0CHL g;
    public int h;
    public String i;
    public final ArrayList<IBaseUser> j;
    public C0C8N k;
    public final HashMap<String, Long> l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<String, Long> f5939m;
    public String n;
    public final CompositeDisposable o;
    public boolean p;

    @Override // X.C0C9I
    public void C5(String str) {
    }

    public /* bridge */ /* synthetic */ void C7() {
    }

    public void D7(String str, IBaseUser user, ILinkMultiInviteResponse result) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    public abstract int Fh();

    @Override // X.C0C9I
    public void Kb(ILinkMicGuideMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0CL8
    public void LJIIIIZZ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CL8
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
    }

    public void LJIILIIL(String str, Throwable th) {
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
    public void LJJJJJL(Throwable th) {
    }

    public abstract void LJL(C641020OyP c641020OyP);

    @Override // X.C0C9F
    public void LJLJI(Throwable th) {
    }

    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    public void LLJJLIIIJLLLLLLLZ(String str, Throwable th) {
    }

    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // X.C0CL8
    public void LLLILZJ(String str) {
    }

    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // X.C0C9I
    public void LLLLIILL(String str, Throwable th) {
    }

    @Override // X.C0C9F
    public void LLLLLJIL(ILeaveChannelResponse iLeaveChannelResponse) {
    }

    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    public void Nf(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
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

    public abstract ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserCenter();

    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo296if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public void onPermitSuccess(String str) {
    }

    @Override // X.C0CL8
    public void onPushStreamQuality(long j, long j2) {
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0CL8
    public void onUserJoined(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public abstract InterfaceC316240CLb th();

    public final C0C9E xh() {
        return this.a;
    }

    public final int zh() {
        return this.h;
    }

    private final boolean Kh() {
        return C0Q6Z.LIZ();
    }

    public final void Lg() {
        this.j.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onStart() {
        super.onStart();
        Jg();
    }

    @Override // X.InterfaceC304490Bps
    /* renamed from: wh, reason: merged with bridge method [inline-methods] */
    public RtcManager getAnchorRtcManager() {
        return Eh();
    }

    public final C0CHL Ah() {
        C0CHL c0chl = this.g;
        if (c0chl != null) {
            return c0chl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkCrossRoomGameDataMergeCenter");
        return null;
    }

    public final C0C85 Bh() {
        C0C85 c0c85 = this.c;
        if (c0c85 != null) {
            return c0c85;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkManager");
        return null;
    }

    public final C0CHK Ch() {
        C0CHK c0chk = this.f;
        if (c0chk != null) {
            return c0chk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkRoomFightDataMergeCenter");
        return null;
    }

    public final C0CHZ Dh() {
        C0CHZ c0chz = this.e;
        if (c0chz != null) {
            return c0chz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkUserDataMergeCenter");
        return null;
    }

    public final RtcManager Eh() {
        RtcManager rtcManager = this.d;
        if (rtcManager != null) {
            return rtcManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rtcManager");
        return null;
    }

    public final void Th() {
        RtcManager rtcManagerEh = Eh();
        if (rtcManagerEh != null) {
            rtcManagerEh.g = this;
        }
    }

    public final IRoom getRoom() {
        IRoom iRoom = this.b;
        if (iRoom != null) {
            return iRoom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("room");
        return null;
    }

    private final void vh() {
        if (C309430Bxq.LJJIJL() && C309430Bxq.LJJI() && C309430Bxq.LJJIFFI()) {
            Eh().LJJLIIIJ("force open video talk anchor mic", true);
        }
    }

    @Override // X.C0C9F
    public void LJJJJZ() {
        vh();
        RtcManager rtcManagerEh = Eh();
        if (rtcManagerEh != null && rtcManagerEh.p) {
            Eh().LJLILLLLZI();
        } else {
            LJJJJ();
        }
    }

    public final boolean Vh() {
        return ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIJI();
    }

    public void LJFF() {
        C0C6Z.LIZ("start engine success");
        Iterator<IBaseUser> it = this.j.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IBaseUser next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            IBaseUser iBaseUser = next;
            Bh().LJI(iBaseUser.getIdString(), iBaseUser.getSecUid());
        }
        this.j.clear();
    }

    public void LJJJJ() {
        C0C7H.LJIIJ().LJIILL(0);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
        }
        RxBus.LIZJ().LIZ(new C0BYY(1));
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this.k);
        }
        if (C0Q6W.LJLJJI().LJIIL()) {
            getLinkUserCenter().I();
        } else {
            getLinkUserCenter().detach();
        }
        Bh().LJII(this);
        Bh().LIZIZ();
        RtcManager rtcManagerEh = Eh();
        if (rtcManagerEh != null && rtcManagerEh.p && !Vh()) {
            Eh().LJLILLLLZI();
        }
        this.o.dispose();
        QmiHandler.removeCallbacksAndMessages2(Eh().n, null);
        Dh().LJIL();
        Ch().LJIJJLI();
        Ah().LJIJJLI();
        C0C58.LJIIL().LJIILIIL(Boolean.FALSE);
    }

    private final void Jg() {
        if (this.p) {
            return;
        }
        this.p = true;
        Dh().LJJI();
        Dh().LJIJJ(new C307250BuK());
        Dh().LJIJJ(new C315190CHa());
        Dh().LJIJJ(new C315690CIy());
        Dh().LJIJJ(new C309480Bxv());
        C0CHZ c0chzDh = Dh();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        c0chzDh.LJIJJ(new C309850ByW(16, dataCenter));
        Dh().LJIJJLI(new C0CAO());
        Dh().LJIJJLI(new C0CJA(getLinkUserCenter()));
        Dh().LJIJJLI(new C315560CIl());
        Dh().LJIJJLI(new C0PO3());
        C0CHZ c0chzDh2 = Dh();
        RtcManager anchorRtcManager = getAnchorRtcManager();
        Intrinsics.checkNotNull(anchorRtcManager);
        c0chzDh2.LJIJJLI(new PaidLinkMicPlayModeHandler(this, anchorRtcManager, getLinkUserCenter(), this.dataCenter));
        C0CHZ c0chzDh3 = Dh();
        RtcManager anchorRtcManager2 = getAnchorRtcManager();
        Intrinsics.checkNotNull(anchorRtcManager2);
        c0chzDh3.LJIJJLI(new C315550CIk(anchorRtcManager2));
        Ch().LJIJJ();
        Ah().LJIJJ();
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        C316830CNi c316830CNiCreateRevRtcData;
        RtcManager rtcManagerEh;
        super.onCreate();
        Object obj = this.dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Sh((IRoom) obj);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Oh(new C0C85(dataCenter, this.a));
        C0C85 c0c85Bh = Bh();
        IMessageManager iMessageManager = c0c85Bh.b;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getKey(), c0c85Bh);
        }
        Uh(new RtcManager(getRoom(), this.a, null, true));
        if (!C0Q6W.LIZ() && (c316830CNiCreateRevRtcData = ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).createRevRtcData()) != null && (rtcManagerEh = Eh()) != null) {
            rtcManagerEh.LJJJJ(c316830CNiCreateRevRtcData.LIZIZ);
        }
        this.h = Fh();
        if (!C0Q6W.LJLJJI().LJIIL()) {
            getLinkUserCenter().LIZIZ();
        }
        Bh().LIZ(this);
        C0C8N c0c8n = new C0C8N(Eh());
        this.k = c0c8n;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("data_interact_anchor_param_change", c0c8n);
        }
        Pair pairLIZ = C183P.LIZ(BaseAnchorLinkWidget$onCreate$pair$1.INSTANCE);
        AnchorRtcLinkerContext anchorRtcLinkerContext = (AnchorRtcLinkerContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) anchorRtcLinkerContext.b.LIZ(anchorRtcLinkerContext, AnchorRtcLinkerContext.c[0])).LIZLLL(this);
        C183Q.LIZ("rtc_anchor_linker_service", (C1627510sLS) pairLIZ.getFirst());
        this.o.add((Disposable) pairLIZ.getSecond());
        Jh(getLinkUserCenter(), Eh());
    }

    public final void Mh(int i) {
        this.h = i;
    }

    @Override // X.C0C9F
    public void LJJJJJ(Throwable th) {
        ExceptionUtils.handleException(this.context, th);
    }

    public final void Lh(C0C9E c0c9e) {
        Intrinsics.checkNotNullParameter(c0c9e, "<set-?>");
        this.a = c0c9e;
    }

    public final void Nh(C0CHL c0chl) {
        Intrinsics.checkNotNullParameter(c0chl, "<set-?>");
        this.g = c0chl;
    }

    public final void Oh(C0C85 c0c85) {
        Intrinsics.checkNotNullParameter(c0c85, "<set-?>");
        this.c = c0c85;
    }

    public final void Qh(C0CHK c0chk) {
        Intrinsics.checkNotNullParameter(c0chk, "<set-?>");
        this.f = c0chk;
    }

    public final void Rh(C0CHZ c0chz) {
        Intrinsics.checkNotNullParameter(c0chz, "<set-?>");
        this.e = c0chz;
    }

    public final void Sh(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<set-?>");
        this.b = iRoom;
    }

    public final void Uh(RtcManager rtcManager) {
        Intrinsics.checkNotNullParameter(rtcManager, "<set-?>");
        this.d = rtcManager;
    }

    @Override // X.C0C9F
    public void LJJLIL(C12M5<IJoinChannelResultBridge> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (C0Q6W.LLIFFJFJJ() && Build.VERSION.SDK_INT >= 31) {
            Kg(response);
        } else {
            Ih(response);
        }
    }

    public BaseAnchorLinkWidget(C0C9E dataHolder) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.a = dataHolder;
        this.i = "";
        this.j = new ArrayList<>();
        this.l = new HashMap<>();
        this.f5939m = new HashMap<>();
        this.n = "";
        this.o = new CompositeDisposable();
    }

    private final void Kg(final C12M5<IJoinChannelResultBridge> c12m5) {
        ALogger.d("ttlive_link", "check anchor bluetooth permission");
        ArrayList arrayList = new ArrayList();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        arrayList.add(new C1GKM(context));
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>(this) { // from class: X.0C8K
            public final /* synthetic */ BaseAnchorLinkWidget<T> LIZ;

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) {
                ALogger.d("ttlive_link", "check anchor bluetooth permission!");
                this.LIZ.Ih(c12m5);
            }

            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                ALogger.d("ttlive_link", "check anchor bluetooth permission failed skip");
                this.LIZ.Ih(c12m5);
            }

            {
                this.LIZ = this;
            }
        });
    }

    @Override // X.C0CL8
    public void onFirstRemoteAudioFrame(String str) throws JSONException {
        String idString;
        IBaseUser iBaseUserO = getLinkUserCenter().O(str);
        if (iBaseUserO != null && (idString = iBaseUserO.getIdString()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.f5939m.get(idString);
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    C0CKR.LJJII(getScene(), jCurrentTimeMillis - jLongValue, this.n);
                }
                this.f5939m.remove(idString);
                this.n = "";
            }
        }
    }

    private final void Hh(String str) throws JSONException {
        String idString;
        IBaseUser iBaseUserO = getLinkUserCenter().O(str);
        if (iBaseUserO != null && (idString = iBaseUserO.getIdString()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.l.get(idString);
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    C0CB7.LJJIJ(getScene(), jCurrentTimeMillis - jLongValue);
                }
                this.l.remove(idString);
            }
            this.i = idString;
            C0C58.LJIIL().LJIJI.remove(this.i);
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

    @Override // X.C0C9I
    public void G1(ILinkMicMessageBridge message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        RtcManager rtcManagerEh = Eh();
        if (rtcManagerEh == null || !rtcManagerEh.p) {
            Bh().LJ();
        }
        if (this.f5939m.containsKey(message.getFromUserIdStr())) {
            this.f5939m.put(message.getFromUserIdStr(), Long.valueOf(System.currentTimeMillis()));
        }
        long messageId = message.getMessageId();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", Long.valueOf(messageId));
        C0CB7.LJLJJL("anchor_receive_admin_agree_msg", linkedHashMap);
        C0CKR.LJIJJ(message.getMessageId());
    }

    public void s3(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (((ILinkMicMessage) message.castTo(ILinkMicMessage.class)).getReplyType() == 1) {
            RtcManager rtcManagerEh = Eh();
            if (rtcManagerEh != null && rtcManagerEh.p) {
                return;
            }
            Bh().LJ();
            return;
        }
        if (!TextUtils.isEmpty(((ILinkMicMessage) message.castTo(ILinkMicMessage.class)).getReplyPrompts())) {
            ToastUtil.centerToast(((ILinkMicMessage) message.castTo(ILinkMicMessage.class)).getReplyPrompts());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a1d8);
        }
    }

    public final void Ih(C12M5<IJoinChannelResultBridge> c12m5) {
        List<IAnchorLinkUserBridge> linkedUsers;
        this.dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(7));
        C0C8S.LIZ(this.a.getScene(), this.context);
        RtcManager.LJLIL(Eh(), th(), this, 12);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(7);
        Single<C12M5<ILinkmicAudienceSettingResponse>> audienceSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).getAudienceSettings(jSONArray.toString(), getRoom().getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC1419010mvA) audienceSettings.compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(94), 138), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(95), 138));
        ((InterfaceC918970Zue) ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).fetchInteractEntrances(getRoom().getId()).compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 304), 138), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(96), 138));
        IJoinChannelResultBridge iJoinChannelResultBridge = c12m5.LIZJ;
        if (iJoinChannelResultBridge != null && (linkedUsers = iJoinChannelResultBridge.getLinkedUsers()) != null && C0Q6W.LJIILJJIL().LJI) {
            getLinkUserCenter().A(KotlinTypeUtilsKt.LIZ(linkedUsers), c12m5.LIZJ.getClientUIInfo(), c12m5.LIZJ.getVersion(), "joinChannel");
        }
    }

    public void LJJIJLIJ(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (Kh()) {
            RtcManager rtcManagerEh = Eh();
            if (rtcManagerEh == null || !rtcManagerEh.p) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.l.put(user.getIdString(), Long.valueOf(jCurrentTimeMillis));
                this.f5939m.put(user.getIdString(), Long.valueOf(jCurrentTimeMillis));
                this.n = "apply";
                Bh().LJ();
            }
            Bh().LJI(user.getIdString(), user.getSecUid());
            return;
        }
        RtcManager rtcManagerEh2 = Eh();
        if (rtcManagerEh2 != null && rtcManagerEh2.p) {
            this.f5939m.put(user.getIdString(), Long.valueOf(System.currentTimeMillis()));
            this.n = "apply";
            Bh().LJI(user.getIdString(), user.getSecUid());
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.l.put(user.getIdString(), Long.valueOf(jCurrentTimeMillis2));
        this.f5939m.put(user.getIdString(), Long.valueOf(jCurrentTimeMillis2));
        this.n = "apply";
        Ig(user);
        Bh().LJ();
    }

    public void LJJI(long j, Exception exc) {
        uh(this.h, "stop_on_rtc_error");
    }

    public final void uh(int i, String requestFrom) {
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        C314530CEm.LJIIIZ();
        Bh().LIZJ(i, requestFrom);
        this.j.clear();
    }

    public void LJII(long j, Exception exc) {
        ALogger.e("ttlive_link", exc);
        this.j.clear();
        C0C85 c0c85Bh = Bh();
        c0c85Bh.g.clear();
        c0c85Bh.h.clear();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
        }
    }

    public void LLILIL(long j, Exception exc) {
        C0C7H.LJIIJ().LJIILL(0);
        this.dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
        RxBus.LIZJ().LIZ(new C0BYY(1));
    }

    private final void Jh(ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter, InterfaceC315330CHo interfaceC315330CHo) {
        C0CAJ c0caj = new C0CAJ();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Rh(new C0CHZ(this, iLinkUserInfoCenter, c0caj, interfaceC315330CHo, dataCenter, this));
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        Qh(new C0CHK(this, iLinkUserInfoCenter, interfaceC315330CHo, dataCenter2));
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        Nh(new C0CHL(this, iLinkUserInfoCenter, interfaceC315330CHo, dataCenter3));
        C665950PxW c665950PxW = new C665950PxW();
        Dh().LJIJJLI(c665950PxW);
        Pair pairLIZ = C183P.LIZ(BaseAnchorLinkWidget$initLinkUserDataMergeCenter$pair$1.INSTANCE);
        C0C8O c0c8o = (C0C8O) pairLIZ.getFirst();
        c0c8o.Zk1().LIZLLL(Dh());
        c0c8o.al1().LIZLLL(c665950PxW);
        c0c8o.bl1().LIZLLL(Ch());
        C183Q.LIZ(C0C8O.class, c0c8o);
        this.o.add((Disposable) pairLIZ.getSecond());
    }

    public void LJJIL(String str, long j) {
        String idString;
        if (j == 1 && C0Q6W.LJIIJJI()) {
            String str2 = "";
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = getLinkUserCenter().z("", str);
            if (iLinkPlayerInfoBridgeZ != null) {
                IBaseUser user = iLinkPlayerInfoBridgeZ.getUser();
                if (user != null) {
                    Bh().LJFF(user.getIdString(), user.getSecUid(), "rtc_user_lost");
                }
                IBaseUser user2 = iLinkPlayerInfoBridgeZ.getUser();
                if (user2 != null && (idString = user2.getIdString()) != null) {
                    str2 = idString;
                }
            }
            C0CB7.LJJIII(str2);
        }
        getLinkUserCenter().M(str);
    }

    public void LJIJI(String str, TextureView textureView, int i, int i2) {
        Hh(str);
    }

    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
        Hh(str);
    }

    public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
        Hh(str);
    }
}
