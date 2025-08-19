package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0VE2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VE2 {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C0VE4 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VE2)) {
            return false;
        }
        C0VE2 c0ve2 = (C0VE2) obj;
        return Intrinsics.areEqual(this.LIZ, c0ve2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ve2.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0VE4 c0ve4 = this.LIZIZ;
        return iHashCode + (c0ve4 != null ? c0ve4.hashCode() : 0);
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

    public final C0VE4 LIZ() {
        return this.LIZIZ;
    }

    public C0VE2() {
        this(null, null);
    }

    public final boolean LIZIZ() {
        String str = this.LIZ;
        if (str != null) {
            return StringsKt__StringsJVMKt.equals(str, "success", true);
        }
        return false;
    }

    public C0VE2(String str, C0VE4 c0ve4) {
        this.LIZ = str;
        this.LIZIZ = c0ve4;
    }
}
