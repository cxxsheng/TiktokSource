package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771960w6R {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1771960w6R() {
        String str = null;
        this(0L, str, str, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1771960w6R) {
            return CheckNpe.checkEqual(((C1771960w6R) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentEditPagePerfMobParams:%s,%s,%s,%s", LIZ());
    }

    public C1771960w6R(long j, String contentType, String contentSource, String downloadType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        Intrinsics.checkNotNullParameter(downloadType, "downloadType");
        this.LIZ = j;
        this.LIZIZ = contentType;
        this.LIZJ = contentSource;
        this.LIZLLL = downloadType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1771960w6R(long j, String str, String str2, int i) {
        String str3;
        String str4 = str;
        long j2 = (i & 1) != 0 ? 0L : j;
        str4 = (i & 2) != 0 ? "" : str4;
        String str5 = (i & 4) == 0 ? str2 : "";
        if ((i & 8) != 0) {
            str3 = "auto";
        } else {
            str3 = null;
        }
        this(j2, str4, str5, str3);
    }
}
