package X;

import android.text.Spanned;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* renamed from: X.1En0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295871En0 {
    public final WeakReference<TextView> LIZ;

    public C2295871En0(TextView textView) {
        this.LIZ = new WeakReference<>(textView);
    }

    public static TextView LIZ(Spanned spanned) {
        C2295871En0[] c2295871En0Arr = (C2295871En0[]) spanned.getSpans(0, spanned.length(), C2295871En0.class);
        if (c2295871En0Arr != null && c2295871En0Arr.length > 0) {
            return c2295871En0Arr[0].LIZ.get();
        }
        return null;
    }
}
