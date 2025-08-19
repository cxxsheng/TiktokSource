package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("infini_beauty_edit_toolbar_experiment")
/* renamed from: X.0TsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764690TsO implements InterfaceC696350RDa {
    public static final C764690TsO LIZ = new C764690TsO();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "infini_beauty_edit_toolbar_experiment", 31744, true);
    }
}
