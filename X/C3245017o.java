package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ecom_search_play_silently_type")
/* renamed from: X.017o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3245017o {
    @JvmStatic
    public static final boolean LIZ(String scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            int intValue = ABManager.getInstance().getIntValue(true, "ecom_search_play_silently_type", 31744, 0);
            if (Intrinsics.areEqual(scene, "search_ecommerce") && intValue != 0 && (intValue != 2 || z)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.abs1.sea454", "ismut", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
