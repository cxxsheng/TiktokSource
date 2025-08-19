package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

@ABKey("ec_live_to_mall_support_tab")
/* renamed from: X.00hV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C190200hV {
    public static final List<String> LIZ;

    static {
        List<String> list;
        try {
            list = (List) ABManager.getInstance().getValueSafely(true, "ec_live_to_mall_support_tab", 31744, List.class, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.ab.ECLiveToMallSupportTab", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            list = null;
        }
        LIZ = list;
    }
}
