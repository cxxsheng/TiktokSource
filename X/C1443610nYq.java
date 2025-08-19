package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443610nYq {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1443610nYq) {
            return CheckNpe.checkEqual(((C1443610nYq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewInteractModeChooserWidget$Tab:%s,%s,%s", LIZ());
    }

    public C1443610nYq(String text, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
