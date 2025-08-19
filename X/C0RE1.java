package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("wide_angle_record_toolbar_experiment")
/* renamed from: X.0RE1, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RE1 implements InterfaceC696350RDa {
    public static final C0RE1 LIZ = new C0RE1();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "wide_angle_record_toolbar_experiment", 31744, true);
    }
}
