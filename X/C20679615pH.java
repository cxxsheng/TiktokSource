package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.15pH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20679615pH {
    @JvmStatic
    public static boolean LIZ() {
        SharedPreferences sharedPreferencesLJ = C0IJF.LJIIL().LJ(AppContextManager.INSTANCE.getApplicationContext());
        if (sharedPreferencesLJ == null) {
            return false;
        }
        return sharedPreferencesLJ.getBoolean("disable_iid_in_share_url", false);
    }
}
