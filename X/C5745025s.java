package X;

import android.net.Uri;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.025s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5745025s {
    public final Map<String, Set<String>> LIZ;
    public final Uri LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5745025s) {
            return CheckNpe.checkEqual(((C5745025s) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RouteLogData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C5745025s(Uri uri, String str, long j, String str2, String str3, String str4) {
        this.LIZIZ = uri;
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LIZ = new LinkedHashMap();
    }

    public /* synthetic */ C5745025s(Uri uri, String str, long j, String str2, String str3, int i) {
        this(uri, str, j, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (String) null);
    }
}
