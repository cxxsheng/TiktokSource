package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20992084d {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20992084d)) {
            return false;
        }
        C20992084d c20992084d = (C20992084d) obj;
        return Intrinsics.areEqual(this.LIZ, c20992084d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20992084d.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetRedDotData(text=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C20992084d() {
        this(null, null);
    }

    public C20992084d(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
