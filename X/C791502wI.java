package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_video_pinch_scale")
/* renamed from: X.02wI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C791502wI {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_video_pinch_scale", 31744, true);
    }
}
