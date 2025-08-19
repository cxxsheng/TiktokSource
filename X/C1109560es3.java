package X;

import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0es3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109560es3 {

    @SerializedName("reward_text")
    public final int LIZ;

    @SerializedName("reward_desc")
    public final String LIZIZ;

    @SerializedName("log_extra")
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1109560es3)) {
            return false;
        }
        C1109560es3 c1109560es3 = (C1109560es3) obj;
        return this.LIZ == c1109560es3.LIZ && Intrinsics.areEqual(this.LIZIZ, c1109560es3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1109560es3.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardToast(rewardText=");
        sb.append(this.LIZ);
        sb.append(", rewardDesc=");
        sb.append(this.LIZIZ);
        sb.append(", logExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1109560es3() {
        this(0, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ > 0 && LoaderUtil.INSTANCE.isNotNullOrEmpty(this.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1109560es3(int i, String str, Map<String, String> map) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = map;
    }
}
