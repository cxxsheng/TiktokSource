package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CK, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CK {
    public final List<String> LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08CK) {
            return CheckNpe.checkEqual(((C08CK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UrlData:%s,%s", LIZ());
    }

    public C08CK(List<String> urls, long j) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        this.LIZ = urls;
        this.LIZIZ = j;
    }
}
