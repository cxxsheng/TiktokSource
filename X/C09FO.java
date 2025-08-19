package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.google.android.material.button.MaterialButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09FO, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09FO extends C09FV {
    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!LVTheaterLargeFontAdaptationExp.LIZ()) {
            return;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) T(R.id.title);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) T(R.id.ltj);
        View viewT = T(R.id.fwj);
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) T(R.id.desc);
        MaterialButton materialButton = (MaterialButton) T(R.id.d5k);
        TextView textView = (TextView) T(R.id.a21);
        if (appCompatTextView != null) {
            appCompatTextView.setTextSize(2, 15.0f);
        }
        if (appCompatTextView2 != null) {
            appCompatTextView2.setTextSize(2, 12.0f);
        }
        if (viewT != null) {
            ViewGroup.LayoutParams layoutParams = viewT.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = DuxUnitExtensionKt.LJ(16);
                layoutParams.height = DuxUnitExtensionKt.LJ(16);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewT, layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        if (appCompatTextView3 != null) {
            appCompatTextView3.setTextSize(2, 12.0f);
        }
        if (materialButton != null) {
            C1111104Gc.LIZ(72, 28, materialButton);
            materialButton.setIconSize(C1111104Gc.LIZIZ(12));
            C1111104Gc.LIZJ(materialButton, 13.0f);
        }
        if (textView != null) {
            C1111104Gc.LIZJ(textView, 13.0f);
        }
    }
}
