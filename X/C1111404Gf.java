package X;

import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;

/* renamed from: X.04Gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1111404Gf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(TextView textView, float f) {
        if (AnonymousClass0979.LIZ() && textView != null) {
            C1111104Gc.LIZJ(textView, f);
        }
    }

    public static void LIZIZ(DuxTextView duxTextView, float f) {
        if (AnonymousClass0979.LIZ()) {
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
