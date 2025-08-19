package X;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HHZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHZ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (Settings.Secure.getInt(context.getApplicationContext().getContentResolver(), "accessibility_enabled") == 1) {
                String audioAccessibilityServiceName = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAudioAccessibilityServiceName();
                Intrinsics.checkNotNullExpressionValue(audioAccessibilityServiceName, "getAudioAccessibilityServiceName(...)");
                String str = context.getPackageName() + '/' + audioAccessibilityServiceName;
                String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getApplicationContext().getContentResolver(), "enabled_accessibility_services");
                if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString != null) {
                    TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
                    simpleStringSplitter.setString(strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString);
                    while (simpleStringSplitter.hasNext()) {
                        if (TextUtils.equals(simpleStringSplitter.next(), str)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        } catch (Settings.SettingNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.se.acc12", "isaccseto", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
        }
        return false;
    }
}
