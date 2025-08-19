package X;

import Y.AContinuationS674S0100000_26;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchTaskDataResult;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper;
import com.ss.android.ugc.aweme.network.CoinTaskApi;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferFeedPrefetchMap;
import com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gQ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169080gQ3 implements ISearchInterDataPrefetchHelper {
    public static final C1169080gQ3 LIZ = new C1169080gQ3();
    public static final NextLiveData<C1166800gMN> LIZIZ = new NextLiveData<>();

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper
    public final void resetGold() {
        LIZIZ.setValue(null);
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper
    public final boolean notPrefetchCoinData() {
        if (LIZJ() == null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper
    public final boolean notPrefetchHotData() {
        if (LIZLLL() == null) {
            return true;
        }
        return false;
    }

    public static LinkedTreeMap LIZJ() {
        Map<String, LinkedTreeMap<String, Object>> map;
        if (!C228400nf.LIZ || (map = SearchTransferFeedPrefetchMap.INSTANCE.getMap()) == null) {
            return null;
        }
        return map.get("goldInfo");
    }

    public static LinkedTreeMap LIZLLL() {
        Map<String, LinkedTreeMap<String, Object>> map = SearchTransferFeedPrefetchMap.INSTANCE.getMap();
        if (map != null) {
            return map.get("hotInfo");
        }
        return null;
    }

    public static String LIZIZ(LinkedTreeMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Object obj = map.get(MiPushMessage.KEY_ALIAS);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static Map LIZ(String str) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("response", str), TuplesKt.to("performance", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fetch_hot_billboard_start_time", Long.valueOf(C1169100gQ5.LIZIZ)), TuplesKt.to("fetch_hot_billboard_end_time", Long.valueOf(C1169100gQ5.LIZJ)))));
    }

    public static Map LJ(LinkedTreeMap map) {
        Map map2;
        Intrinsics.checkNotNullParameter(map, "map");
        Object obj = map.get("params");
        if (!(obj instanceof Map) || (map2 = (Map) obj) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Double) {
                Number number = (Number) value;
                if (((int) number.doubleValue()) - number.doubleValue() == 0.0d) {
                    value = Integer.valueOf((int) number.doubleValue());
                }
            }
            linkedHashMap.put(key, value);
        }
        return MapsKt__MapsKt.toMap(linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper
    public final boolean prefetchHotBoard(SearchEnterParam searchEnterParam) {
        LinkedTreeMap linkedTreeMapLIZLLL;
        String str;
        Map<String, Object> mapLJ;
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        boolean z = false;
        if (searchEnterParam.getHotTouchPrefetch() || !C1168140gOX.LJIIJJI(searchEnterParam) || (linkedTreeMapLIZLLL = LIZLLL()) == null) {
            return false;
        }
        Object obj = linkedTreeMapLIZLLL.get("url");
        C1894860zIf c1894860zIfLIZ = null;
        if (!(obj instanceof String) || (str = (String) obj) == null || (mapLJ = LJ(linkedTreeMapLIZLLL)) == null) {
            return false;
        }
        C1169100gQ5.LIZ();
        if (!(!C1168140gOX.LJIIJJI(searchEnterParam))) {
            C1169100gQ5.LIZIZ = System.currentTimeMillis();
            C1169100gQ5.LIZJ = -1L;
            C1181130gjU.LIZ("ResultPagePrefetchTAG", " requestHotBillboardDataPre  start: ");
            C1169100gQ5.LIZLLL = new C1894850zIe();
            Task<String> hotSearchListCommonPrefetch = SearchApi.LIZ().getHotSearchListCommonPrefetch(str, mapLJ, 1);
            Continuation continuation = new Continuation() { // from class: X.0gQ4
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Throwable] */
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestHotBillboardDataPre  result callback:");
                    sb.append(task);
                    sb.append(' ');
                    C1181130gjU.LIZ("ResultPagePrefetchTAG", StringBuilderCache.release(sb));
                    NextLiveData<C777000UTf> nextLiveData = C1169100gQ5.LIZ;
                    C1169100gQ5.LIZJ = System.currentTimeMillis();
                    Intrinsics.checkNotNull(task);
                    String str2 = (String) task.getResult();
                    if (task.isFaulted()) {
                        C1169100gQ5.LIZ.setValue(new C777000UTf(1, null));
                        C1170960gT5.LIZIZ("intermediate", null, task.getError());
                        if (C148000ah.LIZ) {
                            Exception error = task.getError();
                            if (error == null) {
                                error = new Throwable(String.valueOf(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), error)));
                            }
                            Lazy lazy = SearchTools.LIZ;
                            SearchTools.LJJIFFI("fetch_hot_billboard_native_fail", error);
                        }
                    } else if (str2 == null) {
                        if (C148000ah.LIZ) {
                            Exception error2 = task.getError();
                            if (error2 == null) {
                                error2 = new Throwable(String.valueOf(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), error2)));
                            }
                            Lazy lazy2 = SearchTools.LIZ;
                            SearchTools.LJJIFFI("fetch_hot_billboard_native_empty", error2);
                            return null;
                        }
                    } else {
                        C1169100gQ5.LIZ.setValue(new C777000UTf(0, str2));
                        return null;
                    }
                    return null;
                }
            };
            Executor executor = Task.UI_THREAD_EXECUTOR;
            C1894850zIe c1894850zIe = C1169100gQ5.LIZLLL;
            if (c1894850zIe != null) {
                c1894860zIfLIZ = c1894850zIe.LIZ();
            }
            hotSearchListCommonPrefetch.continueWith(continuation, executor, c1894860zIfLIZ);
            z = true;
        }
        searchEnterParam.setHotTouchPrefetch(z);
        return z;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper
    public final boolean prefetchCoinData(SearchEnterParam searchEnterParam) {
        LinkedTreeMap linkedTreeMapLIZJ;
        String str;
        Map<String, ? extends Object> mapLJ;
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        boolean z = false;
        if (searchEnterParam.getCoinTouchPrefetch() || !C1168140gOX.LJIIJJI(searchEnterParam) || (linkedTreeMapLIZJ = LIZJ()) == null) {
            return false;
        }
        Object obj = linkedTreeMapLIZJ.get("url");
        C1894860zIf c1894860zIfLIZ = null;
        if (!(obj instanceof String) || (str = (String) obj) == null || (mapLJ = LJ(linkedTreeMapLIZJ)) == null) {
            return false;
        }
        resetGold();
        C1894850zIe c1894850zIe = SearchRefactorGoldHelper.LIZ;
        if (!(!AccountProxyService.userService().isLogin())) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            if (!C1166650gM8.e) {
                ?? r1 = Unit.INSTANCE;
                callResult.value = r1;
                callScope.setHasMatched(true);
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = r1;
                }
                callScope.getCallResult();
                C1181120gjT.LIZ("ResultPagePrefetchTAG", "SearchRefactorGoldHelper prefetchGold");
                C1166630gM6 c1166630gM6 = C1166650gM8.d;
                SearchRefactorGoldHelper.LIZ = new C1894850zIe();
                Task<SearchTaskDataResult> searchTaskCommonPrefetch = CoinTaskApi.INSTANCE.getSearchTaskCommonPrefetch(str, mapLJ);
                if (searchTaskCommonPrefetch != null) {
                    AContinuationS674S0100000_26 aContinuationS674S0100000_26 = new AContinuationS674S0100000_26(c1166630gM6, 7);
                    Executor executor = Task.UI_THREAD_EXECUTOR;
                    C1894850zIe c1894850zIe2 = SearchRefactorGoldHelper.LIZ;
                    if (c1894850zIe2 != null) {
                        c1894860zIfLIZ = c1894850zIe2.LIZ();
                    }
                    searchTaskCommonPrefetch.continueWith(aContinuationS674S0100000_26, executor, c1894860zIfLIZ);
                }
                z = true;
            }
        }
        searchEnterParam.setCoinTouchPrefetch(z);
        return z;
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper
    public final void cancelGold(String enterFrom, String scene) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZJ() == null) {
            return;
        }
        C1894850zIe c1894850zIe = SearchRefactorGoldHelper.LIZ;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        resetGold();
        ISearchInterDataPrefetchHelper.Companion.sendInterDataPrefetchMob$default(ISearchInterDataPrefetchHelper.Companion, "cancel", enterFrom, null, scene, 4, null);
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper
    public final void cancelHot(String enterFrom, String scene) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZLLL() == null) {
            return;
        }
        C1894850zIe c1894850zIe = C1169100gQ5.LIZLLL;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        C1169100gQ5.LIZ();
        ISearchInterDataPrefetchHelper.Companion.sendInterDataPrefetchMob$default(ISearchInterDataPrefetchHelper.Companion, "cancel", enterFrom, null, scene, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.search.model.SearchEnterParam r6, X.C1166630gM6 r7, boolean r8, com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper r9) {
        /*
            java.lang.String r0 = "enterParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r5 = "bullet"
            r1 = 0
            r0 = 5
            org.json.JSONObject r4 = com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper.LIZJ(r1, r7, r1, r0)
            com.google.gson.internal.LinkedTreeMap r0 = LIZJ()
            if (r0 == 0) goto L31
            X.0gQ3 r3 = X.C1169080gQ3.LIZ
            java.lang.String r2 = LIZIZ(r0)
            if (r2 == 0) goto L43
            java.lang.String r0 = "annieX"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            r1 = 0
            if (r0 == 0) goto L32
            if (r8 == 0) goto L31
            r6.setCoinTouchPrefetch(r1)
        L2e:
            r3.resetGold()
        L31:
            return
        L32:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r5)
            if (r0 == 0) goto L43
            if (r9 == 0) goto L3d
            r9.put(r2, r4)
        L3d:
            if (r8 == 0) goto L31
            r6.setCoinTouchPrefetch(r1)
            goto L2e
        L43:
            if (r8 == 0) goto L31
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1169080gQ3.LJFF(com.ss.android.ugc.aweme.search.model.SearchEnterParam, X.0gM6, boolean, com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper):void");
    }

    public static void LJII(C777000UTf c777000UTf, Observer hotObserver, String type, IKitViewService iKitViewService, AnnieXLynxView annieXLynxView, int i) {
        String str;
        String strLIZIZ;
        if ((i & 8) != 0) {
            iKitViewService = null;
        }
        if ((i & 16) != 0) {
            annieXLynxView = null;
        }
        Intrinsics.checkNotNullParameter(hotObserver, "hotObserver");
        Intrinsics.checkNotNullParameter(type, "type");
        if (c777000UTf != null && (str = c777000UTf.LIZIZ) != null) {
            LinkedTreeMap linkedTreeMapLIZLLL = LIZLLL();
            if (linkedTreeMapLIZLLL != null && (strLIZIZ = LIZIZ(linkedTreeMapLIZLLL)) != null) {
                HashMap map = new HashMap();
                map.put(strLIZIZ, LIZ(str));
                if (Intrinsics.areEqual(type, "annieX")) {
                    if (annieXLynxView != null) {
                        annieXLynxView.updateData(map);
                    }
                } else if (Intrinsics.areEqual(type, "bullet") && iKitViewService != null) {
                    iKitViewService.updateData(map);
                }
            }
            C1169100gQ5.LIZ.removeObserver(hotObserver);
            C1169100gQ5.LIZ();
        }
    }

    public static void LJI(C1166630gM6 realData, FragmentActivity activity, Observer coinObserver, String type, AnnieXLynxView annieXLynxView, IKitViewService iKitViewService, int i) {
        String strLIZIZ;
        C1169080gQ3 c1169080gQ3 = LIZ;
        if ((i & 16) != 0) {
            annieXLynxView = null;
        }
        if ((i & 32) != 0) {
            iKitViewService = null;
        }
        Intrinsics.checkNotNullParameter(realData, "realData");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(coinObserver, "coinObserver");
        Intrinsics.checkNotNullParameter(type, "type");
        JSONObject jSONObjectLIZJ = SearchRefactorGoldHelper.LIZJ(null, realData, null, 5);
        LinkedTreeMap linkedTreeMapLIZJ = LIZJ();
        if (linkedTreeMapLIZJ != null && (strLIZIZ = LIZIZ(linkedTreeMapLIZJ)) != null) {
            HashMap map = new HashMap();
            map.put(strLIZIZ, jSONObjectLIZJ);
            if (Intrinsics.areEqual(type, "annieX")) {
                if (annieXLynxView != null) {
                    annieXLynxView.updateData(map);
                }
            } else if (Intrinsics.areEqual(type, "bullet") && iKitViewService != null) {
                iKitViewService.updateData(map);
            }
        }
        ViewModel viewModel = ViewModelProviders.of(activity).get((Class<ViewModel>) SearchNewGoldTaskViewModel.class);
        SearchIntermediateViewModel.Companion.getClass();
        SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(activity);
        viewModel.getClass();
        SearchNewGoldTaskViewModel.Yk1(searchIntermediateViewModelLIZIZ);
        LIZIZ.removeObserver(coinObserver);
        c1169080gQ3.resetGold();
    }
}
