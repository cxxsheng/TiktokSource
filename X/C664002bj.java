package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ALogControlOptAB;
import com.ss.android.ugc.aweme.experiment.ALogReportOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02bj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C664002bj {
    public static ArrayList<String> LIZ;

    static {
        List<String> apiAlogWhiteList;
        LIZ = new ArrayList<>();
        try {
            apiAlogWhiteList = C01Z8.LIZIZ.LIZ.getApiAlogWhiteList();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.alo.api.api6", "inapiwhili", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            apiAlogWhiteList = null;
        }
        if (CollectionUtils.isEmpty(apiAlogWhiteList)) {
            ArrayList<String> arrayList = LIZ;
            String[] stringArray = AppContextManager.INSTANCE.getApplicationContext().getResources().getStringArray(R.array.__res_0x7f030026);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, stringArray);
            return;
        }
        Intrinsics.checkNotNull(apiAlogWhiteList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        LIZ = (ArrayList) apiAlogWhiteList;
    }

    public static void LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (((Boolean) ALogReportOptAB.LIZ.getValue()).booleanValue()) {
            ALog.d("ApiAlogManager", "reportALogOnFeedbackEntry work");
            LIZLLL(scene);
        }
    }

    public static void LIZJ(String str) {
        ALog.i("ApiAlogManager", "updateAlogEvent ".concat(str));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("alog_upload_event", new JSONObject().put(Scene.SCENE_SERVICE, str), "com.ss.android.ugc.aweme.alog.api.ApiAlogManager", "com.ss.android.ugc.aweme.alog.api.ApiAlogManager", "updateAlogEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(final String str) {
        try {
            ThreadUtils.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: X.02bh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String logDirPath;
                    long j = 1000;
                    long jCurrentTimeMillis = (System.currentTimeMillis() / j) - 10800;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() / j;
                    ALogConfig aLogConfig = ALog.sConfig;
                    if (aLogConfig != null) {
                        logDirPath = aLogConfig.getLogDirPath();
                    } else {
                        logDirPath = null;
                    }
                    ApmAgent.activeUploadAlog(logDirPath, jCurrentTimeMillis, jCurrentTimeMillis2, str, new IALogActiveUploadObserver() { // from class: X.02bg
                        @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
                        public final void flushAlogDataToFile() throws InterruptedException {
                            try {
                                ALog.asyncFlush();
                                Thread.sleep(1000L);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.alo.api.ApiAlogManager$uploadFeedbackLog$1$1", "flushAlogDataToFile", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    });
                }
            });
            C664202bl.LIZ().getClass();
            LIZJ(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.alo.api.api6", "upfeel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJ(final Function2 callback) {
        String logDirPath;
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j = jCurrentTimeMillis - 86400;
            ALog.d("ApiAlogManager", "activeUploadAlog");
            ALogConfig aLogConfig = ALog.sConfig;
            if (aLogConfig != null) {
                logDirPath = aLogConfig.getLogDirPath();
            } else {
                logDirPath = null;
            }
            ApmAgent.activeUploadAlog(logDirPath, j, jCurrentTimeMillis, "feedback", new IALogActiveUploadObserver() { // from class: X.02bk
                @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
                public final void flushAlogDataToFile() throws InterruptedException {
                    ALog.d("ApiAlogManager", "activeUploadAlog syncFlush");
                    try {
                        ALog.syncFlush();
                        TimeUnit.SECONDS.sleep(1L);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.alo.api.ApiAlogManager$uploadFeedbackLogForKefu$1", "flushAlogDataToFile", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }, new InterfaceC1286490jTQ() { // from class: X.02bi
                @Override // X.InterfaceC1286490jTQ
                public final void LIZ(JSONObject jSONObject, boolean z) {
                    callback.invoke(Boolean.valueOf(z), jSONObject);
                }
            });
            LIZJ("feedback");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.alo.api.api6", "upfeelfokef", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("ApiAlogManager", "upload alog failed", e);
            callback.invoke(Boolean.FALSE, e);
        }
    }

    public static void LIZ(String url, List list) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        if (!TextUtils.isEmpty(uri.getQueryParameter("device_id")) && !TextUtils.isEmpty(uri.getQueryParameter("aid")) && !((Boolean) ALogControlOptAB.LIZ.getValue()).booleanValue() && list != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("URL: ");
            sb.append(url);
            ALog.d("API_URL_HEADER", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("HEADER");
            sb2.append(list);
            ALog.d("API_URL_HEADER", StringBuilderCache.release(sb2));
        }
    }
}
