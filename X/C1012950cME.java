package X;

import android.view.View;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.feed.experiment.NearbyLifeDualInnerLiveShowPreviewExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.service.NearbyFragmentType;

/* renamed from: X.0cME, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012950cME {
    public static void LIZJ(View view) {
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null || !aweme.isAd() || AwemeRawAdExtensions.LIZIZ(aweme).getSystemOrigin() == 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str) {
        if (ABManager.getInstance().getIntValue(true, "poi_nearby_fullscreen_showlive", 31744, 1) == 1) {
            if (NearbyServiceImpl.LIZIZ().LJLLLLLL(str) != NearbyFragmentType.LifeDual || !((Boolean) NearbyLifeDualInnerLiveShowPreviewExperiment.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
