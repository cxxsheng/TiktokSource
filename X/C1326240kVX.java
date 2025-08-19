package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0kVX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326240kVX {

    @SerializedName("aweme")
    public Aweme LIZ;

    @SerializedName("use_count")
    public int LIZIZ;

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuetInfo(aweme=");
        sb.append(this.LIZ);
        sb.append(", useCount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
