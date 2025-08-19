package com.bytedance.android.live.liveinteract.revenue.game.xplay;

import X.C0C44;
import X.C0C7H;
import X.C12M5;
import X.C1637570sbg;
import X.C309430Bxq;
import X.C644800PAt;
import X.C945080aal;
import X.InterfaceC1698806eF;
import X.InterfaceC307540Bun;
import X.InterfaceC651690PaW;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S0001100_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class XplayGuestController implements InterfaceC651690PaW {
    public final InterfaceC307540Bun LIZ;
    public boolean LIZIZ;
    public ViewGroup LIZJ;
    public ViewGroup LIZLLL;
    public ViewGroup LJ;
    public final C644800PAt LJFF;
    public final CompositeDisposable LJI;

    @Override // X.InterfaceC651690PaW
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC651690PaW
    public final void onCreate() {
        C0C7H.LJIIJ().LJI(this.LJFF);
    }

    @Override // X.InterfaceC651690PaW
    public final void onDestroy() {
        ALogger.i("XplayController", "onDestroy");
        if (this.LIZIZ) {
            ALogger.i("XplayController", "onDestroy -> stopPlugin");
            C0C44.LIZ.LIZ(0, "onXplayControllerDestroy", "", false);
            LJFF("multilink onDestroy");
        }
        C0C7H.LJIIJ().LJIIIZ(this.LJFF);
        this.LJI.clear();
    }

    @Override // X.InterfaceC651690PaW
    public final void LIZ(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // X.InterfaceC651690PaW
    public final void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGameState, isGameStart: ");
        sb.append(z);
        ALogger.i("XplayController", StringBuilderCache.release(sb));
        if (!z && this.LIZIZ) {
            ALogger.i("XplayController", "updateGameState -> stopPlugin");
            C0C44.LIZ.LIZ(0, "onGameEndStopPlugin", "", false);
            LJFF("multilink game stop");
        }
    }

    public final void LJFF(String str) {
        C0C44 c0c44 = C0C44.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source: ");
        sb.append(str);
        c0c44.LIZ(0, "stopPlugin", StringBuilderCache.release(sb), false);
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.LIZJ;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.LIZLLL;
        if (viewGroup3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
        }
        ViewGroup viewGroup4 = this.LIZLLL;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        }
        IMiddlewareInteractGameService iMiddlewareInteractGameService = (IMiddlewareInteractGameService) ServiceManager.getService(IMiddlewareInteractGameService.class);
        if (iMiddlewareInteractGameService != null) {
            iMiddlewareInteractGameService.stopRunningPlugin(str);
        }
    }

    public final void LJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyServerXplayInitCallback, status: ");
        sb.append(i);
        ALogger.i("XplayController", StringBuilderCache.release(sb));
        C0C44 c0c44 = C0C44.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initStatus: ");
        sb2.append(i);
        c0c44.LIZ(0, "notifyServerXplayInitCallback", StringBuilderCache.release(sb2), false);
        long jLJJJJZ = C309430Bxq.LJJJJZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<C12M5<Object>> observableXplayInitCallback = ((LinkApi) LiveClient.get().getService(LinkApi.class)).xplayInitCallback(jLJJJJZ, i, LinkApi.XplayInitCallbackScene.SCENE_DANMU.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableXplayInitCallback.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS3S0001100_15(i, jCurrentTimeMillis, 2), 124), new AConsumerS102S0100000_15((Function1) new ALambdaS3S0001100_15(i, jCurrentTimeMillis, 3), 124)), this.LJI);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4 A[PHI: r4
      0x00a4: PHI (r4v1 android.view.ViewGroup) = (r4v0 android.view.ViewGroup), (r4v4 android.view.ViewGroup) binds: [B:20:0x00a1, B:8:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC651690PaW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C644850PAy r19, X.InterfaceC651700PaX r20) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.game.xplay.XplayGuestController.LIZJ(X.0PAy, X.0PaX):void");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0PAt] */
    public XplayGuestController(Context context, InterfaceC307540Bun mStore, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mStore, "mStore");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = mStore;
        this.LJFF = new InterfaceC1698806eF() { // from class: X.0PAt
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update linkPlayerState: ");
                sb.append(obj);
                ALogger.i("XplayController", StringBuilderCache.release(sb));
                if (this.a.LIZIZ && !C0C7H.LJIIJ().LJIIL()) {
                    ALogger.i("XplayController", "user leave -> stopPlugin");
                    C0C44.LIZ.LIZ(0, "onUserLeaveStopPlugin", "", false);
                    this.a.LJFF("multilink userLeave");
                }
            }
        };
        this.LJI = new CompositeDisposable();
    }
}
