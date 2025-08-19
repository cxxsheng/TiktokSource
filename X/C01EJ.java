package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("text_view_shadow_opt")
/* renamed from: X.01EJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01EJ {
    public static void LIZ() {
        Keva.getRepo("TextViewOpt").storeInt("text_view_shadow_opt", ABManager.getInstance().getIntValue(true, "text_view_shadow_opt", 31744, 0));
    }
}
