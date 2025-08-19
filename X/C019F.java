package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("use_last_publish_music_status_for_single_photo")
/* renamed from: X.019F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019F {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "use_last_publish_music_status_for_single_photo", 31744, false);
    }
}
