package X;

import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.tools.prefetch.IPrefetchResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g82, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157910g82 implements InterfaceC1159510gAc {
    public final C1157010g6a LIZ = new C1157010g6a();

    @Override // X.InterfaceC1159510gAc
    public final void LIZIZ(String str) {
    }

    @Override // X.InterfaceC1159510gAc
    public final void LIZJ(JSONObject jSONObject, final InterfaceC1157920g83 interfaceC1157920g83) throws JSONException {
        if (jSONObject != null) {
            C1157010g6a c1157010g6a = this.LIZ;
            IPrefetchResultListener iPrefetchResultListener = new IPrefetchResultListener() { // from class: X.0g81
                @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener
                public final void onFailed(Throwable throwable) throws JSONException {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    InterfaceC1157920g83 interfaceC1157920g832 = interfaceC1157920g83;
                    if (interfaceC1157920g832 != null) {
                        C1157890g80 c1157890g80 = (C1157890g80) interfaceC1157920g832;
                        if (c1157890g80.LIZ != null) {
                            try {
                                C1160410gC4.LIZJ("LuckyCatBridge3", "prefetch failed, fallback to net request");
                                c1157890g80.LIZ.put("prefetch_error_msg", throwable.toString());
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatNetworkBridge$1", "ofai", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prefetch failed: ");
                        sb.append(c1157890g80.LIZ.optString("url"));
                        C1159330gAK.LIZ(100001, "prefetch_config", StringBuilderCache.release(sb));
                        c1157890g80.LIZLLL.LIZ(c1157890g80.LIZIZ, c1157890g80.LIZ);
                    }
                    this.LIZ.LIZIZ(this);
                }

                @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener
                public final void onSucceed(JSONObject result) throws JSONException {
                    int i;
                    Intrinsics.checkNotNullParameter(result, "result");
                    InterfaceC1157920g83 interfaceC1157920g832 = interfaceC1157920g83;
                    if (interfaceC1157920g832 != null) {
                        C1157890g80 c1157890g80 = (C1157890g80) interfaceC1157920g832;
                        c1157890g80.getClass();
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("error_code", CameraPositionSearchWaitTime.DEFAULT);
                            jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, "success");
                            jSONObject2.put("is_succ", "succ");
                            jSONObject2.put("res_data", new JSONObject(result.optString("raw")));
                            jSONObject2.put("url", c1157890g80.LIZ.optString("url"));
                            int iOptInt = result.optInt("cached", -1);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("prefetch sdk cached is ");
                            sb.append(iOptInt);
                            StringBuilderCache.release(sb);
                            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                            WebView webView = c1157890g80.LIZIZ.getWebView();
                            int i2 = 2;
                            if (iOptInt == 2) {
                                i2 = 1;
                            }
                            luckyCatConfigManager.reportWebViewEvent(webView, "is_prefetch_data", i2);
                            jSONObject2.put("prefetch_status", iOptInt);
                            if (c1157890g80.LIZJ) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            jSONObject2.put("force_request", i);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("prefetch successis force request : ");
                            sb2.append(c1157890g80.LIZJ);
                            sb2.append(" cached : ");
                            sb2.append(iOptInt);
                            StringBuilderCache.release(sb2);
                            c1157890g80.LIZIZ.callback(C1151830fyE.LIZ(1, jSONObject2, "sucess"));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("prefetch success: ");
                            sb3.append(c1157890g80.LIZ.optString("url"));
                            C1159330gAK.LIZJ("prefetch_config", StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("prefetch sdk cached: ");
                            sb4.append(iOptInt);
                            C1160410gC4.LIZJ("LuckyCatBridge3", StringBuilderCache.release(sb4));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatNetworkBridge$1", "onSucceed", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("prefetch JSONException: ");
                            sb5.append(e.getMessage());
                            C1160410gC4.LIZIZ("LuckyCatBridge3", StringBuilderCache.release(sb5));
                        }
                    }
                    this.LIZ.LIZIZ(this);
                }
            };
            c1157010g6a.LIZ(iPrefetchResultListener);
            IPrefetchResultListener listener = iPrefetchResultListener;
            Intrinsics.checkNotNullParameter(listener, "listener");
            String strOptString = jSONObject.optString("method");
            Intrinsics.checkNotNull(strOptString);
            if (!Intrinsics.areEqual(strOptString, FetchV3Method.METHOD_GET) && !Intrinsics.areEqual(strOptString, "post")) {
                listener.onFailed(new Throwable());
            } else {
                jSONObject.put("needCommonParams", true);
            }
        }
    }
}
