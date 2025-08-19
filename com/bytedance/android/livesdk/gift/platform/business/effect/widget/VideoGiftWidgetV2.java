package com.bytedance.android.livesdk.gift.platform.business.effect.widget;

import O.O;
import X.C1486800ogV;
import X.C15979067i;
import X.C1611220rvB;
import X.C1616880s4J;
import X.C1634230sWI;
import X.C1635910sZ0;
import X.C1638080scV;
import X.C1638120scZ;
import X.C1638800sdf;
import X.C1638910sdq;
import X.C1638940sdt;
import X.C1639090se8;
import X.C1639650sf2;
import X.C1639680sf5;
import X.C1639810sfI;
import X.C1639850sfM;
import X.C1639860sfN;
import X.C1639930sfU;
import X.C1640010sfc;
import X.C1640050sfg;
import X.C1640100sfl;
import X.C1640170sfs;
import X.C1640380sgD;
import X.C1640400sgF;
import X.C1640740sgn;
import X.C1640800sgt;
import X.C1641430shu;
import X.C1642800sk7;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1646440spz;
import X.C1650630swk;
import X.C303290Bnw;
import X.C658270Pl8;
import X.InterfaceC1486810ogW;
import X.InterfaceC15980067j;
import X.InterfaceC1616790s4A;
import X.InterfaceC1638000scN;
import X.InterfaceC1639040se3;
import X.InterfaceC1639660sf3;
import X.InterfaceC1639770sfE;
import X.InterfaceC1639940sfV;
import X.InterfaceC1639980sfZ;
import X.InterfaceC1640220sfx;
import X.InterfaceC1640830sgw;
import X.InterfaceC1642330sjM;
import X.InterfaceC1702306eo;
import X.InterfaceC20938116ps;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.VideoGiftView;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.tray2.manager.dispatcher.GiftMsgConsumeDispatcher;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.platform.core.utils.recorder.ErrorNo;
import com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.ILightGiftMessage;
import com.bytedance.android.livesdk.revenue.experience.RevExpBizScene;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class VideoGiftWidgetV2 extends BaseVideoGiftWidget implements InterfaceC1640220sfx, InterfaceC1639770sfE<NormalGiftMessage> {
    public static final C1640170sfs P = new C1640170sfs();
    public static final GiftMsgConsumeDispatcher Q = new GiftMsgConsumeDispatcher();
    public final C1640170sfs H = P;
    public final C1640100sfl I = new C1640100sfl(this.c);

    /* renamed from: J, reason: collision with root package name */
    public final GiftMsgConsumeDispatcher f6514J = C1639650sf2.LIZ();
    public final List<String> K = new ArrayList();
    public final int L = 1;
    public final int M;
    public final boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final CompositeDisposable f6515O;

    @Override // X.InterfaceC1638510sdC
    @Deprecated(message = "此方法弃用，后续老队列删除时此方法可删,使用 onConsumeMessage(NormalGiftMessage)方法代替")
    public final boolean Ba(NormalGiftMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return true;
    }

    @Override // X.InterfaceC1639770sfE
    public final void fd() {
        this.l = false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget, X.AbstractC1639740sfB, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final void Lg() throws Throwable {
        Xh();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x06fa A[PHI: r5
      0x06fa: PHI (r5v13 com.bytedance.android.livesdk.revenue.interact.animation.ScriptInfo) = 
      (r5v17 com.bytedance.android.livesdk.revenue.interact.animation.ScriptInfo)
      (r5v21 com.bytedance.android.livesdk.revenue.interact.animation.ScriptInfo)
     binds: [B:191:0x06de, B:189:0x06d4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1639680sf5 bi() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.widget.VideoGiftWidgetV2.bi():X.0sf5");
    }

    @Override // X.InterfaceC1639770sfE
    public final boolean isIdle() {
        return !this.l;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final InterfaceC1639980sfZ th() {
        return new InterfaceC1639980sfZ() { // from class: X.0sfF
            @Override // X.InterfaceC1639980sfZ
            public final boolean LIZ() {
                if (this.LIZ.I.LJI() > 0) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final void Kg() {
        this.H.f.clear();
        this.I.f.clear();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1639090se8.LJ.LIZJ.LJ();
        this.f6515O.clear();
        super.onUnload();
    }

    @Override // X.InterfaceC1640220sfx
    public final boolean tc() throws Throwable {
        C1638910sdq.LIZ(this.b, "onNewMessageArrived");
        Xh();
        return true;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final void Nh() {
        this.H.LJIIJ();
        this.I.LJIIJ();
        P.LJIIJ();
        Q.LIZLLL(this);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final void Ah() {
        GiftMsgConsumeDispatcher giftMsgConsumeDispatcher = this.f6514J;
        C1640170sfs giftManager = this.H;
        giftMsgConsumeDispatcher.getClass();
        Intrinsics.checkNotNullParameter(giftManager, "giftManager");
        giftMsgConsumeDispatcher.b = giftManager;
        giftManager.LJIIIZ(giftMsgConsumeDispatcher, 3);
        GiftMsgConsumeDispatcher giftMsgConsumeDispatcher2 = this.f6514J;
        giftMsgConsumeDispatcher2.getClass();
        giftMsgConsumeDispatcher2.c.put(0, this);
        this.I.LJIIIZ(this, this.L);
    }

    public VideoGiftWidgetV2() {
        this.b = "VideoGiftWidgetV2";
        this.M = ((Number) C1646440spz.LJJIIZI.getValue(null, C1646440spz.LIZ[30])).intValue();
        this.N = ((Boolean) C1640800sgt.LJJJI.getValue(null, C1640800sgt.LIZ[40])).booleanValue();
        this.f6515O = new CompositeDisposable();
    }

    public final void Xh() throws Throwable {
        if (!(!this.l)) {
            return;
        }
        this.l = true;
        System.currentTimeMillis();
        C1639680sf5 c1639680sf5Bi = bi();
        if (!c1639680sf5Bi.LIZ) {
            this.l = false;
            C1638910sdq.LIZ(this.b, "consumeNextMessage not trigger playing effect ,set isPlayingEffectGift to false");
            if (!c1639680sf5Bi.LIZIZ) {
                this.f6514J.LIZJ();
                return;
            }
            InterfaceC1639660sf3<NormalGiftMessage> interfaceC1639660sf3 = this.f6514J.b;
            if (interfaceC1639660sf3 != null) {
                interfaceC1639660sf3.LIZ();
            }
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EffectPaused!! consumeResult ");
            sb.append(c1639680sf5Bi);
            sb.append(" not trigger playing effect ");
            C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1639770sfE
    public final void F3(NormalGiftMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final void Jh(IAssetEffectUtilMessage assetsUtilMessage) throws JSONException {
        NormalGiftMessage normalGiftMessageLIZ;
        InterfaceC1702306eo<C1638800sdf> interfaceC1702306eoZl1;
        C1638800sdf value;
        Intrinsics.checkNotNullParameter(assetsUtilMessage, "assetsUtilMessage");
        if (!isViewValid()) {
            C1642800sk7.LJIJJLI("receiveAssetUtilMessage view invalide");
            return;
        }
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoZl1 = giftContextLIZIZ.zl1()) != null && (value = interfaceC1702306eoZl1.getValue()) != null) {
            normalGiftMessageLIZ = value.LIZ(assetsUtilMessage);
        } else {
            normalGiftMessageLIZ = null;
        }
        this.H.LJIIL(normalGiftMessageLIZ);
    }

    @Override // X.InterfaceC1640220sfx
    public final void jb(Message message) throws Throwable {
        Integer numValueOf;
        Object obj;
        Map map;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConsumeTimeout type ");
        Object obj2 = null;
        if (message != null) {
            numValueOf = Integer.valueOf(message.arg1);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" msgId:");
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            obj2 = map.get("msgId");
        }
        sb.append(obj2);
        C1638910sdq.LIZ(str, StringBuilderCache.release(sb));
        tc();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final void Ih(IAssetMessage assetsMessage) throws JSONException {
        long jLongValue;
        NormalGiftMessage normalGiftMessageLIZ;
        InterfaceC1702306eo<C1638800sdf> interfaceC1702306eoZl1;
        C1638800sdf value;
        Intrinsics.checkNotNullParameter(assetsMessage, "assetsMessage");
        if (!isViewValid()) {
            C1642800sk7.LJIJJLI("receiveAssetMessage view invalide");
            return;
        }
        InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
        Long lLIZ = C1638940sdt.LIZ(assetsMessage);
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        interfaceC1639040se3.LJFF(Long.valueOf(jLongValue), "receiveAssetMessage ");
        List<Integer> requiredAssets = assetsMessage.getRequiredAssets();
        if (requiredAssets != null && !requiredAssets.isEmpty() && !C1640800sgt.LIZ()) {
            return;
        }
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoZl1 = giftContextLIZIZ.zl1()) != null && (value = interfaceC1702306eoZl1.getValue()) != null) {
            normalGiftMessageLIZ = value.LIZ(assetsMessage);
        } else {
            normalGiftMessageLIZ = null;
        }
        this.H.LJIIL(normalGiftMessageLIZ);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final void Kh(ILightGiftMessage lightMessage) throws JSONException {
        NormalGiftMessage normalGiftMessageLIZ;
        InterfaceC1702306eo<C1638800sdf> interfaceC1702306eoZl1;
        C1638800sdf value;
        Intrinsics.checkNotNullParameter(lightMessage, "lightMessage");
        if (!isViewValid()) {
            C1642800sk7.LJIJJLI("receiveLightMessage view invalide");
            return;
        }
        InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
        Long lLIZ = C1638940sdt.LIZ(lightMessage);
        Intrinsics.checkNotNull(lLIZ);
        interfaceC1639040se3.LJFF(lLIZ, "receiveLightMessage ");
        long count = lightMessage.getCount();
        for (long j = 0; j < count; j++) {
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1702306eoZl1 = giftContextLIZIZ.zl1()) != null && (value = interfaceC1702306eoZl1.getValue()) != null) {
                normalGiftMessageLIZ = value.LIZ(lightMessage);
            } else {
                normalGiftMessageLIZ = null;
            }
            ai(normalGiftMessageLIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final void Lh(InterfaceC1639940sfV message) throws JSONException {
        NormalGiftMessage normalGiftMessageLIZ;
        InterfaceC1702306eo<C1638800sdf> interfaceC1702306eoZl1;
        C1638800sdf value;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getGiftMessage() == null) {
            C1642800sk7.LJIJJLI("receiveMockLocalGiftMessage giftMessage is null");
            return;
        }
        if (!isViewValid()) {
            C1642800sk7.LJIJJLI("receiveMockLocalGiftMessage view invalide");
            return;
        }
        IGiftMessage giftMessage = message.getGiftMessage();
        if (giftMessage != null) {
            if (C1639930sfU.LIZ(giftMessage.getTraceId())) {
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1702306eoZl1 = giftContextLIZIZ.zl1()) != null && (value = interfaceC1702306eoZl1.getValue()) != null) {
                    normalGiftMessageLIZ = value.LIZ(giftMessage);
                } else {
                    normalGiftMessageLIZ = null;
                }
                if (normalGiftMessageLIZ != null) {
                    normalGiftMessageLIZ.i = true;
                }
                List<String> list = this.K;
                String traceId = giftMessage.getTraceId();
                Intrinsics.checkNotNull(traceId);
                ((ArrayList) list).add(traceId);
                C1642800sk7.LJJIIZI(message.getGiftMessage(), this.isViewValid, true);
                ai(normalGiftMessageLIZ);
                return;
            }
            C1642800sk7.LJIJJLI("receiveMockLocalGiftMessage traceId is null");
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Disposable disposableG31;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        InterfaceC918970Zue interfaceC918970Zue;
        super.onLoad(objArr);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) giftContextLIZIZ.W.LIZ(giftContextLIZIZ, GiftContext.p2[56])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) publishSubjectOnEvent.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 383), 208));
        }
        InterfaceC1638000scN interfaceC1638000scN = (InterfaceC1638000scN) C658270Pl8.LIZ(InterfaceC1638000scN.class);
        if (interfaceC1638000scN != null && (disposableG31 = interfaceC1638000scN.G31(RevExpBizScene.DEGRADE_BUSINESS_REVENUE_GIFT_VIDEO, new C1616880s4J() { // from class: X.0seg
        })) != null) {
            RxUtilKt.LIZIZ(disposableG31, this.f6515O);
        }
    }

    @Override // X.InterfaceC1639770sfE
    public final boolean S3(NormalGiftMessage msg) throws JSONException {
        int currentScene;
        String message;
        int iWh;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1639090se8 c1639090se8 = C1639090se8.LJ;
        c1639090se8.LIZJ.LIZJ(Long.valueOf(msg.a), "onConsumeCGiftMessage ", AFLambdaS390S0000000_32.get$arr$(146));
        C1642800sk7.LIZ.onConsumeCGiftMessageEvent(msg, !this.l);
        if (!(!this.l)) {
            c1639090se8.LIZJ.LJFF(Long.valueOf(msg.a), "isEffectPlayDone: false");
            return false;
        }
        InterfaceC20938116ps interfaceC20938116ps = (InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class);
        if (interfaceC20938116ps != null) {
            currentScene = interfaceC20938116ps.getCurrentScene();
        } else {
            currentScene = 0;
        }
        if ((msg.f6520t instanceof ILightGiftMessage) && currentScene != 1 && currentScene != 7) {
            c1639090se8.LIZJ.LJFF(Long.valueOf(msg.a), "skip lightMessage when not in PK scene");
            return false;
        }
        try {
            iWh = Wh(msg);
            message = "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.w.vid210", "ocon15cgime", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C1638910sdq.LIZIZ(this.b, O.C("onConsumeMessage ", e.getMessage()));
            message = e.getMessage();
            iWh = -1;
        }
        C1642800sk7.LJII(msg, iWh, message);
        if (iWh == 0) {
            return true;
        }
        if (iWh != 4) {
            Vh(msg, iWh);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final void Mh(IGiftMessage iGiftMessage) throws JSONException {
        Object objLJFF;
        NormalGiftMessage normalGiftMessageLIZ;
        NormalGiftMessage normalGiftMessageLIZ2;
        InterfaceC1702306eo<C1638800sdf> interfaceC1702306eoZl1;
        C1638800sdf value;
        InterfaceC1702306eo<C1638800sdf> interfaceC1702306eoZl12;
        C1638800sdf value2;
        C1611220rvB c1611220rvBNm0;
        long jCurrentTimeMillis;
        boolean z;
        boolean z2 = true;
        if (this.M > 0 && (iGiftMessage == null || !iGiftMessage.isLocal())) {
            C15979067i c15979067i = InterfaceC15980067j.LJJLIL;
            c15979067i.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null) {
                jCurrentTimeMillis = interfaceC1642330sjM.LJJIJ();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis < this.M) {
                c15979067i.getClass();
                InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                if (interfaceC1642330sjM2 != null && interfaceC1642330sjM2.isAnchor()) {
                    z = true;
                } else {
                    z = false;
                }
                float score = DeviceScoreHelper.getScore(z);
                if (score <= ((Number) C1646440spz.LJJJ.getValue(null, C1646440spz.LIZ[39])).floatValue()) {
                    C1645650soi.LJIILJJIL(score, z);
                    C1642800sk7.LJJIJ(iGiftMessage, this.isViewValid, 1);
                    return;
                }
            }
        }
        InterfaceC1638000scN interfaceC1638000scN = (InterfaceC1638000scN) C658270Pl8.LIZ(InterfaceC1638000scN.class);
        if (interfaceC1638000scN == null || (c1611220rvBNm0 = interfaceC1638000scN.Nm0(RevExpBizScene.DEGRADE_BUSINESS_REVENUE_GIFT_VIDEO)) == null || !c1611220rvBNm0.LIZ || (iGiftMessage != null && iGiftMessage.isLocal())) {
            InterfaceC1640830sgw interfaceC1640830sgw = (InterfaceC1640830sgw) C658270Pl8.LIZ(InterfaceC1640830sgw.class);
            if ((interfaceC1640830sgw != null && interfaceC1640830sgw.canLoad(532)) || (iGiftMessage != null && iGiftMessage.isLocal())) {
                boolean zIsViewValid = isViewValid();
                if (!zIsViewValid) {
                    if (iGiftMessage != null) {
                        long messageId = iGiftMessage.getMessageId();
                        InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
                        Long lValueOf = Long.valueOf(messageId);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.b);
                        sb.append(" receiveVideoGiftMessage not ViewValid");
                        String strRelease = StringBuilderCache.release(sb);
                        ErrorNo errorNo = ErrorNo.OBJECT_NULL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.b);
                        sb2.append(" View not Valid");
                        interfaceC1639040se3.LIZLLL(lValueOf, strRelease, new C1640400sgF(errorNo, StringBuilderCache.release(sb2)));
                    }
                    C1642800sk7.LJJIJ(iGiftMessage, zIsViewValid, 4);
                    return;
                }
                if (iGiftMessage != null) {
                    long messageId2 = iGiftMessage.getMessageId();
                    InterfaceC1639040se3 interfaceC1639040se32 = C1639090se8.LJ.LIZJ;
                    Long lValueOf2 = Long.valueOf(messageId2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.b);
                    sb3.append(" receiveVideoGiftMessage");
                    interfaceC1639040se32.LJFF(lValueOf2, StringBuilderCache.release(sb3));
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1638120scZ.class);
                    } else {
                        objLJFF = null;
                    }
                    C1638120scZ c1638120scZ = (C1638120scZ) objLJFF;
                    if (c1638120scZ != null) {
                        c1638120scZ.LIZ(iGiftMessage);
                    }
                    GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                    if (giftContextLIZIZ != null && (interfaceC1702306eoZl12 = giftContextLIZIZ.zl1()) != null && (value2 = interfaceC1702306eoZl12.getValue()) != null) {
                        normalGiftMessageLIZ = value2.LIZ(iGiftMessage);
                        if (normalGiftMessageLIZ != null && normalGiftMessageLIZ.p) {
                            return;
                        }
                    } else {
                        normalGiftMessageLIZ = null;
                    }
                    C1642800sk7.LJJIIZI(iGiftMessage, zIsViewValid, false);
                    if (C1638080scV.LIZJ(iGiftMessage)) {
                        long groupCount = iGiftMessage.getGroupCount();
                        for (long j = 0; j < groupCount; j++) {
                            GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                            if (giftContextLIZIZ2 != null && (interfaceC1702306eoZl1 = giftContextLIZIZ2.zl1()) != null && (value = interfaceC1702306eoZl1.getValue()) != null && (normalGiftMessageLIZ2 = value.LIZ(iGiftMessage)) != null) {
                                normalGiftMessageLIZ2.K = true;
                            } else {
                                normalGiftMessageLIZ2 = null;
                            }
                            ai(normalGiftMessageLIZ2);
                        }
                        return;
                    }
                    ai(normalGiftMessageLIZ);
                    return;
                }
                C1642800sk7.LJIJJLI("receiveVideoGiftMessage giftMessage is null");
                return;
            }
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM3 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM3 == null || !interfaceC1642330sjM3.isAnchor()) {
                z2 = false;
            }
            C1645650soi.LJIILJJIL(DeviceScoreHelper.getScore(z2), z2);
            C1642800sk7.LJJIJ(iGiftMessage, this.isViewValid, 3);
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM4 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM4 == null || !interfaceC1642330sjM4.isAnchor()) {
            z2 = false;
        }
        C1645650soi.LJIILJJIL(DeviceScoreHelper.getScore(z2), z2);
        C1642800sk7.LJJIJ(iGiftMessage, this.isViewValid, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int Wh(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.widget.VideoGiftWidgetV2.Wh(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0121, code lost:
    
        if (r0.isAnchor() == true) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ai(final com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.widget.VideoGiftWidgetV2.ai(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):void");
    }

    public final void Zh(long j, String str) {
        Object objPrevious;
        if (this.N) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = listIterator.previous();
                    if (((String) objPrevious).length() > 0) {
                        break;
                    }
                } else {
                    objPrevious = null;
                    break;
                }
            }
            HashMap map = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append(',');
            sb.append((String) objPrevious);
            map.put("gift_foreground_asset", StringBuilderCache.release(sb));
            C303290Bnw.LIZ(map);
        }
    }

    public final void Vh(NormalGiftMessage normalGiftMessage, int i) {
        long jLongValue;
        long jLongValue2;
        boolean z;
        boolean zBooleanValue;
        String idString;
        boolean zContains;
        long primaryEffectId;
        int type;
        long primaryEffectId2;
        Boolean bool;
        if (normalGiftMessage == null) {
            return;
        }
        Long l = normalGiftMessage.j.get(6);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = normalGiftMessage.j.get(7);
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        long j = jLongValue2 - jLongValue;
        boolean z2 = false;
        if (normalGiftMessage.b > 0) {
            z = true;
        } else {
            z = false;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IBaseUser iBaseUser = normalGiftMessage.e;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        IBaseUser currentUser = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser();
        List<String> list = normalGiftMessage.C;
        if (list != null && !list.isEmpty()) {
            zContains = normalGiftMessage.C.contains(currentUser.getIdString());
        } else {
            zContains = zBooleanValue;
        }
        boolean zAreEqual = Intrinsics.areEqual(currentUser.getIdString(), idString);
        IGift iGiftLJI = GiftUtilsKt.LJI(normalGiftMessage.LJIILLIIL());
        if (iGiftLJI != null) {
            primaryEffectId = iGiftLJI.getPrimaryEffectId();
        } else {
            primaryEffectId = -1;
        }
        int i2 = normalGiftMessage.N;
        long j2 = normalGiftMessage.a;
        int i3 = normalGiftMessage.B;
        List<SeriesPlayGiftData> list2 = normalGiftMessage.F;
        if (list2 == null || list2.isEmpty()) {
            z2 = true;
        }
        boolean z3 = !z2;
        long j3 = normalGiftMessage.b;
        if (iGiftLJI != null) {
            type = iGiftLJI.getType();
        } else {
            type = -1;
        }
        C1635910sZ0.LIZ(primaryEffectId, i2, i, j, z, j2, i3, zContains, zAreEqual, z3, j3, type);
        if (iGiftLJI != null) {
            primaryEffectId2 = iGiftLJI.getPrimaryEffectId();
        } else {
            primaryEffectId2 = -1;
        }
        C1640740sgn.LIZJ(false, primaryEffectId2, "", i, "download asset failed", -1, null, null, null, null, zBooleanValue, zContains, zAreEqual);
    }

    public final C1639680sf5 Yh(EffectMessage msg, IAssetsModel assets) throws JSONException {
        boolean z;
        Integer numValueOf;
        Integer numValueOf2;
        Long lValueOf;
        Boolean boolValueOf;
        Integer numValueOf3;
        Integer numValueOf4;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(assets, "assets");
        C1639090se8 c1639090se8 = C1639090se8.LJ;
        c1639090se8.LIZJ.LJFF(Long.valueOf(msg.a), "playMp4Effect ");
        if (TextUtils.isEmpty(msg.d)) {
            Th(msg);
            InterfaceC1639040se3 interfaceC1639040se3 = c1639090se8.LIZJ;
            Long lValueOf2 = Long.valueOf(msg.a);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playMp4Effect err, ");
            sb.append(msg.l);
            sb.append(' ');
            sb.append(msg.b);
            interfaceC1639040se3.LIZLLL(lValueOf2, StringBuilderCache.release(sb), new C1640400sgF(ErrorNo.RESOURCE_ERROR, "mp4 resource local path empty"));
            return C1639850sfM.LIZ(7);
        }
        String str = this.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ConsumeEffectMessage(), giftId = ");
        sb2.append(msg.l);
        C1638910sdq.LIZ(str, StringBuilderCache.release(sb2));
        C1639860sfN c1639860sfN = this.f6511m;
        long j = msg.b;
        c1639860sfN.getClass();
        c1639860sfN.LIZ = ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).getAssets("effects", j);
        boolean zLJIJJ = GiftUtilsKt.LJIJJ();
        boolean zLJIL = GiftUtilsKt.LJIL();
        boolean zLJIIZILJ = GiftUtilsKt.LJIIZILJ();
        boolean zLJFF = false;
        if (!zLJIIZILJ && ((this.q || ((Boolean) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_LANDSCAPE_EFFECT, Boolean.FALSE)).booleanValue()) && !msg.o && !zLJIL)) {
            z = false;
        } else {
            z = true;
        }
        JSONObject jSONObject = new JSONObject();
        String playerType = null;
        if (z) {
            zLJFF = uh(msg);
            if (C1641430shu.LIZIZ() && msg.w) {
                jSONObject.put("isVerticalVideo", zLJIJJ);
                jSONObject.put("isIntercepted", msg.o);
                jSONObject.put("isVSEpisode", zLJIIZILJ);
                jSONObject.put("isVerticalVideo", zLJIJJ);
            }
        } else {
            VideoGiftView videoGiftView = this.e;
            if (videoGiftView != null) {
                videoGiftView.LIZJ(this.j);
            }
            if (!this.j) {
                Long msgId = Long.valueOf(msg.a);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.b);
                sb3.append(" canShowVideoGiftView is false reason:");
                sb3.append(this.k);
                String content = StringBuilderCache.release(sb3);
                Long lValueOf3 = Long.valueOf(msg.l);
                Intrinsics.checkNotNullParameter(msgId, "msgId");
                Intrinsics.checkNotNullParameter(content, "content");
                C1640380sgD.LIZ(msgId, content, lValueOf3, null);
                return new C1639680sf5(false, true, true, -1);
            }
            int iLIZ = C1640050sfg.LIZ(Long.valueOf(msg.b), msg.d);
            C1639810sfI c1639810sfI = new C1639810sfI(C1640050sfg.LIZLLL(msg.d), C1640050sfg.LIZJ(msg.d), iLIZ, msg.b, wh(iLIZ));
            this.s = c1639810sfI;
            this.f6511m.LIZIZ = c1639810sfI;
            VideoGiftView videoGiftView2 = this.e;
            if (videoGiftView2 != null) {
                IRoom iRoom = this.d;
                if (iRoom != null) {
                    iRoom.getOwner();
                }
                zLJFF = videoGiftView2.LJFF(msg, this.s);
            }
            C1640010sfc c1640010sfc = this.i;
            if (c1640010sfc != null) {
                Intrinsics.checkNotNull(c1640010sfc);
                C1640010sfc.LIZ(msg);
            }
            if (zLJFF) {
                Jg(msg, C1640050sfg.LIZ(Long.valueOf(msg.b), msg.d));
            }
            if (C1642800sk7.LIZJ(msg)) {
                C1639810sfI c1639810sfI2 = this.s;
                if (c1639810sfI2 != null) {
                    numValueOf = Integer.valueOf(c1639810sfI2.LIZ);
                } else {
                    numValueOf = null;
                }
                jSONObject.put("videoWidth", numValueOf);
                C1639810sfI c1639810sfI3 = this.s;
                if (c1639810sfI3 != null) {
                    numValueOf2 = Integer.valueOf(c1639810sfI3.LIZIZ);
                } else {
                    numValueOf2 = null;
                }
                jSONObject.put("videoHeight", numValueOf2);
                C1639810sfI c1639810sfI4 = this.s;
                if (c1639810sfI4 != null) {
                    lValueOf = Long.valueOf(c1639810sfI4.LIZLLL);
                } else {
                    lValueOf = null;
                }
                jSONObject.put("effectId", lValueOf);
                C1639810sfI c1639810sfI5 = this.s;
                if (c1639810sfI5 != null) {
                    boolValueOf = Boolean.valueOf(c1639810sfI5.LIZJ);
                } else {
                    boolValueOf = null;
                }
                jSONObject.put("openSR", boolValueOf);
                C1639810sfI c1639810sfI6 = this.s;
                if (c1639810sfI6 != null) {
                    numValueOf3 = Integer.valueOf(c1639810sfI6.LJFF);
                } else {
                    numValueOf3 = null;
                }
                jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, numValueOf3);
                C1639810sfI c1639810sfI7 = this.s;
                if (c1639810sfI7 != null) {
                    numValueOf4 = Integer.valueOf(c1639810sfI7.LJ);
                } else {
                    numValueOf4 = null;
                }
                jSONObject.put("videoAssetType", numValueOf4);
            }
        }
        if (C1642800sk7.LIZJ(msg)) {
            jSONObject.put("needHide", z);
            jSONObject.put("triggerPlay", zLJFF);
            jSONObject.put("canshow", this.j);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, this.k);
            jSONObject.put("assetId", assets.getId());
            VideoGiftView videoGiftView3 = this.e;
            if (videoGiftView3 != null) {
                playerType = videoGiftView3.getPlayerType();
            }
            jSONObject.put("playerType", playerType);
            C1642800sk7.LJJ(msg, jSONObject);
        }
        c1639090se8.LIZJ.LJFF(Long.valueOf(msg.a), "playMp4Effect " + zLJFF);
        C1645650soi.LJIJJLI("播放视频礼物 canShowVideoGiftView:" + this.j + " reason: " + this.k, String.valueOf(msg.l), String.valueOf(msg.a), "", msg.n);
        return new C1639680sf5(zLJFF);
    }
}
