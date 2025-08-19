package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01cG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C412501cG {

    @SerializedName("event")
    public final String LIZ;

    @SerializedName("params")
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412501cG)) {
            return false;
        }
        C412501cG c412501cG = (C412501cG) obj;
        return Intrinsics.areEqual(this.LIZ, c412501cG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412501cG.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SdkEvent(event=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412501cG() {
        this("", null);
    }

    public C412501cG(String str) {
        this(str, null);
    }

    public C412501cG(String str, Object obj) {
        this.LIZ = str;
        this.LIZIZ = obj;
    }
}
