package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1046, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1046 {

    @SerializedName("category")
    public final String LIZ;

    @SerializedName("tab_name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1046)) {
            return false;
        }
        AnonymousClass1046 anonymousClass1046 = (AnonymousClass1046) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1046.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1046.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectSlidingCategoryConfig(category=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public AnonymousClass1046() {
        this(null, null);
    }

    public AnonymousClass1046(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
