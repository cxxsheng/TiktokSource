package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

@ABKey("ec_video_to_mall_n_min_grass_type")
/* renamed from: X.00hQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C189700hQ {
    public static final List<String> LIZ;

    static {
        List<String> list;
        try {
            list = (List) ABManager.getInstance().getValueSafely(true, "ec_video_to_mall_n_min_grass_type", 31744, List.class, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.ab.ECVideoToMallNMinGrassType", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            list = null;
        }
        LIZ = list;
    }
}
