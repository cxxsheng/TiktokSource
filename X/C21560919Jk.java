package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.ss.android.ugc.aweme.awemeservice.experiment.AwemeAdDuplicateOptExp;
import com.ss.android.ugc.aweme.awemeservice.experiment.MultiAwemeAdUpdateSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdManager;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.MultipleAwemeRawAdExp;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.19Jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21560919Jk {
    public static volatile C21560919Jk LIZJ;
    public final Map<String, String> LIZ = new ConcurrentHashMap();
    public final InterfaceC21561019Jl LIZIZ;

    public static C21560919Jk LIZJ() {
        if (LIZJ == null) {
            synchronized (C21560919Jk.class) {
                if (LIZJ == null) {
                    LIZJ = new C21560919Jk();
                }
            }
        }
        return LIZJ;
    }

    public C21560919Jk() {
        if (ABManager.getInstance().getBooleanValue(true, "aweme_ad_manager_cache_opt_enable", 31744, false)) {
            this.LIZIZ = new InterfaceC21561019Jl() { // from class: X.1GGY
                public final Cache<String, Aweme> LIZ;

                @Override // X.InterfaceC21561019Jl
                public final int size() {
                    return (int) this.LIZ.size();
                }

                {
                    CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
                    cacheBuilderNewBuilder.LIZLLL();
                    cacheBuilderNewBuilder.LIZ(Runtime.getRuntime().availableProcessors());
                    cacheBuilderNewBuilder.maximumSize(1000L);
                    this.LIZ = cacheBuilderNewBuilder.build();
                }

                @Override // X.InterfaceC21561019Jl
                public final void remove(String str) {
                    this.LIZ.invalidate(str);
                }

                @Override // X.InterfaceC21561019Jl
                public final Aweme get(String str) {
                    return this.LIZ.getIfPresent(str);
                }

                @Override // X.InterfaceC21561019Jl
                public final void LIZ(Aweme aweme, String str) {
                    this.LIZ.put(str, aweme);
                }
            };
        } else {
            this.LIZIZ = new InterfaceC21561019Jl() { // from class: X.0UnN
                public final Map<String, Aweme> LIZ = new ConcurrentHashMap();

                @Override // X.InterfaceC21561019Jl
                public final int size() {
                    return ((ConcurrentHashMap) this.LIZ).size();
                }

                @Override // X.InterfaceC21561019Jl
                public final void remove(String str) {
                    ((ConcurrentHashMap) this.LIZ).remove(str);
                }

                @Override // X.InterfaceC21561019Jl
                public final Aweme get(String str) {
                    return (Aweme) ((ConcurrentHashMap) this.LIZ).get(str);
                }

                @Override // X.InterfaceC21561019Jl
                public final void LIZ(Aweme aweme, String str) {
                    ((ConcurrentHashMap) this.LIZ).put(str, aweme);
                }
            };
        }
    }

    public final Aweme LIZ(String str) {
        if (TextUtils.isEmpty(str) || "0".equals(str) || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.LIZIZ.get(str);
    }

    public final AwemeStatistics LIZIZ(String str) {
        Aweme awemeLIZ;
        if (TextUtils.isEmpty(str) || (awemeLIZ = LIZ(str)) == null) {
            return null;
        }
        AwemeStatistics statistics = awemeLIZ.getStatistics();
        if (statistics == null) {
            AwemeStatistics awemeStatistics = new AwemeStatistics();
            awemeLIZ.setStatistics(awemeStatistics);
            return awemeStatistics;
        }
        return statistics;
    }

    public final void LIZLLL(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        this.LIZIZ.LIZ(aweme, aweme.getAid());
        String strLIZJ = AwemeRawAdExtensions.LIZJ(aweme);
        if (!strLIZJ.isEmpty()) {
            ((ConcurrentHashMap) this.LIZ).put(strLIZJ, aweme.getAid());
        }
    }

    public final Aweme LJ(int i, Aweme aweme) {
        AwemeRawAdManager.INSTANCE.getClass();
        AwemeRawAdManager.LIZJ(i, aweme);
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdFeedLynxCard() != null && awemeRawAdLIZIZ.getAdFeedLynxCard().checkSelf()) {
                aweme.feedEventCardInfo = awemeRawAdLIZIZ.getAdFeedLynxCard().toFeedEventCardInfo();
            }
            Aweme aweme2 = this.LIZIZ.get(aweme.getAid());
            if (aweme2 != null) {
                if ((aweme.getAwemeType() != aweme2.getAwemeType() && ((Boolean) MultiAwemeAdUpdateSetting.LIZ.getValue()).booleanValue()) || aweme2.isBlockAwemeUpdateForSplashAd()) {
                    return aweme2;
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                if (((Boolean) AwemeAdDuplicateOptExp.LIZ.getValue()).booleanValue() && awemeRawAdLIZIZ2 != null && (awemeRawAdLIZIZ == null || !Objects.equals(awemeRawAdLIZIZ2.getCreativeId(), awemeRawAdLIZIZ.getCreativeId()))) {
                    return aweme2;
                }
                aweme2.update(aweme);
                if (MultipleAwemeRawAdExp.LIZ() == 1 && awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ2.getRit() != awemeRawAdLIZIZ.getRit()) {
                    AwemeRawAdExtensions.LJIJI(aweme2, awemeRawAdLIZIZ2);
                }
                return aweme2;
            }
            LIZLLL(aweme);
            List<Aweme> adCandidatesList = aweme.getAdCandidatesList();
            if (adCandidatesList != null) {
                Iterator<Aweme> it = adCandidatesList.iterator();
                while (it.hasNext()) {
                    LIZLLL(it.next());
                }
            }
        }
        return aweme;
    }
}
