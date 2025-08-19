package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0FyF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411600FyF {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C411590FyE LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C411600FyF)) {
            return false;
        }
        C411600FyF c411600FyF = (C411600FyF) obj;
        return Intrinsics.areEqual(this.LIZ, c411600FyF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c411600FyF.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C411590FyE c411590FyE = this.LIZIZ;
        return iHashCode + (c411590FyE != null ? c411590FyE.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThemeDataResponse(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C411590FyE LIZ() {
        return this.LIZIZ;
    }

    public C411600FyF() {
        this(null, null);
    }

    public final boolean LIZIZ() {
        String str = this.LIZ;
        if (str != null) {
            return StringsKt__StringsJVMKt.equals(str, "success", true);
        }
        return false;
    }

    public C411600FyF(String str, C411590FyE c411590FyE) {
        this.LIZ = str;
        this.LIZIZ = c411590FyE;
    }
}
