package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bsc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222911Bsc {
    public final C2222501Brx LIZ;
    public final C2222511Bry LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2222911Bsc) {
            return CheckNpe.checkEqual(((C2222911Bsc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComposedPageInfo:%s,%s,%s,%s", LIZ());
    }

    public C2222911Bsc(C2222501Brx composedChapter, C2222511Bry composedPage, int i, int i2) {
        Intrinsics.checkNotNullParameter(composedChapter, "composedChapter");
        Intrinsics.checkNotNullParameter(composedPage, "composedPage");
        this.LIZ = composedChapter;
        this.LIZIZ = composedPage;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
