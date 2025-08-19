package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m1K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384390m1K {

    @SerializedName("category_name")
    public final String LIZ;

    @SerializedName("icon_type")
    public final int LIZIZ;

    @SerializedName("action_type")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1384390m1K)) {
            return false;
        }
        C1384390m1K c1384390m1K = (C1384390m1K) obj;
        return Intrinsics.areEqual(this.LIZ, c1384390m1K.LIZ) && this.LIZIZ == c1384390m1K.LIZIZ && this.LIZJ == c1384390m1K.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorConfig(categoryName=");
        sb.append(this.LIZ);
        sb.append(", iconType=");
        sb.append(this.LIZIZ);
        sb.append(", actionType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1384390m1K() {
        this(null, 0, 0);
    }

    public final boolean LIZIZ() {
        if (this.LIZJ == 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZIZ != 0) {
            return true;
        }
        return false;
    }

    public C1384390m1K(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
