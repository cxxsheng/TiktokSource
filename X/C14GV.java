package X;

import android.util.Pair;
import com.ss.android.ugc.aweme.feed.experiment.AdFeedGaussianBlurExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14GV, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C14GV {
    public final HashMap<String, WeakHashMap<Aweme, C20122613hd>> LIZ;
    public final HashMap<String, Pair<Integer, Integer>> LIZIZ;
    public final C14GX LIZJ;

    public abstract boolean LIZ();

    public abstract int LIZIZ();

    public abstract boolean LIZJ();

    public abstract float LIZLLL();

    public abstract boolean LJFF();

    public abstract boolean LJI();

    public abstract C20122613hd LJII(Aweme aweme, String str, JSONObject jSONObject, WeakHashMap weakHashMap, C20122613hd c20122613hd);

    public abstract boolean LJIIIZ(String str);

    public abstract boolean LJIIJ(String str);

    public abstract boolean LJIIJJI(Integer num);

    public static boolean LJIIIIZZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        if (aweme.isAd() && (((awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ5.pricingType != 2) && AdFeedGaussianBlurExperiment.LIZ().LIZIZ() && AdFeedGaussianBlurExperiment.LIZ().LIZ() == 3)) {
            return true;
        }
        if (aweme.isAd() && (((awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ3.pricingType != 2) && AdFeedGaussianBlurExperiment.LIZ().LIZIZ() && AdFeedGaussianBlurExperiment.LIZ().LIZ() == 1 && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ4.isHardAd())) {
            return true;
        }
        if (aweme.isAd() && (((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.pricingType != 2) && AdFeedGaussianBlurExperiment.LIZ().LIZIZ() && AdFeedGaussianBlurExperiment.LIZ().LIZ() == 2 && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && !awemeRawAdLIZIZ2.isHardAd())) {
            return true;
        }
        return false;
    }

    public C14GV(HashMap<String, WeakHashMap<Aweme, C20122613hd>> adaptResults, HashMap<String, Pair<Integer, Integer>> viewPagerSizeCache, C14GX coldStartAwemeIdHolder) {
        Intrinsics.checkNotNullParameter(adaptResults, "adaptResults");
        Intrinsics.checkNotNullParameter(viewPagerSizeCache, "viewPagerSizeCache");
        Intrinsics.checkNotNullParameter(coldStartAwemeIdHolder, "coldStartAwemeIdHolder");
        this.LIZ = adaptResults;
        this.LIZIZ = viewPagerSizeCache;
        this.LIZJ = coldStartAwemeIdHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20122613hd LJ(int r20, int r21, android.view.View r22, com.ss.android.ugc.aweme.feed.model.Aweme r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14GV.LJ(int, int, android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):X.13hd");
    }
}
