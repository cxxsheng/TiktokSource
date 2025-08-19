package X;

import com.bytedance.locallife.host.model.UrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMX, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMX {

    @SerializedName("reward_task_icon")
    public final UrlModel LIZ;

    @SerializedName("reward_task_text")
    public final String LIZIZ;

    @SerializedName("reward_task_bg")
    public final C1GMV LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GMX)) {
            return false;
        }
        C1GMX c1gmx = (C1GMX) obj;
        return Intrinsics.areEqual(this.LIZ, c1gmx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gmx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1gmx.LIZJ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C1GMV c1gmv = this.LIZJ;
        return iHashCode2 + (c1gmv != null ? c1gmv.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinInfoData(icon=");
        sb.append(this.LIZ);
        sb.append(", coinTips=");
        sb.append(this.LIZIZ);
        sb.append(", gradientColors=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C1GMV LIZIZ() {
        return this.LIZJ;
    }

    public final UrlModel LIZJ() {
        return this.LIZ;
    }

    public C1GMX() {
        this(null, null, null);
    }

    public C1GMX(UrlModel urlModel, String str, C1GMV c1gmv) {
        this.LIZ = urlModel;
        this.LIZIZ = str;
        this.LIZJ = c1gmv;
    }
}
