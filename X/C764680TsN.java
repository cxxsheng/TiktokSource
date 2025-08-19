package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ai_enhance_edit_toolbar_experiment")
/* renamed from: X.0TsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764680TsN implements InterfaceC696350RDa {
    public static final C764680TsN LIZ = new C764680TsN();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "ai_enhance_edit_toolbar_experiment", 31744, true);
    }
}
