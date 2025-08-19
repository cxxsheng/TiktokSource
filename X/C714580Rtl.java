package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rtl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714580Rtl {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName("key")
    public final String LIZIZ;

    @SerializedName("name")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C714580Rtl)) {
            return false;
        }
        C714580Rtl c714580Rtl = (C714580Rtl) obj;
        return Intrinsics.areEqual(this.LIZ, c714580Rtl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c714580Rtl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c714580Rtl.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushSettingDynamicConfig(icon=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C714580Rtl() {
        this("", "", "");
    }

    public C714580Rtl(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
