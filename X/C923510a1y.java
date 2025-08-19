package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("live_prestream_follow_button_config")
/* renamed from: X.0a1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923510a1y {
    @JvmStatic
    public static final C923520a1z LIZ() {
        C923520a1z c923520a1z = (C923520a1z) ABManager.getInstance().getValueSafely(true, "live_prestream_follow_button_config", 31744, C923520a1z.class, null);
        if (c923520a1z == null) {
            return new C923520a1z();
        }
        return c923520a1z;
    }
}
