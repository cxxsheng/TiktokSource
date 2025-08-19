package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_photo_record_toolbar_experiment")
/* renamed from: X.0RDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696500RDp implements InterfaceC696350RDa {
    public static final C696500RDp LIZ = new C696500RDp();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "live_photo_record_toolbar_experiment", 31744, true);
    }
}
