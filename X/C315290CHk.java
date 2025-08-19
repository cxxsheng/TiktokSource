package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315290CHk {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C315290CHk) {
            return CheckNpe.checkEqual(((C315290CHk) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RtcLocalUserInfo:%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C315290CHk LIZ(C315290CHk c315290CHk) {
        String interactId = c315290CHk.LIZ;
        int i = c315290CHk.LIZIZ;
        int i2 = c315290CHk.LIZJ;
        int i3 = c315290CHk.LIZLLL;
        int i4 = c315290CHk.LJ;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        return new C315290CHk(interactId, i, i2, i3, i4);
    }

    public C315290CHk(String interactId, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.LIZ = interactId;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
