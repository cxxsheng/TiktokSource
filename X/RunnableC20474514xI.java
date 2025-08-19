package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogClipboardConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.CrossZoneUserType;
import com.bytedance.ug.sdk.luckydog.api.network.NetUtil;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkExceptionUtil;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.AppActivateManager;
import com.bytedance.ug.sdk.luckydog.task.activation.LuckyActivationReturnManager;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14xI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20474514xI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ String f;
    public final /* synthetic */ AppActivateManager g;

    /* JADX WARN: Type inference failed for: r11v0, types: [X.14xJ] */
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int iCheckApiException;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cross_token", this.a);
            if (!TextUtils.isEmpty(this.b)) {
                jSONObject.put("short_token", this.b);
            }
            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
            jSONObject.put("luckydog_target_app_version", LuckyDogUtils.LIZ(luckyDogApiConfigManager.getAppContext()));
            LuckyDogLogger.i("AppActivateManager", String.format("读取token 开始请求reack_install接口, retry: %b, from: %s, crossToken: %s, shortToken: %s", Boolean.valueOf(this.c), this.d, this.a, this.b));
            String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/reack_install/", jSONObject, true).body();
            if (!TextUtils.isEmpty(strBody)) {
                JSONObject jSONObject2 = new JSONObject(strBody);
                if (NetUtil.isApiSuccess(jSONObject2)) {
                    LuckyDogLogger.i("AppActivateManager", "reack_install require success");
                    this.g.b = true;
                    SharePrefHelper.getInstance("luckydog_task_union.prefs").setPref("key_is_reported_from_schema", true);
                    if ("case_cross_clipboard_opt".equals(this.d)) {
                        Context appContext = luckyDogApiConfigManager.getAppContext();
                        ILuckyDogClipboardConfig iLuckyDogClipboardConfig = LuckyDogApiConfigManager.LJII;
                        if (iLuckyDogClipboardConfig != null) {
                            iLuckyDogClipboardConfig.LIZJ(appContext);
                        }
                    }
                    if (this.e) {
                        AppActivateManager appActivateManager = this.g;
                        final String str = this.a;
                        String str2 = this.f;
                        appActivateManager.getClass();
                        final C20471714wq c20471714wq = new C20471714wq(str2);
                        luckyDogApiConfigManager.execute(new Runnable() { // from class: X.14wp
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                String str3;
                                int i;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                try {
                                    JSONObject jSONObject3 = new JSONObject();
                                    String str4 = str;
                                    str3 = "";
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    jSONObject3.put("token", str4);
                                    String strBody2 = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/general_get_install_task_conf/", jSONObject3, true).body();
                                    i = -1;
                                    if (!TextUtils.isEmpty(strBody2)) {
                                        JSONObject jSONObjectOptJSONObject = new JSONObject(strBody2).optJSONObject("data");
                                        Gson gson = new Gson();
                                        if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                                        }
                                        C1919820zwv c1919820zwv = (C1919820zwv) gson.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C1919820zwv.class);
                                        InterfaceC20471514wo interfaceC20471514wo = c20471714wq;
                                        C20489114ze c20489114zeLIZ = c1919820zwv.LIZ();
                                        C20471714wq c20471714wq2 = (C20471714wq) interfaceC20471514wo;
                                        c20471714wq2.getClass();
                                        if (c20489114zeLIZ != null) {
                                            LuckyActivationReturnManager.LIZ(c20489114zeLIZ, c20471714wq2.LIZ);
                                        }
                                    } else {
                                        str3 = "response is empty";
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.activation.LuckyActivationReqManager$getActivationReturnPendantInfo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    str3 = "throw " + e.getMessage();
                                    i = -2;
                                }
                                LuckyDogLogger.i("ActivationReqManager", "uploadTime callback errCode = " + i + ", errMsg = " + str3);
                            }
                        });
                    }
                    iCheckApiException = 0;
                } else {
                    iCheckApiException = jSONObject2.optInt("err_no", -1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reack_install failed, err_no: ");
                    sb.append(iCheckApiException);
                    LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb));
                    if ("case_cross_clipboard_opt".equals(this.d) && !this.g.q) {
                        long j = iCheckApiException;
                        if (j == 8010073 || j == 8010074 || j == 8010075) {
                            LuckyDogLogger.i("AppActivateManager", "clean clipboard");
                            Context appContext2 = luckyDogApiConfigManager.getAppContext();
                            ILuckyDogClipboardConfig iLuckyDogClipboardConfig2 = LuckyDogApiConfigManager.LJII;
                            if (iLuckyDogClipboardConfig2 != null) {
                                iLuckyDogClipboardConfig2.LIZJ(appContext2);
                            }
                            this.g.q = true;
                        }
                    }
                }
            } else {
                iCheckApiException = -2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.AppActivateManager$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("AppActivateManager", th.getMessage());
            iCheckApiException = NetworkExceptionUtil.checkApiException(LuckyDogApiConfigManager.INSTANCE.getAppContext(), th);
            th.getLocalizedMessage();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.d);
        sb2.append(" 请求reack_install接口结束");
        LuckyDogLogger.i("AppActivateManager", StringBuilderCache.release(sb2));
        if (this.g.b) {
            C20474714xK c20474714xK = C20474714xK.LJIIIIZZ;
            LuckyDogTaskManager.INSTANCE.getClass();
            c20474714xK.LIZIZ(LuckyDogTaskManager.LIZ(), CrossZoneUserType.TYPE_ACTIVATION, this.d);
        } else {
            C20474714xK c20474714xK2 = C20474714xK.LJIIIIZZ;
            LuckyDogTaskManager.INSTANCE.getClass();
            c20474714xK2.LIZIZ(LuckyDogTaskManager.LIZ(), null, this.d);
        }
        if (iCheckApiException == 0 || this.c) {
            AppActivateManager appActivateManager2 = this.g;
            String str3 = this.d;
            appActivateManager2.getClass();
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str3);
                jSONObject3.put("error_code", iCheckApiException);
                LuckyDogAppLog.onAppLogEvent("luckydog_reack_install_finish", jSONObject3);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ta.AppActivateManager", "reportReackInstall", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("AppActivateManager", th2.getLocalizedMessage(), th2);
            }
            this.g.c = true;
        }
        this.g.p = false;
        AppActivateManager appActivateManager3 = this.g;
        appActivateManager3.r = null;
        if (!appActivateManager3.b && !this.c) {
            AppActivateManager appActivateManager4 = this.g;
            final String str4 = this.a;
            final String str5 = this.b;
            final String str6 = this.f;
            final boolean z = this.e;
            final String str7 = this.d;
            appActivateManager4.r = new Runnable() { // from class: X.14xJ
                @Override // java.lang.Runnable
                public final void run() {
                    RunnableC20474514xI runnableC20474514xI = this.a;
                    runnableC20474514xI.g.LIZLLL(str4, str5, str6, z, str7, true);
                }
            };
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AppActivateManager$3_run");
            transmitHandler.postDelayed(this.g.r, 1000L);
        }
    }

    public RunnableC20474514xI(AppActivateManager appActivateManager, String str, String str2, boolean z, String str3, boolean z2, String str4) {
        this.g = appActivateManager;
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
        this.e = z2;
        this.f = str4;
    }
}
