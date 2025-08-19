package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_auto_unselect_current_sticker_sub_track")
/* renamed from: X.0111, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0111 {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_auto_unselect_current_sticker_sub_track", 31744, false);
    }
}
