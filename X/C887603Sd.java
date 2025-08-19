package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Sd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C887603Sd {

    @SerializedName("enable_feature_upload")
    public final int LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("feature_sequence_length")
    public final int LIZJ;

    @SerializedName("feature_sequence_type")
    public final String LIZLLL;

    @SerializedName("filter")
    public final Map<String, String[]> LJ;

    @SerializedName("custom")
    public final String[] LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String[] LJI;

    @SerializedName("feature_list")
    public final String[] LJII;

    @SerializedName("cross_session")
    public final int LJIIIIZZ;

    @SerializedName("order")
    public int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C887603Sd)) {
            return false;
        }
        C887603Sd c887603Sd = (C887603Sd) obj;
        return this.LIZ == c887603Sd.LIZ && Intrinsics.areEqual(this.LIZIZ, c887603Sd.LIZIZ) && this.LIZJ == c887603Sd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c887603Sd.LIZLLL) && Intrinsics.areEqual(this.LJ, c887603Sd.LJ) && Intrinsics.areEqual(this.LJFF, c887603Sd.LJFF) && Intrinsics.areEqual(this.LJI, c887603Sd.LJI) && Intrinsics.areEqual(this.LJII, c887603Sd.LJII) && this.LJIIIIZZ == c887603Sd.LJIIIIZZ && this.LJIIIZ == c887603Sd.LJIIIZ;
    }

    public final int hashCode() {
        return (((((((((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + Arrays.hashCode(this.LJFF)) * 31) + Arrays.hashCode(this.LJI)) * 31) + Arrays.hashCode(this.LJII)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendUnreadSequenceConfigData(enable=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", maxLength=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", filter=");
        sb.append(this.LJ);
        sb.append(", customFeatureList=");
        sb.append(Arrays.toString(this.LJFF));
        sb.append(", extraFeatureList=");
        sb.append(Arrays.toString(this.LJI));
        sb.append(", featureList=");
        sb.append(Arrays.toString(this.LJII));
        sb.append(", crossSession=");
        sb.append(this.LJIIIIZZ);
        sb.append(", order=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJIIIIZZ;
    }

    public final String[] LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String[] LIZLLL() {
        return this.LJI;
    }

    public final String[] LJ() {
        return this.LJII;
    }

    public final Map<String, String[]> LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LIZLLL;
    }

    public C887603Sd() {
        this(0, "unconsume_feed_feature_sequence", 30, "unread", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab", new String[]{"homepage_hot"})), new String[0], new String[]{"v_t", "type", "score_infos", "aid", "mid", "biz", "predict_stay_time", "predict_skip", "predict_playcomplete", "predict_finish", "predict_pure_like", "predict_dislike", "predict_head", "predict_head_play_cnt", "predict_head_playtime", "is_commerce_unconsumed"}, new String[0], 0, 0);
    }

    public C887603Sd(int i, String name, int i2, String type, Map<String, String[]> filter, String[] customFeatureList, String[] extraFeatureList, String[] featureList, int i3, int i4) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(customFeatureList, "customFeatureList");
        Intrinsics.checkNotNullParameter(extraFeatureList, "extraFeatureList");
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = i2;
        this.LIZLLL = type;
        this.LJ = filter;
        this.LJFF = customFeatureList;
        this.LJI = extraFeatureList;
        this.LJII = featureList;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
    }
}
