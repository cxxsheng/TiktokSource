package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("creative_video_quality_ui_debug_switch")
/* renamed from: X.019Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019Q {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "creative_video_quality_ui_debug_switch", 31744, false);
    }
}
