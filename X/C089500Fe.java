package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("scan_nothing_detected_hint_config")
/* renamed from: X.00Fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C089500Fe {
    public static final String LIZ;

    static {
        String str = "点击按钮拍照搜索";
        String stringValue = ABManager.getInstance().getStringValue(true, "scan_nothing_detected_hint_config", 31744, "点击按钮拍照搜索");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
