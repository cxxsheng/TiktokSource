package com.bytedance.android.live.broadcastgame.xplay.singlecast;

import X.C07VH;
import X.C0PAZ;
import X.C1464610o6i;
import X.C1466870oAM;
import X.C1467060oAf;
import X.C1467260oAz;
import X.C1477500oRV;
import X.C639370Ovk;
import X.InterfaceC1467020oAb;
import X.InterfaceC1467090oAi;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.XplayErrorCode;
import com.bytedance.android.live.broadcastgame.xplay.XplayException;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.XplayMonitorSession;
import com.bytedance.android.live.broadcastgame.xplay.servermergecast.XplayRTCManager;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.IXplayGameCastService;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.XplayGameCastService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class XplayGameCastAbility implements C07VH {
    public final C1464610o6i a;
    public final IXplayCoreService b;
    public final InterfaceC1467090oAi c;
    public final IXplayGameCastService d;
    public final InterfaceC1467020oAb e;
    public final XplayRTCManager f;
    public final XplayMonitorSession g;
    public final CompositeDisposable h;
    public IXplayGameCastService.IGameCastSession i;

    @Override // X.C07VH
    public final void onStop() {
        IXplayGameCastService.IGameCastSession iGameCastSession = this.i;
        if (iGameCastSession != null) {
            iGameCastSession.stop();
        }
        this.i = null;
        this.f.LIZIZ();
    }

    public final Pair<Integer, Integer> LIZ() {
        C1477500oRV startParams = this.b.getStartParams();
        if (startParams == null) {
            XplayLog.LIZIZ("XplayGameCastAbility", "cannot calculate stream size because startParams is null");
            return null;
        }
        Pair pair = TuplesKt.to(Integer.valueOf(startParams.LIZJ), Integer.valueOf(startParams.LIZLLL));
        Pair pair2 = TuplesKt.to(Integer.valueOf(startParams.LJ), Integer.valueOf(startParams.LJFF));
        if (!LIZLLL("displaySize", pair) || !LIZLLL("contentRatio", pair)) {
            return null;
        }
        double dMin = Math.min(((Number) pair.getFirst()).intValue() / ((Number) pair2.getFirst()).doubleValue(), ((Number) pair.getSecond()).intValue() / ((Number) pair2.getSecond()).doubleValue());
        Pair<Integer, Integer> pair3 = TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(((Number) pair2.getFirst()).doubleValue() * dMin)), Integer.valueOf(MathKt__MathJVMKt.roundToInt(((Number) pair2.getSecond()).doubleValue() * dMin)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("displaySize = ");
        sb.append(pair);
        sb.append(", contentRatio = ");
        sb.append(pair2);
        sb.append(", streamSize = ");
        sb.append(pair3);
        XplayLog.LIZJ("XplayGameCastAbility", StringBuilderCache.release(sb));
        return pair3;
    }

    @Override // X.C07VH
    public final void onStart() {
        C1466870oAM c1466870oAM;
        C0PAZ rtcInfo = this.c.getRtcInfo();
        if (rtcInfo != null && rtcInfo.LIZIZ() != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(rtcInfo.LIZIZ().LIZJ()) && IsNotNullOrEmptyKt.isNotNullOrEmpty(rtcInfo.LIZIZ().LIZLLL()) && IsNotNullOrEmptyKt.isNotNullOrEmpty(rtcInfo.LIZIZ().LIZ()) && rtcInfo.LIZ() != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(rtcInfo.LIZ().LIZ()) && C1467060oAf.LJ() && (c1466870oAM = this.a.LJII.LJIIJJI) != null && !c1466870oAM.LJFF()) {
            XplayLog.LIZJ("XplayGameCastAbility", "start server merge single cast");
            Pair<Integer, Integer> pairLIZ = LIZ();
            if (pairLIZ != null) {
                this.f.LIZ(pairLIZ, rtcInfo);
            }
            RxUtilKt.LIZIZ(Observable.merge(this.b.LJLIIL(), this.f.k).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 740), 323)), this.h);
            return;
        }
        if (C1467060oAf.LJ()) {
            this.b.LJJLL(true);
            this.b.LJLI(false);
            C1466870oAM c1466870oAM2 = this.a.LJII.LJIIJJI;
            if (c1466870oAM2 != null && !c1466870oAM2.LJFF()) {
                XplayMonitorSession xplayMonitorSession = this.g;
                XplayException xplayException = new XplayException(C1467260oAz.LIZ(XplayErrorCode.SERVER_MERGE_CAST_FAILED, null, null, null), true, "");
                xplayMonitorSession.getClass();
                xplayMonitorSession.LJIIJ(0, xplayException.getErrorInfo());
            }
        }
        XplayLog.LIZJ("XplayGameCastAbility", "start native merge single cast");
        LIZJ(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(boolean z) {
        Pair<Integer, Integer> pairLIZ;
        JSONObject jSONObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IGameCastAbility.startSingleGameCast requested, currentSession=");
        sb.append(this.i);
        XplayLog.LIZJ("XplayGameCastAbility", StringBuilderCache.release(sb));
        if (this.i != null || (pairLIZ = LIZ()) == null) {
            return;
        }
        JSONObject jSONObject2 = null;
        if (C1467060oAf.LIZJ(this.a.LJII.LIZIZ)) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("game_ratio", pairLIZ.getFirst().intValue() / pairLIZ.getSecond().doubleValue());
                jSONObject3.put("render_mode", "fill");
                Result.m1866constructorimpl(jSONObject3);
                jSONObject = jSONObject3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.singlecast.XplayGameCastAbility", "createSeiExtra", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                jSONObject = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(jSONObject)) {
                jSONObject2 = jSONObject;
            }
            jSONObject2 = jSONObject2;
        }
        LIZIZ(jSONObject2, true);
        XplayGameCastService.GameCastSessionImpl gameCastSessionImplLIZ = this.d.LIZ(pairLIZ);
        gameCastSessionImplLIZ.LJFF.subscribe(new AConsumerS117S0100000_30((Function1) new XplayGameCastAbility$startSingleGameCast$1$1(this), 323));
        gameCastSessionImplLIZ.LJII();
        this.i = gameCastSessionImplLIZ;
    }

    public static void LIZIZ(JSONObject jSONObject, boolean z) {
        PublishSubject<Unit> publishSubject = C1467060oAf.LIZ;
        Boolean value = C639370Ovk.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.booleanValue()) {
            return;
        }
        ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).sendGameCastStatusSEI(z, jSONObject);
    }

    public static boolean LIZLLL(String str, Pair pair) {
        if (((Number) pair.getFirst()).intValue() > 0 && ((Number) pair.getSecond()).intValue() > 0) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("illegal dimension '");
        sb.append(str);
        sb.append("': d");
        XplayLog.LIZIZ("XplayGameCastAbility", StringBuilderCache.release(sb));
        return false;
    }

    public XplayGameCastAbility(C1464610o6i newEnv, IXplayCoreService xplayCoreService, InterfaceC1467090oAi xplayPanelService, IXplayGameCastService xplayGameCastService, InterfaceC1467020oAb xplayTerminateService, XplayRTCManager xplayRTCManager, XplayMonitorSession monitorSession) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayCoreService, "xplayCoreService");
        Intrinsics.checkNotNullParameter(xplayPanelService, "xplayPanelService");
        Intrinsics.checkNotNullParameter(xplayGameCastService, "xplayGameCastService");
        Intrinsics.checkNotNullParameter(xplayTerminateService, "xplayTerminateService");
        Intrinsics.checkNotNullParameter(xplayRTCManager, "xplayRTCManager");
        Intrinsics.checkNotNullParameter(monitorSession, "monitorSession");
        this.a = newEnv;
        this.b = xplayCoreService;
        this.c = xplayPanelService;
        this.d = xplayGameCastService;
        this.e = xplayTerminateService;
        this.f = xplayRTCManager;
        this.g = monitorSession;
        this.h = new CompositeDisposable();
    }
}
