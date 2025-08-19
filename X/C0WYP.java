package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WYP {

    @SerializedName("dark")
    public final String LIZ;

    @SerializedName("light")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WYP)) {
            return false;
        }
        C0WYP c0wyp = (C0WYP) obj;
        return Intrinsics.areEqual(this.LIZ, c0wyp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0wyp.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadFixPosCellIcon(dark=");
        sb.append(this.LIZ);
        sb.append(", light=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0WYP() {
        this(null, null);
    }

    public C0WYP(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
