package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_new_quote_reply_title_prefix")
/* renamed from: X.00jK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C201500jK {
    public static final String LIZ;

    static {
        String str = "回复";
        String stringValue = SettingsManager.getInstance().getStringValue("im_new_quote_reply_title_prefix", "回复");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
