package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VNX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VNX {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C0VNU LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VNX)) {
            return false;
        }
        C0VNX c0vnx = (C0VNX) obj;
        return Intrinsics.areEqual(this.LIZ, c0vnx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vnx.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0VNU c0vnu = this.LIZIZ;
        return iHashCode + (c0vnu != null ? c0vnu.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchUpSmsMessageResponse(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0VNU LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0VNX() {
        this(null, null);
    }

    public C0VNX(String str, C0VNU c0vnu) {
        this.LIZ = str;
        this.LIZIZ = c0vnu;
    }
}
