package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NN {

    @SerializedName("ignore_page_name")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01NN) && Intrinsics.areEqual(this.LIZ, ((C01NN) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IgnorePageItem(ignorePageName=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C01NN() {
        this(null);
    }

    public C01NN(String str) {
        this.LIZ = str;
    }
}
