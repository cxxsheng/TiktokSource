package X;

import com.bytedance.android.monitorV2.entity.UnifyErrorDomain;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.core.BulletSchemeContext;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qF8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546710qF8 {
    public static final Regex LIZ = new Regex("\"code\": ...,");

    public static long LIZ(C1546750qFC c1546750qFC) {
        long jOptLong = c1546750qFC.LJ.optLong("entry_start_timestamp");
        if (jOptLong <= 0) {
            jOptLong = System.currentTimeMillis();
        }
        return System.currentTimeMillis() - jOptLong;
    }

    public static void LJFF(BulletContext mContext) {
        int i;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (mContext.getMonitorContext().LJIIIZ) {
            return;
        }
        mContext.getMonitorContext().LJIIIZ = true;
        C1546900qFR unifyInfo = ContainerStandardApi.INSTANCE.getUnifyInfo(mContext.getSessionId());
        if (unifyInfo.LIZJ.LIZ != UnifyErrorDomain.AnnieXUnifyErrorDomainReserved.getErrorDomain()) {
            C1546980qFZ c1546980qFZ = unifyInfo.LIZJ;
            i = c1546980qFZ.LIZJ;
            str = c1546980qFZ.LIZIZ;
        } else {
            i = mContext.getMonitorContext().LJIIIIZZ;
            str = mContext.getMonitorContext().LJII;
        }
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_end_to_end_trace", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo.setPageIdentifier(mContext.getUriIdentifier());
        JSONObject jSONObject = new JSONObject();
        String str3 = mContext.getContainerContext().LJIILLIIL;
        if (Intrinsics.areEqual(str3, "update")) {
            str2 = "success";
        } else if (Intrinsics.areEqual(str3, "failure")) {
            str2 = "fail";
        } else {
            str2 = "cancel";
        }
        jSONObject.put("stage", mContext.getMonitorContext().LJI);
        jSONObject.put("status", str2);
        if (!Intrinsics.areEqual("unknown", mContext.getMonitorContext().LJII)) {
            str = mContext.getMonitorContext().LJII;
        }
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
        jSONObject.put("template_res_type", mContext.getResourceContext().LIZ);
        jSONObject.put("domain_error_code", i);
        reportInfo.setCategory(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("stay_duration", LIZ(mContext.getMonitorContext()));
        jSONObject2.put("native_error_count", unifyInfo.LJ);
        jSONObject2.put("res_loader_error_count", unifyInfo.LJIIIZ);
        jSONObject2.put("res_loader_error_template_count", unifyInfo.LJIIIZ);
        jSONObject2.put("static_error_count", unifyInfo.LJFF);
        jSONObject2.put("fetch_error_count", unifyInfo.LJI);
        jSONObject2.put("jsb_error_count", unifyInfo.LJII);
        jSONObject2.put("js_exception_error_count", unifyInfo.LIZLLL);
        reportInfo.setMetrics(jSONObject2);
        reportInfo.setMonitorId(mContext.getSessionId());
        IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
        String bid = mContext.getBid();
        if (bid == null) {
            bid = "default_bid";
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report(reportInfo);
        }
    }

    public static void LJ(BulletContext mContext, String stage) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(stage, "stage");
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_container_load_url", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo.setPageIdentifier(mContext.getUriIdentifier());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("view_type", mContext.getScene().getTag());
        jSONObject.put("stage", stage);
        jSONObject.put("status", "success");
        reportInfo.setCategory(jSONObject);
        LJI(reportInfo, mContext);
        C1546830qFK.LIZ(reportInfo, mContext.getMonitorContext());
        IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
        String bid = mContext.getBid();
        if (bid == null) {
            bid = "default_bid";
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report(reportInfo);
        }
    }

    public static void LJI(ReportInfo reportInfo, BulletContext bulletContext) throws JSONException {
        Object obj;
        String str;
        String str2;
        Object obj2;
        reportInfo.setPageIdentifier(bulletContext.getUriIdentifier());
        if (reportInfo.getCategory() == null) {
            reportInfo.setCategory(new JSONObject());
        }
        JSONObject category = reportInfo.getCategory();
        if (category != null) {
            category.put("view_type", bulletContext.getScene().getTag());
            boolean z = bulletContext.getResourceContext().LIZLLL;
            String str3 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            category.put("res_memory", obj);
            category.put("res_from", bulletContext.getResourceContext().LIZ);
            category.put("template_res_type", bulletContext.getResourceContext().LIZ);
            if (bulletContext.getContainerContext().LJIILL) {
                str = "true";
            } else {
                str = "false";
            }
            category.put("has_error_view", str);
            category.put("fallback", bulletContext.isFallback());
            C1547000qFb c1547000qFb = bulletContext.getContainerContext().LJFF;
            if (c1547000qFb != null) {
                str2 = c1547000qFb.LIZ;
            } else {
                str2 = null;
            }
            category.put("fallback_reason", str2);
            category.put("is_lynx_engine_ready", bulletContext.getLynxContext().LIZJ);
            category.put("is_first_load", bulletContext.getContainerContext().LIZLLL);
            BulletSchemeContext schemeContext = bulletContext.getSchemeContext();
            schemeContext.getClass();
            StringBuilder sb = new StringBuilder();
            List<String> list = schemeContext.LIZIZ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    sb.append(',');
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
            category.put("packages", string);
            Boolean boolIsLoaderTasksReady = bulletContext.getContainerContext().LJIILIIL.isLoaderTasksReady();
            if (boolIsLoaderTasksReady != null) {
                if (!boolIsLoaderTasksReady.booleanValue()) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                category.put("isLoaderTasksReady", obj2);
            }
            Boolean loaderResult = bulletContext.getContainerContext().LJIILIIL.getLoaderResult();
            if (loaderResult != null) {
                if (!loaderResult.booleanValue()) {
                    str3 = "0";
                }
                category.put("loaderTasksResult", str3);
            }
            category.put("res_version", bulletContext.getResourceContext().LIZJ);
        }
        if (reportInfo.getMetrics() == null) {
            reportInfo.setMetrics(new JSONObject());
        }
        JSONObject metrics = reportInfo.getMetrics();
        if (metrics != null) {
            for (Map.Entry<String, Object> entry : bulletContext.getContainerContext().LJIILIIL.getLoaderPerfMetric().entrySet()) {
                metrics.put(entry.getKey(), entry.getValue());
            }
            metrics.put("res_size", bulletContext.getResourceContext().LIZIZ);
        }
        C1546830qFK.LIZ(reportInfo, bulletContext.getMonitorContext());
    }

    public static void LIZLLL(AbsBulletMonitorCallback.ErrStage errStage, String errMessage, String bid) throws JSONException {
        Intrinsics.checkNotNullParameter(errStage, "errStage");
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
        Intrinsics.checkNotNullParameter(bid, "bid");
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_container_load_url", null, null, null, null, Boolean.FALSE, null, null);
        LJIIIIZZ(reportInfo, errStage, errMessage, false);
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(bid, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report(reportInfo);
        }
    }

    public static void LIZIZ(BulletContext mContext, Integer num, Float f) throws JSONException {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_blank_detect", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo.setPageIdentifier(mContext.getUriIdentifier());
        JSONObject jSONObject = new JSONObject();
        if (num != null) {
            num.intValue();
            jSONObject.put("is_blank", num.intValue());
            jSONObject.put("container_type", "web");
        }
        if (f != null) {
            f.floatValue();
            jSONObject.put("visible_percent", f);
            jSONObject.put("container_type", "lynx");
        }
        reportInfo.setMetrics(jSONObject);
        C1546830qFK.LIZ(reportInfo, mContext.getMonitorContext());
        IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
        String bid = mContext.getBid();
        if (bid == null) {
            bid = "default_bid";
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report(reportInfo);
        }
    }

    public static void LJII(ReportInfo reportInfo, C1546750qFC c1546750qFC, BulletRLContext bulletRLContext) throws JSONException {
        String str;
        if (reportInfo.getCategory() == null) {
            reportInfo.setCategory(new JSONObject());
        }
        JSONObject category = reportInfo.getCategory();
        if (category != null) {
            category.put("view_type", "AnnieXCard");
            if (!bulletRLContext.LIZLLL) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            category.put("res_memory", str);
            category.put("res_from", bulletRLContext.LIZ);
            category.put("template_res_type", bulletRLContext.LIZ);
            category.put("has_error_view", "false");
            category.put("fallback_reason", "");
            category.put("fallback", false);
            category.put("is_lynx_engine_ready", true);
            category.put("is_first_load", true);
            category.put("isLoaderTasksReady", "0");
            category.put("loaderTasksResult", "0");
            category.put("res_version", bulletRLContext.LIZJ);
        }
        if (reportInfo.getMetrics() == null) {
            reportInfo.setMetrics(new JSONObject());
        }
        JSONObject metrics = reportInfo.getMetrics();
        if (metrics != null) {
            metrics.put("res_size", bulletRLContext.LIZIZ);
        }
        C1546830qFK.LIZ(reportInfo, c1546750qFC);
    }

    public static void LIZJ(C1546750qFC monitorContext, BulletRLContext resourceContext, AbsBulletMonitorCallback.ErrStage errStage, String errMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorContext, "monitorContext");
        Intrinsics.checkNotNullParameter(resourceContext, "resourceContext");
        Intrinsics.checkNotNullParameter(errStage, "errStage");
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_container_load_url", null, null, null, null, Boolean.FALSE, null, null);
        JSONObject jSONObject = new JSONObject();
        String strOptString = monitorContext.LIZLLL.optString("tracert_id");
        if (strOptString != null) {
            jSONObject.put("tracert_id", strOptString);
        }
        String strOptString2 = monitorContext.LIZLLL.optString("sdk_type");
        if (strOptString2 != null) {
            jSONObject.put("sdk_type", strOptString2);
        }
        reportInfo.setCategory(jSONObject);
        LJII(reportInfo, monitorContext, resourceContext);
        LJIIIIZZ(reportInfo, errStage, errMessage, false);
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(monitorContext.LJIIJ, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report(reportInfo);
        }
    }

    public static void LJIIIIZZ(ReportInfo reportInfo, AbsBulletMonitorCallback.ErrStage errStage, String str, boolean z) throws JSONException {
        String str2;
        if (reportInfo.getCategory() == null) {
            reportInfo.setCategory(new JSONObject());
        }
        JSONObject category = reportInfo.getCategory();
        if (category != null) {
            if (errStage == AbsBulletMonitorCallback.ErrStage.RL) {
                category.put("stage", "download_template");
                category.put("status", "error");
            } else {
                category.put("stage", "end");
                category.put("status", "fail");
            }
            if (z) {
                str2 = "true";
            } else {
                str2 = "false";
            }
            category.put("has_error_view", str2);
            category.put("fail_type", errStage.getTag());
            category.put("fail_reason", str);
            category.put("error_stage", errStage.getTag());
            category.put(PushMessageHelper.ERROR_MESSAGE, str);
            if (str != null) {
                try {
                    MatchResult matchResultFind$default = Regex.find$default(LIZ, str, 0, 2, null);
                    if (matchResultFind$default != null) {
                        String string = matchResultFind$default.getValue().subSequence(8, 11).toString();
                        if (string != null) {
                            category.put("lynx_error_code", string);
                            return;
                        }
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.rel5.rel14", "trglyercod", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            }
            Result.m1866constructorimpl(null);
        }
    }
}
