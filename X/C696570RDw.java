package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("resolution_record_toolbar_experiment")
/* renamed from: X.0RDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696570RDw implements InterfaceC696350RDa {
    public static final C696570RDw LIZ = new C696570RDw();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "resolution_record_toolbar_experiment", 31744, false);
    }
}
