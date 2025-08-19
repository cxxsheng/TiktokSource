package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C887303Sa {

    @SerializedName("enable_feature_upload")
    public final int LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("feature_sequence_length")
    public final int LIZJ;

    @SerializedName("filter")
    public final Map<String, String[]> LIZLLL;

    @SerializedName("custom")
    public final String[] LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String[] LJFF;

    @SerializedName("feature_list")
    public final String[] LJI;

    @SerializedName("cross_session")
    public final int LJII;

    @SerializedName("order")
    public int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C887303Sa)) {
            return false;
        }
        C887303Sa c887303Sa = (C887303Sa) obj;
        return this.LIZ == c887303Sa.LIZ && Intrinsics.areEqual(this.LIZIZ, c887303Sa.LIZIZ) && this.LIZJ == c887303Sa.LIZJ && Intrinsics.areEqual(this.LIZLLL, c887303Sa.LIZLLL) && Intrinsics.areEqual(this.LJ, c887303Sa.LJ) && Intrinsics.areEqual(this.LJFF, c887303Sa.LJFF) && Intrinsics.areEqual(this.LJI, c887303Sa.LJI) && this.LJII == c887303Sa.LJII && this.LJIIIIZZ == c887303Sa.LJIIIIZZ;
    }

    public final int hashCode() {
        return (((((((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + Arrays.hashCode(this.LJ)) * 31) + Arrays.hashCode(this.LJFF)) * 31) + Arrays.hashCode(this.LJI)) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedSequenceConfigData(enable=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", maxLength=");
        sb.append(this.LIZJ);
        sb.append(", filter=");
        sb.append(this.LIZLLL);
        sb.append(", customFeatureList=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(", extraFeatureList=");
        sb.append(Arrays.toString(this.LJFF));
        sb.append(", featureList=");
        sb.append(Arrays.toString(this.LJI));
        sb.append(", crossSession=");
        sb.append(this.LJII);
        sb.append(", order=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJII;
    }

    public final String[] LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String[] LIZLLL() {
        return this.LJFF;
    }

    public final String[] LJ() {
        return this.LJI;
    }

    public final Map<String, String[]> LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C887303Sa() {
        this(0, "nearby_feed_feature_sequence", 0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab", new String[]{"homepage_hot", "homepage_fresh"})), new String[]{"live_preview_time_sum", "live_first_inner_time_sum", "live_inner_time_sum", "live_dislike", "live_user_report", "live_follow", "live_gift_diamond", "live_draw_to_next"}, new String[]{"distance", "poi_act", "v_t", "user_act", "type", "score_infos", "aid", "mid", "biz", "poi_id", "poi_type_code"}, new String[0], 0, 0);
    }

    public C887303Sa(int i, String name, int i2, Map<String, String[]> filter, String[] customFeatureList, String[] extraFeatureList, String[] featureList, int i3, int i4) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(customFeatureList, "customFeatureList");
        Intrinsics.checkNotNullParameter(extraFeatureList, "extraFeatureList");
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = i2;
        this.LIZLLL = filter;
        this.LJ = customFeatureList;
        this.LJFF = extraFeatureList;
        this.LJI = featureList;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
    }
}
