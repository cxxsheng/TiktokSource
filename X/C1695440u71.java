package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.payment.experiment.PlayletTraceOpt;
import com.ss.android.ugc.aweme.payment.experiment.PlayletTraceUnReport;
import com.ss.android.ugc.aweme.payment.trace.TraceMonitor;
import com.ss.android.ugc.aweme.payment.trace.bar.TraceLegoTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u71, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695440u71 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r14, java.util.Map r15) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1695440u71.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.util.Map):java.util.Map");
    }

    public static void LIZIZ(final Aweme aweme, final String str, final String str2, final String str3) {
        if (((Boolean) PlayletTraceOpt.LIZ.getValue()).booleanValue()) {
            if (aweme != null) {
                if ((aweme.isSeriesAweme() || aweme.isSeriesContinueAdAweme()) && !Intrinsics.areEqual(str, "playlet")) {
                    Lego lego = Lego.INSTANCE;
                    if (lego.isBootFinish()) {
                        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0UiD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1695440u71.LIZJ(str, str2, aweme, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("log", str3)), MapsKt__MapsKt.emptyMap(), System.currentTimeMillis());
                            }
                        });
                        return;
                    }
                    Lego.Transaction transaction = lego.transaction();
                    transaction.add((LegoTask) new TraceLegoTask(aweme, str, str2, str3, System.currentTimeMillis()));
                    transaction.commit();
                    return;
                }
                return;
            }
            return;
        }
        Lego.Transaction transaction2 = Lego.INSTANCE.transaction();
        transaction2.add((LegoTask) new TraceLegoTask(aweme, str, str2, str3, System.currentTimeMillis()));
        transaction2.commit();
    }

    public static void LIZJ(String str, String str2, Aweme aweme, Map map, Map map2, long j) {
        Object objCreateFailure;
        String aid;
        Set setEntrySet;
        String str3 = str2;
        try {
            JSONObject jSONObject = new JSONObject();
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            Map<String, String> mapLJII = C1697090u9g.LJII(str, str3, null, aweme, null, Boolean.FALSE);
            JSONObject jSONObject2 = new JSONObject();
            if (mapLJII != null) {
                for (Map.Entry<String, String> entry2 : mapLJII.entrySet()) {
                    jSONObject2.put(entry2.getKey(), entry2.getValue());
                }
            }
            for (Map.Entry entry3 : ((LinkedHashMap) LIZ(aweme, map2)).entrySet()) {
                jSONObject2.put((String) entry3.getKey(), entry3.getValue());
            }
            if (map != null) {
                for (Map.Entry entry4 : map.entrySet()) {
                    jSONObject2.put((String) entry4.getKey(), entry4.getValue());
                }
            }
            jSONObject2.put("log", j);
            if (str3 == null) {
                str3 = "";
            }
            C1695470u74 c1695470u74 = new C1695470u74(str3, "paid");
            c1695470u74.LIZJ = "webcast_server_entertainment_paid";
            c1695470u74.LIZLLL = AccountProxyService.userService().getCurUserId();
            c1695470u74.LIZIZ("android", "event_source");
            String strJoinToString$default = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1695470u74.LIZIZ(aid, "ce_content_id");
            if (!((Boolean) PlayletTraceUnReport.LIZ.getValue()).booleanValue()) {
                if (jSONObject2.has("enter_from")) {
                    c1695470u74.LIZIZ(jSONObject2.get("enter_from"), "enter_from");
                }
                if (jSONObject2.has("previous_page")) {
                    c1695470u74.LIZIZ(jSONObject2.get("previous_page"), "previous_page");
                }
                if (jSONObject2.has("payment_type")) {
                    c1695470u74.LIZIZ(jSONObject2.get("payment_type"), "payment_type");
                }
                if (jSONObject2.has("source")) {
                    c1695470u74.LIZIZ(jSONObject2.get("source"), "source");
                }
                if (jSONObject2.has("log")) {
                    c1695470u74.LIZIZ(jSONObject2.get("log"), "log");
                }
                C2237341Can c2237341CanLIZ = c1695470u74.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EventType: ");
                sb.append(str);
                sb.append("\n  categoryMap:");
                if (map != null && (setEntrySet = map.entrySet()) != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, null, null, null, 0, null, null, 63, null);
                }
                sb.append(strJoinToString$default);
                sb.append(", extra params ");
                sb.append(map2);
                ALog.i("paid", StringBuilderCache.release(sb));
                TraceMonitor.LJ(c2237341CanLIZ, jSONObject2, jSONObject);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.tra2.bar6.PlayletBarTrace", "tra1wawd", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PaymentTraceUtil traceWithPaymentData fail, ");
            sb2.append(thM1869exceptionOrNullimpl);
            ALog.e("paid", StringBuilderCache.release(sb2));
        }
    }
}
