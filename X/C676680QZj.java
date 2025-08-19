package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("publish_cover_edit_expt")
/* renamed from: X.0QZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676680QZj {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "publish_cover_edit_expt", 31744, true)) {
            return true;
        }
        return false;
    }
}
