package X;

import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GOH {
    public final int LIZ;
    public final List<List<String>> LIZIZ;
    public final List<List<String>> LIZJ;
    public final List<List<String>> LIZLLL;
    public final int LJ;
    public final AiProfileModelResponse LJFF;
    public final AiPortraitModelListResponse LJI;
    public final List<C421110GWk> LJII;
    public final C0GQU LJIIIIZZ;
    public final AigcRefImageResource LJIIIZ;
    public final AigcRefImageResource LJIIJ;
    public final String LJIIJJI;
    public final Integer LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GOH)) {
            return false;
        }
        C0GOH c0goh = (C0GOH) obj;
        return this.LIZ == c0goh.LIZ && Intrinsics.areEqual(this.LIZIZ, c0goh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0goh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0goh.LIZLLL) && this.LJ == c0goh.LJ && Intrinsics.areEqual(this.LJFF, c0goh.LJFF) && Intrinsics.areEqual(this.LJI, c0goh.LJI) && Intrinsics.areEqual(this.LJII, c0goh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0goh.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0goh.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0goh.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0goh.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0goh.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        AiProfileModelResponse aiProfileModelResponse = this.LJFF;
        int iHashCode2 = (iHashCode + (aiProfileModelResponse == null ? 0 : aiProfileModelResponse.hashCode())) * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.LJI;
        int iHashCode3 = (((((iHashCode2 + (aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode())) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        AigcRefImageResource aigcRefImageResource = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (aigcRefImageResource == null ? 0 : aigcRefImageResource.hashCode())) * 31;
        AigcRefImageResource aigcRefImageResource2 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (aigcRefImageResource2 == null ? 0 : aigcRefImageResource2.hashCode())) * 31;
        String str = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJIIL;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "AICreationLoraCustomPanelStates(topMargin=" + this.LIZ + ", allRecommendKeywords=" + this.LIZIZ + ", allRecommendKeywordsMale=" + this.LIZJ + ", allRecommendKeywordsFemale=" + this.LIZLLL + ", currentKeywordsPage=" + this.LJ + ", loraModel=" + this.LJFF + ", multiPortraitModelList=" + this.LJI + ", presetKeywords=" + this.LJII + ", mob=" + this.LJIIIIZZ + ", selectedRefImage=" + this.LJIIIZ + ", presetRefImage=" + this.LJIIJ + ", loraGenerateResourceType=" + this.LJIIJJI + ", currentPortraitGender=" + this.LJIIL + ')';
    }

    public static C0GOH LIZ(C0GOH c0goh, List list, List list2, List list3, int i, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRefImageResource aigcRefImageResource, Integer num, int i2) {
        int i3;
        List<C421110GWk> presetKeywords;
        C0GQU mob;
        AigcRefImageResource aigcRefImageResource2;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        Integer num2 = num;
        AiProfileModelResponse aiProfileModelResponse2 = aiProfileModelResponse;
        int i4 = i;
        List allRecommendKeywordsFemale = list3;
        AigcRefImageResource aigcRefImageResource3 = aigcRefImageResource;
        List allRecommendKeywordsMale = list2;
        List allRecommendKeywords = list;
        if ((i2 & 1) != 0) {
            i3 = c0goh.LIZ;
        } else {
            i3 = 0;
        }
        if ((i2 & 2) != 0) {
            allRecommendKeywords = c0goh.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            allRecommendKeywordsMale = c0goh.LIZJ;
        }
        if ((i2 & 8) != 0) {
            allRecommendKeywordsFemale = c0goh.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            i4 = c0goh.LJ;
        }
        if ((i2 & 32) != 0) {
            aiProfileModelResponse2 = c0goh.LJFF;
        }
        if ((i2 & 64) != 0) {
            aiPortraitModelListResponse2 = c0goh.LJI;
        }
        String str = null;
        if ((i2 & 128) != 0) {
            presetKeywords = c0goh.LJII;
        } else {
            presetKeywords = null;
        }
        if ((i2 & 256) != 0) {
            mob = c0goh.LJIIIIZZ;
        } else {
            mob = null;
        }
        if ((i2 & 512) != 0) {
            aigcRefImageResource3 = c0goh.LJIIIZ;
        }
        if ((i2 & 1024) != 0) {
            aigcRefImageResource2 = c0goh.LJIIJ;
        } else {
            aigcRefImageResource2 = null;
        }
        if ((i2 & 2048) != 0) {
            str = c0goh.LJIIJJI;
        }
        if ((i2 & 4096) != 0) {
            num2 = c0goh.LJIIL;
        }
        c0goh.getClass();
        Intrinsics.checkNotNullParameter(allRecommendKeywords, "allRecommendKeywords");
        Intrinsics.checkNotNullParameter(allRecommendKeywordsMale, "allRecommendKeywordsMale");
        Intrinsics.checkNotNullParameter(allRecommendKeywordsFemale, "allRecommendKeywordsFemale");
        Intrinsics.checkNotNullParameter(presetKeywords, "presetKeywords");
        Intrinsics.checkNotNullParameter(mob, "mob");
        return new C0GOH(i3, allRecommendKeywords, allRecommendKeywordsMale, allRecommendKeywordsFemale, i4, aiProfileModelResponse2, aiPortraitModelListResponse2, presetKeywords, mob, aigcRefImageResource3, aigcRefImageResource2, str, num2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GOH(int i, List<? extends List<String>> allRecommendKeywords, List<? extends List<String>> allRecommendKeywordsMale, List<? extends List<String>> allRecommendKeywordsFemale, int i2, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, List<C421110GWk> presetKeywords, C0GQU mob, AigcRefImageResource aigcRefImageResource, AigcRefImageResource aigcRefImageResource2, String str, Integer num) {
        Intrinsics.checkNotNullParameter(allRecommendKeywords, "allRecommendKeywords");
        Intrinsics.checkNotNullParameter(allRecommendKeywordsMale, "allRecommendKeywordsMale");
        Intrinsics.checkNotNullParameter(allRecommendKeywordsFemale, "allRecommendKeywordsFemale");
        Intrinsics.checkNotNullParameter(presetKeywords, "presetKeywords");
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.LIZ = i;
        this.LIZIZ = allRecommendKeywords;
        this.LIZJ = allRecommendKeywordsMale;
        this.LIZLLL = allRecommendKeywordsFemale;
        this.LJ = i2;
        this.LJFF = aiProfileModelResponse;
        this.LJI = aiPortraitModelListResponse;
        this.LJII = presetKeywords;
        this.LJIIIIZZ = mob;
        this.LJIIIZ = aigcRefImageResource;
        this.LJIIJ = aigcRefImageResource2;
        this.LJIIJJI = str;
        this.LJIIL = num;
    }
}
