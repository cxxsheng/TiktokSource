package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973550bKg {
    public static String LIZ(boolean z, boolean z2) {
        return z ? z2 ? ProfileManager.VERSION : "3" : z2 ? "2" : "0";
    }

    public static NearbyC2FmpManager LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return NearbyC2FmpManager.LJJLIIIJJI.LIZ(pageType, true);
    }
}
