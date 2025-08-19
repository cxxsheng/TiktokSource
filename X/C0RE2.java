package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("studio_enable_editor_beauty")
/* renamed from: X.0RE2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RE2 {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "studio_enable_editor_beauty", 31744, false);
    }
}
