package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DV4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DV4 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ = null;

    public final int hashCode() {
        String str = this.LIZIZ;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        C0DV4 c0dv4;
        String str = null;
        if ((obj instanceof C0DV4) && (c0dv4 = (C0DV4) obj) != null) {
            str = c0dv4.LIZIZ;
        }
        return Intrinsics.areEqual(str, this.LIZIZ);
    }

    public C0DV4(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
