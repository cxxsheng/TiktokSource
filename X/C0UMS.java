package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0UMS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UMS {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C0UMS();
    }

    @JvmStatic
    public static final int LIZ() {
        int intValue = ABManager.getInstance().getIntValue(true, "long_press_trigger_duration", 31744, LivePhotoEditExperiments.DEFAULT);
        if (intValue <= 0) {
            return LivePhotoEditExperiments.DEFAULT;
        }
        return intValue;
    }
}
