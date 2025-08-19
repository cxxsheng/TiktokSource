package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotDetailStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569910MGs {

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("share_task_id")
    public final String LIZIZ;

    @SerializedName("style_id")
    public final String LIZJ;

    @SerializedName("style_type")
    public final Integer LIZLLL;

    @SerializedName("style_title")
    public final String LJ;

    @SerializedName("style_url")
    public final String LJFF;

    @SerializedName("mix_num_upper_limit")
    public final Integer LJI;

    @SerializedName("lora_slot_detail")
    public final AiPortraitSlotDetailStruct LJII;

    @SerializedName(UGCMonitor.TYPE_PHOTO)
    public final C0L8R LJIIIIZZ;

    @SerializedName("share_time")
    public final Long LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C569910MGs)) {
            return false;
        }
        C569910MGs c569910MGs = (C569910MGs) obj;
        return Intrinsics.areEqual(this.LIZ, c569910MGs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c569910MGs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c569910MGs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c569910MGs.LIZLLL) && Intrinsics.areEqual(this.LJ, c569910MGs.LJ) && Intrinsics.areEqual(this.LJFF, c569910MGs.LJFF) && Intrinsics.areEqual(this.LJI, c569910MGs.LJI) && Intrinsics.areEqual(this.LJII, c569910MGs.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c569910MGs.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c569910MGs.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c569910MGs.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        AiPortraitSlotDetailStruct aiPortraitSlotDetailStruct = this.LJII;
        int iHashCode8 = (iHashCode7 + (aiPortraitSlotDetailStruct == null ? 0 : aiPortraitSlotDetailStruct.hashCode())) * 31;
        C0L8R c0l8r = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c0l8r == null ? 0 : c0l8r.hashCode())) * 31;
        Long l = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (l == null ? 0 : l.hashCode())) * 31;
        Map<String, String> map = this.LJIIJ;
        return iHashCode10 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "STShareInfo(userId=" + this.LIZ + ", shareTaskId=" + this.LIZIZ + ", styleId=" + this.LIZJ + ", styleType=" + this.LIZLLL + ", styleTitle=" + this.LJ + ", styleUrl=" + this.LJFF + ", mixNumUpperLimit=" + this.LJI + ", loraSlotDetail=" + this.LJII + ", photo=" + this.LJIIIIZZ + ", shareTime=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ')';
    }

    public final AiPortraitSlotDetailStruct LIZ() {
        return this.LJII;
    }

    public final Integer LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C569910MGs() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C569910MGs(String str, String str2, String str3, Integer num, String str4, String str5, Integer num2, AiPortraitSlotDetailStruct aiPortraitSlotDetailStruct, C0L8R c0l8r, Long l, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = num2;
        this.LJII = aiPortraitSlotDetailStruct;
        this.LJIIIIZZ = c0l8r;
        this.LJIIIZ = l;
        this.LJIIJ = map;
    }
}
