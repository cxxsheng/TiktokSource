package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("auto_caption_edit_toolbar_experiment")
/* renamed from: X.0TsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764710TsQ implements InterfaceC696350RDa {
    public static final C764710TsQ LIZ = new C764710TsQ();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "auto_caption_edit_toolbar_experiment", 31744, true);
    }
}
