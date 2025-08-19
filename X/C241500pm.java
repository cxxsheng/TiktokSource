package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("rec_reason_secret_filter_regex")
/* renamed from: X.00pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C241500pm {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("rec_reason_secret_filter_regex", "^(有.+等\\s[0-9]+\\s个共同(朋友|联系人))|(Ta也关注了.+等\\s[0-9]+\\s人)|(Ta是.+等\\s[0-9]+\\s人的(朋友|联系人))|(.+等\\s[0-9]+\\s人是Ta的(朋友|联系人))|(.+等\\s[0-9]+\\s人关注了Ta)$");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
