package X;

import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTab;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0h3N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193460h3N {
    public final C0ZHL LIZ;
    public final AbstractC1184630gp8<C898510Z6o> LIZIZ;
    public final Map<String, Task<?>> LIZJ;
    public final Map<String, C898510Z6o> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    public C1193460h3N(C0ZHL c0zhl) {
        C874120YAt c874120YAt;
        ?? next;
        this.LIZ = c0zhl;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next == 0 || (next instanceof AbstractC1184630gp8)) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            abstractC1184630gp8 = next instanceof AbstractC1184630gp8 ? next : null;
        }
        this.LIZIZ = abstractC1184630gp8;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
    }

    public static void LIZ(SearchResultParam searchResultParam, Map map) {
        JSONObject jSONObject;
        try {
            String clientEngineExtra = searchResultParam.getClientEngineExtra();
            if (clientEngineExtra != null && clientEngineExtra.length() > 0) {
                jSONObject = new JSONObject(clientEngineExtra);
            } else {
                jSONObject = new JSONObject();
            }
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            searchResultParam.setClientEngineExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.hotspot_ai.co.HotSpotDynamicTabNetWorker", "ap", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Pair<Task<?>, C1894850zIe> LIZIZ(HotSpotDynamicTab hotSpotDynamicTab, boolean z) {
        AbstractC1184630gp8<C898510Z6o> abstractC1184630gp8;
        HashMap<String, String> map;
        String str;
        String strLIZJ = hotSpotDynamicTab.LIZJ();
        if (strLIZJ == null || (abstractC1184630gp8 = this.LIZIZ) == null) {
            return null;
        }
        RequestType requestType = RequestType.RAW_REQUEST;
        C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.RAW_REQUEST);
        c1172030gUo.LJII = NewRequestType.RAW_REQUEST;
        c1172030gUo.LJIIIIZZ = strLIZJ;
        String str2 = (String) ((HashMap) hotSpotDynamicTab.LJ.getValue()).get("request_params");
        if (str2 != null) {
            map = C885760YiB.LIZ(str2);
        } else {
            map = new HashMap<>();
        }
        if (z) {
            map.remove("hot_spot_version");
        }
        c1172030gUo.LJJIII = map;
        if (z) {
            str = "pull_fresh";
        } else {
            str = (String) ((HashMap) hotSpotDynamicTab.LJ.getValue()).get("search_source");
        }
        c1172030gUo.LJ(str);
        return abstractC1184630gp8.LLLZLZ(requestType, new HashMap(), c1172030gUo.LIZIZ());
    }

    public final void LIZJ(HotSpotDynamicTab tab, boolean z, final Function1<? super AbstractC1193640h3f, Unit> callback) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String strLIZIZ = tab.LIZIZ();
        C1894860zIf c1894860zIfLIZ = null;
        if (!z) {
            C898510Z6o c898510Z6oRemove = this.LIZLLL.remove(strLIZIZ);
            if (c898510Z6oRemove != null) {
                callback.invoke(new C1193590h3a(c898510Z6oRemove));
                return;
            }
            Task task = (Task) ((LinkedHashMap) this.LIZJ).get(strLIZIZ);
            if (task != null) {
                final boolean z2 = true;
                task.continueWith(new Continuation() { // from class: X.0h3O
                    @Override // bolts.Continuation
                    public final Object then(Task task2) {
                        if (task2.isCancelled()) {
                            callback.invoke(new C1193600h3b(1, null));
                        } else if (task2.isFaulted()) {
                            callback.invoke(new C1193600h3b(2, task2.getError()));
                        } else {
                            C898510Z6o c898510Z6o = (C898510Z6o) task2.getResult();
                            if (c898510Z6o == null) {
                                callback.invoke(new C1193600h3b(3, null));
                            } else {
                                callback.invoke(new C1193590h3a(c898510Z6o));
                                if (z2) {
                                    this.LIZLLL.remove(strLIZIZ);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR, null);
                return;
            }
        }
        Pair<Task<?>, C1894850zIe> pairLIZIZ = LIZIZ(tab, z);
        if (pairLIZIZ == null) {
            callback.invoke(new C1193600h3b(4, null));
            return;
        }
        Task<?> first = pairLIZIZ.getFirst();
        C1894850zIe second = pairLIZIZ.getSecond();
        if ((first instanceof Task) && first != null) {
            final boolean z3 = false;
            Continuation<?, TContinuationResult> continuation = new Continuation() { // from class: X.0h3O
                @Override // bolts.Continuation
                public final Object then(Task task2) {
                    if (task2.isCancelled()) {
                        callback.invoke(new C1193600h3b(1, null));
                    } else if (task2.isFaulted()) {
                        callback.invoke(new C1193600h3b(2, task2.getError()));
                    } else {
                        C898510Z6o c898510Z6o = (C898510Z6o) task2.getResult();
                        if (c898510Z6o == null) {
                            callback.invoke(new C1193600h3b(3, null));
                        } else {
                            callback.invoke(new C1193590h3a(c898510Z6o));
                            if (z3) {
                                this.LIZLLL.remove(strLIZIZ);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            Executor executor = Task.UI_THREAD_EXECUTOR;
            if (second != null) {
                c1894860zIfLIZ = second.LIZ();
            }
            first.continueWith(continuation, executor, c1894860zIfLIZ);
        }
    }
}
