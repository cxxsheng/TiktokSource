package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.ui.parallax.BDASplashParallaxStrategy;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.18XH, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XH {
    public static boolean LIZ() {
        int i = BDASplashParallaxStrategy.LJJIJ;
        if (i == 0) {
            JSONArray jSONArray = C18WZ.LIZLLL().LJJII;
            if (jSONArray == null) {
                return false;
            }
            String BRAND = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String lowerCase = BRAND.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (Intrinsics.areEqual(lowerCase, jSONArray.get(i2))) {
                    BDASplashParallaxStrategy.LJJIJ = 1;
                    return true;
                }
            }
            return false;
        }
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("enable", z);
            C18WR c18wrLJII = C18WR.LJII();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            C21344018Xz c21344018Xz = c18wrLJII.LIZ;
            c21344018Xz.storeString("key_parallax_fallback_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            c21344018Xz.apply();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.ui.parallax.BDASplashParallaxStrategy$Companion", "storeSensorStatus", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
