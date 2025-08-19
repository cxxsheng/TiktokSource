package X;

import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.bytedance.ug.sdk.deeplink.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19tI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21723719tI {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static C21725919te LIZIZ;
    public static C21725819td LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Uri uri, String str) {
        int iEquals;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realReport ");
        sb.append(uri);
        C462740HyX.LIZ("SchemaFirstLaunchReporter", StringBuilderCache.release(sb));
        IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
        if (iZlinkDependLIZ != null) {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.APP_ID, iZlinkDependLIZ.getAppId());
            jSONObject.put("scheme", uri.toString());
            if (str == null) {
                str = iZlinkDependLIZ.getDeviceId();
            }
            jSONObject.put("device_id", str);
            try {
                iEquals = TextUtils.equals(uri.getQueryParameter("_zlink_from_applink"), ProfileManager.VERSION);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.CommonUtils", "isFromAppLink", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                iEquals = 0;
            }
            jSONObject.put("launch_type", iEquals);
            Application applicationLIZ = C21722719t8.LIZ();
            long j = 0;
            if (C21722419t5.LIZLLL == 0) {
                C0IPD.LIZ(applicationLIZ).getClass();
                if (C0IPD.LIZ != null && !TextUtils.isEmpty("first_launch_timestamp")) {
                    j = C0IPD.LIZ.getLong("first_launch_timestamp", 0L);
                }
                C21722419t5.LIZLLL = j;
            }
            jSONObject.put("launch_timestamp", C21722419t5.LIZLLL);
            jSONObject.put("os", "android");
            jSONObject.put("sdk_version", "1.2.4.1-bugfix");
            C462750HyY.LIZ(new Runnable() { // from class: X.0HnF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    NetworkUtils networkUtils = C455700HnB.LIZ;
                    Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                    byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                    Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                    JSONObject jSONObject2 = new JSONObject();
                    networkUtils.getClass();
                    String strLIZJ = NetworkUtils.LIZJ("https://zlink.toutiao.com/api/link_activate", mapEmptyMap, bytes, 0L, jSONObject2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("response is ");
                    sb2.append(strLIZJ);
                    sb2.append('.');
                    C462740HyX.LIZ("SchemaFirstLaunchReporter", StringBuilderCache.release(sb2));
                }
            });
        }
    }
}
