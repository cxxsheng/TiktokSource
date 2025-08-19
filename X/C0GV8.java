package X;

import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GV8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GV8 {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final InteractStickerStruct LJII;
    public final AICreationRetryContext LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GV8)) {
            return false;
        }
        C0GV8 c0gv8 = (C0GV8) obj;
        return Intrinsics.areEqual(this.LIZ, c0gv8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gv8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gv8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gv8.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gv8.LJ) && this.LJFF == c0gv8.LJFF && this.LJI == c0gv8.LJI && Intrinsics.areEqual(this.LJII, c0gv8.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0gv8.LJIIIIZZ) && this.LJIIIZ == c0gv8.LJIIIZ && this.LJIIJ == c0gv8.LJIIJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        InteractStickerStruct interactStickerStruct = this.LJII;
        int iHashCode6 = (iHashCode5 + (interactStickerStruct == null ? 0 : interactStickerStruct.hashCode())) * 31;
        AICreationRetryContext aICreationRetryContext = this.LJIIIIZZ;
        return ((((iHashCode6 + (aICreationRetryContext != null ? aICreationRetryContext.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "AICreationBusinessRouteParams(effectId=" + this.LIZ + ", presetKeywords=" + this.LIZIZ + ", activityVideoType=" + this.LIZJ + ", activityExtraJson=" + this.LIZLLL + ", activityFeedJson=" + this.LJ + ", filterMultipleStyles=" + this.LJFF + ", filterNewPipelines=" + this.LJI + ", flashMobStruct=" + this.LJII + ", retryContext=" + this.LJIIIIZZ + ", previousActivityIsRecord=" + this.LJIIIZ + ", isDarkMode=" + this.LJIIJ + ')';
    }

    public C0GV8(String str, String str2, Integer num, String str3, String str4, boolean z, boolean z2, InteractStickerStruct interactStickerStruct, AICreationRetryContext aICreationRetryContext, boolean z3, boolean z4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = interactStickerStruct;
        this.LJIIIIZZ = aICreationRetryContext;
        this.LJIIIZ = z3;
        this.LJIIJ = z4;
    }
}
