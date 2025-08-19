package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Am0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193331Am0 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final boolean LJ;
    public final IPlayable LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2193331Am0) {
            return CheckNpe.checkEqual(((C2193331Am0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectViewData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2193331Am0(boolean z, boolean z2, int i, float f, boolean z3, IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = f;
        this.LJ = z3;
        this.LJFF = playable;
    }
}
