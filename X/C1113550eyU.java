package X;

import Y.AConsumerS112S0100000_25;
import com.bytedance.android.ug.expore.widget.action.PlayletGoldCoinWidget42Action;
import com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletAppWidgetGuideStyleV3StrategyExp;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletAppWidgetStyle;
import com.ss.android.ugc.aweme.playlet.service.IPlayletTabService;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113550eyU implements InterfaceC1110430etS {
    public static final C1113550eyU a = new C1113550eyU();

    @Override // X.InterfaceC1110430etS
    public final void LJIILIIL(C1110350etK sceneInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
        Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
    }

    @Override // X.InterfaceC1110430etS
    public final void LIZIZ(C1110350etK c1110350etK, String str) {
        C1105450elQ.LJFF(c1110350etK, str);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C1105450elQ.LJ(c1110350etK, c1110230et8);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
        C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
        C1105450elQ.LIZ(c1110350etK, c1110250etA);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
        int i;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
        if (PlayletAppWidgetGuideStyleV3StrategyExp.LIZ() && Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "playlet_desktop_business")) {
            if (Intrinsics.areEqual(((C781610Uea) PlayletAppWidgetGuideStyleV3StrategyExp.LIZIZ.getValue()).LIZJ(), "rank")) {
                PlayletRankWidget42Action.f.getClass();
                if (PlayletRankWidget42Action.h == null) {
                    Disposable disposable = PlayletRankWidget42Action.g;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    Disposable disposableSubscribe = null;
                    PlayletRankWidget42Action.g = null;
                    IPlayletTabService iPlayletTabServiceLJJIJIIJI = PlayletTabService.LJJIJIIJI();
                    Lazy lazy = PlayletAppWidgetStyle.LIZ;
                    if (((Boolean) lazy.getValue()).booleanValue()) {
                        i = 5;
                    } else {
                        i = 4;
                    }
                    Observable observableLJIIJJI = iPlayletTabServiceLJJIJIIJI.LJIIJJI(i, PlayletRankWidget42Action.k, 0L, ((Boolean) lazy.getValue()).booleanValue() ? 1 : 0);
                    if (observableLJIIJJI != null && (observableSubscribeOn = observableLJIIJJI.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                        disposableSubscribe = observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(BuildConfig.VERSION_CODE), 7), new AConsumerS112S0100000_25((Function1) AFLambdaS377S0000000_19.get$arr$(99), 7));
                    }
                    PlayletRankWidget42Action.g = disposableSubscribe;
                    return;
                }
                return;
            }
            PlayletGoldCoinWidget42Action.f.getClass();
        }
    }
}
