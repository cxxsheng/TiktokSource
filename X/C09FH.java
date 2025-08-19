package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09FH, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09FH extends C09FV {
    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!LVTheaterLargeFontAdaptationExp.LIZ()) {
            return;
        }
        TextView textView = (TextView) T(R.id.n6z);
        if (textView != null) {
            C1111104Gc.LIZJ(textView, 12.0f);
        }
        TextView textView2 = (TextView) T(R.id.n6p);
        if (textView2 != null) {
            C1111104Gc.LIZJ(textView2, 12.0f);
        }
    }
}
