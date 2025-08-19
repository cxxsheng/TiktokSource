package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15A5, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15A5 {

    @SerializedName("dark")
    public C15A4 LIZ;

    @SerializedName("light")
    public C15A4 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15A5)) {
            return false;
        }
        C15A5 c15a5 = (C15A5) obj;
        return Intrinsics.areEqual(this.LIZ, c15a5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15a5.LIZIZ);
    }

    public final int hashCode() {
        C15A4 c15a4 = this.LIZ;
        int iHashCode = (c15a4 == null ? 0 : c15a4.hashCode()) * 31;
        C15A4 c15a42 = this.LIZIZ;
        return iHashCode + (c15a42 != null ? c15a42.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeSchemaUIInfo(darkUI=");
        sb.append(this.LIZ);
        sb.append(", lightUI=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C15A4 LIZ() {
        return this.LIZ;
    }

    public final C15A4 LIZIZ() {
        return this.LIZIZ;
    }

    public C15A5() {
        this(null, null);
    }

    public C15A5(C15A4 c15a4, C15A4 c15a42) {
        this.LIZ = c15a4;
        this.LIZIZ = c15a42;
    }
}
