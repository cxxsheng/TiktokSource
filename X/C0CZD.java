package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZD {

    @SerializedName("bubble_text")
    public String LIZ;

    @SerializedName("bubble_show_seconds")
    public int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZD)) {
            return false;
        }
        C0CZD c0czd = (C0CZD) obj;
        return Intrinsics.areEqual(this.LIZ, c0czd.LIZ) && this.LIZIZ == c0czd.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EdgeBubbleConf(bubbleText=");
        sb.append(this.LIZ);
        sb.append(", bubbleShowSeconds=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZD() {
        this("再次点击可重新展开", 3);
    }

    public C0CZD(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
