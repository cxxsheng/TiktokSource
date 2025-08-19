package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("scan_qrcode_bottom_hint_default_config")
/* renamed from: X.00Ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C089600Ff {
    public static final String LIZ;

    static {
        String str = "对准二维码自动识别";
        String stringValue = ABManager.getInstance().getStringValue(true, "scan_qrcode_bottom_hint_default_config", 31744, "对准二维码自动识别");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
