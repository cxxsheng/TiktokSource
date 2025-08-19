package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbySnackBarHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0bwh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997120bwh {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme != null && aweme.getMallLiveResourceInfo() != null && !C986890bgC.LIZLLL(aweme)) {
            return true;
        }
        return false;
    }

    public static Map LIZ(Aweme aweme) {
        NearbyVideoAttribute nearbyVideoAttribute;
        String str;
        if (aweme != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null && (str = nearbyVideoAttribute.snackbar) != null) {
            NearbySnackBarHelper nearbySnackBarHelper = NearbySnackBarHelper.LIZ;
            try {
                Map<String, ? extends Object> mapLJIIJ = C021S.LJIIJ(new JSONObject(str));
                NearbySnackBarHelper.LJFF = mapLJIIJ;
                return mapLJIIJ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ut.awe133", "gsna2barcon", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static boolean LIZJ(Aweme aweme) {
        NearbyVideoAttribute nearbyVideoAttribute;
        List<NearbyVideoAttribute.NearbyTags> list;
        NearbyVideoAttribute nearbyVideoAttribute2;
        if (C00CJ.LIZ) {
            if (aweme == null || (nearbyVideoAttribute2 = aweme.nearbyVideoAttribute) == null) {
                return false;
            }
            return nearbyVideoAttribute2.isGuideAweme;
        }
        if (aweme == null || (nearbyVideoAttribute = aweme.nearbyVideoAttribute) == null || (list = nearbyVideoAttribute.nearbyTags) == null || !(!list.isEmpty())) {
            return false;
        }
        return true;
    }
}
