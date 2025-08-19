package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192275103y {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C192275103y) {
            return CheckNpe.checkEqual(((C192275103y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedBookVideoRequest:%s,%s,%s,%s", LIZ());
    }

    public C192275103y(String tabId, int i, int i2, String bookId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        this.LIZ = tabId;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = bookId;
    }
}
