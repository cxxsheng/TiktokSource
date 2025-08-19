package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.02xX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C799202xX {
    public final int LIZ;
    public final List<String> LIZIZ = new ArrayList();

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C799202xX) {
            return CheckNpe.checkEqual(((C799202xX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerTextBean:%s", LIZ());
    }

    public C799202xX(int i) {
        this.LIZ = i;
    }
}
