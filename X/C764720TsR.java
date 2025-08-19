package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("effect_edit_toolbar_experiment")
/* renamed from: X.0TsR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764720TsR implements InterfaceC696350RDa {
    public static final C764720TsR LIZ = new C764720TsR();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "effect_edit_toolbar_experiment", 31744, true);
    }
}
