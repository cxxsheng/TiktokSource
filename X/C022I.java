package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C022I {
    @JvmStatic
    public static final String LIZIZ(Map<String, ? extends Object> metaParams) {
        Intrinsics.checkNotNullParameter(metaParams, "metaParams");
        String strEncode = Uri.encode(GsonProtectorUtils.toJson(new Gson(), metaParams));
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }

    @JvmStatic
    public static final Map<String, Object> LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            return (Map) new Gson().fromJson(C022H.LIZIZ(url, "meta_params"), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TV
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ut.met28", "gmet1p", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
