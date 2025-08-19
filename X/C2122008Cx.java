package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2122008Cx {

    @SerializedName("item_id")
    public final String LIZ;

    @SerializedName("disable")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2122008Cx)) {
            return false;
        }
        C2122008Cx c2122008Cx = (C2122008Cx) obj;
        return Intrinsics.areEqual(this.LIZ, c2122008Cx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2122008Cx.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemDisableStruct(itemId=");
        sb.append(this.LIZ);
        sb.append(", disable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2122008Cx() {
        this("", Boolean.FALSE);
    }

    public C2122008Cx(String str) {
        this(str, Boolean.FALSE);
    }

    public C2122008Cx(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
