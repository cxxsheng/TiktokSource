package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404800FnH {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404800FnH)) {
            return false;
        }
        C404800FnH c404800FnH = (C404800FnH) obj;
        return Intrinsics.areEqual(this.LIZ, c404800FnH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404800FnH.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Title(text=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C404800FnH() {
        this(null, null);
    }

    public C404800FnH(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
