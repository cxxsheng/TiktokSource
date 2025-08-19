package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("speed_record_toolbar_experiment")
/* renamed from: X.0Qjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682890Qjk implements InterfaceC696350RDa {
    public static final C682890Qjk LIZ = new C682890Qjk();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "speed_record_toolbar_experiment", 31744, true);
    }
}
