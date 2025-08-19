package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.ad.ab.AdNativeButtonLoadOpt;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeNationalTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193E, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193E {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        List<AdLynxContainerModel> adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
        Object obj = null;
        if (adLynxContainerModel != null) {
            Iterator<T> it = adLynxContainerModel.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((AdLynxContainerModel) next).getLynxType() == 13) {
                    obj = next;
                    break;
                }
            }
            AdLynxContainerModel adLynxContainerModel2 = (AdLynxContainerModel) obj;
            if (adLynxContainerModel2 == null || adLynxContainerModel2.getSceneType() != 3) {
                return false;
            }
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(C146D provider) {
        boolean z;
        boolean z2;
        AwemeRawAd liveAppointment;
        AwemeNationalTask awemeNationalTask;
        AwemeRawAd liveAppointment2;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        if (aweme == null) {
            return false;
        }
        if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getLynxRawData() != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.getLynxButtonUrl() != null) {
            z = true;
        } else {
            z = false;
        }
        AwemeNationalTask awemeNationalTask2 = aweme.getAwemeNationalTask();
        if (awemeNationalTask2 != null && (liveAppointment = awemeNationalTask2.getLiveAppointment()) != null && liveAppointment.getLynxRawData() != null && (awemeNationalTask = aweme.getAwemeNationalTask()) != null && (liveAppointment2 = awemeNationalTask.getLiveAppointment()) != null && liveAppointment2.getLynxButtonUrl() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2 && !AdFeedComponentEnum.SEARCH_LYNX_BUTTON.shouldLoad(provider)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getAdFeedLynxCard() != null) {
            return false;
        }
        if (TextUtils.isEmpty(awemeRawAdLIZIZ.getWebUrl()) && ((!((Boolean) AdNativeButtonLoadOpt.LIZ.getValue()).booleanValue() || TextUtils.isEmpty(awemeRawAdLIZIZ.getOpenUrl())) && !TextUtils.equals(awemeRawAdLIZIZ.getType(), "dial") && !TextUtils.equals(awemeRawAdLIZIZ.getType(), "follow") && ((searchAdData = awemeRawAdLIZIZ.getSearchAdData()) == null || !Intrinsics.areEqual(searchAdData.getEnableRevealButton(), Boolean.TRUE)))) {
            return false;
        }
        if ((awemeRawAdLIZIZ.getButtonStyle() != 0 && awemeRawAdLIZIZ.getButtonStyle() != 1 && awemeRawAdLIZIZ.getButtonStyle() != 2) || !Intrinsics.areEqual(awemeRawAdLIZIZ.getDisableRevealButton(), Boolean.FALSE) || Intrinsics.areEqual("profile", awemeRawAdLIZIZ.getType())) {
            return false;
        }
        return true;
    }
}
