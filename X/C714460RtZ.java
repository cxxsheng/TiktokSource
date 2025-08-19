package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RtZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714460RtZ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final HashMap<String, Object> LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C714460RtZ() {
        String str = null;
        this(str, str, str, 31);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C714460RtZ) {
            return CheckNpe.checkEqual(((C714460RtZ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcUploadSourceResult:%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C714460RtZ(String str, String str2, String str3, int i) {
        HashMap map;
        String str4 = str2;
        String str5 = (i & 1) != 0 ? "" : str;
        str4 = (i & 2) != 0 ? "" : str4;
        String str6 = (i & 4) == 0 ? str3 : "";
        if ((i & 16) != 0) {
            map = new HashMap();
        } else {
            map = null;
        }
        this(str5, str4, str6, map, false);
    }

    public static C714460RtZ LIZ(C714460RtZ c714460RtZ, boolean z, HashMap map, int i) {
        String sourcePath;
        String compressedPath;
        HashMap perfParams = map;
        boolean z2 = z;
        String tosUri = null;
        if ((i & 1) != 0) {
            sourcePath = c714460RtZ.LIZ;
        } else {
            sourcePath = null;
        }
        if ((i & 2) != 0) {
            compressedPath = c714460RtZ.LIZIZ;
        } else {
            compressedPath = null;
        }
        if ((i & 4) != 0) {
            tosUri = c714460RtZ.LIZJ;
        }
        if ((i & 8) != 0) {
            z2 = c714460RtZ.LIZLLL;
        }
        if ((i & 16) != 0) {
            perfParams = c714460RtZ.LJ;
        }
        c714460RtZ.getClass();
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(compressedPath, "compressedPath");
        Intrinsics.checkNotNullParameter(tosUri, "tosUri");
        Intrinsics.checkNotNullParameter(perfParams, "perfParams");
        return new C714460RtZ(sourcePath, compressedPath, tosUri, perfParams, z2);
    }

    public C714460RtZ(String sourcePath, String compressedPath, String tosUri, HashMap perfParams, boolean z) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(compressedPath, "compressedPath");
        Intrinsics.checkNotNullParameter(tosUri, "tosUri");
        Intrinsics.checkNotNullParameter(perfParams, "perfParams");
        this.LIZ = sourcePath;
        this.LIZIZ = compressedPath;
        this.LIZJ = tosUri;
        this.LIZLLL = z;
        this.LJ = perfParams;
    }
}
