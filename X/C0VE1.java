package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0VE1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VE1 {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C0VE3 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VE1)) {
            return false;
        }
        C0VE1 c0ve1 = (C0VE1) obj;
        return Intrinsics.areEqual(this.LIZ, c0ve1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ve1.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0VE3 c0ve3 = this.LIZIZ;
        return iHashCode + (c0ve3 != null ? c0ve3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrustedUsersResponse(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0VE3 LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0VE1() {
        this(null, null);
    }

    public final boolean LIZJ() {
        String str = this.LIZ;
        if (str == null || !StringsKt__StringsJVMKt.equals(str, "success", true)) {
            return false;
        }
        return true;
    }

    public C0VE1(String str, C0VE3 c0ve3) {
        this.LIZ = str;
        this.LIZIZ = c0ve3;
    }
}
