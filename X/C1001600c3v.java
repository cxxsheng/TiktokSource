package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Locale;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001600c3v {
    public final NearbyFeedStyle LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1001600c3v) {
            return CheckNpe.checkEqual(((C1001600c3v) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyCombineCacheKey:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nearby_feed_cache_data_");
        sb.append(this.LIZIZ);
        sb.append('_');
        String string = this.LIZ.toString();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        return StringBuilderCache.release(sb);
    }

    public C1001600c3v(NearbyFeedStyle feedStyle, String uid) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = feedStyle;
        this.LIZIZ = uid;
    }
}
