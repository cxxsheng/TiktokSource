package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16AE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16AE implements AnonymousClass1688 {
    public static final C16AE LIZLLL = new C16AE("", false, "");
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16AE) {
            return CheckNpe.checkEqual(((C16AE) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BubbleViewState:%s,%s,%s", LIZIZ());
    }

    public static C16AE LIZ(C16AE c16ae) {
        String bubbleText = c16ae.LIZ;
        boolean z = c16ae.LIZIZ;
        String awemeId = c16ae.LIZJ;
        c16ae.getClass();
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        return new C16AE(bubbleText, z, awemeId);
    }

    public C16AE(String bubbleText, boolean z, String awemeId) {
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = bubbleText;
        this.LIZIZ = z;
        this.LIZJ = awemeId;
    }
}
