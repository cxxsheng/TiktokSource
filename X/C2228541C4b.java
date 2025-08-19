package X;

import android.net.Uri;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1C4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228541C4b {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final long LJIIJ;
    public long LJIIJJI;

    public final boolean LIZ() {
        long j = this.LJ;
        if (j == -1 || j >= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.LIZ;
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.LIZJ.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return iHashCode + lowerCase2.hashCode() + this.LJFF.hashCode();
    }

    public final String toString() {
        return "cookie(name='" + this.LIZ + "', value='" + this.LIZIZ + "', domain='" + this.LIZJ + "', version=" + this.LIZLLL + ", expires=" + this.LJ + ", path='" + this.LJFF + "', isSecure=" + this.LJI + ", isHttpOnly=" + this.LJII + ", isPersistent=" + this.LJIIIIZZ + ", isHostOnly=" + this.LJIIIZ + ", creation=" + this.LJIIJ + ", lastAccess=" + this.LJIIJJI + ')';
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2228541C4b)) {
            return false;
        }
        C2228541C4b c2228541C4b = (C2228541C4b) obj;
        if (StringsKt__StringsJVMKt.equals(this.LIZ, c2228541C4b.LIZ, true) && StringsKt__StringsJVMKt.equals(this.LIZJ, c2228541C4b.LIZJ, true) && Intrinsics.areEqual(this.LJFF, c2228541C4b.LJFF)) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ(Uri uri) {
        boolean zLIZ;
        boolean z;
        String encodedPath;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (this.LJIIIZ) {
            zLIZ = Intrinsics.areEqual(uri.getHost(), this.LIZJ);
        } else {
            Character[] chArr = C1280670jK2.LIZ;
            zLIZ = C1280670jK2.LIZ(uri, this.LIZJ);
        }
        if (!zLIZ) {
            return false;
        }
        Character[] chArr2 = C1280670jK2.LIZ;
        String path = this.LJFF;
        Intrinsics.checkNotNullParameter(path, "path");
        String encodedPath2 = uri.getEncodedPath();
        if (encodedPath2 != null && encodedPath2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            encodedPath = "/";
        } else {
            encodedPath = uri.getEncodedPath();
            Intrinsics.checkNotNull(encodedPath);
        }
        Intrinsics.checkNotNullExpressionValue(encodedPath, "if (uri.encodedPath?.isN…            \"/\"\n        }");
        if (!Intrinsics.areEqual(encodedPath, path) && (!StringsKt__StringsJVMKt.startsWith$default(encodedPath, path, false, 2, null) || (!StringsKt__StringsJVMKt.endsWith$default(path, "/", false, 2, null) && encodedPath.charAt(path.length()) != '/'))) {
            return false;
        }
        if (this.LJI && !StringsKt__StringsJVMKt.equals("https", uri.getScheme(), true)) {
            return false;
        }
        return true;
    }

    public C2228541C4b(String name, String value, String domain, int i, long j, String path, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = name;
        this.LIZIZ = value;
        this.LIZJ = domain;
        this.LIZLLL = i;
        this.LJ = j;
        this.LJFF = path;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        this.LJIIJ = j2;
        this.LJIIJJI = j3;
    }
}
