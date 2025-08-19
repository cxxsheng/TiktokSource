package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("switching_record_toolbar_experiment")
/* renamed from: X.0RDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696580RDx implements InterfaceC696350RDa {
    public static final C696580RDx LIZ = new C696580RDx();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "switching_record_toolbar_experiment", 31744, true);
    }
}
