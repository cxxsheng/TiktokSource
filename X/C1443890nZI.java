package X;

import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nZI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443890nZI {
    public static boolean LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        Boolean boolLIZ = LivePluginProperties.LIVE_PREVIEW_AUDIENCE_SEE_OTHERS_PROFILE_CURRENT_STATUS.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    @JvmStatic
    public static final void LIZIZ(Boolean bool) {
        if (bool == null) {
            LIZ = true;
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_AUDIENCE_SEE_OTHERS_PROFILE_CURRENT_STATUS;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        LIZ = false;
    }
}
