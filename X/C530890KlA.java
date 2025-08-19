package X;

import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentMotivateStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530890KlA {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final JSONObject LJI;
    public final List<ECCommentMotivateStruct> LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C530890KlA)) {
            return false;
        }
        C530890KlA c530890KlA = (C530890KlA) obj;
        return this.LIZ == c530890KlA.LIZ && this.LIZIZ == c530890KlA.LIZIZ && this.LIZJ == c530890KlA.LIZJ && this.LIZLLL == c530890KlA.LIZLLL && this.LJ == c530890KlA.LJ && this.LJFF == c530890KlA.LJFF && Intrinsics.areEqual(this.LJI, c530890KlA.LJI) && Intrinsics.areEqual(this.LJII, c530890KlA.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c530890KlA.LJIIIIZZ) && this.LJIIIZ == c530890KlA.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c530890KlA.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31;
        List<ECCommentMotivateStruct> list = this.LJII;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ) * 31;
        String str = this.LJIIJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "NewCameraConfig(enablePic=" + this.LIZ + ", enableVideo=" + this.LIZIZ + ", maxCnt=" + this.LIZJ + ", maxVideoCnt=" + this.LIZLLL + ", cameraEffectOpen=" + this.LJ + ", isPublishPage=" + this.LJFF + ", params=" + this.LJI + ", motivateStructs=" + this.LJII + ", landingType=" + this.LJIIIIZZ + ", newCameraExpValue=" + this.LJIIIZ + ", hintInfo=" + this.LJIIJ + ')';
    }

    public C530890KlA(boolean z, int i, int i2, boolean z2, boolean z3, JSONObject params, List list, String landingType, int i3, String str) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(landingType, "landingType");
        this.LIZ = true;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = params;
        this.LJII = list;
        this.LJIIIIZZ = landingType;
        this.LJIIIZ = i3;
        this.LJIIJ = str;
    }
}
