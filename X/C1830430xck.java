package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830430xck {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1830430xck) {
            return CheckNpe.checkEqual(((C1830430xck) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorAsrManager$KwsResult:%s,%s", LIZ());
    }

    public C1830430xck(String keyword, long j) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = keyword;
        this.LIZIZ = j;
    }
}
