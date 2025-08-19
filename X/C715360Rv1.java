package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("publish_save_album_no_watermark")
/* renamed from: X.0Rv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715360Rv1 {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "publish_save_album_no_watermark", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
