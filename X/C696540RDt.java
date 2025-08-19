package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("filter_record_toolbar_experiment")
/* renamed from: X.0RDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696540RDt implements InterfaceC696350RDa {
    public static final C696540RDt LIZ = new C696540RDt();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "filter_record_toolbar_experiment", 31744, true);
    }
}
