package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0a56, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925450a56 {
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final int LIZLLL;
    public final JSONObject LJ;
    public final Long LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public final String LJIILIIL;
    public final List<Word> LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final Integer LJIIZILJ;
    public final int LJIJ;
    public final SuggestWordResponse LJIJI;

    public C925450a56() {
        this(null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 1048575);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C925450a56)) {
            return false;
        }
        C925450a56 c925450a56 = (C925450a56) obj;
        return Intrinsics.areEqual(this.LIZ, c925450a56.LIZ) && Intrinsics.areEqual(this.LIZIZ, c925450a56.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c925450a56.LIZJ) && this.LIZLLL == c925450a56.LIZLLL && Intrinsics.areEqual(this.LJ, c925450a56.LJ) && Intrinsics.areEqual(this.LJFF, c925450a56.LJFF) && Intrinsics.areEqual(this.LJI, c925450a56.LJI) && Intrinsics.areEqual(this.LJII, c925450a56.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c925450a56.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c925450a56.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c925450a56.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c925450a56.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c925450a56.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c925450a56.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c925450a56.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c925450a56.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c925450a56.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c925450a56.LJIIZILJ) && this.LJIJ == c925450a56.LJIJ && Intrinsics.areEqual(this.LJIJI, c925450a56.LJIJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + this.LIZLLL) * 31;
        JSONObject jSONObject = this.LJ;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<Word> list = this.LJIILJJIL;
        int iHashCode14 = (((iHashCode13 + (list == null ? 0 : list.hashCode())) * 31) + this.LJIILL.hashCode()) * 31;
        String str11 = this.LJIILLIIL;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num = this.LJIIZILJ;
        int iHashCode16 = (((iHashCode15 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIJ) * 31;
        SuggestWordResponse suggestWordResponse = this.LJIJI;
        return iHashCode16 + (suggestWordResponse != null ? suggestWordResponse.hashCode() : 0);
    }

    public final String toString() {
        return "SearchWordExtraInfo(word=" + this.LIZ + ", wordId=" + this.LIZIZ + ", validTs=" + this.LIZJ + ", enterInnerChannel=" + this.LIZLLL + ", mobParams=" + this.LJ + ", roomId=" + this.LJFF + ", reason=" + this.LJI + ", logId=" + this.LJII + ", pitayaUploadInfo=" + this.LJIIIIZZ + ", qrecForSearch=" + this.LJIIIZ + ", tagIconUrl=" + this.LJIIJ + ", tailText=" + this.LJIIJJI + ", tailTextColor=" + this.LJIIL + ", recommendReason=" + this.LJIILIIL + ", wordsList=" + this.LJIILJJIL + ", wordsListStyle=" + this.LJIILL + ", awemeReqId=" + this.LJIILLIIL + ", feedPosition=" + this.LJIIZILJ + ", showCount=" + this.LJIJ + ", suggestWordResponse=" + this.LJIJI + ')';
    }

    public final boolean LIZIZ() {
        int size;
        List<Word> list = this.LJIILJJIL;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (this.LJIILL.equals(ProfileManager.VERSION) && size >= 1) {
            return true;
        }
        if (this.LJIILL.equals("2") && size >= 2) {
            return true;
        }
        if (!this.LJIILL.equals("4") || size < 4) {
            return false;
        }
        return true;
    }

    public final boolean LIZ() {
        boolean z;
        String str = this.LIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", "word isNullOrEmpty");
            return false;
        }
        Long l = this.LIZJ;
        if (l != null && l.longValue() >= 0) {
            Long l2 = this.LIZJ;
            if ((l2 != null && l2.longValue() == 0) || System.currentTimeMillis() / 1000 <= this.LIZJ.longValue()) {
                return true;
            }
            return false;
        }
        C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", "validTs is invalid");
        return false;
    }

    public C925450a56(String str, String str2, Long l, int i, JSONObject jSONObject, Long l2, String str3, String str4, String str5, String str6, String str7, List list, String str8, String str9, Integer num, SuggestWordResponse suggestWordResponse, int i2) {
        Long l3 = l2;
        JSONObject jSONObject2 = jSONObject;
        int i3 = i;
        Long l4 = l;
        String str10 = str2;
        String str11 = str7;
        String str12 = str6;
        String str13 = str5;
        String str14 = str4;
        String str15 = str3;
        SuggestWordResponse suggestWordResponse2 = suggestWordResponse;
        Integer num2 = num;
        String str16 = str9;
        List list2 = list;
        String str17 = (i2 & 1) != 0 ? "" : str;
        str10 = (i2 & 2) != 0 ? "" : str10;
        l4 = (i2 & 4) != 0 ? 0L : l4;
        i3 = (i2 & 8) != 0 ? 0 : i3;
        jSONObject2 = (i2 & 16) != 0 ? null : jSONObject2;
        l3 = (i2 & 32) != 0 ? 0L : l3;
        str15 = (i2 & 64) != 0 ? "" : str15;
        str14 = (i2 & 128) != 0 ? "" : str14;
        str13 = (i2 & 256) != 0 ? "" : str13;
        str12 = (i2 & 512) != 0 ? "" : str12;
        str11 = (i2 & 8192) != 0 ? null : str11;
        list2 = (i2 & 16384) != 0 ? null : list2;
        String wordsListStyle = (32768 & i2) == 0 ? str8 : "";
        str16 = (65536 & i2) != 0 ? null : str16;
        num2 = (131072 & i2) != 0 ? null : num2;
        suggestWordResponse2 = (i2 & 524288) != 0 ? null : suggestWordResponse2;
        Intrinsics.checkNotNullParameter(wordsListStyle, "wordsListStyle");
        this.LIZ = str17;
        this.LIZIZ = str10;
        this.LIZJ = l4;
        this.LIZLLL = i3;
        this.LJ = jSONObject2;
        this.LJFF = l3;
        this.LJI = str15;
        this.LJII = str14;
        this.LJIIIIZZ = str13;
        this.LJIIIZ = str12;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = str11;
        this.LJIILJJIL = list2;
        this.LJIILL = wordsListStyle;
        this.LJIILLIIL = str16;
        this.LJIIZILJ = num2;
        this.LJIJ = 0;
        this.LJIJI = suggestWordResponse2;
    }
}
