package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.tools.prefetch.IMonitor;
import com.bytedance.ies.tools.prefetch.PrefetchDebugTool;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.02L9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02L9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C02L5 a;
    public final /* synthetic */ List b;

    public C02L9(C02L5 c02l5, List list) {
        this.a = c02l5;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            try {
                C02L6 c02l6 = new C02L6(new JSONObject((String) it.next()));
                this.a.LIZIZ.put(c02l6.LIZ, c02l6);
                if (!TextUtils.isEmpty(c02l6.LIZ)) {
                    IMonitor iMonitor = this.a.LJI;
                    if (iMonitor != null) {
                        iMonitor.onConfigLoaded(true, null);
                    }
                } else {
                    IMonitor iMonitor2 = this.a.LJI;
                    if (iMonitor2 != null) {
                        iMonitor2.onConfigLoaded(false, "'project' missing.");
                    }
                }
                C02L5 c02l5 = this.a;
                if (c02l5.LIZJ) {
                    PrefetchDebugTool prefetchDebugTool = PrefetchDebugTool.LIZLLL;
                    String str = c02l5.LIZLLL;
                    Lazy lazy = PrefetchDebugTool.LIZIZ;
                    KProperty[] kPropertyArr = PrefetchDebugTool.LIZ;
                    if (!((ConcurrentHashMap) lazy.getValue()).containsKey(str)) {
                        ((ConcurrentHashMap) lazy.getValue()).put(str, new ArrayList());
                    }
                    ArrayList arrayList = (ArrayList) ((ConcurrentHashMap) lazy.getValue()).get(str);
                    if (arrayList != null) {
                        arrayList.add(new Object() { // from class: X.02LA
                        });
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.t.pre3.ConfigManager$updateConfig$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C617602Mh.LIZ.onLog(3, "Failed to parse config json.", thM1869exceptionOrNullimpl);
                IMonitor iMonitor3 = this.a.LJI;
                if (iMonitor3 != null) {
                    StringWriter stringWriter = new StringWriter();
                    thM1869exceptionOrNullimpl.printStackTrace(new PrintWriter(stringWriter));
                    String string = stringWriter.toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "StringWriter()\n    .also…er(it)) }\n    .toString()");
                    iMonitor3.onConfigLoaded(false, O.C("Failed to parse config json, throwable: ", string));
                }
            }
        }
    }
}
