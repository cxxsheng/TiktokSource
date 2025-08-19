package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14PE, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PE {

    @SerializedName("appid")
    public final String LIZ;

    @SerializedName("asr_address")
    public final String LIZIZ;

    @SerializedName("asr_uri")
    public final String LIZJ;

    @SerializedName("asr_cluster")
    public final String LIZLLL;

    @SerializedName("enable_ddc")
    public final boolean LJ;

    @SerializedName("asr_language_list")
    public final List<C1918770zvE> LJFF;

    @SerializedName("trans_len_diff")
    public final int LJI;

    @SerializedName("ellipsis_interval")
    public final float LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14PE)) {
            return false;
        }
        C14PE c14pe = (C14PE) obj;
        return Intrinsics.areEqual(this.LIZ, c14pe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14pe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14pe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c14pe.LIZLLL) && this.LJ == c14pe.LJ && Intrinsics.areEqual(this.LJFF, c14pe.LJFF) && this.LJI == c14pe.LJI && Float.compare(this.LJII, c14pe.LJII) == 0;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        List<C1918770zvE> list = this.LJFF;
        return ((((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + this.LJI) * 31) + Float.floatToIntBits(this.LJII);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ASRSettingData(appID=");
        sb.append(this.LIZ);
        sb.append(", asrAddress=");
        sb.append(this.LIZIZ);
        sb.append(", asrURI=");
        sb.append(this.LIZJ);
        sb.append(", asrCluster=");
        sb.append(this.LIZLLL);
        sb.append(", enableDDC=");
        sb.append(this.LJ);
        sb.append(", asrLanguageList=");
        sb.append(this.LJFF);
        sb.append(", transLenDiff=");
        sb.append(this.LJI);
        sb.append(", ellipsisInterval=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final List<C1918770zvE> LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final float LJFF() {
        return this.LJII;
    }

    public final boolean LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LJI;
    }

    public C14PE() {
        this("douyin_im_input_stream", "wss://speech.bytedance.com", "/api/v1/sauc", "sauc_input_common", true, CollectionsKt__CollectionsKt.mutableListOf(new C1918770zvE("普通话", "zh-CN"), new C1918770zvE("粤语", "yue"), new C1918770zvE("川渝方言", "sichuan"), new C1918770zvE("英语", "en-US")), 3, 0.5f);
    }

    public C14PE(String str, String str2, String str3, String str4, boolean z, List<C1918770zvE> list, int i, float f) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = z;
        this.LJFF = list;
        this.LJI = i;
        this.LJII = f;
    }
}
