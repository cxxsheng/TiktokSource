package com.bytedance.android.live.liveinteract.voicechat.subtitle;

import X.AbstractC19783912Ly;
import X.AnonymousClass0681;
import X.C0C3S;
import X.C0C3T;
import X.C0C5R;
import X.C0C6O;
import X.C0C8D;
import X.C0C8G;
import X.C0C93;
import X.C0CBI;
import X.C0CKT;
import X.C0CLA;
import X.C0CLQ;
import X.C0CLR;
import X.C0Q35;
import X.C0Q6W;
import X.C0Q6X;
import X.C0Q93;
import X.C0Q98;
import X.C0Q99;
import X.C0Q9A;
import X.C0Q9C;
import X.C0Q9D;
import X.C0Q9I;
import X.C0Q9J;
import X.C0Q9K;
import X.C0Q9M;
import X.C0Q9N;
import X.C0Q9O;
import X.C1119600f8F;
import X.C12M5;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C289910BHu;
import X.C297540Bef;
import X.C299920BiV;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310350BzK;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C666200Pxv;
import X.C666310Py6;
import X.C669130Q6i;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC311660C3l;
import X.InterfaceC314510CEk;
import X.InterfaceC316000CKd;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC669940Q9l;
import Y.AConsumerS102S0100000_15;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.android.livesdk.chatroom.model.interact.SubtitleEventType;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateSubtitleType;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitAudioSubtitleCheckInContent;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitAudioSubtitleCloseContent;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitAudioSubtitleStartContent;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage;
import com.bytedance.android.livesdk.message.model.IMainLinkmicProfitAudioSubtitleStartContent;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.bytertc.engine.type.SubtitleConfig;
import com.ss.bytertc.engine.type.SubtitleMode;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS107S0201000_15;
import kotlin.jvm.internal.ALambdaS3S1200100_6;
import kotlin.jvm.internal.ALambdaS85S0110000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LinkmicSubtitleBusinessWidget extends C0C8D implements C0C6O, C0CLA, OnMessageListener, AnonymousClass0681, Observer<KVData> {
    public static final int x = UtilityKotlinExtentionsKt.LJIIJ(52);
    public static final int y = UtilityKotlinExtentionsKt.LJIIJ(32);
    public IMessageManager b;
    public ILinkMediaManager c;
    public InterfaceC639450Ovs d;
    public C0Q9C e;
    public long f;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5973m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f5974t;
    public int u;
    public boolean w;
    public final CompositeDisposable a = new CompositeDisposable();
    public final CopyOnWriteArrayList<InterfaceC669940Q9l> g = new CopyOnWriteArrayList<>();
    public final Map<String, Boolean> h = new LinkedHashMap();
    public final ArrayList<ILinkPlayerInfoBridge> i = new ArrayList<>();
    public final ArrayList<String> j = new ArrayList<>();
    public boolean v = C669130Q6i.LIZLLL(isAnchor());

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

    public void Dh() {
    }

    public void Eh() {
    }

    @Override // X.InterfaceC313320C9v
    public final void Fb(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.C0CLA
    public final void K9(ILinkMicMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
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
    public final void LLZZ(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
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
    public final void Z1(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC316070CKk
    public final void Z6(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC316080CKl
    public final void ab(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC313320C9v
    public final void cb(long j, InterfaceC316240CLb client) {
        Intrinsics.checkNotNullParameter(client, "client");
    }

    @Override // X.InterfaceC316060CKj
    public final void e5(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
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
    public final void n7(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC316260CLd
    public final /* synthetic */ void o0() {
    }

    @Override // X.InterfaceC316080CKl
    public final void oe(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC316290CLg
    public final void p3(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC316260CLd
    public final /* synthetic */ void q0() {
    }

    @Override // X.InterfaceC316290CLg
    public final void q1(long j, Client client) {
        Intrinsics.checkNotNullParameter(client, "client");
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

    @Override // X.C0C8F
    public final int getScene() {
        return C309430Bxq.LJ();
    }

    public final boolean isAnchor() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
    }

    public final boolean Ah() {
        if (C669130Q6i.LIZ() && this.v) {
            return true;
        }
        return false;
    }

    public final IRoom getRoom() {
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
    }

    public final C0Q9C th() {
        C0Q9C c0q9c = this.e;
        if (c0q9c != null) {
            return c0q9c;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
        return null;
    }

    public void Ig() {
        C0CBI c0cbiLJLJLJ;
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJIJJ(this);
        }
    }

    public void Ih() {
        if (Ah()) {
            C0Q9K.c.getClass();
            C0C5R c0c5rLIZ = C0Q9O.LIZ();
            if (c0c5rLIZ != null) {
                c0c5rLIZ.i1();
            }
        }
    }

    public boolean Jg() {
        if ((!C0Q35.LIZLLL(getRoom()) || !C0Q35.LIZ(C309430Bxq.LJI(), this.w)) && !Ah()) {
            return false;
        }
        return true;
    }

    public void Jh() {
        if (Ah()) {
            C0Q9K.c.getClass();
            C0C5R c0c5rLIZ = C0Q9O.LIZ();
            if (c0c5rLIZ != null) {
                c0c5rLIZ.v1();
            }
        }
    }

    public boolean Kg() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() != 5) {
            return true;
        }
        return false;
    }

    public void Lh() {
        C0CBI c0cbiLJLJLJ;
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJII(this);
        }
    }

    public boolean Wh() {
        List<Long> playModes;
        ILinkerDetail linkerDetail = getRoom().getLinkerDetail();
        if (linkerDetail != null) {
            playModes = linkerDetail.getPlayModes();
        } else {
            playModes = null;
        }
        return LinkMicPlayMode.hasAudioSubtitlePlayMode(playModes);
    }

    @Override // X.C0C6O
    public final boolean isRecording() {
        Boolean bool = (Boolean) ((LinkedHashMap) this.h).get("recording");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public Boolean zh() {
        C0CBI c0cbiLJLJLJ;
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            return Boolean.valueOf(c0cbiLJLJLJ.LJJ());
        }
        return null;
    }

    public boolean Bh() {
        C0C3T c0c3t;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C0C3T.d.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC311660C3l.class);
        if (c1627510sLSLJFF instanceof C0C3T) {
            c0c3t = (C0C3T) c1627510sLSLJFF;
        } else {
            c0c3t = null;
        }
        if ((c0c3t == null || (interfaceC1162204ZtZk1 = c0c3t.Zk1()) == null || !interfaceC1162204ZtZk1.getValue().booleanValue()) && !Ah()) {
            return false;
        }
        return true;
    }

    public void Fh() {
        if (Ah() && !isAnchor() && Intrinsics.areEqual(zh(), Boolean.FALSE)) {
            C0Q9K.c.getClass();
            C0C5R c0c5rLIZ = C0Q9O.LIZ();
            if (c0c5rLIZ != null) {
                c0c5rLIZ.i1();
            }
        }
    }

    public void Hh() {
        if (Ah() && !isAnchor() && Intrinsics.areEqual(zh(), Boolean.FALSE)) {
            C0Q9K.c.getClass();
            C0C5R c0c5rLIZ = C0Q9O.LIZ();
            if (c0c5rLIZ != null) {
                c0c5rLIZ.v1();
            }
        }
    }

    public final void Lg() {
        if (!Bh() && !C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
            C0Q9J.c.getClass();
            C0Q9M c0q9mLIZ = C0Q9N.LIZ();
            if (c0q9mLIZ != null) {
                c0q9mLIZ.H0();
                return;
            }
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", Integer.valueOf(SubtitleEventType.CLEAR.ordinal()));
        Mh(jsonObject);
    }

    public ArrayList<ILinkPlayerInfoBridge> uh() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection<? extends ILinkPlayerInfoBridge> onlineUserList;
        ArrayList<ILinkPlayerInfoBridge> arrayList = this.i;
        if ((arrayList == null || arrayList.isEmpty()) && (linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
            this.i.clear();
            this.i.addAll(onlineUserList);
        }
        return this.i;
    }

    public final boolean xh() {
        Map<String, Boolean> map = this.h;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    public final void Kh() {
        Disposable disposableSubscribe;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerAudioChatStageObservable, isStageObservableReady=");
        sb.append(this.s);
        sb.append(", Observable=");
        C0C3T.d.getClass();
        sb.append(C0C3S.LIZ());
        C0Q35.LJI("registerStageShow", StringBuilderCache.release(sb));
        if (this.s) {
            return;
        }
        if (C0C3S.LIZ() != null) {
            this.s = true;
        }
        Observable observableLIZ = C0C3S.LIZ();
        if (observableLIZ != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 304), 130))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
        this.dataCenter.observe("data_multi_lick_dynamic_event_change", this);
    }

    public final void vh() {
        ILinkMediaManager iLinkMediaManager;
        C0CLQ c0clqLLIIIILZ;
        if (C0Q6X.LIZIZ().getGuestSubtitleFromRtc()) {
            C0Q9C.e.getClass();
            if (C0Q9D.LIZLLL() && th().al1().getValue() == LinkmicSubtitleStatus.OPEN && (iLinkMediaManager = this.c) != null && (c0clqLLIIIILZ = iLinkMediaManager.LLIIIILZ()) != null && c0clqLLIIIILZ.LJ) {
                Nh(true);
                this.dataCenter.lambda$put$1("data_recover_from_online_float_window_start_subtitle", Boolean.FALSE);
            }
        }
    }

    public final void Oh() {
        Client clientLJLLLLLL;
        Client clientLJLLLLLL2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] stopSubtitle, isRtcSubtitleStoping=");
        sb.append(this.o);
        sb.append(", realRtcSubtitleOpenStatus=");
        sb.append(this.k);
        ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb));
        if ((isAnchor() || C0Q6X.LIZIZ().getGuestSubtitleFromRtc()) && !this.o && this.k) {
            if (Intrinsics.areEqual(zh(), Boolean.FALSE)) {
                this.k = false;
                return;
            }
            this.o = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[AudioSubtitle] stopSubtitle, real call mediaManager: ");
            sb2.append(this.c);
            sb2.append(", rtcClient: ");
            ILinkMediaManager iLinkMediaManager = this.c;
            if (iLinkMediaManager != null) {
                clientLJLLLLLL = iLinkMediaManager.LJLLLLLL();
            } else {
                clientLJLLLLLL = null;
            }
            sb2.append(clientLJLLLLLL);
            ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb2));
            ILinkMediaManager iLinkMediaManager2 = this.c;
            if (iLinkMediaManager2 != null && (clientLJLLLLLL2 = iLinkMediaManager2.LJLLLLLL()) != null) {
                clientLJLLLLLL2.LJLJLLL();
            }
        }
    }

    public final void Rh() {
        boolean ktvComponentLyricsViewShowStatus;
        boolean z;
        boolean zIsCurrentUserIsSinger;
        boolean zHasEnterMultiChorusQueue;
        boolean hideLyricsWhenSubtitleOpenSwitch;
        IKtvService iKtvService;
        if (!C0Q6X.LIZIZ().LIZIZ()) {
            return;
        }
        IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService2 != null) {
            ktvComponentLyricsViewShowStatus = iKtvService2.getKtvComponentLyricsViewShowStatus();
        } else {
            ktvComponentLyricsViewShowStatus = true;
        }
        boolean z2 = false;
        if (th().al1().getValue() == LinkmicSubtitleStatus.OPEN) {
            isAnchor();
            z = true;
        } else {
            z = false;
        }
        boolean zBh = Bh();
        IKtvService iKtvService3 = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService3 != null) {
            zIsCurrentUserIsSinger = iKtvService3.isCurrentUserIsSinger();
        } else {
            zIsCurrentUserIsSinger = false;
        }
        IKtvService iKtvService4 = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService4 != null) {
            zHasEnterMultiChorusQueue = iKtvService4.hasEnterMultiChorusQueue();
        } else {
            zHasEnterMultiChorusQueue = false;
        }
        IKtvService iKtvService5 = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService5 != null) {
            hideLyricsWhenSubtitleOpenSwitch = iKtvService5.getHideLyricsWhenSubtitleOpenSwitch();
        } else {
            hideLyricsWhenSubtitleOpenSwitch = false;
        }
        if (z && zBh && !zIsCurrentUserIsSinger && !zHasEnterMultiChorusQueue && hideLyricsWhenSubtitleOpenSwitch) {
            z2 = true;
        }
        boolean z3 = true ^ z2;
        if (ktvComponentLyricsViewShowStatus != z3 && (iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class)) != null) {
            iKtvService.updateKtvComponentLyricsViewShowStatus(z3);
        }
    }

    @Override // X.C0C6O
    public final void r3() {
        if (isAnchor()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11907f));
            final IAudioSubtitleContent iAudioSubtitleContentLIZ = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ();
            iAudioSubtitleContentLIZ.setStatus(IAudioSubtitleContent.SwitchStatus.SWITCH_OFF.getValue());
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iAudioSubtitleContentLIZ);
            Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent");
            Ye((IAudioSubtitleContent) flexOriginInstance, UpdateSubtitleType.UNKNOWN, new InterfaceC316000CKd() { // from class: X.0Q9T
                @Override // X.InterfaceC316000CKd
                public final void LIZ(boolean z, CustomApiServerException customApiServerException) {
                    if (z) {
                        PluginProperty<IAudioSubtitleContent> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW;
                        IAudioSubtitleContent iAudioSubtitleContent = iAudioSubtitleContentLIZ;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, iAudioSubtitleContent);
                    }
                }
            });
            this.p = true;
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119080));
            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_GUEST_SETTING;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        C0Q9A.LIZLLL("caption_move");
        Ch("caption_move", C297540Bef.LJ(C309430Bxq.LJI(), Integer.valueOf(C309430Bxq.LJ()), C309430Bxq.LIZJ(), Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ), null, null, 48), C0Q9A.LIZIZ(Integer.valueOf(th().Zk1().getValue().getSubtitleType())));
    }

    public final void wh() {
        Boolean boolValueOf;
        C0Q9M c0q9mLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] status=");
        sb.append(th().al1().getValue());
        sb.append(", hasExclusion=");
        sb.append(xh());
        sb.append(", subtitleIsShow=");
        C0Q9J.c.getClass();
        C0Q9M c0q9mLIZ2 = C0Q9N.LIZ();
        if (c0q9mLIZ2 != null) {
            boolValueOf = Boolean.valueOf(c0q9mLIZ2.e9());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" \nexclusionEvents=");
        sb.append(this.h);
        ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb));
        if (!isAnchor()) {
            C0Q9C.e.getClass();
            if (!C0Q9D.LIZLLL()) {
                return;
            }
        }
        if (th().al1().getValue() == LinkmicSubtitleStatus.OPEN) {
            if (xh()) {
                C0Q9M c0q9mLIZ3 = C0Q9N.LIZ();
                if (c0q9mLIZ3 != null && c0q9mLIZ3.e9() && (c0q9mLIZ = C0Q9N.LIZ()) != null) {
                    c0q9mLIZ.Q3();
                    return;
                }
                return;
            }
            if (isAnchor()) {
                C0Q9M c0q9mLIZ4 = C0Q9N.LIZ();
                if (c0q9mLIZ4 == null) {
                    return;
                }
                c0q9mLIZ4.Rd();
                return;
            }
            C0Q9M c0q9mLIZ5 = C0Q9N.LIZ();
            if (c0q9mLIZ5 == null) {
                return;
            }
            c0q9mLIZ5.Rd();
            return;
        }
        C0Q9M c0q9mLIZ6 = C0Q9N.LIZ();
        if (c0q9mLIZ6 == null) {
            return;
        }
        c0q9mLIZ6.Q3();
    }

    public final void Uh() {
        boolean z;
        Boolean boolZh = zh();
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(boolZh, bool)) {
            return;
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 5 || Ah()) {
            if (this.k && this.f5973m && !Jg()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ALogger.i("LinkmicSubtitleBusinessWidget", "[AudioSubtitle] ksong start, stop subtitle");
                Oh();
                if (isAnchor()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a2e4);
                }
                this.l = true;
                if (isAnchor()) {
                    C0Q9I c0q9i = C0Q9A.LIZ;
                    if (Intrinsics.areEqual(c0q9i.LIZLLL.get("ksong"), bool)) {
                        c0q9i.LIZLLL.put("ksong", Boolean.TRUE);
                        c0q9i.LIZJ.put("ksong", Long.valueOf(System.currentTimeMillis()));
                    }
                }
            }
            if (!this.k) {
                if (Jg() || !this.f5973m) {
                    if ((isAnchor() && LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ().getStatus() == IAudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue() && Intrinsics.areEqual(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).subtitleExceptPlayModeOpen().first, bool) && th().al1().getValue() != LinkmicSubtitleStatus.UNKNOWN) || (!isAnchor() && th().al1().getValue() == LinkmicSubtitleStatus.OPEN)) {
                        ALogger.i("LinkmicSubtitleBusinessWidget", "[AudioSubtitle] ksong stop, start subtitle");
                        Nh(true);
                        if (isAnchor()) {
                            C0Q9I c0q9i2 = C0Q9A.LIZ;
                            if (Intrinsics.areEqual(c0q9i2.LIZLLL.get("ksong"), Boolean.TRUE) && C0Q9A.LIZ("ksong") != 0) {
                                C0Q9A.LJFF("ksong");
                                c0q9i2.LIZLLL.put("ksong", bool);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        String str;
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] onDestroy this.hash:");
        sb.append(hashCode());
        sb.append(", mDataContext.hash:");
        sb.append(th().hashCode());
        ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb));
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iKtvService.updateKtvComponentLyricsViewShowStatus(true);
        }
        this.l = false;
        if (th().al1().getValue() == LinkmicSubtitleStatus.OPEN) {
            Oh();
            th().al1().setValue(LinkmicSubtitleStatus.CLOSE);
            this.r = 0;
        }
        Sh(false);
        if (isAnchor()) {
            str = "live_end";
        } else {
            str = "quit_watch";
        }
        String strLJ = C297540Bef.LJ(Integer.valueOf(this.u), Integer.valueOf(C309430Bxq.LJ()), C309430Bxq.LIZJ(), Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ), null, null, 48);
        C0Q9I c0q9i = C0Q9A.LIZ;
        Ch(str, strLJ, C0Q9A.LIZIZ(Integer.valueOf(th().Zk1().getValue().getSubtitleType())));
        C0Q9J.c.getClass();
        C0Q9M c0q9mLIZ = C0Q9N.LIZ();
        if (c0q9mLIZ != null) {
            c0q9mLIZ.H0();
        }
        C0Q9M c0q9mLIZ2 = C0Q9N.LIZ();
        if (c0q9mLIZ2 != null) {
            c0q9mLIZ2.Q3();
        }
        for (Map.Entry<String, Boolean> entry : C0Q9A.LIZ.LIZLLL.entrySet()) {
            if (entry.getValue().booleanValue()) {
                C0Q9I c0q9i2 = C0Q9A.LIZ;
                C0Q9A.LJFF(entry.getKey());
            }
        }
        C0Q9A.LJIIIZ();
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        Lh();
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null) {
            iMiddlewareLiveService.removeRecordStatsChangeListener(this);
        }
        this.a.clear();
        this.dataCenter.removeObserver(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0339  */
    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate() {
        /*
            Method dump skipped, instructions count: 1347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget.onCreate():void");
    }

    public void Mh(JsonObject extraObject) {
        Intrinsics.checkNotNullParameter(extraObject, "extraObject");
        if (Ah()) {
            C0Q9K.c.getClass();
            C0C5R c0c5rLIZ = C0Q9O.LIZ();
            if (c0c5rLIZ != null) {
                c0c5rLIZ.ze(extraObject);
                return;
            }
            return;
        }
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService == null) {
            return;
        }
        interfaceC314510CEkDynamicService.X3("audiochat_stage", extraObject, "subtitle", false);
    }

    public final void Qh(List<? extends ILinkPlayerInfoBridge> list) {
        this.j.clear();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ILinkPlayerInfoBridge) obj).isEnlarged()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String interactId = ((ILinkPlayerInfoBridge) it.next()).getInteractId();
            if (interactId != null) {
                this.j.add(interactId);
            }
        }
    }

    public final void Sh(boolean z) {
        if (z) {
            this.a.add(Observable.timer(C0Q6X.LIZIZ().getEnterRoomDelayAdjustPublicScreenTime(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS85S0110000_15(z, this, 2), 130)));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] updatePublicScreenHeight, enterRoom=");
        sb.append(z);
        ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb));
        this.dataCenter.lambda$put$1("data_adjust_public_screen_for_subtitle", 0);
    }

    @Override // X.C0C6O
    public final void ne(Pair<Float, Float> newPosition) {
        LinkmicSubtitleSettingStatus subtitleStatus;
        Intrinsics.checkNotNullParameter(newPosition, "newPosition");
        final IAudioSubtitleContent iAudioSubtitleContentLIZ = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ();
        if (iAudioSubtitleContentLIZ != null && (subtitleStatus = iAudioSubtitleContentLIZ.getSubtitleStatus()) != null) {
            subtitleStatus.setX(newPosition.getFirst().floatValue());
            subtitleStatus.setY(newPosition.getSecond().floatValue());
        }
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iAudioSubtitleContentLIZ);
        Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent");
        Ye((IAudioSubtitleContent) flexOriginInstance, UpdateSubtitleType.COORDINATE, new InterfaceC316000CKd() { // from class: X.0Q9U
            @Override // X.InterfaceC316000CKd
            public final void LIZ(boolean z, CustomApiServerException customApiServerException) {
                if (z) {
                    PluginProperty<IAudioSubtitleContent> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW;
                    IAudioSubtitleContent iAudioSubtitleContent = iAudioSubtitleContentLIZ;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, iAudioSubtitleContent);
                }
            }
        });
    }

    public final void Nh(boolean z) {
        Client clientLJLLLLLL;
        Client clientLJLLLLLL2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] startSubtitle, isKSongPlaying=");
        sb.append(this.f5973m);
        sb.append(", ExcpetPlayMode=");
        sb.append(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).subtitleExceptPlayModeOpen().first);
        sb.append(", isRtcSubtitleStarting=");
        sb.append(this.n);
        sb.append(", realRtcSubtitleOpenStatus=");
        sb.append(this.k);
        ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb));
        if (!isAnchor() && !C0Q6X.LIZIZ().getGuestSubtitleFromRtc()) {
            return;
        }
        if (this.f5973m && !Jg()) {
            return;
        }
        if ((!z || !Intrinsics.areEqual(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).subtitleExceptPlayModeOpen().first, Boolean.TRUE)) && !Kg() && !this.n && !this.k && Intrinsics.areEqual(zh(), Boolean.TRUE)) {
            this.n = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[AudioSubtitle] startSubtitle, real call mediaManager: ");
            sb2.append(this.c);
            sb2.append(", rtcClient: ");
            ILinkMediaManager iLinkMediaManager = this.c;
            if (iLinkMediaManager != null) {
                clientLJLLLLLL = iLinkMediaManager.LJLLLLLL();
            } else {
                clientLJLLLLLL = null;
            }
            sb2.append(clientLJLLLLLL);
            ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb2));
            ILinkMediaManager iLinkMediaManager2 = this.c;
            if (iLinkMediaManager2 != null && (clientLJLLLLLL2 = iLinkMediaManager2.LJLLLLLL()) != null) {
                clientLJLLLLLL2.LJJLIL(new SubtitleConfig(SubtitleMode.SUBTITLE_MODE_RECOGINTE, ""));
            }
        }
    }

    @Override // X.C0C6O
    public final void Oa(String json) {
        String string;
        Intrinsics.checkNotNullParameter(json, "json");
        if (th().al1().getValue() == LinkmicSubtitleStatus.OPEN && !isAnchor()) {
            C0Q9C.e.getClass();
            if (C0Q9D.LIZLLL()) {
                Boolean boolZh = zh();
                Boolean bool = Boolean.FALSE;
                if (Intrinsics.areEqual(boolZh, bool)) {
                    LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
                    if (!liveSeiUtil.checkSeiValid(json) || (C0Q6W.LJIJJLI() && !C0Q99.LIZLLL(json))) {
                        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                        TalkRoomBusinessFullLinkMonitor.LJFF(json);
                        return;
                    }
                    try {
                        String string2 = JSONObjectProtectorUtils.getString(liveSeiUtil.getRawSeiJsonObject(json), "audio_subtitle");
                        if (string2 == null || (string = JSONObjectProtectorUtils.getString(new JSONObject(string2), "subtitles")) == null) {
                            return;
                        }
                        if (Intrinsics.areEqual(((LinkedHashMap) this.h).get("subtitleEmpty"), Boolean.TRUE) && !Bh()) {
                            this.h.put("subtitleEmpty", bool);
                            wh();
                        }
                        Th(C0Q99.LJ(string, uh()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.sub9.lin36", "guerec1sub2d", "java/lang/Exception", ProfileManager.VERSION);
                        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                        TalkRoomBusinessFullLinkMonitor.LJFF(json);
                    }
                }
            }
        }
    }

    public final void Th(List<C666310Py6> subtitleItemList) {
        HybridCard hybridCardM1;
        Intrinsics.checkNotNullParameter(subtitleItemList, "subtitleItemList");
        if (((ArrayList) subtitleItemList).isEmpty()) {
            return;
        }
        C0Q99.LJI(subtitleItemList);
        if (C0Q93.LIZ(subtitleItemList, Bh())) {
            return;
        }
        C0Q93.LIZIZ(subtitleItemList);
        if (Bh()) {
            JsonObject jsonObjectLJIIIIZZ = C666200Pxv.LJIIIIZZ(subtitleItemList);
            jsonObjectLJIIIIZZ.addProperty("type", Integer.valueOf(SubtitleEventType.CONTENT.ordinal()));
            Mh(jsonObjectLJIIIIZZ);
            return;
        }
        if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
            JsonObject jsonObjectLJIIIIZZ2 = C666200Pxv.LJIIIIZZ(subtitleItemList);
            jsonObjectLJIIIIZZ2.addProperty("type", Integer.valueOf(SubtitleEventType.CONTENT.ordinal()));
            jsonObjectLJIIIIZZ2.addProperty("biz_id", "audiochat_stage");
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("data", jsonObjectLJIIIIZZ2);
            jsonObject.addProperty("type", "subtitle");
            C0Q9J.c.getClass();
            C0Q9M c0q9mLIZ = C0Q9N.LIZ();
            if (c0q9mLIZ == null || (hybridCardM1 = c0q9mLIZ.M1()) == null) {
                return;
            }
            hybridCardM1.sendJsEvent("onLinkmicStatusChange", jsonObject);
            return;
        }
        C0Q9J.c.getClass();
        C0Q9M c0q9mLIZ2 = C0Q9N.LIZ();
        if (c0q9mLIZ2 == null) {
            return;
        }
        c0q9mLIZ2.Bg(subtitleItemList);
    }

    @Override // X.C0C6O
    public final void guestAudioSubtitleSwitchSetting(boolean z) {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room;
        if (z) {
            Map<String, Boolean> map = this.h;
            Boolean bool = Boolean.TRUE;
            map.put("subtitleEmpty", bool);
            C0Q9I c0q9i = C0Q9A.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
            C0Q9A.LJIIIIZZ(linkedHashMap);
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voiceroom_caption_open", linkedHashMap, IRoom.class);
            C0Q9I c0q9i2 = C0Q9A.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c0q9i2.LIZIZ = jCurrentTimeMillis;
            c0q9i2.LIZ = jCurrentTimeMillis;
            C0Q9A.LJII(C297540Bef.LJ(C309430Bxq.LJI(), Integer.valueOf(C309430Bxq.LJ()), C309430Bxq.LIZJ(), Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ), null, null, 48), C0Q9A.LIZIZ(Integer.valueOf(th().Zk1().getValue().getSubtitleType())));
            if (Intrinsics.areEqual(zh(), bool)) {
                Nh(true);
            }
        } else {
            C0Q9J.c.getClass();
            C0Q9M c0q9mLIZ = C0Q9N.LIZ();
            if (c0q9mLIZ != null) {
                c0q9mLIZ.H0();
            }
            C0Q9A.LIZLLL("more");
            Ch("more", C297540Bef.LJ(C309430Bxq.LJI(), Integer.valueOf(C309430Bxq.LJ()), C309430Bxq.LIZJ(), Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ), null, null, 48), C0Q9A.LIZIZ(Integer.valueOf(th().Zk1().getValue().getSubtitleType())));
            if (Intrinsics.areEqual(zh(), Boolean.TRUE)) {
                Oh();
            }
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (C0Q35.LIZLLL(value)) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("type", Integer.valueOf(SubtitleEventType.GUEST_SUBTITLE_OPTION.ordinal()));
            jsonObject.addProperty("guest_subtitle_option", Boolean.valueOf(z));
            Mh(jsonObject);
        }
        wh();
        Rh();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    @Override // X.AnonymousClass0681
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChange(com.bytedance.android.livesdkapi.depend.live.ILiveRecordService.RecordStatus r11) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget.onChange(com.bytedance.android.livesdkapi.depend.live.ILiveRecordService$RecordStatus):void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        IRoom value;
        C664430Pv4 c664430Pv4;
        int curUILayout;
        InterfaceC1162204Zt<IRoom> room;
        List list;
        Integer num;
        int iLJIL;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && kVData.getData() != null) {
            String key = kVData.getKey();
            switch (key.hashCode()) {
                case -2134402895:
                    if (!key.equals("cmd_audio_chat_stage_widget_init")) {
                        return;
                    }
                    Kh();
                    return;
                case -1785913804:
                    if (!key.equals("data_multi_lick_dynamic_event_change")) {
                        return;
                    }
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                    if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
                        value = room.getValue();
                    } else {
                        value = null;
                    }
                    if (!C0Q35.LIZLLL(value) || PadConfigUtils.LIZJ() || FoldScreenUtils.LJFF() || (c664430Pv4 = (C664430Pv4) kVData.getData()) == null || !Intrinsics.areEqual(c664430Pv4.LIZ, "linkmic")) {
                        return;
                    }
                    C664440Pv5 c664440Pv5 = c664430Pv4.LIZIZ;
                    if (c664440Pv5 != null) {
                        curUILayout = c664440Pv5.LIZIZ;
                    } else {
                        curUILayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurUILayout();
                    }
                    boolean zLIZ = C0Q35.LIZ(Integer.valueOf(curUILayout), this.w);
                    if (!Intrinsics.areEqual(((LinkedHashMap) this.h).get("stage_can_insert"), Boolean.valueOf(zLIZ))) {
                        this.h.put("stage_can_insert", Boolean.valueOf(zLIZ));
                        this.h.put("subtitleEmpty", Boolean.TRUE);
                        wh();
                    }
                    if (!Intrinsics.areEqual(((LinkedHashMap) this.h).get("stage_is_insert"), Boolean.TRUE) || zLIZ) {
                        return;
                    }
                    this.h.put("stage_is_insert", Boolean.FALSE);
                    return;
                case -1093702240:
                    if (!key.equals("data_online_changed_list") || (list = (List) kVData.getData()) == null || list.isEmpty()) {
                        return;
                    }
                    this.i.clear();
                    this.i.addAll(list);
                    Qh(this.i);
                    return;
                case -784823845:
                    if (!key.equals("cmd_multi_enter_room_remove_view_mock") || !Intrinsics.areEqual(((LinkedHashMap) this.h).get("enterRoomSmooth"), Boolean.TRUE)) {
                        return;
                    }
                    this.h.put("enterRoomSmooth", Boolean.FALSE);
                    wh();
                    return;
                case -777052631:
                    if (!key.equals("data_voice_chat_public_screen_height") || (num = (Integer) kVData.getData()) == null) {
                        return;
                    }
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[AudioSubtitle] updateAreaHeight, publicScreenHeight=");
                    sb.append(iIntValue);
                    sb.append(", status=");
                    sb.append(th().al1().getValue());
                    sb.append(", LinkmicSubtitleUIService=");
                    C0Q9J.c.getClass();
                    sb.append(C0Q9N.LIZ());
                    ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb));
                    if (th().al1().getValue() != LinkmicSubtitleStatus.OPEN) {
                        return;
                    }
                    if (this.r != iIntValue) {
                        this.r = iIntValue;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("公屏高度：");
                        sb2.append(C1621630sBy.LJJIJ(iIntValue));
                        ToastUtil.showDebugToast(StringBuilderCache.release(sb2));
                    }
                    C0Q9M c0q9mLIZ = C0Q9N.LIZ();
                    if (c0q9mLIZ != null) {
                        iLJIL = c0q9mLIZ.Sb();
                    } else {
                        iLJIL = C1621630sBy.LJIL();
                    }
                    int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070df4);
                    int i = x + iIntValue + y;
                    int i2 = (iLJIL - iLJIIIIZZ) - i;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[AudioSubtitle] updateAreaHeight, dragParentViewHeight=");
                    sb3.append(iLJIL);
                    sb3.append(", publicScreenHeight=");
                    sb3.append(iIntValue);
                    sb3.append(", deleteAreaHeight=");
                    sb3.append(iLJIIIIZZ);
                    sb3.append(", dragAreaHeight=");
                    sb3.append(i2);
                    sb3.append(", forbiddenAreaHeight=");
                    sb3.append(i);
                    ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb3));
                    C0Q9M c0q9mLIZ2 = C0Q9N.LIZ();
                    if (c0q9mLIZ2 != null) {
                        c0q9mLIZ2.D5(iLJIIIIZZ, i2, i);
                    }
                    if (!Intrinsics.areEqual(((LinkedHashMap) this.h).get("updateAreaHeight"), Boolean.TRUE)) {
                        return;
                    }
                    ALogger.i("LinkmicSubtitleBusinessWidget", "[AudioSubtitle] set EXCLUSION_UPDATE_AREA_HEIGHT = false");
                    this.h.put("updateAreaHeight", Boolean.FALSE);
                    LinkmicSubtitleSettingStatus value2 = th().Zk1().getValue();
                    C0Q9M c0q9mLIZ3 = C0Q9N.LIZ();
                    if (c0q9mLIZ3 != null) {
                        c0q9mLIZ3.h2((float) value2.getX(), (float) value2.getY(), "update_position_from_update_area_height");
                    }
                    wh();
                    return;
                case -686813666:
                    if (!key.equals("cmd_ktv_component_hide_lyrics_when_subtitle_open_switch_status_change")) {
                        return;
                    }
                    break;
                case -519077210:
                    if (!key.equals("cmd_linkmic_subtitle_ui_widget_load") || !((Boolean) C0Q6W.O2.getValue(null, C0Q6W.LIZ[428])).booleanValue()) {
                        return;
                    }
                    wh();
                    return;
                case -279118790:
                    if (!key.equals("data_recover_from_online_float_window_start_subtitle") || !Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
                        return;
                    }
                    vh();
                    return;
                case 864816559:
                    if (!key.equals("cmd_current_user_multi_chorus_role_change")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            Rh();
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        Double dValueOf;
        Double dValueOf2;
        int iIntValue;
        Double dValueOf3;
        Double dValueOf4;
        Integer numValueOf;
        boolean z;
        boolean z2;
        IMainLinkmicProfitAudioSubtitleStartContent iMainLinkmicProfitAudioSubtitleStartContent;
        LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus;
        Integer num = null;
        boolean z3 = true;
        if (iMessage instanceof ILinkmicProfitMessage) {
            ILinkmicProfitMessage iLinkmicProfitMessage = (ILinkmicProfitMessage) iMessage;
            int msgType = iLinkmicProfitMessage.getMsgType();
            if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_AudioSubtitleCheckIn.getValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[AudioSubtitle] receive checkin message, msg_ig=");
                sb.append(iLinkmicProfitMessage.getMessageId());
                ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb));
                if (!C0Q6X.LIZIZ().getAnchorEnable()) {
                    return;
                }
                ILinkmicProfitAudioSubtitleCheckInContent audioSubtitleCheckInContent = iLinkmicProfitMessage.getAudioSubtitleCheckInContent();
                if (audioSubtitleCheckInContent != null) {
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    long j = this.f;
                    long versionId = audioSubtitleCheckInContent.getVersionId();
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJLJLI(j, versionId, iLinkmicProfitMessage);
                    if (audioSubtitleCheckInContent.getVersionId() < this.f) {
                        return;
                    } else {
                        this.f = audioSubtitleCheckInContent.getVersionId();
                    }
                }
                if (isAnchor()) {
                    th().al1().setValue(LinkmicSubtitleStatus.CHECK_IN);
                    if (LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ().getStatus() == IAudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue()) {
                        Nh(false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_AudioSubtitleStart.getValue()) {
                ILinkmicProfitAudioSubtitleStartContent audioSubtitleStartContent = iLinkmicProfitMessage.getAudioSubtitleStartContent();
                if (audioSubtitleStartContent != null) {
                    if (isAnchor()) {
                        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor2 = TalkRoomBusinessFullLinkMonitor.LIZ;
                        long j2 = this.f;
                        long versionId2 = audioSubtitleStartContent.getVersionId();
                        talkRoomBusinessFullLinkMonitor2.getClass();
                        TalkRoomBusinessFullLinkMonitor.LJJLJLI(j2, versionId2, iLinkmicProfitMessage);
                    }
                    if (audioSubtitleStartContent.getVersionId() < this.f) {
                        return;
                    } else {
                        this.f = audioSubtitleStartContent.getVersionId();
                    }
                }
                this.h.put("subtitleEmpty", Boolean.TRUE);
                ToastUtil.centerToast(R.string.__res_0x7f119082);
                th().al1().setValue(LinkmicSubtitleStatus.OPEN);
                ALogger.i("LinkmicSubtitleBusinessWidget", "[AudioSubtitle] receive subtitle start message");
                Sh(false);
                ILinkmicProfitAudioSubtitleStartContent audioSubtitleStartContent2 = iLinkmicProfitMessage.getAudioSubtitleStartContent();
                if (audioSubtitleStartContent2 != null && (iMainLinkmicProfitAudioSubtitleStartContent = (IMainLinkmicProfitAudioSubtitleStartContent) audioSubtitleStartContent2.castToOrNull(IMainLinkmicProfitAudioSubtitleStartContent.class)) != null && (linkmicSubtitleSettingStatus = iMainLinkmicProfitAudioSubtitleStartContent.getLinkmicSubtitleSettingStatus()) != null) {
                    th().Zk1().setValue(linkmicSubtitleSettingStatus);
                    Vh(linkmicSubtitleSettingStatus, "update_position_from_start_im");
                }
                wh();
                Iterator<InterfaceC669940Q9l> it = this.g.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
                if (!isAnchor() && Intrinsics.areEqual(zh(), Boolean.TRUE)) {
                    Nh(true);
                }
                Rh();
                Fh();
                return;
            }
            if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_AudioSubtitleClose.getValue()) {
                ALogger.i("LinkmicSubtitleBusinessWidget", "[AudioSubtitle] receive subtitle close message");
                ILinkmicProfitAudioSubtitleCloseContent audioSubtitleCloseContent = iLinkmicProfitMessage.getAudioSubtitleCloseContent();
                if (audioSubtitleCloseContent != null) {
                    if (isAnchor()) {
                        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor3 = TalkRoomBusinessFullLinkMonitor.LIZ;
                        long j3 = this.f;
                        long versionId3 = audioSubtitleCloseContent.getVersionId();
                        talkRoomBusinessFullLinkMonitor3.getClass();
                        TalkRoomBusinessFullLinkMonitor.LJJLJLI(j3, versionId3, iLinkmicProfitMessage);
                    }
                    if (audioSubtitleCloseContent.getVersionId() < this.f) {
                        return;
                    } else {
                        this.f = audioSubtitleCloseContent.getVersionId();
                    }
                }
                if (!isAnchor()) {
                    C0Q9C.e.getClass();
                    if (C0Q9D.LIZLLL()) {
                        C0Q9A.LIZLLL("anchor_close");
                        Ch("anchor_close", C297540Bef.LJ(C309430Bxq.LJI(), Integer.valueOf(C309430Bxq.LJ()), C309430Bxq.LIZJ(), Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ), null, null, 48), C0Q9A.LIZIZ(Integer.valueOf(th().Zk1().getValue().getSubtitleType())));
                    }
                }
                if (isAnchor()) {
                    LinkmicSubtitleStatus value = th().al1().getValue();
                    LinkmicSubtitleStatus linkmicSubtitleStatus = LinkmicSubtitleStatus.OPEN;
                    if (value == linkmicSubtitleStatus) {
                        PluginProperty<IAudioSubtitleContent> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW;
                        if (pluginProperty.LIZ().getStatus() == IAudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue()) {
                            C0Q9A.LIZLLL("playmode_contra");
                            num = null;
                            Ch("playmode_contra", C297540Bef.LJ(C309430Bxq.LJI(), Integer.valueOf(C309430Bxq.LJ()), C309430Bxq.LIZJ(), Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ), null, null, 48), C0Q9A.LIZIZ(Integer.valueOf(th().Zk1().getValue().getSubtitleType())));
                            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor4 = TalkRoomBusinessFullLinkMonitor.LIZ;
                            if (th().al1().getValue() == linkmicSubtitleStatus) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            C0Q9J.c.getClass();
                            C0Q9M c0q9mLIZ = C0Q9N.LIZ();
                            if (c0q9mLIZ == null || !c0q9mLIZ.e9()) {
                                z3 = false;
                            }
                            C0Q9I c0q9i = C0Q9A.LIZ;
                            c0q9i.getClass();
                            String strValueOf = String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c0q9i.LIZ));
                            talkRoomBusinessFullLinkMonitor4.getClass();
                            TalkRoomBusinessFullLinkMonitor.LIZLLL(strValueOf, "playmode_contra", z2, z3);
                        } else if (pluginProperty.LIZ().getStatus() == IAudioSubtitleContent.SwitchStatus.SWITCH_OFF.getValue() && !this.p) {
                            C0Q9I c0q9i2 = C0Q9A.LIZ;
                            String str = c0q9i2.LJFF;
                            C0Q9A.LIZLLL(str);
                            num = null;
                            Ch(str, C297540Bef.LJ(C309430Bxq.LJI(), Integer.valueOf(C309430Bxq.LJ()), C309430Bxq.LIZJ(), Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ), null, null, 48), C0Q9A.LIZIZ(Integer.valueOf(th().Zk1().getValue().getSubtitleType())));
                            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor5 = TalkRoomBusinessFullLinkMonitor.LIZ;
                            if (th().al1().getValue() == linkmicSubtitleStatus) {
                                z = true;
                            } else {
                                z = false;
                            }
                            C0Q9J.c.getClass();
                            C0Q9M c0q9mLIZ2 = C0Q9N.LIZ();
                            if (c0q9mLIZ2 == null || !c0q9mLIZ2.e9()) {
                                z3 = false;
                            }
                            String strValueOf2 = String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c0q9i2.LIZ));
                            talkRoomBusinessFullLinkMonitor5.getClass();
                            TalkRoomBusinessFullLinkMonitor.LIZLLL(strValueOf2, str, z, z3);
                        }
                    }
                    this.p = false;
                }
                for (Map.Entry<String, Boolean> entry : C0Q9A.LIZ.LIZLLL.entrySet()) {
                    if (entry.getValue().booleanValue()) {
                        C0Q9I c0q9i3 = C0Q9A.LIZ;
                        C0Q9A.LJFF(entry.getKey());
                    }
                }
                C0Q9A.LJIIIZ();
                if (Intrinsics.areEqual(zh(), Boolean.TRUE)) {
                    this.l = false;
                    if (this.k) {
                        Oh();
                    }
                }
                isAnchor();
                ToastUtil.centerToast(R.string.__res_0x7f119081);
                th().al1().setValue(LinkmicSubtitleStatus.CLOSE);
                Sh(false);
                wh();
                C0Q9J.c.getClass();
                C0Q9M c0q9mLIZ3 = C0Q9N.LIZ();
                if (c0q9mLIZ3 != null) {
                    c0q9mLIZ3.H0();
                }
                Iterator<InterfaceC669940Q9l> it2 = this.g.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZ();
                }
                if (C0Q6X.LIZIZ().getExclusionUpdateAreaHeight()) {
                    this.h.put("updateAreaHeight", Boolean.TRUE);
                    ALogger.i("LinkmicSubtitleBusinessWidget", "[AudioSubtitle] set EXCLUSION_UPDATE_AREA_HEIGHT = true");
                }
                this.r = 0;
                this.f5974t = num;
                Rh();
                Hh();
                return;
            }
            return;
        }
        if (iMessage instanceof ILinkmicPlaymodeMessage) {
            ILinkmicPlaymodeMessage iLinkmicPlaymodeMessage = (ILinkmicPlaymodeMessage) iMessage;
            if (Intrinsics.areEqual(iLinkmicPlaymodeMessage.getWrdsSubKeyFlex(), "SubtitleStatusSubSyncKey")) {
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("msg_id", iLinkmicPlaymodeMessage.getMessageIdFlex());
                    LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus2 = iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus();
                    if (linkmicSubtitleSettingStatus2 != null) {
                        dValueOf3 = Double.valueOf(linkmicSubtitleSettingStatus2.getX());
                    } else {
                        dValueOf3 = null;
                    }
                    jSONObject.put("x", dValueOf3);
                    LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus3 = iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus();
                    if (linkmicSubtitleSettingStatus3 != null) {
                        dValueOf4 = Double.valueOf(linkmicSubtitleSettingStatus3.getY());
                    } else {
                        dValueOf4 = null;
                    }
                    jSONObject.put("y", dValueOf4);
                    LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus4 = iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus();
                    if (linkmicSubtitleSettingStatus4 != null) {
                        numValueOf = Integer.valueOf(linkmicSubtitleSettingStatus4.getSubtitleStyle());
                    } else {
                        numValueOf = null;
                    }
                    jSONObject.put("style", numValueOf);
                    if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
                        C0CKT.LJIJJ(LinkMonitorData.ReceiveSubtitlePlaymodeMsgMonitorDataWithSample, jSONObject, 0, null, false, 28);
                    } else {
                        C0CKT.LJIJJ(LinkMonitorData.ReceiveSubtitlePlaymodeMsgMonitorData, jSONObject, 0, null, false, 28);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ful8.tal1", "rec1sub2pla17ms", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("receiveSubtitlePlaymodeMsg error, x=");
                    LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus5 = iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus();
                    if (linkmicSubtitleSettingStatus5 != null) {
                        dValueOf = Double.valueOf(linkmicSubtitleSettingStatus5.getX());
                    } else {
                        dValueOf = null;
                    }
                    sb2.append(dValueOf);
                    sb2.append(", y=");
                    LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus6 = iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus();
                    if (linkmicSubtitleSettingStatus6 != null) {
                        dValueOf2 = Double.valueOf(linkmicSubtitleSettingStatus6.getY());
                    } else {
                        dValueOf2 = null;
                    }
                    sb2.append(dValueOf2);
                    ALogger.e("hjl-test", StringBuilderCache.release(sb2));
                }
                LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus7 = iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus();
                if (linkmicSubtitleSettingStatus7 != null) {
                    Integer num2 = this.f5974t;
                    int subtitleType = linkmicSubtitleSettingStatus7.getSubtitleType();
                    this.f5974t = Integer.valueOf(subtitleType);
                    if (!this.q && !isAnchor()) {
                        C0Q9C.e.getClass();
                        if (C0Q9D.LIZLLL() && Wh() && linkmicSubtitleSettingStatus7.getActivateStatus() == 1) {
                            ALogger.i("LinkmicSubtitleBusinessWidget", "[AudioSubtitle] guestEnterRoomReceiveWRDSIM");
                            this.q = true;
                            th().al1().setValue(LinkmicSubtitleStatus.OPEN);
                            if (((Boolean) this.dataCenter.get("data_recover_from_online_float_window_start_subtitle", (String) Boolean.FALSE)).booleanValue()) {
                                vh();
                            }
                            Sh(true);
                            wh();
                            Fh();
                        }
                    }
                    if (num2 != null && (iIntValue = num2.intValue()) != subtitleType) {
                        C0Q9I c0q9i4 = C0Q9A.LIZ;
                        Integer numLJI = C309430Bxq.LJI();
                        Integer numValueOf2 = Integer.valueOf(C309430Bxq.LJ());
                        List<Integer> listLIZJ = C309430Bxq.LIZJ();
                        C310350BzK c310350BzK = TalkRoomLogUtils.LIZJ;
                        C0Q9A.LJII(C297540Bef.LJ(numLJI, numValueOf2, listLIZJ, Integer.valueOf(c310350BzK.LIZ), null, null, 48), C0Q9A.LIZIZ(Integer.valueOf(subtitleType)));
                        C0Q9A.LJ(null, C297540Bef.LJ(C309430Bxq.LJI(), Integer.valueOf(C309430Bxq.LJ()), C309430Bxq.LIZJ(), Integer.valueOf(c310350BzK.LIZ), null, null, 48), C0Q9A.LIZIZ(Integer.valueOf(iIntValue)));
                    }
                    PluginProperty<IAudioSubtitleContent> pluginProperty2 = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW;
                    IAudioSubtitleContent iAudioSubtitleContentLIZ = pluginProperty2.LIZ();
                    iAudioSubtitleContentLIZ.setSubtitleStatus(linkmicSubtitleSettingStatus7);
                    C289910BHu.LJ(pluginProperty2, iAudioSubtitleContentLIZ);
                    th().Zk1().setValue(linkmicSubtitleSettingStatus7);
                    if (C0Q99.LIZ(getRoom())) {
                        Vh(linkmicSubtitleSettingStatus7, "update_position_from_playmode_im");
                    }
                }
            }
        }
    }

    public static void Vh(LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] updateSubtitleStyleAndPosition, LinkmicSubtitleUIContext=");
        C0Q9J.c.getClass();
        sb.append(C0Q9N.LIZ());
        ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb));
        C0Q9M c0q9mLIZ = C0Q9N.LIZ();
        if (c0q9mLIZ != null) {
            c0q9mLIZ.de(linkmicSubtitleSettingStatus.getSubtitleStyle());
        }
        C0Q9M c0q9mLIZ2 = C0Q9N.LIZ();
        if (c0q9mLIZ2 != null) {
            c0q9mLIZ2.h2((float) linkmicSubtitleSettingStatus.getX(), (float) linkmicSubtitleSettingStatus.getY(), str);
        }
    }

    public static void Ch(String requestPage, String str, String subtitleType) {
        C0Q9I c0q9i = C0Q9A.LIZ;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(subtitleType, "subtitleType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        C0Q9A.LJIIIIZZ(linkedHashMap);
        if (str != null) {
            linkedHashMap.put("enlarge_show_type", str);
        }
        linkedHashMap.put("request_page", requestPage);
        C0Q9I c0q9i2 = C0Q9A.LIZ;
        c0q9i2.getClass();
        linkedHashMap.put("duration", String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c0q9i2.LIZ)));
        linkedHashMap.put("caption_type", subtitleType);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        if (c0q9i2.LIZ != 0) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voiceroom_caption_use_duration", linkedHashMap, IRoom.class);
        }
        C0Q9A.LJ(requestPage, str, subtitleType);
    }

    @Override // X.C0C6O
    public final void Ye(final IAudioSubtitleContent content, final UpdateSubtitleType updateType, final InterfaceC316000CKd interfaceC316000CKd) {
        final String json;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        Gson gson = C1119600f8F.LIZ;
        if (gson == null || (json = GsonProtectorUtils.toJson(gson, content)) == null) {
            json = "";
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<AbstractC19783912Ly> observableUpdateAudioSubtitleSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateAudioSubtitleSetting(getRoom().getId(), json, updateType.ordinal());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.a.add(observableUpdateAudioSubtitleSetting.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<AbstractC19783912Ly, Unit>() { // from class: com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget$updateSubtitleSetting$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC19783912Ly abstractC19783912Ly) throws JSONException {
                AbstractC19783912Ly response = abstractC19783912Ly;
                InterfaceC316000CKd interfaceC316000CKd2 = interfaceC316000CKd;
                if (interfaceC316000CKd2 != null) {
                    interfaceC316000CKd2.LIZ(true, null);
                }
                if (updateType == UpdateSubtitleType.UNKNOWN) {
                    if (content.getStatus() == IAudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue()) {
                        LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget = this;
                        linkmicSubtitleBusinessWidget.getClass();
                        if (linkmicSubtitleBusinessWidget instanceof C0Q98) {
                            this.th().al1().setValue(LinkmicSubtitleStatus.CHECK_IN);
                            this.Dh();
                        } else {
                            this.Nh(true);
                        }
                    } else {
                        this.Oh();
                        LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget2 = this;
                        linkmicSubtitleBusinessWidget2.getClass();
                        if (linkmicSubtitleBusinessWidget2 instanceof C0Q98) {
                            this.Eh();
                            LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget3 = this;
                            linkmicSubtitleBusinessWidget3.o = false;
                            linkmicSubtitleBusinessWidget3.k = false;
                        }
                    }
                }
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                long id = this.getRoom().getId();
                String content2 = json;
                long j = jCurrentTimeMillis;
                Intrinsics.checkNotNull(response);
                talkRoomBusinessFullLinkMonitor.getClass();
                Intrinsics.checkNotNullParameter(content2, "content");
                Intrinsics.checkNotNullParameter(response, "response");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("room_id", id);
                jSONObject.put(MiPushMessage.KEY_CONTENT, content2);
                TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.UpdateAudioSubtitleSettingMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), response.logId, jSONObject);
                return Unit.INSTANCE;
            }
        }, 130), new AConsumerS102S0100000_15((Function1) new ALambdaS3S1200100_6(interfaceC316000CKd, this, json, jCurrentTimeMillis, 10), 130)));
    }

    @Override // X.C0C6O
    public final void anchorAudioSubtitleSwitchSetting(boolean z, String requestPage, InterfaceC316000CKd listener) {
        int value;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            C0Q9I c0q9i = C0Q9A.LIZ;
            c0q9i.getClass();
            c0q9i.LJ = "manual";
        } else {
            C0Q9I c0q9i2 = C0Q9A.LIZ;
            c0q9i2.getClass();
            c0q9i2.LJFF = requestPage;
        }
        IAudioSubtitleContent iAudioSubtitleContentLIZ = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ();
        if (z) {
            value = IAudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue();
        } else {
            value = IAudioSubtitleContent.SwitchStatus.SWITCH_OFF.getValue();
        }
        iAudioSubtitleContentLIZ.setStatus(value);
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iAudioSubtitleContentLIZ);
        Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent");
        Ye((IAudioSubtitleContent) flexOriginInstance, UpdateSubtitleType.UNKNOWN, listener);
        C0Q9A.LIZJ(z);
    }

    @Override // X.InterfaceC316280CLf
    public final void L2(Client client, int i, long j, Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS107S0201000_15(i, this, params, 1));
    }
}
