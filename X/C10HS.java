package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.OtherProfileScrollOptExperiment;

@ABKey("comment_count_show_change")
/* renamed from: X.10HS, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10HS {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "comment_count_show_change", 31744, true);
    public static final boolean LIZIZ = OtherProfileScrollOptExperiment.isOptOpened;

    public static boolean LIZ() {
        if (LIZIZ) {
            return LIZ;
        }
        return ABManager.getInstance().getBooleanValue(true, "comment_count_show_change", 31744, true);
    }
}
