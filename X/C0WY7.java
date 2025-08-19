package X;

import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WY7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WY7 {
    public static final LightenImageRequestBuilder LIZ(LightenImageRequestBuilder lightenImageRequestBuilder, String tag, String businessId) {
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeSideBar_");
        sb.append(businessId);
        sb.append('_');
        sb.append(tag);
        lightenImageRequestBuilder.callerId(StringBuilderCache.release(sb));
        return lightenImageRequestBuilder;
    }
}
