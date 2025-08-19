package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PreloadResources;
import com.ss.android.ugc.aweme.feed.model.SummerCharge;
import java.util.List;

/* renamed from: X.18h7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21393418h7 {
    public static final /* synthetic */ int LIZ = 0;

    public static SummerCharge LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            return awemeRawAdLIZIZ.getSummerCharge();
        }
        return null;
    }

    public static boolean LIZJ(Aweme aweme) {
        boolean z;
        SummerCharge summerChargeLIZ = LIZ(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify: ");
        if (summerChargeLIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (summerChargeLIZ != null) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        PreloadResources preloadResources;
        UrlModel transitionImage;
        List<String> urlList;
        SummerCharge summerChargeLIZ = LIZ(aweme);
        if (summerChargeLIZ != null && (preloadResources = summerChargeLIZ.getPreloadResources()) != null && (transitionImage = preloadResources.getTransitionImage()) != null && (urlList = transitionImage.getUrlList()) != null && (!urlList.isEmpty())) {
            return true;
        }
        return false;
    }
}
