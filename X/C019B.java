package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("my_video_save_album_no_watermark")
/* renamed from: X.019B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019B {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "my_video_save_album_no_watermark", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
