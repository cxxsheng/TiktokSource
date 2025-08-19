package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06X3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06X3 {
    public final AbstractC15948066d LIZ;
    public final String LIZIZ;
    public C06XD LIZJ;
    public String LIZLLL;
    public int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C06X3) {
            return CheckNpe.checkEqual(((C06X3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuideInfo:%s,%s", LIZ());
    }

    public C06X3(AbstractC15948066d type, String text) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = type;
        this.LIZIZ = text;
        this.LJ = -1;
    }
}
