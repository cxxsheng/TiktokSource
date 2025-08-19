package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758850vlI {
    public final String LIZ;
    public final int LIZIZ;

    public C1758850vlI() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758850vlI) {
            return CheckNpe.checkEqual(((C1758850vlI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnounceConsultUiState:%s,%s", LIZ());
    }

    public /* synthetic */ C1758850vlI(int i) {
        this("", 8);
    }

    public C1758850vlI(String announceQuestionSchema, int i) {
        Intrinsics.checkNotNullParameter(announceQuestionSchema, "announceQuestionSchema");
        this.LIZ = announceQuestionSchema;
        this.LIZIZ = i;
    }
}
