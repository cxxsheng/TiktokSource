package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.experiment.OptKevaObtainAB;

@ABKey("new_keva_obtain_opt_ab")
/* renamed from: X.0HMP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HMP {
    public static void LIZ() {
        int i = 1;
        int intValue = ABManager.getInstance().getIntValue(true, "new_keva_obtain_opt_ab", 31744, 0);
        if (intValue != 0 || (((Number) OptKevaObtainAB.LIZ.getValue()).intValue() & 4) != 4) {
            i = intValue;
        }
        AppContextManager.INSTANCE.getApplicationContext().getSharedPreferences("new_keva_obtain_opt_ab", 0).edit().putInt("config", i).apply();
    }
}
