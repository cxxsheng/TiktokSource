package X;

import com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567480qmd {
    public static final /* synthetic */ int LIZ = 0;

    public static AdLynxContainerModel LIZIZ(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdLynxContainerModel adLynxContainerModel = (AdLynxContainerModel) it.next();
                if (adLynxContainerModel.getLynxType() == 9 || adLynxContainerModel.getLynxType() == 16) {
                    return adLynxContainerModel;
                }
            }
            return null;
        }
        return null;
    }

    public static C1572920qvP LIZ(Aweme aweme) {
        String creativeIdStr;
        String logExtra;
        String string;
        String str;
        Integer numValueOf;
        Long groupId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        List<AdLynxContainerModel> adLynxContainerModel = null;
        if (awemeRawAdLIZIZ != null) {
            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null && (groupId = awemeRawAdLIZIZ3.getGroupId()) != null) {
            string = groupId.toString();
        } else {
            string = null;
        }
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null) {
            adLynxContainerModel = awemeRawAdLIZIZ4.getAdLynxContainerModel();
        }
        AdLynxContainerModel adLynxContainerModelLIZIZ = LIZIZ(adLynxContainerModel);
        if (adLynxContainerModelLIZIZ != null && (numValueOf = Integer.valueOf(adLynxContainerModelLIZIZ.getLynxType())) != null && numValueOf.intValue() == 16) {
            str = "cny_compass";
        } else {
            str = "interaction_space";
        }
        return new C1572920qvP("draw_ad", null, creativeIdStr, logExtra, string, FeedAdTraceLogServiceImpl.LJ().LIZIZ(aweme.getAid()), str, 2);
    }
}
