package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("tag_sticker_edit_toolbar_experiment")
/* renamed from: X.0TsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764730TsS implements InterfaceC696350RDa {
    public static final C764730TsS LIZ = new C764730TsS();

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "tag_sticker_edit_toolbar_experiment", 31744, true);
    }
}
