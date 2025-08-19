package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("record_settings_record_toolbar_experiment")
/* renamed from: X.0RDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696600RDz implements InterfaceC696350RDa {
    public static final C696600RDz LIZ = new C696600RDz();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "record_settings_record_toolbar_experiment", 31744, true);
    }
}
