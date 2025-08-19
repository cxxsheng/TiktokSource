package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.api.RouteResult;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Uiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784300Uiv implements InterfaceC1253050ibU {
    public final String a;
    public Function0<Unit> b;
    public final C784270Uis c;

    public C784300Uiv(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.a = url;
        this.c = new C784270Uis(url);
    }

    @Override // X.InterfaceC1253050ibU
    public final void LJIIL(RouteResult routeResult, final C1252820ib7 routeStack) {
        Intrinsics.checkNotNullParameter(routeResult, "routeResult");
        Intrinsics.checkNotNullParameter(routeStack, "routeStack");
        final C784270Uis c784270Uis = this.c;
        final String schema = this.a;
        c784270Uis.getClass();
        Intrinsics.checkNotNullParameter(schema, "schema");
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0Uiu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1253030ibS abstractC1253030ibS = routeStack;
                String str = schema;
                C784270Uis c784270Uis2 = c784270Uis;
                try {
                    JSONObject jSONObject = new JSONObject();
                    List<InterfaceC784310Uiw> listLIZJ = abstractC1253030ibS.LIZJ();
                    jSONObject.putOpt("schema", str);
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "gd_label", false, 2, (Object) null)) {
                        jSONObject.putOpt("gd_label", Uri.parse(str).getQueryParameter("gd_label"));
                    }
                    RouteMonitorManager.LJIIJJI.getClass();
                    jSONObject.putOpt("cold_open_time", Long.valueOf(RouteMonitorManager.LJ));
                    for (InterfaceC784310Uiw interfaceC784310Uiw : listLIZJ) {
                        jSONObject.putOpt(interfaceC784310Uiw.getStageName(), Long.valueOf(interfaceC784310Uiw.getTimestamp()));
                        jSONObject.putOpt(interfaceC784310Uiw.getDescribe(), Long.valueOf(interfaceC784310Uiw.getTimestamp()));
                    }
                    c784270Uis2.getClass();
                    C784270Uis.LIZ(listLIZJ, jSONObject);
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_cold_landing_stack", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.intercepter.MallColdStackEvent", "com.ss.android.ugc.aweme.commerce.sdk.intercepter.MallColdStackEvent$report$1", "run", "()V", "0");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.int12.MallColdStackEvent$report$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC1253050ibU
    public final void LJIIJJI(InterfaceC784310Uiw stage, C1252820ib7 routeStack) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(routeStack, "routeStack");
        C784270Uis c784270Uis = this.c;
        c784270Uis.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("schema", c784270Uis.LIZ);
            jSONObject.putOpt("gd_label", c784270Uis.LIZIZ());
            jSONObject.putOpt(stage.getStageName(), Long.valueOf(stage.getTimestamp()));
            jSONObject.putOpt(stage.getDescribe(), Long.valueOf(stage.getTimestamp()));
            jSONObject.putOpt("total_time", Long.valueOf(stage.LIZIZ()));
            RouteMonitorManager.LJIIJJI.getClass();
            jSONObject.putOpt("cold_open_time", Long.valueOf(RouteMonitorManager.LJ));
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_cold_landing_stage", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.intercepter.MallColdStackEvent", "com.ss.android.ugc.aweme.commerce.sdk.intercepter.MallColdStackEvent", "reportStage", "(Lcom/ss/android/ugc/route_monitor/api/IStage;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.int12.mal18", "rsta6", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
