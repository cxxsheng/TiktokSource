package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.LightInteractiveReplyParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734970v8m {
    public String LIZ;
    public String LIZIZ;
    public Map<String, String> LIZJ;
    public Map<String, String> LIZLLL;
    public String LJ;
    public final boolean LJFF;
    public boolean LJI;
    public final LightInteractiveReplyParams LJII;
    public final Object LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final int LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;

    public C1734970v8m() {
        this(null, null, null, null, null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048575);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1734970v8m)) {
            return false;
        }
        C1734970v8m c1734970v8m = (C1734970v8m) obj;
        return Intrinsics.areEqual(this.LIZ, c1734970v8m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1734970v8m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1734970v8m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1734970v8m.LIZLLL) && Intrinsics.areEqual(this.LJ, c1734970v8m.LJ) && this.LJFF == c1734970v8m.LJFF && this.LJI == c1734970v8m.LJI && Intrinsics.areEqual(this.LJII, c1734970v8m.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1734970v8m.LJIIIIZZ) && this.LJIIIZ == c1734970v8m.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1734970v8m.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1734970v8m.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1734970v8m.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1734970v8m.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1734970v8m.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1734970v8m.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1734970v8m.LJIILLIIL) && this.LJIIZILJ == c1734970v8m.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c1734970v8m.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1734970v8m.LJIJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        LightInteractiveReplyParams lightInteractiveReplyParams = this.LJII;
        int iHashCode6 = (iHashCode5 + (lightInteractiveReplyParams == null ? 0 : lightInteractiveReplyParams.hashCode())) * 31;
        Object obj = this.LJIIIIZZ;
        int iHashCode7 = (((iHashCode6 + (obj == null ? 0 : obj.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        String str4 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIILJJIL;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILL;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILLIIL;
        int iHashCode14 = (((iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.LJIIZILJ) * 31;
        String str11 = this.LJIJ;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIJI;
        return iHashCode15 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        return "Ext(enterMethod=" + this.LIZ + ", enterFrom=" + this.LIZIZ + ", extSendParams=" + this.LIZJ + ", extSendResponseParams=" + this.LIZLLL + ", scene=" + this.LJ + ", showQuickReplyInnerPush=" + this.LJFF + ", autoEnterFrom=" + this.LJI + ", replyParams=" + this.LJII + ", refInfo=" + this.LJIIIIZZ + ", showTopDesc=" + this.LJIIIZ + ", senderTopTitle=" + this.LJIIJ + ", receiveTopTitle=" + this.LJIIJJI + ", matchUid=" + this.LJIIL + ", receiveTitleMatch=" + this.LJIILIIL + ", senderTopTitleV3=" + this.LJIILJJIL + ", receiveTopTitleV3=" + this.LJIILL + ", replaceNickUserId=" + this.LJIILLIIL + ", sceneType=" + this.LJIIZILJ + ", emojiEnterMethod=" + this.LJIJ + ", forceEmojiMsgType=" + this.LJIJI + ')';
    }

    public final void LIZ(Aweme aweme) {
        Map<String, String> linkedHashMap;
        if (aweme == null) {
            return;
        }
        Map<String, String> map = this.LIZLLL;
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        String aid = aweme.getAid();
        if (aid != null) {
            linkedHashMap.put("aweme_id", aid);
        }
        linkedHashMap.put("video_relation_tag", String.valueOf(C1848090y5E.LIZIZ(aweme)));
        this.LIZLLL = linkedHashMap;
    }

    public /* synthetic */ C1734970v8m(String str, String str2, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (LightInteractiveReplyParams) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1734970v8m(String str, String str2, LightInteractiveReplyParams lightInteractiveReplyParams) {
        Map<String, String> extraMob;
        Map<String, String> extraMob2 = null;
        if (lightInteractiveReplyParams != null) {
            extraMob = lightInteractiveReplyParams.getExtraMob();
            extraMob2 = lightInteractiveReplyParams.getExtraMob();
        } else {
            extraMob = null;
        }
        this(str, str2, extraMob, extraMob2, "other", true, true, lightInteractiveReplyParams, null, false, null, null, null, null, null, null, null, 0, null, null, 1048064);
    }

    public C1734970v8m(String str, String str2, Map map, Map map2, String str3, boolean z, boolean z2, LightInteractiveReplyParams lightInteractiveReplyParams, Object obj, boolean z3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, String str11, String str12, int i2) {
        String str13 = str3;
        Map map3 = map2;
        Map map4 = map;
        String str14 = str2;
        String str15 = str6;
        String str16 = str5;
        boolean z4 = z3;
        Object obj2 = obj;
        LightInteractiveReplyParams lightInteractiveReplyParams2 = lightInteractiveReplyParams;
        String str17 = str4;
        boolean z5 = z;
        String str18 = str12;
        String str19 = str11;
        int i3 = i;
        String str20 = str10;
        String str21 = str7;
        String str22 = str9;
        String str23 = str8;
        String str24 = (i2 & 1) != 0 ? null : str;
        str14 = (i2 & 2) != 0 ? null : str14;
        map4 = (i2 & 4) != 0 ? null : map4;
        map3 = (i2 & 8) != 0 ? null : map3;
        str13 = (i2 & 16) != 0 ? "other" : str13;
        z5 = (i2 & 32) != 0 ? true : z5;
        boolean z6 = (i2 & 64) == 0 ? z2 : true;
        lightInteractiveReplyParams2 = (i2 & 128) != 0 ? null : lightInteractiveReplyParams2;
        obj2 = (i2 & 256) != 0 ? null : obj2;
        z4 = (i2 & 512) != 0 ? false : z4;
        str17 = (i2 & 1024) != 0 ? null : str17;
        str16 = (i2 & 2048) != 0 ? null : str16;
        str15 = (i2 & 4096) != 0 ? null : str15;
        str21 = (i2 & 8192) != 0 ? null : str21;
        str23 = (i2 & 16384) != 0 ? null : str23;
        str22 = (32768 & i2) != 0 ? null : str22;
        str20 = (65536 & i2) != 0 ? null : str20;
        i3 = (131072 & i2) != 0 ? 0 : i3;
        str19 = (262144 & i2) != 0 ? null : str19;
        str18 = (i2 & 524288) != 0 ? null : str18;
        this.LIZ = str24;
        this.LIZIZ = str14;
        this.LIZJ = map4;
        this.LIZLLL = map3;
        this.LJ = str13;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = lightInteractiveReplyParams2;
        this.LJIIIIZZ = obj2;
        this.LJIIIZ = z4;
        this.LJIIJ = str17;
        this.LJIIJJI = str16;
        this.LJIIL = str15;
        this.LJIILIIL = str21;
        this.LJIILJJIL = str23;
        this.LJIILL = str22;
        this.LJIILLIIL = str20;
        this.LJIIZILJ = i3;
        this.LJIJ = str19;
        this.LJIJI = str18;
    }
}
