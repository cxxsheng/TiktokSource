package X;

import X.C02FW;
import X.C02LL;
import X.C607202Ih;
import X.C617302Me;
import X.InterfaceC618002Ml;
import android.os.SystemClock;
import com.bytedance.android.latch.prefetch.internal.PrefetchConfig$getRequestConfigByUri$1$prefetchApis$2;
import com.bytedance.android.latch.prefetch.internal.PrefetchPartial;
import com.bytedance.android.latch.prefetch.internal.Rule;
import com.bytedance.android.latch.prefetch.internal.UriWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.02LJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02LJ implements C02LN {
    public final Executor LIZ;
    public final C02LE LIZIZ;
    public final C02LI LIZJ;
    public boolean LIZLLL;
    public final CopyOnWriteArrayList<C02FW> LJ;

    public final void LIZIZ(final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZLLL) {
            callback.invoke();
        } else {
            this.LIZ.execute(new Runnable() { // from class: X.02LD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ.clear();
                    final C02LJ c02lj = this.a;
                    final List<String> configString = c02lj.LIZIZ.getConfigString();
                    c02lj.LIZ.execute(new Runnable() { // from class: X.02LC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objCreateFailure;
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            for (String str : configString) {
                                C02LJ c02lj2 = c02lj;
                                try {
                                    c02lj2.LJ.add(new C02FW(new JSONObject(str)));
                                    C02LI c02li = c02lj2.LIZJ;
                                    if (c02li != null) {
                                        c02li.LIZ(SystemClock.uptimeMillis() - jUptimeMillis, true);
                                        objCreateFailure = Unit.INSTANCE;
                                    } else {
                                        objCreateFailure = null;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.lat.pre3.in.ConfigManager$updateConfig$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    C02LJ c02lj3 = c02lj;
                                    C02LG.LIZ.LIZ("Failed to parse config json.", thM1869exceptionOrNullimpl);
                                    C02LI c02li2 = c02lj3.LIZJ;
                                    if (c02li2 != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Failed to parse config json, throwable: ");
                                        StringWriter stringWriter = new StringWriter();
                                        thM1869exceptionOrNullimpl.printStackTrace(new PrintWriter(stringWriter));
                                        String string = stringWriter.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "StringWriter()\n    .also…er(it)) }\n    .toString()");
                                        sb.append(string);
                                        StringBuilderCache.release(sb);
                                        c02li2.LIZ(-1L, false);
                                    }
                                }
                            }
                        }
                    });
                    this.a.LIZLLL = true;
                    C02LG.LIZ("ConfigManager initialized successfully.");
                    callback.invoke();
                }
            });
        }
    }

    @Override // X.C02LN
    public final C02LM LIZ(final UriWrapper uriWrapper, final InterfaceC618002Ml dataHolder) {
        final C02LK c02lk;
        Triple triple;
        Intrinsics.checkNotNullParameter(uriWrapper, "uriWrapper");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Iterator<C02FW> it = this.LJ.iterator();
        while (it.hasNext()) {
            final C02FW next = it.next();
            next.getClass();
            if (!next.LIZ.isEmpty() && (c02lk = next.LIZ.get(uriWrapper.LJ.getValue())) != null && c02lk.LIZJ == PrefetchPartial.NATIVE && (triple = (Triple) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(c02lk.LIZLLL), new Function1<Rule, Triple<? extends Map<String, ? extends C617302Me>, ? extends JSONObject, ? extends Integer>>() { // from class: com.bytedance.android.latch.prefetch.internal.PrefetchConfig$getRequestConfigByUri$1$prefetchApis$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Triple<? extends Map<String, ? extends C617302Me>, ? extends JSONObject, ? extends Integer> invoke(Rule rule) {
                    Object obj;
                    Map<String, Object> map;
                    Rule rule2 = rule;
                    Intrinsics.checkNotNullParameter(rule2, "rule");
                    List<C02LL> list = rule2.LIZJ;
                    UriWrapper uriWrapper2 = uriWrapper;
                    InterfaceC618002Ml interfaceC618002Ml = dataHolder;
                    C02FW c02fw = next;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        for (C02LL c02ll : list) {
                            String str = c02ll.LIZ;
                            if (Intrinsics.areEqual(str, "query")) {
                                Object obj2 = ((SortedMap) uriWrapper2.LIZLLL.getValue()).get(c02ll.LIZIZ);
                                String str2 = c02ll.LIZJ;
                                if (Intrinsics.areEqual(str2, "=")) {
                                    List<Object> list2 = c02ll.LIZLLL;
                                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                                        return null;
                                    }
                                    for (Object obj3 : list2) {
                                        c02fw.getClass();
                                        if (C02FW.LIZ(obj3, obj2)) {
                                            break;
                                        }
                                    }
                                    return null;
                                }
                                if (!Intrinsics.areEqual(str2, "!=")) {
                                    return null;
                                }
                                List<Object> list3 = c02ll.LIZLLL;
                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                    for (Object obj4 : list3) {
                                        c02fw.getClass();
                                        if (C02FW.LIZ(obj4, obj2)) {
                                            return null;
                                        }
                                    }
                                }
                            } else {
                                if (!Intrinsics.areEqual(str, "globalProps")) {
                                    return null;
                                }
                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) c02ll.LIZIZ, new String[]{"."}, false, 0, 6, (Object) null);
                                Map<String, Object> globalProps = interfaceC618002Ml.getGlobalProps();
                                Object obj5 = null;
                                int i = 0;
                                for (Object obj6 : listSplit$default) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    if (globalProps != null) {
                                        obj = globalProps.get(obj6);
                                        if (obj != null && i != listSplit$default.size() - 1) {
                                            if (obj instanceof Map) {
                                                map = (Map) obj;
                                            } else {
                                                map = null;
                                            }
                                            globalProps = map;
                                        }
                                        i = i2;
                                    } else {
                                        obj = null;
                                    }
                                    obj5 = obj;
                                    i = i2;
                                }
                                String str3 = c02ll.LIZJ;
                                if (Intrinsics.areEqual(str3, "=")) {
                                    List<Object> list4 = c02ll.LIZLLL;
                                    if ((list4 instanceof Collection) && list4.isEmpty()) {
                                        return null;
                                    }
                                    for (Object obj7 : list4) {
                                        c02fw.getClass();
                                        if (C02FW.LIZ(obj7, obj5)) {
                                            break;
                                        }
                                    }
                                    return null;
                                }
                                if (!Intrinsics.areEqual(str3, "!=")) {
                                    return null;
                                }
                                List<Object> list5 = c02ll.LIZLLL;
                                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                    for (Object obj8 : list5) {
                                        c02fw.getClass();
                                        if (C02FW.LIZ(obj8, obj5)) {
                                            return null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return new Triple<>(rule2.LIZIZ, C607202Ih.LIZIZ(rule2.LIZ), Integer.valueOf(c02lk.LIZIZ));
                }
            }), (PrefetchConfig$getRequestConfigByUri$1$prefetchApis$2) new Function1<Triple<? extends Map<String, ? extends C617302Me>, ? extends JSONObject, ? extends Integer>, Boolean>() { // from class: com.bytedance.android.latch.prefetch.internal.PrefetchConfig$getRequestConfigByUri$1$prefetchApis$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Triple<? extends Map<String, ? extends C617302Me>, ? extends JSONObject, ? extends Integer> triple2) {
                    boolean z;
                    if (triple2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }))) != null) {
                return new C02LM(c02lk.LIZ, (Map) triple.getFirst(), (JSONObject) triple.getSecond(), ((Number) triple.getThird()).intValue());
            }
        }
        return null;
    }

    public C02LJ(Executor workerExecutor, C02LE configProvider, C02LI c02li) {
        Intrinsics.checkNotNullParameter(workerExecutor, "workerExecutor");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        this.LIZ = workerExecutor;
        this.LIZIZ = configProvider;
        this.LIZJ = c02li;
        this.LJ = new CopyOnWriteArrayList<>();
    }
}
