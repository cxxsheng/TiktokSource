package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.ad.base.settings.ButtonTextConfig;
import kotlin.jvm.JvmStatic;

@ABKey("ad_button_text_style_config")
/* renamed from: X.0dpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069490dpQ {
    public static final ButtonTextConfig[] LIZ;

    static {
        ButtonTextConfig[] buttonTextConfigArr = {new ButtonTextConfig()};
        ButtonTextConfig[] buttonTextConfigArr2 = (ButtonTextConfig[]) ABManager.getInstance().getValueSafely(true, "ad_button_text_style_config", 31744, ButtonTextConfig[].class, buttonTextConfigArr);
        if (buttonTextConfigArr2 != null) {
            buttonTextConfigArr = buttonTextConfigArr2;
        }
        LIZ = buttonTextConfigArr;
    }

    @JvmStatic
    public static final ButtonTextConfig LIZ(int i) {
        for (ButtonTextConfig buttonTextConfig : LIZ) {
            Integer type = buttonTextConfig.getType();
            if (type != null && type.intValue() == i) {
                return buttonTextConfig;
            }
        }
        return null;
    }
}
