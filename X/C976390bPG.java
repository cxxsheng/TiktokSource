package X;

import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976390bPG {
    @JvmStatic
    public static NearbyPageConfig LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return NearbyPageConfig.instanceHelper.LIZ(pageType, true);
    }
}
