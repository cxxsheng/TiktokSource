package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import kotlin.ULong;
import kotlin.UnsignedKt;

/* renamed from: X.0FBA, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FBA {
    public static final long LIZIZ;
    public static final long LIZJ;
    public static final long LIZLLL;
    public static final long LJ;
    public static final long LJFF;
    public static final long LJI;
    public static final long LJII;
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final long LIZ;

    public final int hashCode() {
        return ULong.m2052hashCodeimpl(this.LIZ);
    }

    public final String toString() {
        return LJII(this.LIZ);
    }

    static {
        new C0F0O();
        LIZIZ = C0FB9.LIZLLL(EnvExperiment.NORMAL_THREAD_COUNT_MASK);
        C0FB9.LIZLLL(4282664004L);
        C0FB9.LIZLLL(4287137928L);
        LIZJ = C0FB9.LIZLLL(4291611852L);
        LIZLLL = C0FB9.LIZLLL(4294967295L);
        LJ = C0FB9.LIZLLL(4294901760L);
        C0FB9.LIZLLL(4278255360L);
        LJFF = C0FB9.LIZLLL(4278190335L);
        C0FB9.LIZLLL(4294967040L);
        C0FB9.LIZLLL(4278255615L);
        C0FB9.LIZLLL(4294902015L);
        LJI = C0FB9.LIZIZ(0);
        LJII = C0FB9.LIZ(0.0f, 0.0f, 0.0f, 0.0f, C1I2V.LJIJ);
    }

    public /* synthetic */ C0FBA(long j) {
        this.LIZ = j;
    }

    public static final C0FBE LJ(long j) {
        float[] fArr = C1I2V.LIZ;
        long j2 = j & 63;
        ULong.m2040constructorimpl(j2);
        return C1I2V.LJIJJ[(int) j2];
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C0FBA) || j != ((C0FBA) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static final float LIZJ(long j) {
        float fUlongToDouble;
        float f;
        long j2 = 63 & j;
        ULong.m2040constructorimpl(j2);
        if (j2 == 0) {
            long j3 = j >>> 56;
            ULong.m2040constructorimpl(j3);
            long j4 = j3 & 255;
            ULong.m2040constructorimpl(j4);
            fUlongToDouble = (float) UnsignedKt.ulongToDouble(j4);
            f = 255.0f;
        } else {
            long j5 = j >>> 6;
            ULong.m2040constructorimpl(j5);
            long j6 = j5 & 1023;
            ULong.m2040constructorimpl(j6);
            fUlongToDouble = (float) UnsignedKt.ulongToDouble(j6);
            f = 1023.0f;
        }
        return fUlongToDouble / f;
    }

    public static final float LIZLLL(long j) {
        long j2 = 63 & j;
        ULong.m2040constructorimpl(j2);
        if (j2 == 0) {
            long j3 = j >>> 32;
            ULong.m2040constructorimpl(j3);
            long j4 = j3 & 255;
            ULong.m2040constructorimpl(j4);
            return ((float) UnsignedKt.ulongToDouble(j4)) / 255.0f;
        }
        long j5 = j >>> 16;
        ULong.m2040constructorimpl(j5);
        long j6 = j5 & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j6);
        return C0FBB.LIZJ((short) j6);
    }

    public static final float LJFF(long j) {
        long j2 = 63 & j;
        ULong.m2040constructorimpl(j2);
        if (j2 == 0) {
            long j3 = j >>> 40;
            ULong.m2040constructorimpl(j3);
            long j4 = j3 & 255;
            ULong.m2040constructorimpl(j4);
            return ((float) UnsignedKt.ulongToDouble(j4)) / 255.0f;
        }
        long j5 = j >>> 32;
        ULong.m2040constructorimpl(j5);
        long j6 = j5 & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j6);
        return C0FBB.LIZJ((short) j6);
    }

    public static final float LJI(long j) {
        long j2 = 63 & j;
        ULong.m2040constructorimpl(j2);
        if (j2 == 0) {
            long j3 = j >>> 48;
            ULong.m2040constructorimpl(j3);
            long j4 = j3 & 255;
            ULong.m2040constructorimpl(j4);
            return ((float) UnsignedKt.ulongToDouble(j4)) / 255.0f;
        }
        long j5 = j >>> 48;
        ULong.m2040constructorimpl(j5);
        long j6 = j5 & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j6);
        return C0FBB.LIZJ((short) j6);
    }

    public static String LJII(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Color(");
        sb.append(LJI(j));
        sb.append(", ");
        sb.append(LJFF(j));
        sb.append(", ");
        sb.append(LIZLLL(j));
        sb.append(", ");
        sb.append(LIZJ(j));
        sb.append(", ");
        sb.append(LJ(j).LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static long LIZIZ(long j, float f) {
        return C0FB9.LIZ(LJI(j), LJFF(j), LIZLLL(j), f, LJ(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long LIZ(long r6, X.C0FBE r8) {
        /*
            X.0FBE r5 = LJ(r6)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)
            if (r0 == 0) goto Lb
            return r6
        Lb:
            androidx.compose.ui.graphics.colorspace.Rgb r1 = X.C1I2V.LIZJ
            if (r5 != r1) goto L2f
            if (r8 != r1) goto L28
            X.0FBC r1 = X.C0FBD.LJ
        L13:
            float r4 = LJI(r6)
            float r3 = LJFF(r6)
            float r2 = LIZLLL(r6)
            float r0 = LIZJ(r6)
            long r0 = r1.LIZ(r4, r3, r2, r0)
            return r0
        L28:
            X.1I2T r0 = X.C1I2V.LJIJI
            if (r8 != r0) goto L38
            X.0FBD r1 = X.C0FBD.LJFF
            goto L13
        L2f:
            X.1I2T r0 = X.C1I2V.LJIJI
            if (r5 != r0) goto L38
            if (r8 != r1) goto L38
            X.0FBD r1 = X.C0FBD.LJI
            goto L13
        L38:
            if (r5 != r8) goto L42
            X.0FBC r0 = X.C0FBD.LJ
            X.0FBC r1 = new X.0FBC
            r1.<init>(r5)
            goto L13
        L42:
            long r0 = r5.LIZIZ
            long r3 = X.C0FBF.LIZ
            boolean r0 = X.C0FBF.LIZ(r0, r3)
            r2 = 0
            if (r0 == 0) goto L67
            long r0 = r8.LIZIZ
            boolean r0 = X.C0FBF.LIZ(r0, r3)
            if (r0 == 0) goto L67
            X.1I2S r1 = new X.1I2S
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            androidx.compose.ui.graphics.colorspace.Rgb r5 = (androidx.compose.ui.graphics.colorspace.Rgb) r5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r0)
            androidx.compose.ui.graphics.colorspace.Rgb r8 = (androidx.compose.ui.graphics.colorspace.Rgb) r8
            r1.<init>(r5, r8, r2)
            goto L13
        L67:
            X.0FBD r1 = new X.0FBD
            r1.<init>(r5, r8, r2)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FBA.LIZ(long, X.0FBE):long");
    }
}
