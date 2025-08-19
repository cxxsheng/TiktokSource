package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_replace_music_multi_times")
/* renamed from: X.0Tqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763740Tqr {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_replace_music_multi_times", 31744, false);
    }
}
