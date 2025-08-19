package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("filter_edit_toolbar_experiment")
/* renamed from: X.0TsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764770TsW implements InterfaceC696350RDa {
    public static final C764770TsW LIZ = new C764770TsW();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "filter_edit_toolbar_experiment", 31744, true);
    }
}
