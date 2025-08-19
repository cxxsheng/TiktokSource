package X;

import android.os.Build;

/* renamed from: X.0nT0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439990nT0 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public C1439990nT0() {
        String str = Build.BRAND;
        this.LIZ = str == null ? "undefined" : str;
        this.LIZIZ = Build.VERSION.SDK_INT;
        String str2 = Build.MODEL;
        this.LIZJ = str2 != null ? str2 : "undefined";
    }
}
