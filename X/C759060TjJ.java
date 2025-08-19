package X;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759060TjJ {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;
    public final List<TextExtraStruct> LJII;
    public final List<AVChallenge> LJIIIIZZ;
    public final List<AVChallenge> LJIIIZ;
    public final List<User> LJIIJ;
    public final List<C739410Ssi> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C759060TjJ)) {
            return false;
        }
        C759060TjJ c759060TjJ = (C759060TjJ) obj;
        return Intrinsics.areEqual(this.LIZ, c759060TjJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c759060TjJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c759060TjJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c759060TjJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c759060TjJ.LJ) && this.LJFF == c759060TjJ.LJFF && Intrinsics.areEqual(this.LJI, c759060TjJ.LJI) && Intrinsics.areEqual(this.LJII, c759060TjJ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c759060TjJ.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c759060TjJ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c759060TjJ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c759060TjJ.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str5 = this.LJI;
        return ((((((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode();
    }

    public final String toString() {
        return "InitEditorData(creationId=" + this.LIZ + ", videoType=" + this.LIZIZ + ", title=" + this.LIZJ + ", content=" + this.LIZLLL + ", contentHint=" + this.LJ + ", disableDeleteChain=" + this.LJFF + ", fixChain=" + this.LJI + ", textExtras=" + this.LJII + ", defaultChallenges=" + this.LJIIIIZZ + ", atUserChallenges=" + this.LJIIIZ + ", normalAtUsers=" + this.LJIIJ + ", stickerAtUsers=" + this.LJIIJJI + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C759060TjJ(String str, Integer num, String str2, String str3, String str4, boolean z, String str5, List<? extends TextExtraStruct> textExtras, List<? extends AVChallenge> defaultChallenges, List<? extends AVChallenge> atUserChallenges, List<? extends User> normalAtUsers, List<C739410Ssi> stickerAtUsers) {
        Intrinsics.checkNotNullParameter(textExtras, "textExtras");
        Intrinsics.checkNotNullParameter(defaultChallenges, "defaultChallenges");
        Intrinsics.checkNotNullParameter(atUserChallenges, "atUserChallenges");
        Intrinsics.checkNotNullParameter(normalAtUsers, "normalAtUsers");
        Intrinsics.checkNotNullParameter(stickerAtUsers, "stickerAtUsers");
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = z;
        this.LJI = str5;
        this.LJII = textExtras;
        this.LJIIIIZZ = defaultChallenges;
        this.LJIIIZ = atUserChallenges;
        this.LJIIJ = normalAtUsers;
        this.LJIIJJI = stickerAtUsers;
    }
}
