package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("more_toolbar_experiment")
/* renamed from: X.0mIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395110mIc implements InterfaceC696350RDa {
    public static final C1395110mIc LIZ = new C1395110mIc();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "more_toolbar_experiment", 31744, true);
    }
}
