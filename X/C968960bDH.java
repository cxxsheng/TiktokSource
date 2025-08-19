package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968960bDH {

    @SerializedName("aweme_video_item")
    public final C968950bDG LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C968960bDH) && Intrinsics.areEqual(this.LIZ, ((C968960bDH) obj).LIZ);
    }

    public final int hashCode() {
        C968950bDG c968950bDG = this.LIZ;
        if (c968950bDG == null) {
            return 0;
        }
        return c968950bDG.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlCardExtra(aweme_video_item=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C968950bDG LIZ() {
        return this.LIZ;
    }

    public C968960bDH() {
        this(null);
    }

    public C968960bDH(C968950bDG c968950bDG) {
        this.LIZ = c968950bDG;
    }
}
