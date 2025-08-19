package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lSP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362740lSP {
    public final float LIZ;
    public float LIZIZ;
    public final float LIZJ;
    public float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public String LJIIIZ;

    public C1362740lSP() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1023);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1362740lSP) {
            return CheckNpe.checkEqual(((C1362740lSP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnimationData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1362740lSP(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i) {
        String remindCountDownText;
        f = (i & 1) != 0 ? 0.0f : f;
        f2 = (i & 4) != 0 ? 0.0f : f2;
        f3 = (i & 16) != 0 ? 0.0f : f3;
        f4 = (i & 32) != 0 ? 0.0f : f4;
        f5 = (i & 64) != 0 ? 0.0f : f5;
        f6 = (i & 128) != 0 ? 0.0f : f6;
        f7 = (i & 256) != 0 ? 0.0f : f7;
        if ((i & 512) != 0) {
            remindCountDownText = "";
        } else {
            remindCountDownText = null;
        }
        Intrinsics.checkNotNullParameter(remindCountDownText, "remindCountDownText");
        this.LIZ = f;
        this.LIZIZ = 0.0f;
        this.LIZJ = f2;
        this.LIZLLL = 0.0f;
        this.LJ = f3;
        this.LJFF = f4;
        this.LJI = f5;
        this.LJII = f6;
        this.LJIIIIZZ = f7;
        this.LJIIIZ = remindCountDownText;
    }
}
