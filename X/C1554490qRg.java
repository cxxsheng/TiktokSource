package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554490qRg {
    static {
        new C1554490qRg();
    }

    @JvmStatic
    public static final boolean LIZ(AwemeRawAd awemeRawAd) {
        String nativeSiteAdInfo;
        String strOptString;
        if (awemeRawAd == null || awemeRawAd.getNativeSiteConfig() == null || (nativeSiteAdInfo = awemeRawAd.getNativeSiteAdInfo()) == null) {
            return false;
        }
        try {
            strOptString = new JSONObject(nativeSiteAdInfo).optString("json_url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.uti.lyn119", "shopre3d", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            strOptString = "";
        }
        if (strOptString.length() <= 0) {
            return false;
        }
        return true;
    }
}
