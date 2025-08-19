package X;

import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.experiment.FeedDetailAdSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193D, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193D {
    public static final ArrayList<Long> LIZ = new ArrayList<>();

    public static boolean LIZIZ(Aweme aweme) {
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ;
        ArrayList<Long> arrayList = LIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeId = awemeRawAdLIZIZ.getCreativeId();
        } else {
            creativeId = null;
        }
        return CollectionsKt___CollectionsKt.contains(arrayList, creativeId);
    }

    public static boolean LIZJ(String str) {
        C0LN9.LIZ.getClass();
        if (C0LNA.LIZ(str) && !TextUtils.isEmpty(FeedDetailAdSetting.LIZ().LIZIZ())) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            LIZ.add(Long.valueOf(creativeId.longValue()));
        }
    }

    public static boolean LJFF(Aweme aweme) {
        SuggestWords suggestWords;
        List<SuggestWord> list;
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (suggestWords = aweme.getSuggestWords()) == null || (list = suggestWords.suggestWords) == null) {
            return false;
        }
        for (Object obj : list) {
            if (Intrinsics.areEqual(((SuggestWord) obj).scene, "feed_bottom_rec")) {
                if (obj == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isShowRelatedSearchArea()) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static ValueAnimator LIZ(View view, int i, int i2, long j) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        valueAnimatorOfInt.setDuration(Math.max(j, 0L));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 94));
        return valueAnimatorOfInt;
    }

    public static void LJ(Aweme aweme, String str, String str2, String str3) {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow", null);
        c19818112ZcLJ.LIZLLL("light_feedback", "refer");
        c19818112ZcLJ.LIZJ(str, "enter_method");
        c19818112ZcLJ.LIZJ(str2, "dislike_id");
        c19818112ZcLJ.LIZJ(str3, "dislike_name");
        c19818112ZcLJ.LJIIIZ();
    }
}
