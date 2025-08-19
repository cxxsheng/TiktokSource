package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZC {

    @SerializedName("bubble_title")
    public final String LIZ;

    @SerializedName("bubble_subtitle")
    public final String LIZIZ;

    @SerializedName("bubble_show_seconds")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZC)) {
            return false;
        }
        C0CZC c0czc = (C0CZC) obj;
        return Intrinsics.areEqual(this.LIZ, c0czc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0czc.LIZIZ) && this.LIZJ == c0czc.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReopenBubble(bubbleTitle=");
        sb.append(this.LIZ);
        sb.append(", bubbleSubtitle=");
        sb.append(this.LIZIZ);
        sb.append(", bubbleShowSeconds=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZC() {
        this("看视频,赚金币", "已开启", 3);
    }

    public C0CZC(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
