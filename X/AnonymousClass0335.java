package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0335, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0335 {

    @SerializedName("aweme")
    public Aweme LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0335) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0335) obj).LIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        if (aweme == null) {
            return 0;
        }
        return aweme.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedSchoolData(aweme=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0335() {
        this(null);
    }

    public final void LIZIZ(Aweme aweme) {
        this.LIZ = aweme;
    }

    public AnonymousClass0335(Aweme aweme) {
        this.LIZ = aweme;
    }
}
