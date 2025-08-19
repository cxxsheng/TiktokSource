package X;

import android.text.style.CharacterStyle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063860dgL {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final CharacterStyle LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1063860dgL) {
            return CheckNpe.checkEqual(((C1063860dgL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SpanItem:%s,%s,%s,%s", LIZ());
    }

    public C1063860dgL(int i, int i2, int i3, CharacterStyle span) {
        Intrinsics.checkNotNullParameter(span, "span");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = span;
    }
}
