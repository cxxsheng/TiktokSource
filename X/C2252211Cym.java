package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252211Cym {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2252211Cym) {
            return CheckNpe.checkEqual(((C2252211Cym) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SettingItemMobHelper$ItemDurationEvent:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2252211Cym(int i, String enterFrom, long j, String enterMethod, String barTitle, String barId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(barTitle, "barTitle");
        Intrinsics.checkNotNullParameter(barId, "barId");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = barTitle;
        this.LIZLLL = barId;
        this.LJ = j;
        this.LJFF = i;
    }
}
