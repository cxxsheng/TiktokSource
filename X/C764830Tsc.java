package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("share_msg_toolbar_experiment")
/* renamed from: X.0Tsc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764830Tsc implements InterfaceC696350RDa {
    public static final C764830Tsc LIZ = new C764830Tsc();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "share_msg_toolbar_experiment", 31744, true);
    }
}
