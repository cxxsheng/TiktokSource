package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flash_mob_edit_toolbar_experiment")
/* renamed from: X.0TsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764780TsX implements InterfaceC696350RDa {
    public static final C764780TsX LIZ = new C764780TsX();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "flash_mob_edit_toolbar_experiment", 31744, true);
    }
}
