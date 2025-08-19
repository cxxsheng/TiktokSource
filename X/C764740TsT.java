package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("text_edit_toolbar_experiment")
/* renamed from: X.0TsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764740TsT implements InterfaceC696350RDa {
    public static final C764740TsT LIZ = new C764740TsT();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "text_edit_toolbar_experiment", 31744, true);
    }
}
