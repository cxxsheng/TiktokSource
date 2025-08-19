package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;

@ABKey("studio_record_media_frame_interval")
/* renamed from: X.019P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019P {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "studio_record_media_frame_interval", 31744, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }
}
