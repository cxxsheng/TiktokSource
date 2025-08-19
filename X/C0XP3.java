package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XP3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XP3 {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XP3) {
            return CheckNpe.checkEqual(((C0XP3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SideBarWillHotSwitchEvent:%s,%s", LIZ());
    }

    public C0XP3(int i, String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        this.LIZ = i;
        this.LIZIZ = hash;
    }
}
