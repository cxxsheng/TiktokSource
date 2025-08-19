package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("scan_bottom_hint_default_config")
/* renamed from: X.00Fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C089400Fd {
    public static final String LIZ;

    static {
        String str = "识别二维码 / 商品 / 题目 / 动植物等";
        String stringValue = ABManager.getInstance().getStringValue(true, "scan_bottom_hint_default_config", 31744, "识别二维码 / 商品 / 题目 / 动植物等");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
