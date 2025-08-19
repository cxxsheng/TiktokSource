package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("theater_use_new_detail_container")
/* renamed from: X.019E, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019E {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "theater_use_new_detail_container", 31744, false);
    }
}
