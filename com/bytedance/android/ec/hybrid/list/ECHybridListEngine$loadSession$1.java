package com.bytedance.android.ec.hybrid.list;

import X.C0NFR;
import X.C590350Mys;
import X.C591970N3o;
import X.InterfaceC590270Myk;
import X.RunnableC590170Mya;
import Y.ASListenerS7S0100000_14;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.util.AsyncKt;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.ec.hybrid.list.util.ECHybridListSession;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridMonitorSceneWrapper;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS23S0600000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final /* synthetic */ class ECHybridListEngine$loadSession$1 extends FunctionReferenceImpl implements Function2<Boolean, String, Unit> {
    public ECHybridListEngine$loadSession$1(Object obj) {
        super(2, obj, ECHybridRecyclerView.class, "dataSetChangeCallBack", "dataSetChangeCallBack(ZLjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
        invoke(bool.booleanValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, final String p1) {
        Function2<? super Long, ? super Boolean, Unit> function2;
        Intrinsics.checkNotNullParameter(p1, "p1");
        final ECHybridRecyclerView eCHybridRecyclerView = (ECHybridRecyclerView) this.receiver;
        eCHybridRecyclerView.getClass();
        ECHybridListAdapter adapter = eCHybridRecyclerView.getAdapter();
        adapter.getClass();
        adapter.q = p1;
        if (!Intrinsics.areEqual(p1, "cache")) {
            CommonUtilKt.postFrameCallbackCompat(new Function0<Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$dataSetChangeCallBack$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Object objCreateFailure;
                    AbilityManager abilityManager;
                    LoadMoreAbility loadMoreAbility;
                    ECHybridRecyclerView eCHybridRecyclerView2 = eCHybridRecyclerView;
                    try {
                        VirtualLayoutManager layoutManager = eCHybridRecyclerView2.getLayoutManager();
                        if (layoutManager != null) {
                            if (eCHybridRecyclerView2.LJJJJLL(layoutManager.findLastVisibleItemPosition()) && (abilityManager = eCHybridRecyclerView2.getAbilityManager()) != null && (loadMoreAbility = (LoadMoreAbility) abilityManager.getAbility(LoadMoreAbility.class)) != null) {
                                loadMoreAbility.loadMore();
                            }
                            objCreateFailure = Unit.INSTANCE;
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.v.ECHybridRecyclerView$dataSetChangeCallBack$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        Lazy lazy = ECMallLogUtil.LIZ;
                        C591970N3o c591970N3o = C591970N3o.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("find_last_visible_error, ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        ECMallLogUtil.LIZIZ(c591970N3o, StringBuilderCache.release(sb));
                        ECHybridMonitorUtil.INSTANCE.getClass();
                        ECHybridMonitorUtil.LIZ("find_last_visible_error", "", null);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        if (z) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFR c0nfr = C0NFR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECHybridRecyclerView#dataSetChangeCallBack(), flag = ");
            sb.append(p1);
            sb.append(", timestamp = ");
            sb.append(System.currentTimeMillis());
            ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb));
            final C590350Mys c590350Mys = eCHybridRecyclerView.getAdapter().j;
            if (!c590350Mys.LJII) {
                c590350Mys.LJII = true;
                if (!c590350Mys.LJI && (function2 = c590350Mys.LJFF) != null) {
                    function2.invoke(Long.valueOf(System.currentTimeMillis()), Boolean.TRUE);
                }
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    c590350Mys.LIZJ();
                } else {
                    c590350Mys.LIZ.post(new Runnable() { // from class: X.0MyO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c590350Mys.LIZJ();
                        }
                    });
                }
            }
            ECHybridListSession eCHybridListSession = eCHybridRecyclerView.b;
            if (eCHybridListSession != null) {
                eCHybridListSession.LJ = Long.valueOf(System.currentTimeMillis());
            }
            eCHybridRecyclerView.p = true;
            TimonTransmit.android_view_View_post(eCHybridRecyclerView, new Runnable() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$dataSetChangeCallBack$2
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    final long jCurrentTimeMillis;
                    long jCurrentTimeMillis2;
                    boolean z2;
                    long j;
                    InterfaceC590270Myk interfaceC590270Myk;
                    Object next;
                    Long l = eCHybridRecyclerView.q;
                    if (l != null) {
                        jCurrentTimeMillis = l.longValue();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    Long l2 = (Long) ((LinkedHashMap) eCHybridRecyclerView.r).get(p1);
                    if (l2 != null) {
                        jCurrentTimeMillis2 = l2.longValue();
                        z2 = false;
                    } else {
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                        z2 = true;
                    }
                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"non_feed", "feed"});
                    if (z2 && listListOf.contains(p1)) {
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listListOf);
                        mutableList.remove(p1);
                        mutableList.add("real");
                        Iterator it = ((LinkedHashMap) eCHybridRecyclerView.r).entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (mutableList.contains(((Map.Entry) next).getKey())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry != null) {
                            ECHybridRecyclerView eCHybridRecyclerView2 = eCHybridRecyclerView;
                            String str = p1;
                            jCurrentTimeMillis2 = ((Number) entry.getValue()).longValue();
                            eCHybridRecyclerView2.r.put(str, entry.getValue());
                            Lazy lazy2 = ECMallLogUtil.LIZ;
                            C0NFR c0nfr2 = C0NFR.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ECHybridRecyclerView#dataSetChangeCallBack(), drawEndTime of ");
                            sb2.append(str);
                            sb2.append(" not found, use drawEndTime of ");
                            sb2.append((String) entry.getKey());
                            sb2.append(" instead, drawEndTime = ");
                            sb2.append(((Number) entry.getValue()).longValue());
                            ECMallLogUtil.LIZLLL(c0nfr2, StringBuilderCache.release(sb2));
                        }
                    }
                    ECHybridRecyclerView eCHybridRecyclerView3 = eCHybridRecyclerView;
                    eCHybridRecyclerView3.k = true;
                    eCHybridRecyclerView3.getAdapter().p = true;
                    final ECFMPLynxLoadResult eCFMPLynxLoadResult = new ECFMPLynxLoadResult(p1);
                    ECFMPLynxLoadResult eCFMPLynxLoadResult2 = new ECFMPLynxLoadResult(p1);
                    Ref.LongRef longRef = new Ref.LongRef();
                    Ref.LongRef longRef2 = new Ref.LongRef();
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    ECHybridRecyclerView eCHybridRecyclerView4 = eCHybridRecyclerView;
                    eCHybridRecyclerView4.LJJJ(new ALambdaS23S0600000_14(booleanRef, eCFMPLynxLoadResult, eCFMPLynxLoadResult2, eCHybridRecyclerView4, longRef, longRef2, 1));
                    eCFMPLynxLoadResult.LJ = longRef.element;
                    eCFMPLynxLoadResult.LJFF = longRef2.element;
                    eCFMPLynxLoadResult.LJIIIZ = booleanRef.element;
                    if (Intrinsics.areEqual(p1, "cache") && z2 && ECHybridRecyclerView.b1.getValue().booleanValue()) {
                        j = jCurrentTimeMillis;
                    } else {
                        if (!eCHybridRecyclerView.r.containsKey(p1)) {
                            eCHybridRecyclerView.r.put(p1, Long.valueOf(jCurrentTimeMillis2));
                            Lazy lazy3 = ECMallLogUtil.LIZ;
                            C0NFR c0nfr3 = C0NFR.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("ECHybridRecyclerView#dataSetChangeCallBack(), drawEndTime of ");
                            sb3.append(p1);
                            sb3.append(" not found, use fallback timestamp, drawEndTime = ");
                            sb3.append(jCurrentTimeMillis2);
                            ECMallLogUtil.LIZLLL(c0nfr3, StringBuilderCache.release(sb3));
                        }
                        Lazy lazy4 = ECMallLogUtil.LIZ;
                        C0NFR c0nfr4 = C0NFR.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ECHybridRecyclerView#dataSetChangeCallBack(), setRVDispatchDrawEndResult, flag = ");
                        sb4.append(p1);
                        sb4.append(", drawEndTime = ");
                        sb4.append(jCurrentTimeMillis2);
                        ECMallLogUtil.LIZLLL(c0nfr4, StringBuilderCache.release(sb4));
                        final ECHybridRecyclerView eCHybridRecyclerView5 = eCHybridRecyclerView;
                        ECHybridListSession eCHybridListSession2 = eCHybridRecyclerView5.b;
                        if (eCHybridListSession2 != null) {
                            eCHybridListSession2.LJFF = Long.valueOf(jCurrentTimeMillis);
                        }
                        final ECHybridListSession eCHybridListSession3 = eCHybridRecyclerView5.b;
                        if (eCHybridListSession3 != null && !eCHybridListSession3.LJI) {
                            eCHybridListSession3.LJI = true;
                            AsyncKt.safeAsync(new Runnable() { // from class: X.0MyZ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    String str2;
                                    C590410Myy c590410Myy = C590410Myy.LIZ;
                                    JSONObject jSONObject = new JSONObject();
                                    HybridMonitorSceneWrapper hybridMonitorSceneWrapper = eCHybridListSession3.LIZ;
                                    if (hybridMonitorSceneWrapper == null || (str2 = hybridMonitorSceneWrapper.LIZ) == null) {
                                        str2 = "default";
                                    }
                                    jSONObject.put("monitor_scene", str2);
                                    JSONObject jSONObject2 = new JSONObject();
                                    ECHybridListSession eCHybridListSession4 = eCHybridListSession3;
                                    eCHybridListSession4.getClass();
                                    jSONObject2.put("t_load_bundle_start", (Object) null);
                                    jSONObject2.put("t_load_bundle_end", (Object) null);
                                    Long l3 = eCHybridListSession4.LJFF;
                                    if (l3 != null) {
                                        long jLongValue = l3.longValue();
                                        jSONObject2.put("t_list_first_screen", jLongValue);
                                        Long l4 = eCHybridListSession4.LIZIZ;
                                        if (l4 != null) {
                                            long jLongValue2 = l4.longValue();
                                            jSONObject2.put("t_open_time", jLongValue2);
                                            jSONObject2.put("ec_list_kit_first_screen", jLongValue - jLongValue2);
                                        }
                                        Long l5 = eCHybridListSession4.LJ;
                                        if (l5 != null) {
                                            long jLongValue3 = l5.longValue();
                                            jSONObject2.put("t_list_load_start", jLongValue3);
                                            jSONObject2.put("ec_list_kit_load_cost", jLongValue - jLongValue3);
                                        }
                                    }
                                    Long l6 = eCHybridListSession4.LIZLLL;
                                    if (l6 != null) {
                                        long jLongValue4 = l6.longValue();
                                        jSONObject2.put("t_net_end", jLongValue4);
                                        Long l7 = eCHybridListSession4.LIZJ;
                                        if (l7 != null) {
                                            long jLongValue5 = l7.longValue();
                                            jSONObject2.put("t_net_start", jLongValue5);
                                            jSONObject2.put("ec_list_kit_data_request_cost", jLongValue4 - jLongValue5);
                                        }
                                    }
                                    c590410Myy.getClass();
                                    C590410Myy.LIZ("ec_list_kit_first_screen", jSONObject, jSONObject2, null);
                                }
                            });
                        }
                        eCHybridRecyclerView5.LJJJJIZL();
                        if (!Intrinsics.areEqual(eCFMPLynxLoadResult.LIZ, "cache")) {
                            if (eCHybridRecyclerView5.getAutoplayConfig().LJIIL(eCHybridRecyclerView5.g)) {
                                eCHybridRecyclerView5.LJJIJL();
                            } else {
                                eCHybridRecyclerView5.LJJIJIL(null, new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$setRVDispatchDrawEndResult$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) {
                                        BaseViewHolder it2 = baseViewHolder;
                                        Intrinsics.checkNotNullParameter(it2, "it");
                                        ECHybridRecyclerView eCHybridRecyclerView6 = eCHybridRecyclerView5;
                                        Lazy<Boolean> lazy5 = ECHybridRecyclerView.b1;
                                        eCHybridRecyclerView6.LJJIJIIJIL(it2, false);
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        }
                        if (!Intrinsics.areEqual(eCFMPLynxLoadResult.LIZ, "cache")) {
                            eCHybridRecyclerView5.v.invoke();
                        }
                        j = jCurrentTimeMillis;
                        final long j2 = jCurrentTimeMillis2;
                        TimonTransmit.android_view_View_post(eCHybridRecyclerView5, new Runnable() { // from class: X.0Myc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                List<Function3<Long, Long, ECFMPLynxLoadResult, Unit>> firstScreenCallbacks = eCHybridRecyclerView5.getFirstScreenCallbacks();
                                if (firstScreenCallbacks != null) {
                                    long j3 = jCurrentTimeMillis;
                                    long j4 = j2;
                                    ECFMPLynxLoadResult eCFMPLynxLoadResult3 = eCFMPLynxLoadResult;
                                    Iterator<T> it2 = firstScreenCallbacks.iterator();
                                    while (it2.hasNext()) {
                                        ((Function3) it2.next()).invoke(Long.valueOf(j3), Long.valueOf(j4), eCFMPLynxLoadResult3);
                                    }
                                }
                                ECHybridRecyclerView eCHybridRecyclerView6 = eCHybridRecyclerView5;
                                eCHybridRecyclerView6.addOnScrollListener(new ASListenerS7S0100000_14(eCHybridRecyclerView6, 0));
                            }
                        });
                    }
                    eCFMPLynxLoadResult.LJIIIIZZ = eCHybridRecyclerView.getAdapter().u;
                    if (eCFMPLynxLoadResult2.LIZIZ == eCFMPLynxLoadResult2.LIZJ + eCFMPLynxLoadResult2.LIZLLL) {
                        eCFMPLynxLoadResult2.LJ = longRef.element;
                        eCFMPLynxLoadResult2.LJFF = longRef2.element;
                        eCFMPLynxLoadResult2.LJIIIZ = booleanRef.element;
                        eCFMPLynxLoadResult2.LJIIIIZZ = eCHybridRecyclerView.getAdapter().u;
                        eCHybridRecyclerView.LJJJJLI(j, eCFMPLynxLoadResult2);
                    }
                    RunnableC590170Mya runnableC590170Mya = eCHybridRecyclerView.L0;
                    if (runnableC590170Mya != null) {
                        runnableC590170Mya.run();
                    }
                    ECHybridRecyclerView eCHybridRecyclerView6 = eCHybridRecyclerView;
                    eCHybridRecyclerView6.L0 = null;
                    eCHybridRecyclerView6.C.clear();
                    eCHybridRecyclerView.LJJIJL();
                    AbilityManager abilityManager = eCHybridRecyclerView.getAbilityManager();
                    if (abilityManager != null && (interfaceC590270Myk = (InterfaceC590270Myk) abilityManager.getAbility(InterfaceC590270Myk.class)) != null) {
                        interfaceC590270Myk.LIZJ();
                    }
                }
            });
        }
    }
}
