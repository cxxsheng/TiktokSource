package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("ls_comprehensive_craftsman_redirect_settings")
/* renamed from: X.084F, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084F {
    public static final C084E LIZ;

    static {
        new C084F();
        C084E c084e = new C084E(Boolean.FALSE, CollectionsKt__CollectionsKt.arrayListOf("scan_craftsman_identity_code", "scan_craftsman_transaction_code"), CollectionsKt__CollectionsKt.arrayListOf("scan_craftsman_identity_code", "scan_craftsman_transaction_code"));
        C084E c084e2 = (C084E) SettingsManager.getInstance().getValueSafely("ls_comprehensive_craftsman_redirect_settings", C084E.class, c084e);
        if (c084e2 != null) {
            c084e = c084e2;
        }
        LIZ = c084e;
    }
}
