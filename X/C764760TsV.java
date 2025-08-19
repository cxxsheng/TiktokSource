package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("voice_change_edit_toolbar_experiment")
/* renamed from: X.0TsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764760TsV implements InterfaceC696350RDa {
    public static final C764760TsV LIZ = new C764760TsV();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "voice_change_edit_toolbar_experiment", 31744, true);
    }
}
