package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lvd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562860Lvd {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C562860Lvd) {
            return CheckNpe.checkEqual(((C562860Lvd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectionCategoryItemData:%s,%s,%s", LIZ());
    }

    public C562860Lvd(int i, String name, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = i2;
    }
}
