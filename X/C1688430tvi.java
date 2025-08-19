package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688430tvi {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LIZJ(aweme) && aweme.lvideoBrief == null) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (MLChannelFirstBannerUtils.LJIIJ(aweme) || C942350aWM.LJ(aweme) || Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION) || aweme.lvideoBrief != null || (bool = (Boolean) aweme.getOtherParam("ML_VIDEO_AUTOPLAY")) == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Aweme aweme) {
        if (aweme == null || MLChannelFirstBannerUtils.LJIIJ(aweme) || C942350aWM.LJ(aweme) || !Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION) || !C1688520tvr.LIZJ(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!MLChannelFirstBannerUtils.LJIIJ(aweme) && !C942350aWM.LJ(aweme) && !Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION) && aweme.lvideoBrief != null) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (MLChannelFirstBannerUtils.LJIIJ(aweme) || C942350aWM.LJ(aweme) || Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION) || aweme.lvideoBrief != null) {
            return false;
        }
        Boolean bool = (Boolean) aweme.getOtherParam("ML_VIDEO_AUTOPLAY");
        if ((bool != null && bool.booleanValue()) || aweme.getAwemeType() == 145) {
            return false;
        }
        return true;
    }
}
