package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0HK6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HK6 extends C440360H8l {
    public static Integer LIZIZ;

    public static int LJIIIZ() {
        int iIntValue;
        MatchResult matchResultFind$default;
        String value;
        Integer intOrNull;
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return -1;
        }
        Integer num = LIZIZ;
        if (num != null) {
            return num.intValue();
        }
        if (C440360H8l.LJII()) {
            try {
                String strLIZJ = C440360H8l.LIZJ("ro.miui.ui.version.name");
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                matchResultFind$default = Regex.find$default(new Regex("\\d+"), strLIZJ, 0, 2, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.dev18", "gmiuve", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getMiuiVersion: ");
                sb.append(e.getMessage());
                ALog.e("DeviceRomUtils", StringBuilderCache.release(sb));
            }
            if (matchResultFind$default != null && (value = matchResultFind$default.getValue()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            LIZIZ = numValueOf;
            if (numValueOf == null) {
                return -1;
            }
            return numValueOf.intValue();
        }
        try {
            int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(AppContextManager.INSTANCE.getApplicationContext().getPackageManager(), "com.android.launcher", 0).versionCode;
            if (i > 0) {
                return i;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.sho2.dev18", "goppve", "java/lang/Exception", ProfileManager.VERSION);
        }
        RomStatusUtil romStatus = AppWidgetUtils.LIZ.getRomStatus();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        romStatus.getClass();
        return RomStatusUtil.LIZJ(applicationContext);
    }
}
