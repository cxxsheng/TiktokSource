package X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.ParamPredicate;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.RuleConfigs;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.entity.CheckResult;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.entity.EventEntry;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.entity.Type;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20781916Du {
    public static final C20782016Dv LIZ = new InterfaceC1498720ozj() { // from class: X.16Dv
        @Override // X.InterfaceC1498720ozj
        public final void LIZ(String event, JSONObject json) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(json, "json");
            if (!TextUtils.isEmpty(event)) {
                Map<String, EventEntry> map = C20781916Du.LIZIZ;
                if (map.containsKey(event)) {
                    final C1002330c56 c1002330c56 = new C1002330c56(json);
                    final EventEntry eventEntry = (EventEntry) ((LinkedHashMap) map).get(event);
                    if (eventEntry != null && eventEntry.getEvent() != null) {
                        String event2 = eventEntry.getEvent();
                        StackTraceElement[] stackTrace = new RuntimeException().getStackTrace();
                        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                        final CheckResult checkResult = new CheckResult(event2, c1002330c56, stackTrace, CheckResult.Type.ROUTER);
                        TransmitHandler transmitHandler = C20781916Du.LJFF;
                        if (transmitHandler != null) {
                            transmitHandler.post(new Runnable() { // from class: X.16Dx
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Object objCreateFailure;
                                    Map<String, List<ParamPredicate>> map2;
                                    EventEntry eventEntry2 = eventEntry;
                                    CheckResult checkResult2 = checkResult;
                                    Params params = c1002330c56;
                                    try {
                                        map2 = C20781916Du.LJI;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.p.too3.mob3.rou5.SchemaCheckManager$verifyCurrentRouter$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    if (!map2.containsKey(eventEntry2.getEvent()) && !C20782416Dz.LIZ(eventEntry2.getEvent(), map2)) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(eventEntry2.getEvent());
                                        sb.append("的simple校验配置不是JsonArray格式!!!");
                                        String strRelease = StringBuilderCache.release(sb);
                                        checkResult2.LIZLLL = new C20299414Of(strRelease, strRelease);
                                        Message.obtain(C20781916Du.LJ, 0, checkResult2).sendToTarget();
                                        return;
                                    }
                                    List list = (List) ((LinkedHashMap) map2).get(eventEntry2.getEvent());
                                    if (list != null) {
                                        checkResult2.LIZJ = true;
                                        List<String> androidOwner = eventEntry2.getAndroidOwner();
                                        if (androidOwner != null && (true ^ androidOwner.isEmpty())) {
                                            checkResult2.LJ = androidOwner.get(0);
                                        }
                                        C20782316Dy c20782316DyLIZIZ = C20782416Dz.LIZIZ(params, eventEntry2.getEvent(), list);
                                        if (c20782316DyLIZIZ.LIZ) {
                                            C20782316Dy c20782316DyLIZ = C16E0.LIZ(eventEntry2.getEvent(), params, C20781916Du.LIZJ);
                                            if (!c20782316DyLIZ.LIZ) {
                                                checkResult2.LIZJ = false;
                                                if (c20782316DyLIZ.LIZLLL == Type.CONFIG) {
                                                    Intrinsics.checkNotNullParameter(CheckResult.Type.CONFIG, "<set-?>");
                                                }
                                                checkResult2.LIZLLL = c20782316DyLIZ.LIZIZ;
                                                if (!TextUtils.isEmpty(c20782316DyLIZ.LIZJ)) {
                                                    checkResult2.LJ = c20782316DyLIZ.LIZJ;
                                                }
                                            }
                                        } else {
                                            checkResult2.LIZJ = false;
                                            if (c20782316DyLIZIZ.LIZLLL == Type.CONFIG) {
                                                Intrinsics.checkNotNullParameter(CheckResult.Type.CONFIG, "<set-?>");
                                            }
                                            checkResult2.LIZLLL = c20782316DyLIZIZ.LIZIZ;
                                        }
                                        Message.obtain(C20781916Du.LJ, 0, checkResult2).sendToTarget();
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("event:");
                                        sb2.append(checkResult2.LIZ);
                                        sb2.append(",result:");
                                        sb2.append(checkResult2.LIZJ);
                                        StringBuilderCache.release(sb2);
                                    }
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                    if (thM1869exceptionOrNullimpl != null) {
                                        C20781916Du.LIZ(thM1869exceptionOrNullimpl);
                                    }
                                }
                            });
                        }
                    }
                }
            }
        }
    };
    public static final Map<String, EventEntry> LIZIZ = new LinkedHashMap();
    public static final Map<String, RuleConfigs> LIZJ = new LinkedHashMap();
    public static volatile boolean LIZLLL;
    public static final TransmitHandler LJ;
    public static final TransmitHandler LJFF;
    public static final Map<String, List<ParamPredicate>> LJI;
    public static String LJII;
    public static final LinkedList<String> LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.16Dv] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.16Dw
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public static void LIZ(Message msg) {
                CheckResult checkResult;
                Object objCreateFailure;
                String str;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Object obj = msg.obj;
                if (obj instanceof CheckResult) {
                    checkResult = (CheckResult) obj;
                } else {
                    checkResult = null;
                }
                if (msg.what == 0 && checkResult != null && !checkResult.LIZJ) {
                    C20782016Dv c20782016Dv = C20781916Du.LIZ;
                    CheckResult.Type type = CheckResult.Type.MOB;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("event", checkResult.LIZ);
                        String str2 = checkResult.LJ;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        jSONObject.put("owner", str2);
                        C20299414Of c20299414Of = checkResult.LIZLLL;
                        if (c20299414Of != null && (str = c20299414Of.LIZIZ) != null) {
                            str3 = str;
                        }
                        jSONObject.put("message", str3);
                        jSONObject.put("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(checkResult.LIZIZ.toJson()));
                        jSONObject.put("last_bullet_url", C20781916Du.LJII);
                        LinkedList<String> linkedList = C20781916Du.LJIIIIZZ;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedList, 10));
                        Iterator<String> it = linkedList.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next() + '\n');
                        }
                        jSONObject.put("router_urls", arrayList.toString());
                        jSONObject.put("ruleVersion", C16E5.LIZ());
                        C1285320jRX c1285320jRX = new C1285320jRX();
                        c1285320jRX.LIZ = "poi_params_verify";
                        c1285320jRX.LIZJ = jSONObject;
                        ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.p.too3.mob3.rou5.sch39", "upsla", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C20781916Du.LIZ(thM1869exceptionOrNullimpl);
                    }
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "SchemaCheckManager_<clinit>_mainHandler");
        LJ = transmitHandler;
        HandlerThread handlerThreadObtainReuseHandlerThreadForASM = HandlerHub.obtainReuseHandlerThreadForASM("RouterCheckManager", 1);
        LJI = new LinkedHashMap();
        LJII = "";
        LJIIIIZZ = new LinkedList<>();
        ThreadMethodProxy.start(handlerThreadObtainReuseHandlerThreadForASM);
        TransmitHandler transmitHandler2 = new TransmitHandler(handlerThreadObtainReuseHandlerThreadForASM.getLooper());
        QmiHandler.setName2(transmitHandler2, "SchemaCheckManager_<clinit>_routerCheckHandler");
        LJFF = transmitHandler2;
    }

    public static void LIZIZ() {
        if (LIZLLL) {
            return;
        }
        ((LinkedHashMap) LJI).clear();
        ((LinkedHashMap) LIZJ).clear();
        Map<String, EventEntry> map = LIZIZ;
        ((LinkedHashMap) map).clear();
        Intrinsics.checkNotNullParameter(map, "map");
        String absolutePath = new File(C16E5.LIZIZ, "bandage/router/router_core.json").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String strLIZIZ = C0HPY.LIZIZ(absolutePath);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            Intrinsics.checkNotNull(strLIZIZ);
            for (EventEntry eventEntry : GsonUtil.toList(strLIZIZ, EventEntry[].class)) {
                if (!TextUtils.isEmpty(eventEntry.getEvent())) {
                    String event = eventEntry.getEvent();
                    Intrinsics.checkNotNull(event);
                    map.put(event, eventEntry);
                }
            }
        }
        C1498710ozi.LIZ = LIZ;
        LIZLLL = true;
    }

    public static void LIZ(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        CrashlyticsWrapper.logException(t2);
    }
}
