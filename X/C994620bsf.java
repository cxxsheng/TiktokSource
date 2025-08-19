package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.cache.NearbyFeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994620bsf {
    public static C999580c0f LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C999580c0f) ViewModelProviders.of(activity).get(C999580c0f.class);
    }

    public static boolean LIZIZ(C1004280c8F request) {
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(request, "request");
        Lazy lazy = NearbyFeedCacheManager.a;
        if (((Boolean) NearbyFeedCacheManager.a.getValue()).booleanValue()) {
            String str = NearbyFeedCacheManager.h;
            if (str != null && str.length() != 0) {
                if (NearbyFeedCacheManager.j) {
                    NearbyFeedCacheManager.h = null;
                } else {
                    Keva keva = NearbyFeedCacheManager.d;
                    NearbyFeedCacheManager.e = keva.getLong("cache_time", 0L);
                    if (System.currentTimeMillis() - NearbyFeedCacheManager.e > ((Number) NearbyFeedCacheManager.b.getValue()).intValue()) {
                        NearbyFeedCacheManager.h = null;
                        return false;
                    }
                    if (keva.getBoolean("permission", false) == SimpleLocationHelper.Companion.isLocationEnabled()) {
                        NearbyFeedCacheManager.f = keva.getString("city_code", "");
                        if (TextUtils.equals(C1006140cBF.LIZJ(), NearbyFeedCacheManager.f)) {
                            String string = keva.getString("user_id", "");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            NearbyFeedCacheManager.g = string;
                            if (TextUtils.equals(AccountProxyService.userService().getCurUserId(), NearbyFeedCacheManager.g) && !C989900bl3.LJIILJJIL(C999580c0f.e) && !StringUtilsKt.isNonNullOrEmpty(request.LJIIL) && !StringUtilsKt.isNonNullOrEmpty(request.LJII)) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
        if (NearbyFeedPreloadManager.I && (NearbyFeedPreloadManager.x != null || NearbyFeedPreloadManager.v != null)) {
            if (NearbyFeedPreloadManager.p) {
                NearbyFeedPreloadManager.r = "for user login status change";
                return false;
            }
            if (NearbyFeedPreloadManager.x == null) {
                NearbyFeedPreloadManager.r = "for invalid response";
                return false;
            }
            NearbyFeedItemList nearbyFeedItemList = NearbyFeedPreloadManager.v;
            if (nearbyFeedItemList != null && (items = nearbyFeedItemList.getItems()) != null && items.size() >= 1) {
                long jCurrentTimeMillis = System.currentTimeMillis() - NearbyFeedPreloadManager.A;
                NearbyFeedPreloadManager.l = jCurrentTimeMillis;
                if (jCurrentTimeMillis > ((Number) NearbyFeedPreloadManager.b.getValue()).intValue()) {
                    NearbyFeedPreloadManager.r = "for preload aweme expired";
                    return false;
                }
                if (NearbyFeedPreloadManager.k) {
                    NearbyFeedPreloadManager.r = "for l3 change";
                    return false;
                }
                if (!TextUtils.equals(C1006140cBF.LIZJ(), NearbyFeedPreloadManager.D)) {
                    NearbyFeedPreloadManager.r = "for city code change";
                    return false;
                }
                if (NearbyFeedPreloadManager.E != SimpleLocationHelper.Companion.isLocationEnabled()) {
                    NearbyFeedPreloadManager.r = "for location permission change";
                    return false;
                }
                if (!C989900bl3.LJIILJJIL(C999580c0f.e) && !StringUtilsKt.isNonNullOrEmpty(request.LJIIL) && !StringUtilsKt.isNonNullOrEmpty(request.LJII)) {
                    return true;
                }
                NearbyFeedPreloadManager.r = "for insert aweme";
                return false;
            }
            if (NearbyFeedPreloadManager.r.length() == 0) {
                NearbyFeedPreloadManager.r = "for invalid response";
                return false;
            }
        }
        return false;
    }
}
