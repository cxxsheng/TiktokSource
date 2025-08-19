package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.homepage.experiment.BrightShadowConfig;
import com.ss.android.ugc.aweme.homepage.experiment.BrightTextConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZ8, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZ8 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("mask_config")
    public final List<BrightShadowConfig> LIZIZ;

    @SerializedName("tab_config")
    public final List<BrightTextConfig> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZ8)) {
            return false;
        }
        C0CZ8 c0cz8 = (C0CZ8) obj;
        return this.LIZ == c0cz8.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cz8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cz8.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<BrightShadowConfig> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<BrightTextConfig> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HpTopTabChangeShadowColorConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", shadowConfigList=");
        sb.append(this.LIZIZ);
        sb.append(", textConfigList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<BrightShadowConfig> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<BrightTextConfig> LIZJ() {
        return this.LIZJ;
    }

    public C0CZ8() {
        this(false, null, null);
    }

    public C0CZ8(boolean z, List<BrightShadowConfig> list, List<BrightTextConfig> list2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
