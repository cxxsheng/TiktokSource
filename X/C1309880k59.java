package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k59, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309880k59 {
    public final InterfaceC1308480k2t LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final long LJI;
    public final float LJII;
    public final int LJIIIIZZ;
    public final Bitmap LJIIIZ;
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1309880k59)) {
            return false;
        }
        C1309880k59 c1309880k59 = (C1309880k59) obj;
        return Intrinsics.areEqual(this.LIZ, c1309880k59.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1309880k59.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1309880k59.LIZJ) && this.LIZLLL == c1309880k59.LIZLLL && this.LJ == c1309880k59.LJ && this.LJFF == c1309880k59.LJFF && this.LJI == c1309880k59.LJI && Float.compare(this.LJII, c1309880k59.LJII) == 0 && this.LJIIIIZZ == c1309880k59.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1309880k59.LJIIIZ) && this.LJIIJ == c1309880k59.LJIIJ;
    }

    public final int hashCode() {
        InterfaceC1308480k2t interfaceC1308480k2t = this.LIZ;
        int iHashCode = (interfaceC1308480k2t == null ? 0 : interfaceC1308480k2t.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        int i = this.LJ ? 1231 : 1237;
        long j = this.LJFF;
        int i2 = (((iHashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int iFloatToIntBits = (((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.LJII)) * 31) + this.LJIIIIZZ) * 31;
        Bitmap bitmap = this.LJIIIZ;
        return ((iFloatToIntBits + (bitmap != null ? bitmap.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "TeenSharedVideoState(player=" + this.LIZ + ", aweme=" + this.LIZIZ + ", sourceId=" + this.LIZJ + ", playing=" + this.LIZLLL + ", isLoading=" + this.LJ + ", playProcessDuration=" + this.LJFF + ", duration=" + this.LJI + ", process=" + this.LJII + ", photoPosition=" + this.LJIIIIZZ + ", curFrame=" + this.LJIIIZ + ", needResumeWhenBack=" + this.LJIIJ + ')';
    }

    public C1309880k59() {
        this(null, null, "", false, false, 0L, 0L, 0.0f, 0, null, true);
    }

    public static C1309880k59 LIZ(C1309880k59 c1309880k59, String str, int i) {
        InterfaceC1308480k2t interfaceC1308480k2t;
        Aweme aweme;
        boolean z;
        boolean z2;
        long j;
        float f;
        int i2;
        boolean z3;
        String sourceId = str;
        Bitmap bitmap = null;
        if ((i & 1) != 0) {
            interfaceC1308480k2t = c1309880k59.LIZ;
        } else {
            interfaceC1308480k2t = null;
        }
        if ((i & 2) != 0) {
            aweme = c1309880k59.LIZIZ;
        } else {
            aweme = null;
        }
        if ((i & 4) != 0) {
            sourceId = c1309880k59.LIZJ;
        }
        if ((i & 8) != 0) {
            z = c1309880k59.LIZLLL;
        } else {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = c1309880k59.LJ;
        } else {
            z2 = false;
        }
        long j2 = 0;
        if ((i & 32) != 0) {
            j = c1309880k59.LJFF;
        } else {
            j = 0;
        }
        if ((i & 64) != 0) {
            j2 = c1309880k59.LJI;
        }
        if ((i & 128) != 0) {
            f = c1309880k59.LJII;
        } else {
            f = 0.0f;
        }
        if ((i & 256) != 0) {
            i2 = c1309880k59.LJIIIIZZ;
        } else {
            i2 = 0;
        }
        if ((i & 512) != 0) {
            bitmap = c1309880k59.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            z3 = c1309880k59.LJIIJ;
        } else {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        return new C1309880k59(interfaceC1308480k2t, aweme, sourceId, z, z2, j, j2, f, i2, bitmap, z3);
    }

    public C1309880k59(InterfaceC1308480k2t interfaceC1308480k2t, Aweme aweme, String sourceId, boolean z, boolean z2, long j, long j2, float f, int i, Bitmap bitmap, boolean z3) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        this.LIZ = interfaceC1308480k2t;
        this.LIZIZ = aweme;
        this.LIZJ = sourceId;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = f;
        this.LJIIIIZZ = i;
        this.LJIIIZ = bitmap;
        this.LJIIJ = z3;
    }
}
