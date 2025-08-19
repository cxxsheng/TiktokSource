package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jLR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281540jLR {

    @SerializedName("xbiz_local_check_url")
    public final String LIZ;

    @SerializedName("xbiz_make_chat_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1281540jLR)) {
            return false;
        }
        C1281540jLR c1281540jLR = (C1281540jLR) obj;
        return Intrinsics.areEqual(this.LIZ, c1281540jLR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1281540jLR.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(xbizLocalCheckUrl=");
        sb.append(this.LIZ);
        sb.append(", xbizMakeChatUrl=");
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

    public C1281540jLR() {
        this(null, null);
    }

    public C1281540jLR(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
