package X;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D55, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D55 {
    public static final float LIZ;

    static {
        float fontScale = C2399541Ipp.LIZIZ.getFontScale();
        LIZ = fontScale;
        if (fontScale > 1.15f) {
            LIZ = 1.15f;
        }
    }

    public static float LIZ(float f) {
        if (C0DCA.LJIJ()) {
            return Math.round(LIZ * f);
        }
        return f;
    }

    public static void LIZIZ(View view) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!C0DCA.LJIJ() || (i = view.getLayoutParams().height) == 0) {
            return;
        }
        float fRound = Math.round(LIZ * r1) / i;
        view.getLayoutParams().height = (int) (view.getLayoutParams().height * fRound);
        view.getLayoutParams().width = (int) (view.getLayoutParams().width * fRound);
    }

    public static void LIZJ(TextView textView, int i, float f) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (C0DCA.LJIJ()) {
            if (i == 2) {
                textView.setTextSize(1, Math.round(f * LIZ));
                return;
            } else {
                textView.setTextSize(i, Math.round(f * LIZ));
                return;
            }
        }
        textView.setTextSize(i, f);
    }
}
