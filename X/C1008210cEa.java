package X;

import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008210cEa {
    public static final LightenImageRequestBuilder LIZ(LightenImageRequestBuilder lightenImageRequestBuilder, boolean z) {
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        if (!z) {
            return lightenImageRequestBuilder;
        }
        lightenImageRequestBuilder.LJJIJ = CacheChoice.CUSTOM;
        lightenImageRequestBuilder.LJJJJI = "search_image_cache";
        return lightenImageRequestBuilder;
    }
}
