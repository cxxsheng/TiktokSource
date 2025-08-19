package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("new_contact_guide_img_url")
/* renamed from: X.00pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C241200pj {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("new_contact_guide_img_url", "https://p3.douyinpic.com/obj/aweme-client-static-resource/20221122-154529.png");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
