package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dQC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053850dQC {
    public final C1047690dGG LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1053850dQC) {
            return CheckNpe.checkEqual(((C1053850dQC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentHiddenParam:%s,%s", LIZ());
    }

    public C1053850dQC(C1047690dGG cmtContext, boolean z) {
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.LIZ = cmtContext;
        this.LIZIZ = z;
    }
}
