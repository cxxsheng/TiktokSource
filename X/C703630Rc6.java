package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_predict_music_click_use_pitaya")
/* renamed from: X.0Rc6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703630Rc6 {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_predict_music_click_use_pitaya", 31744, false);
    }
}
