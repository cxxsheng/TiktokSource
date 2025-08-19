package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("im_chat_live_status_experiment")
/* renamed from: X.0KKG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KKG {

    @Group(isDefault = true, value = "默认")
    public static final C0KKF LIZ = new C0KKF(false, 300000, 150000, 20, true);

    static {
        new C0KKF(false, 300000, 150000, 20, false);
    }

    @JvmStatic
    public static final C0KKF LIZ() {
        return (C0KKF) ABManager.getInstance().getValueSafely(true, "im_chat_live_status_experiment", 31744, C0KKF.class, LIZ);
    }
}
