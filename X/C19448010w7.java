package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10w7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19448010w7 {

    @SerializedName("empty_text")
    public final String LIZ;

    @SerializedName("footer_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19448010w7)) {
            return false;
        }
        C19448010w7 c19448010w7 = (C19448010w7) obj;
        return Intrinsics.areEqual(this.LIZ, c19448010w7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19448010w7.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectTabConfig(emptyText=");
        sb.append(this.LIZ);
        sb.append(", footerText=");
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

    public C19448010w7() {
        this("收藏信息仅你可见。\n私密、被拉黑等状态的账号信息会被隐藏", "收藏信息仅你可见。\n私密、被拉黑等状态的账号信息会被隐藏");
    }

    public C19448010w7(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
