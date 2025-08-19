package X;

import com.bytedance.classroom.hostapi.platform.IHostExperiments;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostExperiments;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.01r1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C504001r1 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        IBaseHostExperiments iBaseHostExperiments = (IBaseHostExperiments) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostExperiments.class));
        if (iBaseHostExperiments != null && iBaseHostExperiments.getIntValue("aweme_classroom_enable_gesture_opt", false, true, 0) == 1) {
            return true;
        }
        return false;
    }
}
