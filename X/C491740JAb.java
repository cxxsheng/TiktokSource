package X;

import android.text.TextUtils;

/* renamed from: X.0JAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491740JAb {
    public final boolean LIZ;
    public final String LIZIZ;

    public static C491740JAb LIZ(String str) {
        return new C491740JAb(false, str);
    }

    public C491740JAb(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = TextUtils.isEmpty(str) ? "" : str;
    }
}
