package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("smart_beauty_edit_toolbar_experiment")
/* renamed from: X.0Tsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764840Tsd implements InterfaceC696350RDa {
    public static final C764840Tsd LIZ = new C764840Tsd();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "smart_beauty_edit_toolbar_experiment", 31744, true);
    }
}
