package X;

import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422030GZy {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final InteractStickerStruct LJIIIIZZ;
    public final AICreationStickerInfo LJIIIZ;
    public final Map<String, Object> LJIIJ;

    public C422030GZy() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C422030GZy)) {
            return false;
        }
        C422030GZy c422030GZy = (C422030GZy) obj;
        return Intrinsics.areEqual(this.LIZ, c422030GZy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c422030GZy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c422030GZy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c422030GZy.LIZLLL) && Intrinsics.areEqual(this.LJ, c422030GZy.LJ) && Intrinsics.areEqual(this.LJFF, c422030GZy.LJFF) && Intrinsics.areEqual(this.LJI, c422030GZy.LJI) && Intrinsics.areEqual(this.LJII, c422030GZy.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c422030GZy.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c422030GZy.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c422030GZy.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (interactStickerStruct == null ? 0 : interactStickerStruct.hashCode())) * 31;
        AICreationStickerInfo aICreationStickerInfo = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (aICreationStickerInfo == null ? 0 : aICreationStickerInfo.hashCode())) * 31;
        Map<String, Object> map = this.LJIIJ;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "AIGCEffectAlbumActivityJumperBizData(enterFrom=" + this.LIZ + ", shootWay=" + this.LIZIZ + ", shootEnterFrom=" + this.LIZJ + ", activityVideoType=" + this.LIZLLL + ", activityMobJson=" + this.LJ + ", activityExtraJson=" + this.LJFF + ", activityFeedJson=" + this.LJI + ", shootMode=" + this.LJII + ", flashMobStruct=" + this.LJIIIIZZ + ", aiCreationStickerInfo=" + this.LJIIIZ + ", featuresParams=" + this.LJIIJ + ')';
    }

    public C422030GZy(String enterFrom, String shootWay, String str, String str2, String str3, String str4, String str5, Integer num, InteractStickerStruct interactStickerStruct, int i) {
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        str4 = (i & 32) != 0 ? null : str4;
        str5 = (i & 64) != 0 ? null : str5;
        num = (i & 128) != 0 ? null : num;
        interactStickerStruct = (i & 256) != 0 ? null : interactStickerStruct;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.LIZ = enterFrom;
        this.LIZIZ = shootWay;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = num;
        this.LJIIIIZZ = interactStickerStruct;
        this.LJIIIZ = null;
        this.LJIIJ = null;
    }
}
