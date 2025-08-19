package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("beauty_record_toolbar_experiment")
/* renamed from: X.0QpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C686320QpH implements InterfaceC696350RDa {
    public static final C686320QpH LIZ = new C686320QpH();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "beauty_record_toolbar_experiment", 31744, true);
    }
}
