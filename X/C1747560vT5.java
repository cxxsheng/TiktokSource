package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vT5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747560vT5 {

    @SerializedName("invite")
    public final C967750bBK LIZ;

    @SerializedName("achieve")
    public final C967750bBK LIZIZ;

    @SerializedName("flame_notice")
    public final C967750bBK LIZJ;

    @SerializedName("pet_space")
    public final C967750bBK LIZLLL;

    @SerializedName("pet_space_invite")
    public final C967750bBK LJ;

    @SerializedName("ai_pet_elf_invite_panel")
    public final C967750bBK LJFF;

    @SerializedName("ai_pet_elf_setting_panel")
    public final C967750bBK LJI;

    @SerializedName("update_emoji")
    public final C967750bBK LJII;

    @SerializedName("add_emoji")
    public final C967750bBK LJIIIIZZ;

    @SerializedName("page_chat_bubble_setting")
    public final C967750bBK LJIIIZ;

    @SerializedName("popup_chat_bubble")
    public final C967750bBK LJIIJ;

    public C1747560vT5() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1747560vT5)) {
            return false;
        }
        C1747560vT5 c1747560vT5 = (C1747560vT5) obj;
        return Intrinsics.areEqual(this.LIZ, c1747560vT5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1747560vT5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1747560vT5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1747560vT5.LIZLLL) && Intrinsics.areEqual(this.LJ, c1747560vT5.LJ) && Intrinsics.areEqual(this.LJFF, c1747560vT5.LJFF) && Intrinsics.areEqual(this.LJI, c1747560vT5.LJI) && Intrinsics.areEqual(this.LJII, c1747560vT5.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1747560vT5.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1747560vT5.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1747560vT5.LJIIJ);
    }

    public final int hashCode() {
        C967750bBK c967750bBK = this.LIZ;
        int iHashCode = (c967750bBK == null ? 0 : c967750bBK.hashCode()) * 31;
        C967750bBK c967750bBK2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c967750bBK2 == null ? 0 : c967750bBK2.hashCode())) * 31;
        C967750bBK c967750bBK3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c967750bBK3 == null ? 0 : c967750bBK3.hashCode())) * 31;
        C967750bBK c967750bBK4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c967750bBK4 == null ? 0 : c967750bBK4.hashCode())) * 31;
        C967750bBK c967750bBK5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c967750bBK5 == null ? 0 : c967750bBK5.hashCode())) * 31;
        C967750bBK c967750bBK6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c967750bBK6 == null ? 0 : c967750bBK6.hashCode())) * 31;
        C967750bBK c967750bBK7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c967750bBK7 == null ? 0 : c967750bBK7.hashCode())) * 31;
        C967750bBK c967750bBK8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c967750bBK8 == null ? 0 : c967750bBK8.hashCode())) * 31;
        C967750bBK c967750bBK9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c967750bBK9 == null ? 0 : c967750bBK9.hashCode())) * 31;
        C967750bBK c967750bBK10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c967750bBK10 == null ? 0 : c967750bBK10.hashCode())) * 31;
        C967750bBK c967750bBK11 = this.LJIIJ;
        return iHashCode10 + (c967750bBK11 != null ? c967750bBK11.hashCode() : 0);
    }

    public final String toString() {
        return "ImPetElfFireData(invite=" + this.LIZ + ", achieve=" + this.LIZIZ + ", flameNotice=" + this.LIZJ + ", petSpace=" + this.LIZLLL + ", petSpaceInvite=" + this.LJ + ", aiPetInvitePanel=" + this.LJFF + ", aiPetElfSetting=" + this.LJI + ", updateEmojiConfig=" + this.LJII + ", addElfEmojiConfig=" + this.LJIIIIZZ + ", chatBubbleSetting=" + this.LJIIIZ + ", popupChatBubble=" + this.LJIIJ + ')';
    }

    public final C967750bBK LIZ() {
        return this.LIZIZ;
    }

    public final C967750bBK LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final C967750bBK LIZJ() {
        return this.LJI;
    }

    public final C967750bBK LIZLLL() {
        return this.LJFF;
    }

    public final C967750bBK LJ() {
        return this.LJIIIZ;
    }

    public final C967750bBK LJFF() {
        return this.LIZJ;
    }

    public final C967750bBK LJI() {
        return this.LIZ;
    }

    public final C967750bBK LJII() {
        return this.LIZLLL;
    }

    public final C967750bBK LJIIIIZZ() {
        return this.LJ;
    }

    public final C967750bBK LJIIIZ() {
        return this.LJIIJ;
    }

    public final C967750bBK LJIIJ() {
        return this.LJII;
    }

    public C1747560vT5(C967750bBK c967750bBK, C967750bBK c967750bBK2, C967750bBK c967750bBK3, C967750bBK c967750bBK4, C967750bBK c967750bBK5, C967750bBK c967750bBK6, C967750bBK c967750bBK7, C967750bBK c967750bBK8, C967750bBK c967750bBK9, C967750bBK c967750bBK10, C967750bBK c967750bBK11) {
        this.LIZ = c967750bBK;
        this.LIZIZ = c967750bBK2;
        this.LIZJ = c967750bBK3;
        this.LIZLLL = c967750bBK4;
        this.LJ = c967750bBK5;
        this.LJFF = c967750bBK6;
        this.LJI = c967750bBK7;
        this.LJII = c967750bBK8;
        this.LJIIIIZZ = c967750bBK9;
        this.LJIIIZ = c967750bBK10;
        this.LJIIJ = c967750bBK11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1747560vT5(C967750bBK c967750bBK, C967750bBK c967750bBK2, C967750bBK c967750bBK3, C967750bBK c967750bBK4, C967750bBK c967750bBK5, C967750bBK c967750bBK6, C967750bBK c967750bBK7, C967750bBK c967750bBK8, C967750bBK c967750bBK9, C967750bBK c967750bBK10, C967750bBK c967750bBK11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        C967750bBK c967750bBK12 = c967750bBK11;
        C967750bBK c967750bBK13 = c967750bBK10;
        C967750bBK c967750bBK14 = c967750bBK8;
        C967750bBK c967750bBK15 = c967750bBK7;
        C967750bBK c967750bBK16 = c967750bBK6;
        C967750bBK c967750bBK17 = c967750bBK5;
        C967750bBK c967750bBK18 = c967750bBK4;
        C967750bBK c967750bBK19 = c967750bBK3;
        C967750bBK c967750bBK20 = c967750bBK2;
        C967750bBK c967750bBK21 = c967750bBK;
        if ((i & 1) != 0) {
            JsonObject jsonObject = ImPetElfFireConfig.LIZ;
            c967750bBK21 = ImPetElfFireConfig.LIZIZ.LIZ;
        }
        if ((i & 2) != 0) {
            JsonObject jsonObject2 = ImPetElfFireConfig.LIZ;
            c967750bBK20 = ImPetElfFireConfig.LIZIZ.LIZIZ;
        }
        if ((i & 4) != 0) {
            JsonObject jsonObject3 = ImPetElfFireConfig.LIZ;
            c967750bBK19 = ImPetElfFireConfig.LIZIZ.LIZJ;
        }
        if ((i & 8) != 0) {
            JsonObject jsonObject4 = ImPetElfFireConfig.LIZ;
            c967750bBK18 = ImPetElfFireConfig.LIZIZ.LIZLLL;
        }
        if ((i & 16) != 0) {
            JsonObject jsonObject5 = ImPetElfFireConfig.LIZ;
            c967750bBK17 = ImPetElfFireConfig.LIZIZ.LJ;
        }
        if ((i & 32) != 0) {
            JsonObject jsonObject6 = ImPetElfFireConfig.LIZ;
            c967750bBK16 = ImPetElfFireConfig.LIZIZ.LJFF;
        }
        if ((i & 64) != 0) {
            JsonObject jsonObject7 = ImPetElfFireConfig.LIZ;
            c967750bBK15 = ImPetElfFireConfig.LIZIZ.LJI;
        }
        c967750bBK14 = (i & 128) != 0 ? null : c967750bBK14;
        C967750bBK c967750bBK22 = (i & 256) == 0 ? c967750bBK9 : null;
        if ((i & 512) != 0) {
            JsonObject jsonObject8 = ImPetElfFireConfig.LIZ;
            c967750bBK13 = ImPetElfFireConfig.LIZIZ.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            JsonObject jsonObject9 = ImPetElfFireConfig.LIZ;
            c967750bBK12 = ImPetElfFireConfig.LIZIZ.LJIIJ;
        }
        this(c967750bBK21, c967750bBK20, c967750bBK19, c967750bBK18, c967750bBK17, c967750bBK16, c967750bBK15, c967750bBK14, c967750bBK22, c967750bBK13, c967750bBK12);
    }
}
