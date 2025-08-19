package X;

import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.18nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21432518nQ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ() {
        String strLJJII;
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings == null || (strLJJII = settings.LJJII()) == null || strLJJII.length() <= 0) {
            return null;
        }
        return strLJJII;
    }
}
