package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QZP, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QZP implements C0QSP {
    public final String LIZ;
    public boolean LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public boolean LJFF;
    public final PixelRequireMaterial LJI;
    public C1879380yth LJII;

    public final Object[] LJI() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Boolean.valueOf(this.LJFF), this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QZP) {
            return CheckNpe.checkEqual(((C0QZP) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericTemplateEditData:%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    @Override // X.C0QSP
    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0QSP
    public final C1879380yth LIZJ() {
        return this.LJII;
    }

    @Override // X.C0QSP
    public final PixelRequireMaterial LJ() {
        return this.LJI;
    }

    @Override // X.C0QSP
    public final long getDuration() {
        return this.LIZJ;
    }

    @Override // X.C0QSP
    public final long getEndTime() {
        return this.LJ;
    }

    @Override // X.C0QSP
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.C0QSP
    public final boolean getPlayState() {
        return this.LJFF;
    }

    @Override // X.C0QSP
    public final long getStartTime() {
        return this.LIZLLL;
    }

    @Override // X.C0QSP
    public final String getCover() {
        return this.LJII.LIZJ;
    }

    @Override // X.C0QSP
    public final void LIZ(boolean z) {
        this.LIZIZ = z;
    }

    @Override // X.C0QSP
    public final void LJFF(boolean z) {
        this.LJFF = z;
    }

    @Override // X.C0QSP
    public final void LIZLLL(C1879380yth c1879380yth) {
        Intrinsics.checkNotNullParameter(c1879380yth, "<set-?>");
        this.LJII = c1879380yth;
    }

    public /* synthetic */ C0QZP(String str, boolean z, long j, long j2, long j3, PixelRequireMaterial pixelRequireMaterial, C1879380yth c1879380yth) {
        this(str, z, j, j2, j3, false, pixelRequireMaterial, c1879380yth);
    }

    public C0QZP(String id, boolean z, long j, long j2, long j3, boolean z2, PixelRequireMaterial requireInfo, C1879380yth materialInfo) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(requireInfo, "requireInfo");
        Intrinsics.checkNotNullParameter(materialInfo, "materialInfo");
        this.LIZ = id;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = z2;
        this.LJI = requireInfo;
        this.LJII = materialInfo;
    }
}
