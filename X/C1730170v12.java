package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v12, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730170v12 {

    @SerializedName("conversation_id")
    public final String LIZ;

    @SerializedName("conversation_short_id")
    public String LIZIZ;

    @SerializedName("chat_type")
    public int LIZJ;

    @SerializedName("group_name")
    public String LIZLLL;

    @SerializedName("group_create_type")
    public String LJ;

    @SerializedName("group_category")
    public String LJFF;

    @SerializedName("group_create_type_new")
    public String LJI;

    @SerializedName("group_user_num")
    public int LJII;

    @SerializedName("user_role")
    public String LJIIIIZZ;

    @SerializedName("group_avatar_thumb")
    public String LJIIIZ;

    @SerializedName("conversation_core_ext")
    public final Map<String, String> LJIIJ;

    @SerializedName("conversation_setting_ext")
    public final Map<String, String> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1730170v12)) {
            return false;
        }
        C1730170v12 c1730170v12 = (C1730170v12) obj;
        return Intrinsics.areEqual(this.LIZ, c1730170v12.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1730170v12.LIZIZ) && this.LIZJ == c1730170v12.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1730170v12.LIZLLL) && Intrinsics.areEqual(this.LJ, c1730170v12.LJ) && Intrinsics.areEqual(this.LJFF, c1730170v12.LJFF) && Intrinsics.areEqual(this.LJI, c1730170v12.LJI) && this.LJII == c1730170v12.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1730170v12.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1730170v12.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1730170v12.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1730170v12.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJII) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJIIJJI;
        return iHashCode9 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        return "IMHunterConversation(conversationId=" + this.LIZ + ", conversationShortId=" + this.LIZIZ + ", chatType=" + this.LIZJ + ", groupName=" + this.LIZLLL + ", groupCreateType=" + this.LJ + ", groupCategory=" + this.LJFF + ", groupCreateTypeNew=" + this.LJI + ", groupUserNum=" + this.LJII + ", userRole=" + this.LJIIIIZZ + ", groupAvatarThumb=" + this.LJIIIZ + ", coreExt=" + this.LJIIJ + ", settingExt=" + this.LJIIJJI + ')';
    }

    public C1730170v12() {
        this(null, null, -1, null, "", null, null, 0, null, null, null, null);
    }

    public final void LIZ(String str) {
        this.LJIIIZ = str;
    }

    public final void LIZIZ(String str) {
        this.LJFF = str;
    }

    public final void LIZJ(String str) {
        this.LJI = str;
    }

    public final void LIZLLL(int i) {
        this.LJII = i;
    }

    public final void LJ(String str) {
        this.LJIIIIZZ = str;
    }

    public C1730170v12(String str, String str2, int i, String str3, String str4, String str5, String str6, int i2, String str7, String str8, Map<String, String> map, Map<String, String> map2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = i2;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
        this.LJIIJ = map;
        this.LJIIJJI = map2;
    }
}
