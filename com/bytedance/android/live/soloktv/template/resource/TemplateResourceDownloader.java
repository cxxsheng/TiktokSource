package com.bytedance.android.live.soloktv.template.resource;

import X.C0CKT;
import X.C1621630sBy;
import X.C269880Ab9;
import X.C652520Pbr;
import X.C653560PdX;
import X.C658210Pl2;
import X.C660770PpA;
import X.C660910PpO;
import X.C660960PpT;
import X.C661160Ppn;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS144S1200000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class TemplateResourceDownloader {
    public final List<DownloadTask> LIZ = new ArrayList();
    public final Set<String> LIZIZ = new LinkedHashSet();

    public final void LIZIZ(List<C660770PpA> templateList) {
        C660910PpO c660910PpOLIZJ;
        String strLIZLLL;
        C660910PpO c660910PpOLIZJ2;
        String strLIZLLL2;
        C660910PpO c660910PpOLIZJ3;
        String strLIZLLL3;
        Intrinsics.checkNotNullParameter(templateList, "templateList");
        for (C660770PpA c660770PpA : templateList) {
            if (c660770PpA != null) {
                C660960PpT c660960PpTLIZJ = c660770PpA.LIZJ();
                if (c660960PpTLIZJ != null && (c660910PpOLIZJ3 = c660960PpTLIZJ.LIZJ()) != null && (strLIZLLL3 = c660910PpOLIZJ3.LIZLLL()) != null) {
                    LIZ(strLIZLLL3);
                }
                C661160Ppn c661160PpnLJ = c660770PpA.LJ();
                if (c661160PpnLJ != null && (c660910PpOLIZJ2 = c661160PpnLJ.LIZJ()) != null && (strLIZLLL2 = c660910PpOLIZJ2.LIZLLL()) != null) {
                    LIZ(strLIZLLL2);
                }
                C661160Ppn c661160PpnLJFF = c660770PpA.LJFF();
                if (c661160PpnLJFF != null && (c660910PpOLIZJ = c661160PpnLJFF.LIZJ()) != null && (strLIZLLL = c660910PpOLIZJ.LIZLLL()) != null) {
                    LIZ(strLIZLLL);
                }
            }
        }
    }

    public final void LIZ(final String str) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException {
        if (str.length() == 0 || this.LIZIZ.contains(str)) {
            return;
        }
        String strLIZLLL = C658210Pl2.LIZLLL(str);
        if (strLIZLLL != null && new File(strLIZLLL).exists()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C653560PdX.LIZ.getClass();
        String strLIZLLL2 = C653560PdX.LIZLLL(str);
        String strLJ = C658210Pl2.LJ();
        File file = new File(strLJ);
        if (!file.exists()) {
            file.mkdirs();
        }
        final DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(str);
        downloadTaskWith.name(strLIZLLL2);
        downloadTaskWith.savePath(strLJ);
        downloadTaskWith.monitorScene("soloktv_template_resource");
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.socialbase.downloader.model.DownloadTask");
            Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("setCacheLifeTimeMax", new Class[0]);
            Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{1209600});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.tem.res2.tem24", "dowfon", "java/lang/Exception", ProfileManager.VERSION);
        }
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: com.bytedance.android.live.soloktv.template.resource.TemplateResourceDownloader$downloadFont$1
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                super.onStart(downloadInfo);
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS540S0200000_15(this.a, downloadTaskWith, 36));
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
                String strRelease;
                String savePath;
                super.onSuccessed(downloadInfo);
                String savePath2 = null;
                if (downloadInfo != null && (savePath = downloadInfo.getSavePath()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(savePath);
                    sb.append('/');
                    sb.append(downloadInfo.getName());
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = null;
                    if (downloadInfo != null) {
                    }
                    FileUtils.unZipFolder(strRelease, savePath2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strRelease));
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS144S1200000_15(this.a, downloadTaskWith, str, 3));
                    C652520Pbr c652520Pbr = C652520Pbr.LIZ;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    c652520Pbr.getClass();
                    JSONObject jSONObject = new JSONObject();
                    c652520Pbr.LJIIL(jSONObject);
                    jSONObject.put("error_code", 0);
                    jSONObject.put("duration", jCurrentTimeMillis2);
                    jSONObject.put("type", "font");
                    C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.BusinessSoloKtvDownloadResult, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("type: ");
                    sb2.append("font");
                    sb2.append(", template resource download success");
                    String strRelease2 = StringBuilderCache.release(sb2);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("SoloKtvFullLinkMonitor");
                    sb3.append(" :");
                    sb3.append(strRelease2);
                    sb3.append(", invoke class :");
                    sb3.append(C652520Pbr.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb3));
                }
                savePath2 = downloadInfo.getSavePath();
                FileUtils.unZipFolder(strRelease, savePath2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strRelease));
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS144S1200000_15(this.a, downloadTaskWith, str, 3));
                C652520Pbr c652520Pbr2 = C652520Pbr.LIZ;
                long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis;
                c652520Pbr2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                c652520Pbr2.LJIIL(jSONObject2);
                jSONObject2.put("error_code", 0);
                jSONObject2.put("duration", jCurrentTimeMillis22);
                jSONObject2.put("type", "font");
                C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.BusinessSoloKtvDownloadResult, jSONObject2, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("type: ");
                sb22.append("font");
                sb22.append(", template resource download success");
                String strRelease22 = StringBuilderCache.release(sb22);
                String strLIZIZ2 = C269880Ab9.LIZIZ();
                StringBuilder sb32 = StringBuilderCache.get();
                sb32.append("SoloKtvFullLinkMonitor");
                sb32.append(" :");
                sb32.append(strRelease22);
                sb32.append(", invoke class :");
                sb32.append(C652520Pbr.class.getSimpleName());
                ALogger.i(strLIZIZ2, StringBuilderCache.release(sb32));
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
                int errorCode;
                String errorMessage;
                super.onFailed(downloadInfo, baseException);
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS144S1200000_15(this.a, downloadTaskWith, str, 2));
                C652520Pbr c652520Pbr = C652520Pbr.LIZ;
                String str2 = str;
                if (baseException != null) {
                    errorCode = baseException.getErrorCode();
                    errorMessage = baseException.getErrorMessage();
                } else {
                    errorCode = -1;
                    errorMessage = null;
                }
                c652520Pbr.getClass();
                JSONObject jSONObject = new JSONObject();
                c652520Pbr.LJIIL(jSONObject);
                jSONObject.put("error_code", errorCode);
                jSONObject.put("type", "font");
                jSONObject.put("download_url", str2);
                jSONObject.put(MiPushCommandMessage.KEY_REASON, errorMessage);
                C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.BusinessSoloKtvDownloadResult, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type: ");
                sb.append("font");
                sb.append(", template resource download fail, type=");
                sb.append("font");
                sb.append(", url=");
                sb.append(str2);
                sb.append(", errorCode=");
                sb.append(errorCode);
                sb.append(", errorMsg=");
                sb.append(errorMessage);
                String strRelease = StringBuilderCache.release(sb);
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SoloKtvFullLinkMonitor");
                sb2.append(" :");
                sb2.append(strRelease);
                sb2.append(", invoke class :");
                sb2.append(C652520Pbr.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            }
        });
        downloadTaskWith.download();
        this.LIZIZ.add(str);
    }
}
