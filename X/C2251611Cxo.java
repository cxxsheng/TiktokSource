package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251611Cxo {
    public static boolean LIZ(Context context, MainTabPreferences mainTabPreferences) {
        if (mainTabPreferences == null) {
            mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(context, MainTabPreferences.class);
        }
        if (AppContextManager.INSTANCE.isPreinstall()) {
            if (!PreinstallUtils.LIZIZ(context)) {
                Intrinsics.checkNotNull(mainTabPreferences);
                mainTabPreferences.setShouldShowPrivacyPolicyDialog(false);
            }
            return false;
        }
        Intrinsics.checkNotNull(mainTabPreferences);
        return mainTabPreferences.getShouldShowPrivacyPolicyDialog(true);
    }
}
