package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ai_original_page")
/* renamed from: X.0dlp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067260dlp {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_ai_original_page", 31744, false)) {
            return true;
        }
        return false;
    }
}
