package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("network_retry_policy")
/* renamed from: X.0Fn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404660Fn3 {

    @Group(isDefault = true, value = "disable")
    public static final C404650Fn2 LIZ = new C404650Fn2(null);

    public static C404650Fn2 LIZ() {
        return (C404650Fn2) ABManager.getInstance().getValueSafely(true, "network_retry_policy", 31744, C404650Fn2.class, LIZ);
    }
}
