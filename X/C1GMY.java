package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMY, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMY {

    @SerializedName("reward_task_icon")
    public final UrlModel LIZ;

    @SerializedName("reward_task_text")
    public final String LIZIZ;

    @SerializedName("reward_task_bg")
    public final C1GMW LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GMY)) {
            return false;
        }
        C1GMY c1gmy = (C1GMY) obj;
        return Intrinsics.areEqual(this.LIZ, c1gmy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gmy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1gmy.LIZJ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C1GMW c1gmw = this.LIZJ;
        return iHashCode2 + (c1gmw != null ? c1gmw.hashCode() : 0);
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

    public final C1GMW LIZIZ() {
        return this.LIZJ;
    }

    public final UrlModel LIZJ() {
        return this.LIZ;
    }

    public C1GMY() {
        this(null, null, null);
    }

    public C1GMY(UrlModel urlModel, String str, C1GMW c1gmw) {
        this.LIZ = urlModel;
        this.LIZIZ = str;
        this.LIZJ = c1gmw;
    }
}
