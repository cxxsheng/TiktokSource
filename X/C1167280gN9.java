package X;

import Y.ACallableS11S1000000_26;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.commodity.settings.CommodityIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.discover.model.ICrossDeviceSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.discover.presenter.SearchLiveStatusApi;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.search.abtest.experiment.CrossDeviceSearchHistoryNumExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLiveStatusTouchPrefetch;
import com.ss.android.ugc.aweme.search.helper.ISearchLiveStatusPrefetchHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* renamed from: X.0gN9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167280gN9 implements ISearchLiveStatusPrefetchHelper {
    public static final C1167280gN9 LIZ = new C1167280gN9();
    public static long LIZIZ = -1;
    public static long LIZJ = -1;
    public static NextLiveData<C1167880gO7> LIZLLL = new NextLiveData<>();

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchLiveStatusPrefetchHelper
    public final void reset() {
        LIZLLL = new NextLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchLiveStatusPrefetchHelper
    public final boolean fetchData(final SearchEnterParam searchEnterParam) {
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            C1181120gjT.LIZLLL("SearchLog", "SearchLiveStatusPreFetcher: fetchData, isGuestMode = true");
            return false;
        }
        if (!C1168060gOP.LIZIZ(searchEnterParam).LJIILJJIL()) {
            return false;
        }
        final boolean zLIZLLL = C1168140gOX.LIZLLL(searchEnterParam);
        Task.callInBackground(new Callable() { // from class: X.0gN7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String enterSearchFrom;
                String searchStyle;
                IntermediateSettingsHistory intermediateSettingsHistoryLJIIIZ;
                List<String> listSplit$default;
                Integer numLIZIZ;
                C1167280gN9 c1167280gN9 = C1167280gN9.LIZ;
                C1167280gN9.LIZIZ = System.currentTimeMillis();
                C1167280gN9.LIZJ = -1L;
                String str = null;
                int iLIZ = 4;
                if (zLIZLLL) {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    String str2 = CommodityIntermediateContainerSettingsHistory.LIZ;
                    IntermediateSettingsHistory intermediateSettingsHistory = (IntermediateSettingsHistory) settingsManager.getValueSafely("search_transfer_commodity_history_conf", IntermediateSettingsHistory.class, null);
                    if (intermediateSettingsHistory != null && (numLIZIZ = intermediateSettingsHistory.LIZIZ()) != null) {
                        iLIZ = numLIZIZ.intValue();
                    }
                } else {
                    iLIZ = SearchLiveStatusTouchPrefetch.LIZ() ? CrossDeviceSearchHistoryNumExperiment.LIZ() : SettingsManager.getInstance().getIntValue("st_history_default_display_number", 4);
                }
                SearchEnterParam searchEnterParam2 = searchEnterParam;
                if (searchEnterParam2 == null || (enterSearchFrom = searchEnterParam2.getEnterSearchFrom()) == null) {
                    enterSearchFrom = "";
                }
                SearchEnterParam searchEnterParam3 = searchEnterParam;
                if (searchEnterParam3 == null || (searchStyle = searchEnterParam3.getSearchStyle()) == null) {
                    searchStyle = "";
                }
                ISearchHistoryManager iSearchHistoryManagerLJII = SearchHistoryManager.LJII(enterSearchFrom, searchStyle, searchEnterParam);
                boolean z = zLIZLLL;
                SearchEnterParam searchEnterParam4 = searchEnterParam;
                if (SearchLiveStatusTouchPrefetch.LIZ() && (iSearchHistoryManagerLJII instanceof ICrossDeviceSearchHistoryManager)) {
                    intermediateSettingsHistoryLJIIIZ = C1168060gOP.LIZIZ(searchEnterParam4).LJIIIZ();
                } else {
                    intermediateSettingsHistoryLJIIIZ = null;
                }
                if (z) {
                    SettingsManager settingsManager2 = SettingsManager.getInstance();
                    String str3 = CommodityIntermediateContainerSettingsHistory.LIZ;
                    IntermediateSettingsHistory intermediateSettingsHistory2 = (IntermediateSettingsHistory) settingsManager2.getValueSafely("search_transfer_commodity_history_conf", IntermediateSettingsHistory.class, null);
                    if (intermediateSettingsHistory2 == null || (listSplit$default = intermediateSettingsHistory2.LIZ()) == null || (listSplit$default.size() == 1 && TextUtils.isEmpty(listSplit$default.get(0)) && (listSplit$default = CollectionsKt__CollectionsKt.emptyList()) == null)) {
                        listSplit$default = CollectionsKt__CollectionsKt.emptyList();
                    }
                } else if (SearchLiveStatusTouchPrefetch.LIZ() && intermediateSettingsHistoryLJIIIZ != null) {
                    listSplit$default = intermediateSettingsHistoryLJIIIZ.LIZ();
                    if (listSplit$default == null) {
                        listSplit$default = new ArrayList<>();
                    }
                } else {
                    String stringValue = SettingsManager.getInstance().getStringValue("exclude_history_type_list", "");
                    Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                    listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stringValue, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 1 && TextUtils.isEmpty(listSplit$default.get(0))) {
                        listSplit$default = CollectionsKt__CollectionsKt.emptyList();
                    }
                }
                boolean zLIZ = SearchLiveStatusTouchPrefetch.LIZ();
                C1167210gN2 c1167210gN2 = C1167140gMv.b;
                Intrinsics.checkNotNull(iSearchHistoryManagerLJII);
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(C1167210gN2.LIZIZ(c1167210gN2, iSearchHistoryManagerLJII, "", 1, Integer.valueOf(iLIZ), CollectionsKt__CollectionsKt.emptyList(), listSplit$default, null, null, zLIZ, 192), "history_array");
                StringBuilder sb = new StringBuilder();
                if (jSONArray.length() > 0) {
                    int length = jSONArray.length() - 1;
                    for (int i = 0; i < length; i++) {
                        sb.append(JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i), "word"));
                        sb.append("|||");
                    }
                    sb.append(JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, jSONArray.length() - 1), "word"));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SearchLiveStatusPreFetcher: fetchData, history_query = ");
                    sb2.append((Object) sb);
                    C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb2));
                    if (C1168140gOX.LIZLLL(searchEnterParam)) {
                        str = "commodity_center";
                    }
                    SearchLiveStatusApi searchLiveStatusApi = (SearchLiveStatusApi) C1260110ims.LIZIZ.create(SearchLiveStatusApi.class);
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    searchLiveStatusApi.getLiveStatusWithRawString(string, str).continueWith((Continuation<String, TContinuationResult>) new Continuation() { // from class: X.0gN8
                        @Override // bolts.Continuation
                        public final Object then(Task<String> task) {
                            int i2;
                            C1167280gN9 c1167280gN92 = C1167280gN9.LIZ;
                            C1167280gN9.LIZJ = System.currentTimeMillis();
                            if (task.isFaulted()) {
                                C1167280gN9.LIZLLL.setValue(new C1167880gO7(0, null, null, SearchAdvanceNetRequestPresenter.ResultType.HISTORY_WORD_WITH_LIVE, false, null, 54));
                                return null;
                            }
                            String result = task.getResult();
                            NextLiveData<C1167880gO7> nextLiveData = C1167280gN9.LIZLLL;
                            if (result != null) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            nextLiveData.setValue(new C1167880gO7(i2, result, null, SearchAdvanceNetRequestPresenter.ResultType.HISTORY_WORD_WITH_LIVE, false, null, 52));
                            if (result == null) {
                                return null;
                            }
                            Task.callInBackground(new ACallableS11S1000000_26(result, 1));
                            return null;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                }
                return Unit.INSTANCE;
            }
        });
        return true;
    }
}
