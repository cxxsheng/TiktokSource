package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("ttnet_thread_dynamic_config")
/* renamed from: X.12lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19894612lx {

    @Group(isDefault = true, value = "disable")
    public static final C19894512lw LIZ = new C19894512lw(0, null, null, true);

    public static C19894512lw LIZ() {
        return (C19894512lw) ABManager.getInstance().getValueSafely(true, "ttnet_thread_dynamic_config", 31744, C19894512lw.class, LIZ);
    }
}
