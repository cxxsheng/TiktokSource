package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328080Cmp {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("is_long")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C328080Cmp)) {
            return false;
        }
        C328080Cmp c328080Cmp = (C328080Cmp) obj;
        return Intrinsics.areEqual(this.LIZ, c328080Cmp.LIZ) && this.LIZIZ == c328080Cmp.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPToastParams(msg=");
        sb.append(this.LIZ);
        sb.append(", isLong=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C328080Cmp() {
        this(null, false);
    }

    public C328080Cmp(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
