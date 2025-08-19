package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2061107va {

    @SerializedName("gaokao_ai_search_2025")
    public final String LIZ;

    @SerializedName("input_box_info")
    public final C2016907oS LIZIZ;

    @SerializedName("passive_switch_to_deep_mode")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2061107va)) {
            return false;
        }
        C2061107va c2061107va = (C2061107va) obj;
        return Intrinsics.areEqual(this.LIZ, c2061107va.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2061107va.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2061107va.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2016907oS c2016907oS = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2016907oS == null ? 0 : c2016907oS.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiExtraBean(gaokaoAiSearch2025=");
        sb.append(this.LIZ);
        sb.append(", inputBoxInfo=");
        sb.append(this.LIZIZ);
        sb.append(", passiveSwitchToDeepMode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C2016907oS LIZIZ() {
        return this.LIZIZ;
    }

    public C2061107va() {
        this(null, null, null);
    }

    public C2061107va(String str, C2016907oS c2016907oS, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = c2016907oS;
        this.LIZJ = bool;
    }
}
