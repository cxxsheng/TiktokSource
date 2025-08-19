package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2PreloadConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982530bZA {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public String LJ;
    public boolean LJFF;
    public String LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;
    public boolean LJIIJ;
    public volatile boolean LJIIJJI;
    public final Keva LJIIL;
    public volatile NearbyFeedItemList LJIILIIL;
    public volatile List<C976630bPe> LJIILJJIL;
    public volatile FeedTabConfig LJIILL;
    public volatile NearbySettingResponse LJIILLIIL;
    public volatile C975320bNX LJIIZILJ;
    public volatile String LJIJ;
    public long LJIJI;
    public final NearbyC2FeedCacheManager LJIJJ;

    public final void LIZ() {
        this.LJIILLIIL = null;
        this.LJIIIIZZ = false;
        this.LJIIL.storeString("setting_response", "");
        this.LJIIL.storeBoolean("is_cache_diamond", true);
    }

    public final void LIZIZ() {
        this.LJII = false;
        this.LJIILIIL = null;
        this.LJIIL.storeString("feed_cache_data", "");
        this.LJIIL.storeBoolean("is_cache_feed", false);
    }

    public final void LIZJ() {
        this.LJIIJ = false;
        this.LJIIZILJ = null;
        this.LJIIL.storeString("saas_feed_cache_data", "");
        this.LJIIL.storeBoolean("is_cache_saas_feed", false);
    }

    public final boolean LJ() {
        boolean z;
        this.LJIJI = System.currentTimeMillis() - this.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTimeOut cacheTime ");
        if (this.LJIJI > this.LIZ) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(": ");
        sb.append(this.LJIJI);
        sb.append(" start time: ");
        sb.append(this.LJIIIZ);
        StringBuilderCache.release(sb);
        if (this.LJIJI > this.LIZ) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL(int i) {
        List<C976630bPe> diamondCardList;
        if (!this.LIZJ) {
            return false;
        }
        if (this.LJIIJJI) {
            if (i != 1) {
                if (i != 2) {
                    if (!this.LJIIJ || this.LJIIZILJ == null) {
                        return false;
                    }
                } else if (!this.LJIIIIZZ || this.LJIILLIIL == null) {
                    return false;
                }
            } else if (!this.LJII || this.LJIILIIL == null) {
                return false;
            }
            if (LJ()) {
                LIZIZ();
                LIZ();
                LIZJ();
                this.LJIJ = "for cache time out";
                return false;
            }
            if (!TextUtils.equals(C1006140cBF.LIZJ(), this.LJ)) {
                this.LJIJ = "for city code change";
                return false;
            }
            if (this.LJFF != SimpleLocationHelper.Companion.isLocationEnabled()) {
                this.LJIJ = "for location permission change";
                return false;
            }
            if (TextUtils.equals(AccountProxyService.userService().getCurUserId(), this.LJI)) {
                return true;
            }
            this.LJIJ = "for user changed";
            return false;
        }
        if (i == 1) {
            boolean z = this.LJIIL.getBoolean("is_cache_feed", false);
            this.LJII = z;
            if (!z) {
                return false;
            }
            try {
                this.LJIILIIL = (NearbyFeedItemList) GsonUtil.fromJson(this.LJIIL.getString("feed_cache_data", ""), NearbyFeedItemList.class);
                NearbyFeedItemList nearbyFeedItemList = this.LJIILIIL;
                if (nearbyFeedItemList != null) {
                    diamondCardList = nearbyFeedItemList.getDiamondCardList();
                } else {
                    diamondCardList = null;
                }
                this.LJIILJJIL = diamondCardList;
                if (this.LJIILIIL == null) {
                    this.LJIJ = "for local data err";
                    return false;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.nea6", "iscanusecad", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("for local data err:");
                sb.append(th.getMessage());
                this.LJIJ = StringBuilderCache.release(sb);
                return false;
            }
        } else {
            boolean z2 = this.LJIIL.getBoolean("is_cache_diamond", false);
            this.LJIIIIZZ = z2;
            if (!z2) {
                return false;
            }
            try {
                this.LJIILLIIL = (NearbySettingResponse) GsonUtil.fromJson(this.LJIIL.getString("setting_response", ""), NearbySettingResponse.class);
                if (this.LJIILLIIL == null) {
                    return false;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.c2.pre1.nea6", "iscanusecad", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("for local data err:");
                sb2.append(th2.getMessage());
                this.LJIJ = StringBuilderCache.release(sb2);
                return false;
            }
        }
        this.LJIIIZ = this.LJIIL.getLong("cache_time", 0L);
        if (LJ()) {
            LIZIZ();
            LIZ();
            LIZJ();
            this.LJIJ = "for cache time out";
            return false;
        }
        boolean z3 = this.LJIIL.getBoolean("permission", false);
        this.LJFF = z3;
        if (z3 != SimpleLocationHelper.Companion.isLocationEnabled()) {
            this.LJIJ = "for location permission change";
            return false;
        }
        this.LJ = this.LJIIL.getString("city_code", "");
        if (!TextUtils.equals(C1006140cBF.LIZJ(), this.LJ)) {
            this.LJIJ = "for city code change";
            return false;
        }
        String string = this.LJIIL.getString("user_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LJI = string;
        if (TextUtils.equals(AccountProxyService.userService().getCurUserId(), this.LJI)) {
            return true;
        }
        this.LJIJ = "for user changed";
        return false;
    }

    public C982530bZA(NearbyC2PreloadConfig config, NearbyPageType pageType) {
        boolean z;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = config.getCachingValidTime();
        this.LIZIZ = config.getCachingNeedUpdateTime();
        if (config.isCaching() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        this.LIZLLL = config.getCacheNoMob() == 1;
        this.LJI = "";
        this.LJIIL = C1002590c5W.LIZJ(pageType, "nearby_c2_preload_cache");
        this.LJIJ = "";
        C972830bJW<NearbyC2FeedCacheManager> c972830bJW = NearbyC2FeedCacheManager.LJIJ;
        this.LJIJJ = C974970bMy.LIZ(pageType);
    }
}
