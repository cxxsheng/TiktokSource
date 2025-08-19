package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("familiar_recommend_dialog_style")
/* renamed from: X.0110, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0110 {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "familiar_recommend_dialog_style", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
