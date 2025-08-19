package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("familiar_recommend_can_visit_postscript")
/* renamed from: X.019T, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019T {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "familiar_recommend_can_visit_postscript", 31744, false);
    }
}
