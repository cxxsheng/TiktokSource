package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Bbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295660Bbd {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C295660Bbd) {
            return CheckNpe.checkEqual(((C295660Bbd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TalkRoomSearchFootViewBinder$FootViewBinderData:%s", LIZ());
    }

    public C295660Bbd(int i) {
        this.LIZ = i;
    }
}
