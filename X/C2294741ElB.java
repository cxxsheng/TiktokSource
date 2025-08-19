package X;

import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import java.lang.ref.WeakReference;

/* renamed from: X.1ElB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2294741ElB {
    public final WeakReference<Layout> LIZ;

    public C2294741ElB(Layout layout) {
        this.LIZ = new WeakReference<>(layout);
    }

    public static Layout LIZIZ(Spanned spanned) {
        C2294741ElB[] c2294741ElBArr = (C2294741ElB[]) spanned.getSpans(0, spanned.length(), C2294741ElB.class);
        if (c2294741ElBArr != null && c2294741ElBArr.length > 0) {
            return c2294741ElBArr[0].LIZ.get();
        }
        return null;
    }

    public static void LIZ(Spannable spannable, Layout layout) {
        C2294741ElB[] c2294741ElBArr = (C2294741ElB[]) spannable.getSpans(0, spannable.length(), C2294741ElB.class);
        if (c2294741ElBArr != null) {
            for (C2294741ElB c2294741ElB : c2294741ElBArr) {
                spannable.removeSpan(c2294741ElB);
            }
        }
        spannable.setSpan(new C2294741ElB(layout), 0, spannable.length(), 18);
    }
}
