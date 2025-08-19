package X;

import com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GlD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429000GlD {
    public final InfiniSaveLocalType LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C429000GlD) {
            return CheckNpe.checkEqual(((C429000GlD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftBoxSaveLocalViewModel$SaveLocalParams:%s,%s", LIZ());
    }

    public C429000GlD(InfiniSaveLocalType type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = z;
    }
}
