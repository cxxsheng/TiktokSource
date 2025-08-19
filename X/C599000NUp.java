package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0NUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599000NUp {
    public final int LIZ = 0;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C599000NUp) {
            return CheckNpe.checkEqual(((C599000NUp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECStoreBubblePrompt$BubbleParams:%s,%s", LIZ());
    }

    public C599000NUp(int i) {
        this.LIZIZ = i;
    }
}
