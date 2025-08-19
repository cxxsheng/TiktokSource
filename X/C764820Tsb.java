package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("crop_toolbar_experiment")
/* renamed from: X.0Tsb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764820Tsb implements InterfaceC696350RDa {
    public static final C764820Tsb LIZ = new C764820Tsb();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "crop_toolbar_experiment", 31744, true);
    }
}
