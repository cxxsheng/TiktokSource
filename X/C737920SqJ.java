package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737920SqJ {
    public final long LIZ;
    public final AbstractC734420Skf LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C737920SqJ) {
            return CheckNpe.checkEqual(((C737920SqJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowTextStickerParams:%s,%s", LIZ());
    }

    public C737920SqJ(long j, AbstractC734420Skf from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = j;
        this.LIZIZ = from;
    }
}
