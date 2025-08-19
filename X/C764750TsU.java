package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("eraser_edit_toolbar_experiment")
/* renamed from: X.0TsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764750TsU implements InterfaceC696350RDa {
    public static final C764750TsU LIZ = new C764750TsU();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "eraser_edit_toolbar_experiment", 31744, true);
    }
}
