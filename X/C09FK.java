package X;

import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.poi.experiment.PoiBigFontExperiment;

/* renamed from: X.09FK, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09FK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(TextView textView, float f) {
        if (PoiBigFontExperiment.LIZ() && textView != null) {
            C1111104Gc.LIZJ(textView, f);
        }
    }

    public static void LIZIZ(DuxTextView duxTextView, float f) {
        if (PoiBigFontExperiment.LIZ()) {
            if (duxTextView != null) {
                duxTextView.setTextSize(1, f);
            }
        } else {
            if (duxTextView == null) {
                return;
            }
            duxTextView.setTextSize(2, f);
        }
    }
}
