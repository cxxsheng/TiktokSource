package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleGuideKeva;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bi1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988020bi1 {
    public boolean LIZ;
    public final NearbyFeedStyleGuideKeva LIZIZ;

    public final boolean LIZIZ() {
        if (!this.LIZ) {
            return false;
        }
        NearbyFeedStyleGuideKeva nearbyFeedStyleGuideKeva = this.LIZIZ;
        NearbyFeedStyle feedStyle = NearbyFeedStyle.FULL;
        if (nearbyFeedStyleGuideKeva.LJ(feedStyle)) {
            return false;
        }
        NearbyFeedStyleGuideKeva nearbyFeedStyleGuideKeva2 = this.LIZIZ;
        nearbyFeedStyleGuideKeva2.getClass();
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Keva keva = nearbyFeedStyleGuideKeva2.LIZ;
        String strName = feedStyle.name();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nearbyFeedStyleGuideKeva2.LIZLLL());
        sb.append("_has_done_first_guide_");
        sb.append(strName);
        boolean z = keva.getBoolean(StringBuilderCache.release(sb), false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("shouldShowFullDialogAnim doneFirst : ");
        boolean z2 = !z;
        sb2.append(z2);
        StringBuilderCache.release(sb2);
        return z2;
    }

    public C988020bi1(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZIZ = new NearbyFeedStyleGuideKeva(pageType);
    }

    public final void LIZ(NearbyFeedStyle feedStyle) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        NearbyFeedStyleGuideKeva nearbyFeedStyleGuideKeva = this.LIZIZ;
        nearbyFeedStyleGuideKeva.getClass();
        Keva keva = nearbyFeedStyleGuideKeva.LIZ;
        String strName = feedStyle.name();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nearbyFeedStyleGuideKeva.LIZLLL());
        sb.append("_has_click_switch_");
        sb.append(strName);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }
}
