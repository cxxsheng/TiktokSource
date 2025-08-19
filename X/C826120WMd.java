package X;

import android.text.TextUtils;

/* renamed from: X.0WMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826120WMd {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public C826110WMc LIZLLL;
    public C826110WMc LJ;
    public C826110WMc LJFF;
    public C826110WMc LJI;

    public final int hashCode() {
        if (TextUtils.isEmpty(this.LIZ)) {
            return super.hashCode();
        }
        return this.LIZ.hashCode();
    }

    public C826120WMd(String str) {
        this.LIZ = str;
        System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == null || !(obj instanceof C826120WMd) || (str = this.LIZ) == null) {
            return false;
        }
        return str.equals(((C826120WMd) obj).LIZ);
    }
}
