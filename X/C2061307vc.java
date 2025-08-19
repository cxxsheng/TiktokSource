package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2061307vc {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("short_style")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2061307vc)) {
            return false;
        }
        C2061307vc c2061307vc = (C2061307vc) obj;
        return Intrinsics.areEqual(this.LIZ, c2061307vc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2061307vc.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToastMessage(msg=");
        sb.append(this.LIZ);
        sb.append(", shortStyle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C2061307vc(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
