package X;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* renamed from: X.0FJR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJR {
    public static C0FD8 LIZ(int i, long j) {
        ColorFilter porterDuffColorFilter;
        if (Build.VERSION.SDK_INT >= 29) {
            porterDuffColorFilter = C0FJS.LIZ.LIZ(j, i);
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(C0FB9.LJII(j), C2405171Iyu.LIZIZ(i));
        }
        return new C0FD8(j, i, porterDuffColorFilter);
    }
}
