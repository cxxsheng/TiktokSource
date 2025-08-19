package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("smart_scan_record_toolbar_experiment")
/* renamed from: X.0Qvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690440Qvv implements InterfaceC696350RDa {
    public static final C690440Qvv LIZ = new C690440Qvv();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "smart_scan_record_toolbar_experiment", 31744, true);
    }
}
