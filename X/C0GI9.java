package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GI9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GI9 {

    @SerializedName("original_images")
    public final List<C417290GHs> LIZ;

    @SerializedName("style_id")
    public final String LIZIZ;

    @SerializedName("sticker_id")
    public final String LIZJ;

    @SerializedName("device_score")
    public final String LIZLLL;

    @SerializedName("shoot_way")
    public final String LJ;

    @SerializedName("delete_old_model")
    public final Boolean LJFF;

    @SerializedName("is_ugc_lora")
    public final Boolean LJI;

    @SerializedName("prompt")
    public final LoraUgcPrompt LJII;

    @SerializedName("need_generate_sticker")
    public final Boolean LJIIIIZZ;

    @SerializedName("need_generate_lora")
    public Boolean LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIJ;

    @SerializedName("loki_param_str")
    public final String LJIIJJI;

    @SerializedName("old_model_id")
    public final String LJIIL;

    @SerializedName("req_source")
    public final Integer LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GI9)) {
            return false;
        }
        C0GI9 c0gi9 = (C0GI9) obj;
        return Intrinsics.areEqual(this.LIZ, c0gi9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gi9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gi9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gi9.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gi9.LJ) && Intrinsics.areEqual(this.LJFF, c0gi9.LJFF) && Intrinsics.areEqual(this.LJI, c0gi9.LJI) && Intrinsics.areEqual(this.LJII, c0gi9.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0gi9.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0gi9.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0gi9.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0gi9.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0gi9.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0gi9.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LoraUgcPrompt loraUgcPrompt = this.LJII;
        int iHashCode8 = (iHashCode7 + (loraUgcPrompt == null ? 0 : loraUgcPrompt.hashCode())) * 31;
        Boolean bool3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.LJIILIIL;
        return iHashCode13 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "AiProfileTaskRequest(originalImages=" + this.LIZ + ", styleId=" + this.LIZIZ + ", stickerId=" + this.LIZJ + ", deviceScore=" + this.LIZLLL + ", shootWay=" + this.LJ + ", deleteOldModel=" + this.LJFF + ", isUgcLora=" + this.LJI + ", prompts=" + this.LJII + ", needGenerateSticker=" + this.LJIIIIZZ + ", needGenerateLora=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ", lokiParamStr=" + this.LJIIJJI + ", oldModelId=" + this.LJIIL + ", reqSource=" + this.LJIILIIL + ')';
    }

    public C0GI9() {
        this(CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LIZ(Boolean bool) {
        this.LJIIIZ = bool;
    }

    public C0GI9(List<C417290GHs> originalImages, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, Boolean bool3, Boolean bool4, String str5, String str6, String str7, Integer num) {
        Intrinsics.checkNotNullParameter(originalImages, "originalImages");
        this.LIZ = originalImages;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = bool;
        this.LJI = bool2;
        this.LJII = loraUgcPrompt;
        this.LJIIIIZZ = bool3;
        this.LJIIIZ = bool4;
        this.LJIIJ = str5;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
        this.LJIILIIL = num;
    }
}
