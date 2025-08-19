package X;

import O.O;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.falconx.utils.MimeUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.model.ContainerType;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.bytedance.ug.sdk.luckycat.impl.model.PluginState;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1157710g7i implements InterfaceC1150110fvS {
    public final String a;
    public final HandlerC1150100fvR b;
    public PageInfo c;
    public WebView d;
    public boolean e;
    public boolean f;
    public ContainerType g;
    public boolean h;
    public final InterfaceC1152050fya i;

    @Override // X.InterfaceC1150110fvS
    public final void handleMsg(Message message) {
    }

    public final void LJIIIZ() {
        PageInfo pageInfo = this.c;
        if (pageInfo != null) {
            if (pageInfo.LJJIIJ != -1) {
                pageInfo.LJJIZ = true;
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            pageInfo.LJJIIJ = jCurrentTimeMillis;
            long j = pageInfo.LJIJ;
            if (j == -1) {
                pageInfo.LJJIZ = true;
                return;
            }
            pageInfo.LJIJI = jCurrentTimeMillis - j;
            long j2 = pageInfo.LJJII;
            if (j2 == -1) {
                pageInfo.LJJIZ = true;
            } else {
                pageInfo.LJJIIZ = jCurrentTimeMillis - j2;
            }
        }
    }

    public final void LJIIJ() {
        PageInfo pageInfo = this.c;
        if (pageInfo != null) {
            pageInfo.getClass();
            pageInfo.LJJJ = PageInfo.PAGE_LOAD_STATUS.LOAD_TEMPLATE_SUCCESS;
            if (pageInfo.LJJII != -1) {
                pageInfo.LJJIZ = true;
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            pageInfo.LJJII = jCurrentTimeMillis;
            long j = pageInfo.LJIJ;
            if (j == -1) {
                pageInfo.LJJIZ = true;
                return;
            }
            pageInfo.LJJIII = jCurrentTimeMillis - j;
            long j2 = pageInfo.LJJIJLIJ;
            if (j2 == -1) {
                return;
            }
            pageInfo.LJJIL = jCurrentTimeMillis - j2;
        }
    }

    public final void LJIIL() {
        PageInfo pageInfo = this.c;
        if (pageInfo != null) {
            pageInfo.LJII = false;
            if (pageInfo.LJIIIZ) {
                C1160410gC4.LIZJ("PageInfo", "onPageOut return");
            } else {
                pageInfo.LJIIIZ = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = pageInfo.LJFF;
                if (j != -1) {
                    pageInfo.LJIIJ = jCurrentTimeMillis - j;
                    JSONObject curAppStatus = LuckyCatConfigManager.getInstance().getCurAppStatus();
                    pageInfo.LJIIL = curAppStatus;
                    if (curAppStatus != null) {
                        try {
                            PageInfo.PAGE_LOAD_STATUS page_load_status = pageInfo.LJJJ;
                            if (page_load_status != null) {
                                curAppStatus.put("cur_page_load_status", page_load_status.value);
                            } else {
                                curAppStatus.put("cur_page_load_status", PageInfo.PAGE_LOAD_STATUS.UNKNOWN.value);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.we.PageInfo", "onPageOut", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(this.c.LJIIJJI)) {
                this.b.post(new Runnable() { // from class: X.0g7j
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        if (TextUtils.isEmpty(this.a.c.LJIIJJI)) {
                            C1157710g7i c1157710g7i = this.a;
                            PageInfo pageInfo2 = c1157710g7i.c;
                            c1157710g7i.getClass();
                            if (!LifecycleManager.getInstance().isAppForeground()) {
                                str = "background";
                            } else {
                                str = "open_new_page";
                                if (c1157710g7i.e && !c1157710g7i.f) {
                                    str = "tab_change";
                                }
                            }
                            pageInfo2.LJIIJJI = str;
                        }
                    }
                });
            }
        }
    }

    public final void LJIILIIL() throws JSONException {
        JSONObject jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ug_sdk_luckycat_page_show_success;common_params:");
        sb.append(LJFF(this.c));
        C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        try {
            jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF(this.c)));
        } catch (JSONException e) {
            e = e;
            jSONObject = null;
        }
        try {
            jSONObject.put("duration", jCurrentTimeMillis);
        } catch (JSONException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendPageShowSuccessEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_show_success", jSONObject);
            LJIILL(0, "", true);
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_show_success", jSONObject);
        LJIILL(0, "", true);
    }

    public final void LJIJ() {
        JSONObject jSONObject;
        PageInfo pageInfo = this.c;
        if (pageInfo != null) {
            pageInfo.LJI = System.currentTimeMillis();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ug_sdk_luckycat_page_loading_show;common_params:");
        sb.append(LJFF(this.c));
        C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        try {
            jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF(this.c)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sloa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = null;
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_loading_show", jSONObject);
        PageInfo pageInfo2 = this.c;
        if (pageInfo2 != null) {
            pageInfo2.LJIILLIIL = "show_loading";
        }
    }

    public C1157710g7i(String str) {
        HandlerC1150100fvR handlerC1150100fvR = new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC1150100fvR, "PageHook_<init>_mMainHandler");
        this.b = handlerC1150100fvR;
        this.f = false;
        this.h = false;
        this.a = str;
    }

    public static void LIZ(JSONObject jSONObject) {
        try {
            JSONObject curAppStatus = LuckyCatConfigManager.getInstance().getCurAppStatus();
            if (curAppStatus == null) {
                return;
            }
            jSONObject.put("app_status", curAppStatus);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.we.PageHook", "appendAppStatus", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C1157710g7i(InterfaceC1152050fya interfaceC1152050fya) {
        HandlerC1150100fvR handlerC1150100fvR = new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC1150100fvR, "PageHook_<init>_mMainHandler");
        this.b = handlerC1150100fvR;
        this.f = false;
        this.h = false;
        this.i = interfaceC1152050fya;
        this.a = interfaceC1152050fya.getContainerID();
    }

    public final void LIZIZ(JSONObject jSONObject) {
        JSONObject jSONObject2;
        C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", "container_create_duration");
        try {
            jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF(this.c)));
        } catch (Throwable th) {
            th = th;
            jSONObject2 = null;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.has(next)) {
                    jSONObject2.put(next, jSONObject.get(next));
                }
            }
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "containerCreatedDuration", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_container_created_duration", jSONObject2);
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_container_created_duration", jSONObject2);
    }

    public final void LIZLLL(int i) {
        JSONObject jSONObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ug_sdk_luckycat_page_error_page_click_;common_params:");
        sb.append(LJFF(this.c));
        C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        try {
            jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF(this.c)));
            try {
                jSONObject.put("error_code", i);
            } catch (JSONException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "errorPageClick", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_error_page_click", jSONObject);
            }
        } catch (JSONException e2) {
            e = e2;
            jSONObject = null;
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_error_page_click", jSONObject);
    }

    public final void LJII(String str) {
        JSONObject jSONObject;
        if (this.c.LJIIIIZZ == ContainerType.H5) {
            LuckyCatConfigManager.getInstance().loadUrl(this.d, str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ug_sdk_luckycat_page_load_url_;common_params:");
        sb.append(LJFF(this.c));
        C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        try {
            jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF(this.c)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "lour", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = null;
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_load_url", jSONObject);
        PageInfo pageInfo = this.c;
        if (pageInfo != null) {
            if (pageInfo.LJIJ != -1) {
                pageInfo.LJJIZ = true;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                pageInfo.LJIJ = jCurrentTimeMillis;
                long j = pageInfo.LJFF;
                if (j == -1) {
                    pageInfo.LJJIZ = true;
                } else {
                    pageInfo.LJJIJ = jCurrentTimeMillis - j;
                }
            }
            this.c.LJIILLIIL = "load_url";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.lang.String r7) {
        /*
            r6 = this;
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r6.c
            com.bytedance.ug.sdk.luckycat.impl.model.ContainerType r1 = r0.LJIIIIZZ
            com.bytedance.ug.sdk.luckycat.impl.model.ContainerType r0 = com.bytedance.ug.sdk.luckycat.impl.model.ContainerType.H5
            if (r1 != r0) goto L11
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r1 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
            android.webkit.WebView r0 = r6.d
            r1.onPageFinished(r0, r7)
        L11:
            long r1 = java.lang.System.currentTimeMillis()
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r6.c
            long r3 = r0.LJFF
            long r1 = r1 - r3
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ug_sdk_luckycat_page_hook_native_finished_;common_params:"
            r3.append(r0)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r6.c
            org.json.JSONObject r0 = r6.LJFF(r0)
            r3.append(r0)
            java.lang.String r0 = "duration : "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "UG_SDK_LUCKYCAT_PAGE_HOOK_TAG"
            X.C1160410gC4.LIZJ(r0, r3)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r6.c
            org.json.JSONObject r0 = r6.LJFF(r0)
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L52
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: org.json.JSONException -> L52
            r5.<init>(r0)     // Catch: org.json.JSONException -> L52
            java.lang.String r0 = "duration"
            r5.put(r0, r1)     // Catch: org.json.JSONException -> L55
            goto L64
        L52:
            r4 = move-exception
            r5 = 0
            goto L56
        L55:
            r4 = move-exception
        L56:
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ug.sd.lu.im.mo.LuckyCatEvent"
            java.lang.String r0 = "opagfin2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L64:
            java.lang.String r0 = "ug_sdk_luckycat_page_hook_native_finished"
            X.C1156380g5Z.onAppLogEvent(r0, r5)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r1 = r6.c
            if (r1 == 0) goto L71
            java.lang.String r0 = "on_page_finished"
            r1.LJIILLIIL = r0
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1157710g7i.LJIIJJI(java.lang.String):void");
    }

    public final void LJIILJJIL(String str) {
        JSONObject jSONObject;
        if (this.c.LJIIIIZZ == ContainerType.H5) {
            LuckyCatConfigManager.getInstance().onPageStarted(this.d, str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ug_sdk_luckycat_page_hook_native_started_;common_params:");
        sb.append(LJFF(this.c));
        C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        try {
            jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF(this.c)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "opagsta7", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = null;
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_hook_native_started", jSONObject);
        PageInfo pageInfo = this.c;
        if (pageInfo != null) {
            pageInfo.LJIILLIIL = "on_page_started";
            pageInfo.LJJJ = PageInfo.PAGE_LOAD_STATUS.LYNX_PAGE_START;
            if (pageInfo.LJJIJLIJ == -1) {
                pageInfo.LJJIJLIJ = System.currentTimeMillis();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(boolean r7) throws org.json.JSONException {
        /*
            r6 = this;
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r2 = r6.c
            if (r2 == 0) goto La
            long r0 = java.lang.System.currentTimeMillis()
            r2.LJIILL = r0
        La:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ug_sdk_luckycat_lynx_try_init_;isLynxInit:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ";common_params:"
            r1.append(r0)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r6.c
            org.json.JSONObject r0 = r6.LJFF(r0)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "UG_SDK_LUCKYCAT_PAGE_HOOK_TAG"
            X.C1160410gC4.LIZJ(r0, r1)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r6.c
            org.json.JSONObject r0 = r6.LJFF(r0)
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L47
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: org.json.JSONException -> L47
            r5.<init>(r0)     // Catch: org.json.JSONException -> L47
            java.lang.String r1 = "is_init"
            if (r7 == 0) goto L42
            r0 = 1
            goto L43
        L42:
            r0 = 0
        L43:
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L4a
            goto L59
        L47:
            r4 = move-exception
            r5 = 0
            goto L4b
        L4a:
            r4 = move-exception
        L4b:
            java.lang.String r3 = "c.b.ug.sd.lu.im.mo.LuckyCatEvent"
            java.lang.String r2 = "tryInitLynx"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L59:
            java.lang.String r0 = "ug_sdk_luckycat_lynx_try_init"
            X.C1156380g5Z.onAppLogEvent(r0, r5)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r1 = r6.c
            if (r1 == 0) goto L66
            java.lang.String r0 = "try_init_lynx"
            r1.LJIILLIIL = r0
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1157710g7i.LJIJI(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r19) {
        /*
            r18 = this;
            java.lang.String r10 = "duration"
            java.lang.String r9 = "dismiss_reason"
            java.lang.String r8 = "c.b.ug.sd.lu.im.mo.LuckyCatEvent"
            java.lang.String r6 = "1"
            java.lang.String r5 = "org/json/JSONException"
            long r3 = java.lang.System.currentTimeMillis()
            r7 = r18
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r7.c
            long r0 = r0.LJI
            long r3 = r3 - r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ug_sdk_luckycat_page_loading_dismiss;dimiss_reason:"
            r1.append(r0)
            r11 = r19
            r1.append(r11)
            java.lang.String r13 = ";duration:"
            r1.append(r13)
            r1.append(r3)
            java.lang.String r12 = ";common_params:"
            r1.append(r12)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r7.c
            org.json.JSONObject r0 = r7.LJFF(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "UG_SDK_LUCKYCAT_PAGE_HOOK_TAG"
            X.C1160410gC4.LIZJ(r2, r0)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r7.c
            org.json.JSONObject r0 = r7.LJFF(r0)
            r17 = 0
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5a
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: org.json.JSONException -> L5a
            r14.<init>(r0)     // Catch: org.json.JSONException -> L5a
            r14.put(r9, r11)     // Catch: org.json.JSONException -> L5e
            r14.put(r10, r3)     // Catch: org.json.JSONException -> L5e
            goto L67
        L5a:
            r1 = move-exception
            r14 = r17
            goto L5f
        L5e:
            r1 = move-exception
        L5f:
            java.lang.String r0 = "disloa"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r8, r0, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L67:
            java.lang.String r0 = "ug_sdk_luckycat_page_loading_dismiss"
            X.C1156380g5Z.onAppLogEvent(r0, r14)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r7.c
            long r0 = r0.LJI
            r15 = 0
            int r14 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r14 <= 0) goto Lc5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ug_sdk_luckycat_page_loading_duration_;dimiss_reason:"
            r1.append(r0)
            r1.append(r11)
            r1.append(r13)
            r1.append(r3)
            r1.append(r12)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r7.c
            org.json.JSONObject r0 = r7.LJFF(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1160410gC4.LIZJ(r2, r0)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r7.c
            org.json.JSONObject r0 = r7.LJFF(r0)
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lb1
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: org.json.JSONException -> Lb1
            r2.<init>(r0)     // Catch: org.json.JSONException -> Lb1
            r2.put(r10, r3)     // Catch: org.json.JSONException -> Lb3
            r2.put(r9, r11)     // Catch: org.json.JSONException -> Lb3
            goto Lc0
        Lb1:
            r1 = move-exception
            goto Lb6
        Lb3:
            r1 = move-exception
            r17 = r2
        Lb6:
            java.lang.String r0 = "sendWebViewLoadingDuration"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r8, r0, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            r2 = r17
        Lc0:
            java.lang.String r0 = "ug_sdk_luckycat_page_loading_duration"
            X.C1156380g5Z.onAppLogEvent(r0, r2)
        Lc5:
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r1 = r7.c
            if (r1 == 0) goto Lcd
            java.lang.String r0 = "dissmiss_loading"
            r1.LJIILLIIL = r0
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1157710g7i.LIZJ(java.lang.String):void");
    }

    public final JSONObject LJFF(PageInfo pageInfo) {
        int i;
        int i2;
        int i3;
        int i4;
        PluginState pluginState;
        if (pageInfo == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String str = "unknow";
            ContainerType containerType = pageInfo.LJIIIIZZ;
            ContainerType containerType2 = ContainerType.H5;
            if (containerType == containerType2) {
                str = "h5";
            } else if (containerType == ContainerType.LYNX) {
                str = "lynx";
            } else if (containerType == ContainerType.LYNX_POPUP) {
                str = "lynx_popup";
            }
            jSONObject.put("container_type", str);
            String strC = LiveAudienceAvatarConfig.DEFAULT;
            if (pageInfo.LJIIIIZZ == ContainerType.LYNX && !LuckyCatConfigManager.getInstance().isLynxInited() && (pluginState = LuckyCatConfigManager.getInstance().getPluginState()) != null) {
                strC = O.C("plugin_", pluginState.status);
            }
            int i5 = 1;
            if (pageInfo.LJIIIIZZ == containerType2) {
                if (pageInfo.LJ) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                jSONObject.put("pia_enable", i4);
            }
            jSONObject.put("container_status", strC);
            if (pageInfo.LJII) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("page_visible", i);
            if (pageInfo.LJIIIZ) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("page_out", i2);
            jSONObject.put("page_load_type", pageInfo.LJIILIIL);
            jSONObject.put("pre_step", pageInfo.LJIILLIIL);
            jSONObject.put("container_id", this.a);
            PageLoadReason pageLoadReason = pageInfo.LIZJ;
            if (pageLoadReason != null) {
                jSONObject.put(MiPushCommandMessage.KEY_REASON, pageLoadReason.reason);
            }
            if (C1155470g46.LJIIIZ(pageInfo.LIZ)) {
                URL url = new URL(pageInfo.LIZ);
                jSONObject.put("host", url.getHost());
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, url.getPath());
            }
            jSONObject.put("url", pageInfo.LIZ);
            if (!TextUtils.isEmpty(pageInfo.LIZIZ)) {
                jSONObject.put("replaced_url", pageInfo.LIZIZ);
            }
            if (pageInfo.LJIILJJIL) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.put("loading_status", i3);
            LIZ(jSONObject);
            if (!pageInfo.LJIIZILJ) {
                i5 = 0;
            }
            jSONObject.put("is_recovered_page", i5);
            return jSONObject;
        } catch (MalformedURLException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.PageHook", "gcomp", "java/net/MalformedURLException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.bro1.we.PageHook", "gcomp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.we.PageHook", "gcomp", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public final void LJI(WebView webView, C1157870g7y c1157870g7y) {
        LuckyCatConfigManager.getInstance().handleFetchError(webView, c1157870g7y);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ug_sdk_luckycat_webview_fetch_error_;error:");
        sb.append(c1157870g7y.toString());
        sb.append(";common_params:");
        sb.append(LJFF(this.c));
        C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
    }

    public final void LJ(int i, String str) throws JSONException {
        JSONObject jSONObject;
        PageInfo.PAGE_LOAD_STATUS page_load_status;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ug_sdk_luckycat_page_error_page_show_;common_params:");
        sb.append(LJFF(this.c));
        C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        PageInfo pageInfo = this.c;
        try {
            jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF(pageInfo)));
        } catch (JSONException e) {
            e = e;
            jSONObject = null;
        }
        try {
            jSONObject.put("error_code", i);
            jSONObject.put("error_msg", str);
            if (pageInfo != null && (page_load_status = pageInfo.LJJJ) != null) {
                jSONObject.put("page_load_status", page_load_status.getValue());
            }
        } catch (JSONException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "errorPageShow", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_error_page_show", jSONObject);
            LJIILL(i, str, false);
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_error_page_show", jSONObject);
        LJIILL(i, str, false);
    }

    public final void LJIIZILJ(String str, String str2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ug_sdk_luckycat_page_insert_window_;key:");
        sb.append(str);
        sb.append(";result:");
        sb.append(str2);
        sb.append(";common_params:");
        sb.append(LJFF(this.c));
        C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        LJFF(this.c);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", str).put("result", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendPageWindowInsertResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_insert_window", jSONObject);
    }

    public final void LJIILLIIL(String str, PageLoadReason pageLoadReason) throws JSONException {
        String str2;
        JSONObject jSONObject;
        PageInfo pageInfo = this.c;
        JSONObject jSONObject2 = null;
        if (pageInfo != null && pageInfo.LJIILJJIL) {
            JSONObject jSONObjectLJFF = LJFF(pageInfo);
            try {
                jSONObjectLJFF.put("error_load_reason", pageLoadReason.reason);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.PageHook", "pageLoadStart", "org/json/JSONException", ProfileManager.VERSION);
                e.getMessage();
            }
            C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", "ug_sdk_luckycat_page_load_error_start;common_params:" + jSONObjectLJFF);
            try {
                jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF));
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "pageLoadErrorStart", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                jSONObject = null;
            }
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_load_error_start", jSONObject);
        }
        PageInfo pageInfo2 = this.c;
        PageInfo pageInfo3 = new PageInfo();
        this.c = pageInfo3;
        pageInfo3.LIZJ = pageLoadReason;
        pageInfo3.LIZ = str;
        pageInfo3.LJFF = System.currentTimeMillis();
        PageInfo pageInfo4 = this.c;
        pageInfo4.LJIIIZ = false;
        pageInfo4.LJIILJJIL = true;
        if (!this.e) {
            str2 = "new_page";
        } else if (C1150310fvm.LIZ().LIZLLL("first_load_task_tab", Boolean.TRUE)) {
            C1150310fvm.LIZ().LJII("first_load_task_tab", false);
            str2 = "tab_first";
        } else {
            str2 = "tab";
        }
        pageInfo4.LJIILIIL = str2;
        this.c.LJIIIIZZ = this.g;
        if (pageInfo2 != null) {
            if (!TextUtils.isEmpty(pageInfo2.LJIILLIIL)) {
                this.c.LJIILLIIL = pageInfo2.LJIILLIIL;
            }
            this.c.LJ = pageInfo2.LJ;
        }
        if (this.h) {
            this.c.LJIIZILJ = true;
        }
        C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", "ug_sdk_luckycat_page_load_start_;common_params:" + LJFF(this.c));
        try {
            jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF(this.c)));
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "pageLoadStart", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_load_start", jSONObject2);
        PageInfo pageInfo5 = this.c;
        if (pageInfo5 != null) {
            pageInfo5.LJIILLIIL = "page_load_start";
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:0|2|(3:68|3|(1:5)(1:6))|(2:74|7)|12|62|13|70|14|(1:16)(1:17)|18|23|(2:(1:26)(1:32)|27)|(1:29)(1:31)|30|64|33|(1:35)(1:36)|72|37|42|60|43|66|44|(1:46)|47|53|(3:(1:56)(1:59)|57|58)(1:76)) */
    /* JADX WARN: Can't wrap try/catch for region: R(31:0|2|68|3|(1:5)(1:6)|(2:74|7)|12|62|13|70|14|(1:16)(1:17)|18|23|(2:(1:26)(1:32)|27)|(1:29)(1:31)|30|64|33|(1:35)(1:36)|72|37|42|60|43|66|44|(1:46)|47|53|(3:(1:56)(1:59)|57|58)(1:76)) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00d6, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00d7, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00da, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00db, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "lynxRealInitTotalDuration", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0137, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0138, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x013b, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x013c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "lynxInitTaskEnd", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0196, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0198, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0199, code lost:
    
        r16 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x019b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "lynxInitTaskTotalDuration", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
        r3 = r16;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r19, boolean r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1157710g7i.LJIIIIZZ(int, boolean):void");
    }

    public final void LJIJJ(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObjectLJFF = LJFF(this.c);
        JSONObject jSONObject = new JSONObject();
        try {
        } catch (MalformedURLException e) {
            e = e;
        } catch (JSONException e2) {
            e = e2;
        }
        if (C1155470g46.LJIIIZ(str2) && C1155470g46.LJIIIZ(str3)) {
            URL url = new URL(str2);
            String path = url.getPath();
            if (TextUtils.equals(path, new URL(str3).getPath())) {
                jSONObject.put("res_path", path);
                jSONObject.put("res_host", url.getHost());
                JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF));
                try {
                    jSONObject2.put("res_from", str);
                    jSONObject2.put("res_type", MimeUtils.getMimeType(str2));
                    jSONObject2.put("res_url", str2);
                    jSONObject2.put("url", str3);
                } catch (MalformedURLException e3) {
                    e = e3;
                    jSONObject = jSONObject2;
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatMonitor", "getResource", "java/net/MalformedURLException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    jSONObject2 = jSONObject;
                    C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_get_resource", jSONObject2);
                } catch (JSONException e4) {
                    e = e4;
                    jSONObject = jSONObject2;
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatMonitor", "getResource", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    jSONObject2 = jSONObject;
                    C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_get_resource", jSONObject2);
                }
                C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_page_get_resource", jSONObject2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0205  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIILL(int r24, java.lang.String r25, boolean r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1157710g7i.LJIILL(int, java.lang.String, boolean):void");
    }
}
