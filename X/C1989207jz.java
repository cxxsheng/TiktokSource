package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07jz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1989207jz extends AbstractC727990SaI {
    public final Object[] LIZ() {
        return new Object[]{0, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1989207jz) {
            return CheckNpe.checkEqual(((C1989207jz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$AddSubtitleStickerFailedEvent:%s,%s", LIZ());
    }
}
