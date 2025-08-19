package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w46, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770510w46 {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1770510w46() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1770510w46) {
            return CheckNpe.checkEqual(((C1770510w46) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentEditPagePerfMobParams:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1770510w46(int i) {
        this(0L, "", "");
    }

    public C1770510w46(long j, String contentType, String contentSource) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        this.LIZ = j;
        this.LIZIZ = contentType;
        this.LIZJ = contentSource;
    }
}
