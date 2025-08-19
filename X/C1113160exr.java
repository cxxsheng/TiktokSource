package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113160exr {

    @SerializedName("click_target")
    public final String LIZ;

    @SerializedName("specific")
    public final C1113170exs LIZIZ;

    @SerializedName("type")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1113160exr)) {
            return false;
        }
        C1113160exr c1113160exr = (C1113160exr) obj;
        return Intrinsics.areEqual(this.LIZ, c1113160exr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1113160exr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1113160exr.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1113170exs c1113170exs = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1113170exs == null ? 0 : c1113170exs.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Card(clickTarget=");
        sb.append(this.LIZ);
        sb.append(", specific=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1113170exs LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C1113160exr() {
        this(null, null, null);
    }

    public C1113160exr(String str, C1113170exs c1113170exs, Integer num) {
        this.LIZ = str;
        this.LIZIZ = c1113170exs;
        this.LIZJ = num;
    }
}
