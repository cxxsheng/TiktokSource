package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("scan_add_qrcode_tab")
/* renamed from: X.0Qlo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684170Qlo {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "scan_add_qrcode_tab", 31744, false) || !C2317371Fga.LJJIII.LJLJJLL().isEnable()) {
            z = false;
        }
        LIZ = z;
    }
}
