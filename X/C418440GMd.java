package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418440GMd {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C418440GMd() {
        String str = null;
        this(str, str, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C418440GMd) {
            return CheckNpe.checkEqual(((C418440GMd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCUgcFusionToolsRefImageProcessor$RefImageUploadInfo:%s,%s,%s", LIZ());
    }

    public C418440GMd(String serverUri1080P, String serverUri512P, String extra) {
        Intrinsics.checkNotNullParameter(serverUri1080P, "serverUri1080P");
        Intrinsics.checkNotNullParameter(serverUri512P, "serverUri512P");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = serverUri1080P;
        this.LIZIZ = serverUri512P;
        this.LIZJ = extra;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C418440GMd(String str, String str2, int i) {
        String str3;
        str = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        this(str, str3, (i & 4) != 0 ? "" : str2);
    }
}
