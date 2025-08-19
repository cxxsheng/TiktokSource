package X;

import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973560bKh {
    @JvmStatic
    public static GrouponHomePageRepository LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return GrouponHomePageRepository.LJIIIZ.LIZ(pageType, true);
    }
}
