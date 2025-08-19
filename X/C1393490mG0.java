package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mG0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393490mG0 {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final String LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1393490mG0) {
            return CheckNpe.checkEqual(((C1393490mG0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocalBeauty:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1393490mG0(int i, String effectId, String resourceId, String name, String unzipPath, int i2, String tag) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(unzipPath, "unzipPath");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = i;
        this.LIZIZ = effectId;
        this.LIZJ = resourceId;
        this.LIZLLL = name;
        this.LJ = unzipPath;
        this.LJFF = 0;
        this.LJI = i2;
        this.LJII = 100;
        this.LJIIIIZZ = tag;
    }
}
