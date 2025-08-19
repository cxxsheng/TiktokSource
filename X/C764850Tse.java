package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("clip_edit_toolbar_experiment")
/* renamed from: X.0Tse, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764850Tse implements InterfaceC696350RDa {
    public static final C764850Tse LIZ = new C764850Tse();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "clip_edit_toolbar_experiment", 31744, true);
    }
}
