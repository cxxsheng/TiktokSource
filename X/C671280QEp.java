package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671280QEp {

    @SerializedName("strategy_name")
    public final String LIZ;

    @SerializedName("key")
    public final String LIZIZ;

    @SerializedName("validate_items")
    public final String[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C671280QEp)) {
            return false;
        }
        C671280QEp c671280QEp = (C671280QEp) obj;
        return Intrinsics.areEqual(this.LIZ, c671280QEp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c671280QEp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c671280QEp.LIZJ);
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + Arrays.hashCode(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkipFeedCacheDowngradeConfigBean(strategyName=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZIZ);
        sb.append(", validateItems=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String[] LIZJ() {
        return this.LIZJ;
    }

    public C671280QEp() {
        this("", "", new String[0]);
    }

    public C671280QEp(String strategyName, String key, String[] validateItems) {
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(validateItems, "validateItems");
        this.LIZ = strategyName;
        this.LIZIZ = key;
        this.LIZJ = validateItems;
    }
}
