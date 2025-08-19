package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ST, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ST {

    @SerializedName("key")
    public String LIZ;

    @SerializedName("value")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01ST)) {
            return false;
        }
        C01ST c01st = (C01ST) obj;
        return Intrinsics.areEqual(this.LIZ, c01st.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01st.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeTextStruct(key=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C01ST() {
        this("", "");
    }

    public final CharSequence LIZ() {
        String str = this.LIZ;
        if (str != null && str.length() > 6) {
            String str2 = this.LIZ;
            if (str2 != null) {
                String strSubstring = str2.substring(0, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
            return null;
        }
        return this.LIZ;
    }

    public C01ST(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
