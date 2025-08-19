package X;

import Y.ARunnableS54S1100000_44;
import android.app.Activity;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.web.IWebView;
import com.bytedance.android.ad.rewarded.web.IWebViewMessageListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.ILynxEmbeddedInitService;
import com.ss.android.ad.lynx.api.ILynxEmbeddedInitServiceCreator;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18t0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21467118t0 implements ILynxEmbeddedInitServiceCreator {
    public final VideoAd LIZ;

    @Override // com.ss.android.ad.lynx.api.ILynxEmbeddedInitServiceCreator
    public final ILynxEmbeddedInitService create() {
        return new ILynxEmbeddedInitService() { // from class: X.18vG
            public C21481518vK LIZ;

            @Override // com.ss.android.ad.lynx.api.ILynxEmbeddedInitService
            public final void setInterceptEvent(String str) throws IllegalStateException, JSONException, IOException, SecurityException, IllegalArgumentException {
                C21481518vK c21481518vK = this.LIZ;
                if (c21481518vK != null && str != null && str.length() != 0 && new JSONObject(str).optBoolean("send_pv")) {
                    c21481518vK.LIZJ = false;
                    if (!c21481518vK.LIZIZ) {
                        c21481518vK.LIZIZ = true;
                        ARunnableS54S1100000_44 aRunnableS54S1100000_44 = new ARunnableS54S1100000_44(c21481518vK, 5);
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                            aRunnableS54S1100000_44.run();
                            return;
                        }
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "EmbedWebInterceptPreloadManager_runOnUiThread");
                        transmitHandler.post(aRunnableS54S1100000_44);
                    }
                }
            }

            @Override // com.ss.android.ad.lynx.api.ILynxEmbeddedInitService
            public final IWebView createWebView(Activity activity, String str, String str2, JSONObject jSONObject, boolean z, final IWebViewMessageListener iWebViewMessageListener) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createWebView: activity=");
                sb.append(activity);
                sb.append(" url=");
                sb.append(str2);
                sb.append(" params=");
                sb.append(jSONObject);
                RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
                if (activity != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    InterfaceC1552640qOh interfaceC1552640qOh = new InterfaceC1552640qOh() { // from class: X.18vH
                        @Override // X.InterfaceC1552640qOh
                        public final IWebView LIZ(Activity activity2, String type, String url, JSONObject jSONObject2, VideoAd ad, List list) {
                            final IWebView iWebViewLIZ;
                            InterfaceC21481718vM interfaceC21481718vM;
                            InterfaceC21481818vN interfaceC21481818vN;
                            Intrinsics.checkNotNullParameter(activity2, "activity");
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(url, "url");
                            Intrinsics.checkNotNullParameter(ad, "ad");
                            InterfaceC1552640qOh interfaceC1552640qOh2 = (InterfaceC1552640qOh) BDAServiceManager.getService(InterfaceC1552640qOh.class, null);
                            if (interfaceC1552640qOh2 != null) {
                                iWebViewLIZ = interfaceC1552640qOh2.LIZ(activity2, type, url, jSONObject2, ad, list);
                            } else {
                                iWebViewLIZ = null;
                            }
                            if (iWebViewLIZ != null) {
                                if (Intrinsics.areEqual(type, "playable")) {
                                    return new ViewOnAttachStateChangeListenerC21488318wQ(iWebViewLIZ, activity2, ad);
                                }
                                if (Intrinsics.areEqual(type, "common_webview")) {
                                    return new C21488418wR(iWebViewLIZ) { // from class: X.18vL
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(iWebViewLIZ);
                                            Intrinsics.checkNotNullParameter(iWebViewLIZ, "impl");
                                        }
                                    };
                                }
                            }
                            if (Intrinsics.areEqual(type, "common_webview") && (interfaceC21481818vN = (InterfaceC21481818vN) BDAServiceManager.getService(InterfaceC21481818vN.class, null)) != null) {
                                interfaceC21481818vN.create();
                            }
                            if (Intrinsics.areEqual(type, "playable") && (interfaceC21481718vM = (InterfaceC21481718vM) BDAServiceManager.getService(InterfaceC21481718vM.class, null)) != null) {
                                interfaceC21481718vM.create();
                            }
                            return null;
                        }
                    };
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("createWebView: webViewFactory=");
                    sb2.append(interfaceC1552640qOh);
                    RewardLogUtils.aLogInfo(StringBuilderCache.release(sb2));
                    VideoAd videoAd = this.LIZIZ.LIZ;
                    if (videoAd != null && videoAd.getSdkAbTestParams() != null && this.LIZIZ.LIZ.getSdkAbTestParams().LJIIL()) {
                        this.LIZ = new C21481518vK();
                        try {
                            jSONObject.putOpt("reward_webview_is_preload", Boolean.valueOf(z));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.LynxEmbeddedInitServiceCreatorImpl$LynxEmbeddedInitServiceImpl", "initInterceptPreloadManger", "org/json/JSONException", ProfileManager.VERSION);
                            RewardLogUtils.debug("createEmbeddedContentView() " + e.toString());
                        }
                    }
                    VideoAd videoAd2 = this.LIZIZ.LIZ;
                    ArrayList arrayList = new ArrayList();
                    if (iWebViewMessageListener != null) {
                        arrayList.add(new IJsBridgeMethod(iWebViewMessageListener) { // from class: X.18vI
                            public final IWebViewMessageListener LIZ;
                            public final String LIZIZ;

                            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
                            public final String getName() {
                                return this.LIZIZ;
                            }

                            {
                                Intrinsics.checkNotNullParameter(iWebViewMessageListener, "webViewMessageListener");
                                this.LIZ = iWebViewMessageListener;
                                this.LIZIZ = "onMessageFromWebview";
                            }

                            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
                            public final void handle(JSONObject jSONObject2, IJsBridge jsBridge) throws JSONException {
                                Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
                                if (jSONObject2 == null) {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("code", 0);
                                    jSONObject3.put("msg", "params are empty");
                                    jsBridge.invokeJsCallback(jSONObject3);
                                    return;
                                }
                                String strOptString = jSONObject2.optString("event");
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
                                if (strOptString == null || strOptString.length() == 0) {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("code", 0);
                                    jSONObject4.put("msg", "event is empty");
                                    jsBridge.invokeJsCallback(jSONObject4);
                                }
                                this.LIZ.onMessageFromWebView(strOptString, jSONObjectOptJSONObject);
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("code", 1);
                                jsBridge.invokeJsCallback(jSONObject5);
                            }
                        });
                    }
                    C21481518vK c21481518vK = this.LIZ;
                    if (c21481518vK != null) {
                        arrayList.add(c21481518vK.LIZ);
                    }
                    return interfaceC1552640qOh.LIZ(activity, str, str2, jSONObject, videoAd2, arrayList);
                }
                return null;
            }
        };
    }

    public C21467118t0(VideoAd videoAd) {
        this.LIZ = videoAd;
    }
}
