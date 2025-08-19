package X;

import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.bytedance.ug.sdk.deeplink.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21721419sv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, final InterfaceC21721819sz interfaceC21721819sz, boolean z) {
        Application application;
        InterfaceC1256060igL clipboardHandler;
        String str3 = "";
        try {
            Uri.Builder builderAppendQueryParameter = Uri.parse(str2).buildUpon().appendQueryParameter("zlink", str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(System.currentTimeMillis() / 1000);
            String string = builderAppendQueryParameter.appendQueryParameter("zlink_click_time", StringBuilderCache.release(sb)).build().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "Uri.parse(scheme).buildU…              .toString()");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scheme", string);
            JSONObject jSONObject2 = new JSONObject();
            NetworkUtils networkUtils = C455700HnB.LIZ;
            Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            networkUtils.getClass();
            String strLIZJ = NetworkUtils.LIZJ("https://zlink.toutiao.com/api/cb_e", mapEmptyMap, bytes, 0L, jSONObject2);
            if (strLIZJ == null) {
                String strOptString = jSONObject2.optString("code", "response is null.");
                C21721319su.LIZLLL(-1, strOptString, str, str2);
                C21722019t1.LIZJ(interfaceC21721819sz, -1, strOptString);
                return;
            }
            try {
                JSONObject jSONObject3 = new JSONObject(strLIZJ);
                int iOptInt = jSONObject3.optInt("code", -1);
                String strOptString2 = jSONObject3.optString("message");
                if (iOptInt == 0) {
                    final String strOptString3 = jSONObject3.optString("data");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        if (z && (application = C21722719t8.LIZ) != null && (clipboardHandler = ZlinkApi.INSTANCE.getClipboardHandler()) != null) {
                            clipboardHandler.LJIIJ(application, strOptString3, strOptString3);
                        }
                        C21721319su.LIZLLL(0, "success", str, str2);
                        String str4 = C21722019t1.LIZ;
                        if (C462750HyY.LJ()) {
                            interfaceC21721819sz.onSuccess(strOptString3);
                            return;
                        } else {
                            C462750HyY.LJFF(new Runnable() { // from class: X.19sw
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    interfaceC21721819sz.onSuccess(strOptString3);
                                }
                            });
                            return;
                        }
                    }
                    C21721319su.LIZLLL(-2, "token is empty.", str, str2);
                    C21722019t1.LIZJ(interfaceC21721819sz, -2, "token is empty.");
                    return;
                }
                C21721319su.LIZLLL(iOptInt, strOptString2, str, str2);
                C21722019t1.LIZJ(interfaceC21721819sz, iOptInt, strOptString2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.CBTokenGenerateUtils", "pares1", "org/json/JSONException", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                C21721319su.LIZLLL(-2, message, str, str2);
                String message2 = e.getMessage();
                if (message2 != null) {
                    str3 = message2;
                }
                C21722019t1.LIZJ(interfaceC21721819sz, -2, str3);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.dee.CBTokenGenerateUtils", "realRequestCBToken", "java/lang/Exception", ProfileManager.VERSION);
            String message3 = e2.getMessage();
            if (message3 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append("is not a valid url.");
                message3 = StringBuilderCache.release(sb2);
            }
            C21721319su.LIZLLL(10003, message3, str, str2);
            String message4 = e2.getMessage();
            if (message4 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str2);
                sb3.append("is not a valid url.");
                message4 = StringBuilderCache.release(sb3);
            }
            C21722019t1.LIZJ(interfaceC21721819sz, 10003, message4);
        }
    }
}
