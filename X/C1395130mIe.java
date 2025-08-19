package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("decoration_toolbar_experiment")
/* renamed from: X.0mIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395130mIe implements InterfaceC696350RDa {
    public static final C1395130mIe LIZ = new C1395130mIe();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "decoration_toolbar_experiment", 31744, true);
    }
}
