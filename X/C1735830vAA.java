package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vAA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735830vAA {

    @SerializedName("display_name")
    public final String LIZ;

    @SerializedName("static_url")
    public String LIZIZ;

    @SerializedName("static_type")
    public String LIZJ;

    @SerializedName("animate_url")
    public String LIZLLL;

    @SerializedName("animate_type")
    public String LJ;

    @SerializedName("width")
    public int LJFF;

    @SerializedName("height")
    public int LJI;

    @SerializedName("sticker_type")
    public int LJII;

    @SerializedName("resource_type")
    public int LJIIIIZZ;

    @SerializedName("version")
    public long LJIIIZ;

    @SerializedName("sticker_info_source")
    public String LJIIJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1735830vAA)) {
            return false;
        }
        C1735830vAA c1735830vAA = (C1735830vAA) obj;
        return Intrinsics.areEqual(this.LIZ, c1735830vAA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1735830vAA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1735830vAA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1735830vAA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1735830vAA.LJ) && this.LJFF == c1735830vAA.LJFF && this.LJI == c1735830vAA.LJI && this.LJII == c1735830vAA.LJII && this.LJIIIIZZ == c1735830vAA.LJIIIIZZ && this.LJIIIZ == c1735830vAA.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1735830vAA.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1735830vAA.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (((((((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        long j = this.LJIIIZ;
        int i = (iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31;
        String str6 = this.LJIIJ;
        int iHashCode6 = (i + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map<String, String> map = this.LJIIJJI;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "FireInteractiveEmojiData(displayName=" + this.LIZ + ", staticUrl=" + this.LIZIZ + ", staticType=" + this.LIZJ + ", animateUrl=" + this.LIZLLL + ", animateType=" + this.LJ + ", width=" + this.LJFF + ", height=" + this.LJI + ", stickerType=" + this.LJII + ", resourceType=" + this.LJIIIIZZ + ", version=" + this.LJIIIZ + ", stickerInfoSource=" + this.LJIIJ + ", extra=" + this.LJIIJJI + ')';
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJIIJJI;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIIZ() {
        return this.LJII;
    }

    public final long LJIIJ() {
        return this.LJIIIZ;
    }

    public final int LJIIJJI() {
        return this.LJFF;
    }

    public C1735830vAA() {
        this("早上好", "https://p3-sign.douyinpic.com/obj/im-resource/1687263059740-ts-e697a9e4b88ae5a5bd2de5a4aae998b32e706e67?lk3s=91c5b7cb&x-expires=1762657200&x-signature=C8qEEY%2FtICcbxqCZizRL48wLVa0%3D&from=2445653963&s=im_111&se=false&sc=image&biz_tag=aweme_im&l=202411091110130B2D10F65BE32681A4A4", "png", "https://p3-sign.douyinpic.com/obj/im-resource/1687263059740-ts-e697a9e4b88ae5a5bd2de5a4aae998b32e706e67?lk3s=91c5b7cb&x-expires=1762657200&x-signature=C8qEEY%2FtICcbxqCZizRL48wLVa0%3D&from=2445653963&s=im_111&se=false&sc=image&biz_tag=aweme_im&l=202411091110130B2D10F65BE32681A4A4", "png", 100, 100, 12, 4, 7L, "spring_festival_firework", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("activity_scene", "2025mango"), TuplesKt.to("hint_content", "烟花表情")));
    }

    public C1735830vAA(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, int i4, long j, String str6, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = j;
        this.LJIIJ = str6;
        this.LJIIJJI = map;
    }
}
