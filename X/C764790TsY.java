package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("brush_edit_toolbar_experiment")
/* renamed from: X.0TsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764790TsY implements InterfaceC696350RDa {
    public static final C764790TsY LIZ = new C764790TsY();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "brush_edit_toolbar_experiment", 31744, true);
    }
}
