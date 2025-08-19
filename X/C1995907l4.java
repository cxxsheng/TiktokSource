package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07l4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1995907l4 extends AbstractC727990SaI {
    public final Object[] LIZ() {
        return new Object[]{null, null, Boolean.FALSE};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1995907l4) {
            return CheckNpe.checkEqual(((C1995907l4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$CustomStickerEvent:%s,%s,%s", LIZ());
    }
}
