package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGJ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RGJ extends AbstractC729920SdP {
    public final String LJ;
    public final long LJFF;
    public long LJI;
    public final float LJII;
    public final boolean LJIIIIZZ;

    public final Object[] LJ() {
        return new Object[]{this.LJ, Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Float.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0RGJ) {
            return CheckNpe.checkEqual(((C0RGJ) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PGCMusicMetadata:%s,%s,%s,%s,%s", LJ());
    }

    @Override // X.AbstractC729920SdP
    public final long LIZ() {
        return this.LJI;
    }

    @Override // X.AbstractC729920SdP
    public final long LIZIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC729920SdP
    public final float LIZJ() {
        return this.LJII;
    }

    @Override // X.AbstractC729920SdP
    public final boolean LIZLLL() {
        return this.LJIIIIZZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RGJ(float f, long j, long j2, String musicId, boolean z) {
        super(j, j2, f, z);
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        this.LJ = musicId;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = f;
        this.LJIIIIZZ = z;
    }
}
