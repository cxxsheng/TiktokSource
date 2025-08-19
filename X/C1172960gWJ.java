package X;

import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.aweme.search.voice.entrance.CompositeEntrance$entranceTouchListener$1;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS170S0101000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gWJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172960gWJ implements InterfaceC1172770gW0 {
    public final AbstractC1172890gWC LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public int LJ;
    public int LJFF;
    public final CompositeEntrance$entranceTouchListener$1 LJI;

    public final VosViewModel LIZJ() {
        return this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC1172770gW0
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final C1173420gX3 R() {
        return (C1173420gX3) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1172770gW0
    public final void hide(boolean z) {
        R().D1(z);
    }

    public C1172960gWJ(AbstractC1172890gWC uiModule) {
        String entranceStyle;
        boolean z;
        VoiceSearchExperiment.AvailableSceneConfig sceneConfig;
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        this.LIZ = uiModule;
        VoiceSearchExperiment.Config config = VoiceSearchExperiment.LIZ;
        if (config != null && (sceneConfig = config.getSceneConfig(uiModule.LJIIJ())) != null) {
            entranceStyle = sceneConfig.getEntranceStyle();
        } else {
            entranceStyle = null;
        }
        this.LIZIZ = entranceStyle;
        if (SearchInputBarAiConfig.LIZ().getKeyboardOnlyAi() && C1163010gGG.LIZIZ(uiModule.LIZ.a.LIZIZ().a)) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS170S0101000_26(this, R.id.jpz, 4));
        this.LJ = 17;
        this.LJFF = 17;
        this.LJI = new CompositeEntrance$entranceTouchListener$1(this);
    }

    @Override // X.InterfaceC1172770gW0
    public final void LIZ(boolean z) {
        int i = this.LJFF;
        int i2 = this.LJ;
        if (i != i2) {
            this.LJFF = i2;
            if (i2 != 17) {
                if (i2 == 80) {
                    ViewGroup.LayoutParams layoutParams = R().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams2.bottomToTop = -1;
                    layoutParams2.bottomToBottom = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                ViewGroup.LayoutParams layoutParams3 = R().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                layoutParams4.bottomToTop = R.id.jpz;
                layoutParams4.bottomToBottom = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = 0;
            }
            R().requestLayout();
        }
        R().H1(z);
    }

    @Override // X.InterfaceC1172770gW0
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        return this.LJI.onTouch(v, event);
    }
}
