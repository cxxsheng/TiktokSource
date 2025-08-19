package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("generic_template_edit_toolbar_experiment")
/* renamed from: X.0TsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764800TsZ implements InterfaceC696350RDa {
    public static final C764800TsZ LIZ = new C764800TsZ();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "generic_template_edit_toolbar_experiment", 31744, true);
    }
}
