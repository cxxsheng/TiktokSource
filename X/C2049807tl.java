package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2049807tl {
    public final Pair<Integer, Integer> LIZ;
    public final String LIZIZ;
    public Pair<Float, Float> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2049807tl) {
            return CheckNpe.checkEqual(((C2049807tl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentImageInfo:%s,%s", LIZ());
    }

    public C2049807tl(String path, Pair bmpSize) {
        Intrinsics.checkNotNullParameter(bmpSize, "bmpSize");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = bmpSize;
        this.LIZIZ = path;
        Float fValueOf = Float.valueOf(0.0f);
        this.LIZJ = new Pair<>(fValueOf, fValueOf);
    }
}
