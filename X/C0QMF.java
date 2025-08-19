package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("multi_editor_enable_infini")
/* renamed from: X.0QMF, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QMF {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "multi_editor_enable_infini", 31744, true);
    }
}
