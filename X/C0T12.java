package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0T12, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T12 {
    public final String LIZ = "coverpic";
    public final String LIZIZ = "covertext";
    public final int LIZJ = 100;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T12) {
            return CheckNpe.checkEqual(((C0T12) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditEffectTextStickerConfig:%s,%s,%s", LIZ());
    }
}
