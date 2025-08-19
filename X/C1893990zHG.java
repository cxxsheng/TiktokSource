package X;

import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.image.experiment.ABHangoutHistoryCustomCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zHG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893990zHG {
    public static final void LIZ(LightenImageRequestBuilder lightenImageRequestBuilder, boolean z) {
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        if (z && !ABHangoutHistoryCustomCache.LIZ().getEnable()) {
            return;
        }
        lightenImageRequestBuilder.LJJIJ = CacheChoice.CUSTOM;
        lightenImageRequestBuilder.LJJJJI = "hangout_history_image_cache";
    }
}
