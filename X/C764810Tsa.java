package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("publish_settings_edit_toolbar_experiment")
/* renamed from: X.0Tsa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764810Tsa implements InterfaceC696350RDa {
    public static final C764810Tsa LIZ = new C764810Tsa();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "publish_settings_edit_toolbar_experiment", 31744, true);
    }
}
