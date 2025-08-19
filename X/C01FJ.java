package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FJ {
    public final Object[] LIZ() {
        return new Object[]{false, false, false};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FJ) {
            return CheckNpe.checkEqual(((C01FJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HashtagStickerCheckStructData:%s,%s,%s", LIZ());
    }
}
