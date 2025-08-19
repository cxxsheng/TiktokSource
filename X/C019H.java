package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("disable_auto_music_selection_for_single_photo_optimize_memory")
/* renamed from: X.019H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019H {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "disable_auto_music_selection_for_single_photo_optimize_memory", 31744, false);
    }
}
