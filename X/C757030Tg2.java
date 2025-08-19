package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("cutsame_resolution_flag")
/* renamed from: X.0Tg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757030Tg2 {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "cutsame_resolution_flag", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
