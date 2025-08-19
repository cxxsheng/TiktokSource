package X;

import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.v2.SettingCacheV2;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.Locale;

/* renamed from: X.0aO2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937190aO2 {
    public static final Gson LIZ = C345700Da9.LIZ;

    public static void LIZIZ(SSettingKey sSettingKey, String str) {
        try {
            SettingCacheV2 settingCacheV2 = SettingCacheV2.LIZ;
            String name = sSettingKey.getName();
            Type type = sSettingKey.getType();
            settingCacheV2.getClass();
            SettingCacheV2.LJIIJJI(type, name, str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.SettingCache", "uloc", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(C937180aO1.LIZJ(), String.format(Locale.US, "Illegal value of %s : %s", sSettingKey.getName(), String.valueOf(str)), 0));
        }
    }

    public static Object LIZ(String str, Type type, Object obj, boolean z, boolean z2, boolean z3) {
        if (z2) {
            SettingCacheV2 settingCacheV2 = SettingCacheV2.LIZ;
            boolean z4 = C937100aNt.LIZIZ;
            settingCacheV2.getClass();
            return SettingCacheV2.LJII(str, type, z4);
        }
        SettingCacheV2 settingCacheV22 = SettingCacheV2.LIZ;
        boolean z5 = C937100aNt.LIZIZ;
        settingCacheV22.getClass();
        return SettingCacheV2.LJIIIZ(str, obj, type, z, z5, z3);
    }
}
