package com.bytedance.android.anniex.worker;

import X.C1522000pbH;
import X.C1528440plf;
import X.C547800LTr;
import Y.ACallableS13S1000000_31;
import Y.ACallableS8S2100000_31;
import android.app.Application;
import android.net.Uri;
import android.os.Handler;
import bolts.Task;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager$createWorkerTask$1;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXJSWorkerManager {
    public static volatile boolean LIZIZ;
    public static C1522000pbH LIZJ;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static final AnnieXJSWorkerManager LIZ = new AnnieXJSWorkerManager();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(7));

    public static Boolean LIZJ() {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return Boolean.valueOf(bulletSettingsProvideBulletSettings.getAnnieXWorker());
        }
        return null;
    }

    public static String LIZLLL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String string = Uri.parse(url).buildUpon().clearQuery().build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "newUri.toString()");
        return string;
    }

    public static void LJI(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(LIZJ(), Boolean.FALSE)) {
            return;
        }
        Task.callInBackground(new ACallableS13S1000000_31(url, 0));
    }

    public final void LJ(Application context) throws JSONException {
        BulletSettings bulletSettingsProvideBulletSettings;
        long cardInitDelaySeconds;
        Intrinsics.checkNotNullParameter(context, "context");
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null) {
            bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
        } else {
            bulletSettingsProvideBulletSettings = null;
        }
        if (!LIZIZ && !LJFF && bulletSettingsProvideBulletSettings != null && bulletSettingsProvideBulletSettings.getAnnieXWorker() && bulletSettingsProvideBulletSettings.getEnableCardInit()) {
            int cardInitDelaySeconds2 = bulletSettingsProvideBulletSettings.getCardInitDelaySeconds();
            if (cardInitDelaySeconds2 >= 0 && cardInitDelaySeconds2 < 101) {
                cardInitDelaySeconds = bulletSettingsProvideBulletSettings.getCardInitDelaySeconds() * 1000;
            } else {
                cardInitDelaySeconds = 0;
            }
            LJFF = true;
            LIZ(context, "card", cardInitDelaySeconds);
        }
    }

    public static C1528440plf LIZIZ(byte[] bArr) {
        List<String> listListOf;
        C547800LTr c547800LTr;
        if (!IConditionCallKt.enableAnnieXWorkerMd5Check()) {
            HybridLogger.INSTANCE.i("AnnieXJSWorkerManager", "anniex worker md5 check not enable", null, null);
            return new C1528440plf(true, "");
        }
        String md5 = MD5Utils.INSTANCE.getMD5(new ByteArrayInputStream(bArr));
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (c547800LTr = (C547800LTr) iBulletSettingsService.obtainSettings(C547800LTr.class)) != null) {
            listListOf = c547800LTr.LIZIZ();
        } else {
            listListOf = null;
        }
        if ((listListOf != null && !listListOf.isEmpty()) || (listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"84c1a41d47b9a3b566656c5d0fd24703", "c63c98481074b27fbf0c4b45553f05d5"})) != null) {
            for (String str : listListOf) {
                if (StringsKt__StringsJVMKt.equals(md5, str, true)) {
                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("compareMD5 true bundle.js md5:");
                    sb.append(str);
                    hybridLogger.i("AnnieXJSWorkerManager", StringBuilderCache.release(sb), null, null);
                    return new C1528440plf(true, md5);
                }
            }
        }
        if (BulletEnv.Companion.getInstance().LIZ) {
            HybridLogger.INSTANCE.i("AnnieXJSWorkerManager", "compareMD5 always true in debuggable env", null, null);
            return new C1528440plf(true, md5);
        }
        HybridLogger.INSTANCE.e("AnnieXJSWorkerManager", "compareMD5 failed", null, null);
        return new C1528440plf(false, md5);
    }

    public static void LJIIIIZZ(String str, Map map) {
        BulletSettings bulletSettingsProvideBulletSettings;
        IMonitorReportService iMonitorReportService;
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        ISettingService iSettingService = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            if ((bulletSettingsProvideBulletSettings.getEnableNaEventReport() || true == bulletSettingsProvideBulletSettings.getEnablePageEventReport()) && (iMonitorReportService = (IMonitorReportService) companion.instance().get(IMonitorReportService.class)) != null) {
                ReportInfo reportInfo = new ReportInfo(str, null, null, null, null, Boolean.FALSE, null, null);
                JSONObject jSONObject = new JSONObject(map);
                jSONObject.put("is_worker_ready", LIZIZ);
                reportInfo.setCategory(jSONObject);
                iMonitorReportService.report(reportInfo);
            }
        }
    }

    public final synchronized void LJFF(final Application context, final String url) {
        BulletSettings bulletSettingsProvideBulletSettings;
        long pageInitDelaySeconds;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null) {
            bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
        } else {
            bulletSettingsProvideBulletSettings = null;
        }
        if (!LIZIZ && IConditionCallKt.enableAnnieXWorkerTaskInitImmediately()) {
            ((Handler) LIZLLL.getValue()).post(new Runnable() { // from class: X.0Utb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletSettings bulletSettingsProvideBulletSettings2;
                    List<String> pageInitWorkerList;
                    ISettingService iSettingService2 = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
                    if (iSettingService2 != null && (bulletSettingsProvideBulletSettings2 = iSettingService2.provideBulletSettings()) != null && (pageInitWorkerList = bulletSettingsProvideBulletSettings2.getPageInitWorkerList()) != null) {
                        String str = url;
                        Application application = context;
                        Iterator<String> it = pageInitWorkerList.iterator();
                        while (it.hasNext()) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                                ((Handler) AnnieXJSWorkerManager.LIZLLL.getValue()).post(new AnnieXJSWorkerManager$createWorkerTask$1(AnnieXJSWorkerManager.LIZ, application));
                                return;
                            }
                        }
                    }
                }
            });
        }
        if (!LIZIZ && bulletSettingsProvideBulletSettings != null && bulletSettingsProvideBulletSettings.getAnnieXWorker() && bulletSettingsProvideBulletSettings.getEnablePageInit()) {
            int pageInitDelaySeconds2 = bulletSettingsProvideBulletSettings.getPageInitDelaySeconds();
            if (pageInitDelaySeconds2 < 0 || pageInitDelaySeconds2 >= 101) {
                pageInitDelaySeconds = 0;
            } else {
                pageInitDelaySeconds = bulletSettingsProvideBulletSettings.getPageInitDelaySeconds() * 1000;
            }
            LIZ(context, "page", pageInitDelaySeconds);
        }
    }

    public static void LJII(KitType kitType, String url, String bid) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        if (Intrinsics.areEqual(LIZJ(), Boolean.FALSE)) {
            return;
        }
        Task.callInBackground(new ACallableS8S2100000_31(kitType, url, bid, 3));
    }

    public final void LIZ(Application application, String str, long j) throws JSONException {
        if (!LJI || !IConditionCallKt.enableAnnieXWorkerTaskInitOnce()) {
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
            if (iMonitorReportService != null) {
                ReportInfo reportInfo = new ReportInfo("anniex_worker_init", null, null, null, null, Boolean.FALSE, null, null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enter_from", str);
                reportInfo.setCategory(jSONObject);
                iMonitorReportService.report(reportInfo);
            }
            ((Handler) LIZLLL.getValue()).postDelayed(new AnnieXJSWorkerManager$createWorkerTask$1(this, application), j);
            LJI = true;
        }
    }
}
