package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flash_record_toolbar_experiment")
/* renamed from: X.0RDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696560RDv implements InterfaceC696350RDa {
    public static final C696560RDv LIZ = new C696560RDv();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "flash_record_toolbar_experiment", 31744, true);
    }
}
