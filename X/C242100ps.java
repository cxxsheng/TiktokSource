package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("payment_repurchase_ent_bill_schema")
/* renamed from: X.00ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C242100ps {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("payment_repurchase_ent_bill_schema", "sslocal://webcast_redirect?entry=douyin_auto_open_ent_bill");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
