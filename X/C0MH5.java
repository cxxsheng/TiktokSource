package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.model.ShootTogetherMob;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MH5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MH5 {

    @SerializedName("conv_short_id")
    public final long LIZ;

    @SerializedName("action_type")
    public final int LIZIZ;

    @SerializedName("share_task_id")
    public final String LIZJ;

    @SerializedName("lora_task_id")
    public final String LIZLLL;

    @SerializedName("conv_id")
    public final String LJ;

    @SerializedName("conv_type")
    public final Integer LJFF;

    @SerializedName("play_id")
    public final Long LJI;

    @SerializedName("mix_num_upper_limit")
    public final Integer LJII;

    @SerializedName("mix_style")
    public final String LJIIIIZZ;

    @SerializedName("style_url")
    public final String LJIIIZ;

    @SerializedName("template_type")
    public final String LJIIJ;

    @SerializedName(UGCMonitor.TYPE_PHOTO)
    public final C0L8R LJIIJJI;

    @SerializedName("track")
    public final ShootTogetherMob LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MH5)) {
            return false;
        }
        C0MH5 c0mh5 = (C0MH5) obj;
        return this.LIZ == c0mh5.LIZ && this.LIZIZ == c0mh5.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0mh5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0mh5.LIZLLL) && Intrinsics.areEqual(this.LJ, c0mh5.LJ) && Intrinsics.areEqual(this.LJFF, c0mh5.LJFF) && Intrinsics.areEqual(this.LJI, c0mh5.LJI) && Intrinsics.areEqual(this.LJII, c0mh5.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0mh5.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0mh5.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0mh5.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0mh5.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0mh5.LJIIL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LJII;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        C0L8R c0l8r = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (c0l8r == null ? 0 : c0l8r.hashCode())) * 31;
        ShootTogetherMob shootTogetherMob = this.LJIIL;
        return iHashCode10 + (shootTogetherMob != null ? shootTogetherMob.hashCode() : 0);
    }

    public final String toString() {
        return "ShootTogetherRequestBody(conversationShortId=" + this.LIZ + ", actionType=" + this.LIZIZ + ", shareTaskId=" + this.LIZJ + ", loraTaskId=" + this.LIZLLL + ", conversationId=" + this.LJ + ", conversationType=" + this.LJFF + ", messageId=" + this.LJI + ", limit=" + this.LJII + ", style=" + this.LJIIIIZZ + ", styleUrl=" + this.LJIIIZ + ", templateType=" + this.LJIIJ + ", photo=" + this.LJIIJJI + ", mob=" + this.LJIIL + ')';
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LJI;
    }

    public final boolean LIZLLL() {
        if (this.LIZ <= 0) {
            return true;
        }
        return false;
    }

    public C0MH5(long j, int i, String str, String str2, String str3, Integer num, Long l, Integer num2, String str4, String str5, String str6, C0L8R c0l8r, ShootTogetherMob shootTogetherMob) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = num;
        this.LJI = l;
        this.LJII = num2;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = str6;
        this.LJIIJJI = c0l8r;
        this.LJIIL = shootTogetherMob;
    }
}
