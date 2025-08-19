package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438650H1w {

    @SerializedName("sub_scene")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C438650H1w) && Intrinsics.areEqual(this.LIZ, ((C438650H1w) obj).LIZ);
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
        sb.append("PromoteSceneSub(subScene=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C438650H1w() {
        this(null);
    }

    public C438650H1w(String str) {
        this.LIZ = str;
    }
}
