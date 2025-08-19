package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854540XXl {

    @SerializedName("guide_tips_auto_dismiss_time_ms")
    public final long LIZ;

    @SerializedName("guide_tips_close_type")
    public final int LIZIZ;

    @SerializedName("long_press_show_bubble_guide_enable")
    public final boolean LIZJ;

    @SerializedName("long_press_show_bubble_guide_text")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C854540XXl)) {
            return false;
        }
        C854540XXl c854540XXl = (C854540XXl) obj;
        return this.LIZ == c854540XXl.LIZ && this.LIZIZ == c854540XXl.LIZIZ && this.LIZJ == c854540XXl.LIZJ && Intrinsics.areEqual(this.LIZLLL, c854540XXl.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C854540XXl() {
        this(0L, 0, false, "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideTipsConfig(autoDismissTime=");
        sb.append(this.LIZ);
        sb.append(", closeType=");
        sb.append(this.LIZIZ);
        sb.append(", showBubbleGuideEnable=");
        sb.append(this.LIZJ);
        sb.append(", bubbleGuideText='");
        sb.append(this.LIZLLL);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C854540XXl(long j, int i, boolean z, String bubbleGuideText) {
        Intrinsics.checkNotNullParameter(bubbleGuideText, "bubbleGuideText");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = bubbleGuideText;
    }
}
