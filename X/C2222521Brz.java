package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Brz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222521Brz {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2222521Brz) {
            return CheckNpe.checkEqual(((C2222521Brz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Progress:%s,%s,%s", LIZ());
    }

    public C2222521Brz(String bookId, String contentId, int i) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        this.LIZ = bookId;
        this.LIZIZ = contentId;
        this.LIZJ = i;
    }
}
