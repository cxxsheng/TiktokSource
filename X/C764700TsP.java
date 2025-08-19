package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("sticker_edit_toolbar_experiment")
/* renamed from: X.0TsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764700TsP implements InterfaceC696350RDa {
    public static final C764700TsP LIZ = new C764700TsP();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "sticker_edit_toolbar_experiment", 31744, true);
    }
}
