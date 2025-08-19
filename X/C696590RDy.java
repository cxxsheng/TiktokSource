package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("countdown_record_toolbar_experiment")
/* renamed from: X.0RDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696590RDy implements InterfaceC696350RDa {
    public static final C696590RDy LIZ = new C696590RDy();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "countdown_record_toolbar_experiment", 31744, true);
    }
}
