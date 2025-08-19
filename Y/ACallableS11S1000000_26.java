package Y;

import X.C1166790gMM;
import X.C1167230gN4;
import X.C1167240gN5;
import X.C1167250gN6;
import X.C1260110ims;
import android.content.Context;
import android.os.Build;
import bolts.Continuation;
import bolts.Task;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.absettings.SearchTarget15CompatExp;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchIntermediateBottomRequestPresenter;
import com.ss.android.ugc.aweme.discover.commodity.middle.api.CommodityHotRankApi;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import com.ss.android.ugc.aweme.profile.api.ProfileApi;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLiveStatusTouchPrefetch;
import com.ss.android.ugc.aweme.search.history.SearchFrequentHistoryHelper;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACallableS11S1000000_26 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS11S1000000_26 aCallableS11S1000000_26) {
        return ProfileApi.LIZLLL(aCallableS11S1000000_26.s0);
    }

    public static final Object call$0(ACallableS11S1000000_26 aCallableS11S1000000_26) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"micro_app_id\":\"");
        sb.append(aCallableS11S1000000_26.s0);
        sb.append("\"}");
        return MicroAppApi.reportMiniAppEvent(1, "entrance_show", jCurrentTimeMillis, StringBuilderCache.release(sb));
    }

    public static final Object call$4(ACallableS11S1000000_26 aCallableS11S1000000_26) {
        CommodityHotRankApi commodityHotRankApi = (CommodityHotRankApi) C1260110ims.LIZIZ.create(CommodityHotRankApi.class);
        String str = aCallableS11S1000000_26.s0;
        if (str == null) {
            str = "";
        }
        return commodityHotRankApi.getHotRankListWithRawString(str, "interim_rank_list", "native_prefetch").continueWith((Continuation<String, TContinuationResult>) new Continuation() { // from class: X.0Yym
            @Override // bolts.Continuation
            public final Object then(Task task) {
                String string;
                NextLiveData<C777040UTj> nextLiveData = ECSearchIntermediateBottomRequestPresenter.LIZ;
                ECSearchIntermediateBottomRequestPresenter.LIZJ = System.currentTimeMillis();
                int i = 0;
                if (task.isFaulted()) {
                    ECSearchIntermediateBottomRequestPresenter.LIZ.setValue(new C777040UTj(0, null, ECSearchIntermediateBottomRequestPresenter.ResultType.HOT_RANK));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getCommodityHotRankList, result is error: ");
                    Exception error = task.getError();
                    if (error != null) {
                        string = error.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
                    C1170960gT5.LIZIZ("intermediate", null, task.getError());
                    return null;
                }
                String str2 = (String) task.getResult();
                NextLiveData<C777040UTj> nextLiveData2 = ECSearchIntermediateBottomRequestPresenter.LIZ;
                if (str2 != null) {
                    i = 1;
                }
                nextLiveData2.setValue(new C777040UTj(i, str2, ECSearchIntermediateBottomRequestPresenter.ResultType.HOT_RANK));
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static final Object call$3(ACallableS11S1000000_26 aCallableS11S1000000_26) {
        String str;
        Boolean bool = VisualSearchImageGuideHelper.LJIILIIL;
        if (C1166790gMM.LIZIZ()) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Context applicationContext = appContextManager.getApplicationContext();
            if (Build.VERSION.SDK_INT >= 33 && SearchTarget15CompatExp.LIZ()) {
                str = "android.permission.READ_MEDIA_IMAGES";
            } else {
                str = "android.permission.READ_EXTERNAL_STORAGE";
            }
            if (!C1166790gMM.LIZJ(applicationContext, str) && VisualSearchImageGuideHelper.LJIILL.getValue().isLogin()) {
                List<BdMediaItem> images = BdMediaFileSystem.getImages(appContextManager.getApplicationContext(), null, null, "_id DESC", 1, 0);
                Intrinsics.checkNotNull(images);
                if (!images.isEmpty()) {
                    BdMediaItem bdMediaItem = images.get(0);
                    String strConvertUriToPath = BdFileUtils.convertUriToPath(appContextManager.getApplicationContext(), bdMediaItem.getUri());
                    if (FileUtils.LIZJ(strConvertUriToPath)) {
                        Intrinsics.checkNotNull(strConvertUriToPath);
                        C1166790gMM.LIZLLL(bdMediaItem.getDateAdded(), C1166790gMM.LIZ(strConvertUriToPath), aCallableS11S1000000_26.s0);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS11S1000000_26 aCallableS11S1000000_26) {
        List<C1167250gN6> listLIZIZ;
        String strLIZ;
        String strLIZ2;
        C1167230gN4 c1167230gN4 = (C1167230gN4) GsonProtectorUtils.fromJson(GsonUtil.getGson(), aCallableS11S1000000_26.s0, C1167230gN4.class);
        String strLIZ3 = SearchFrequentHistoryHelper.LIZ();
        if (strLIZ3 != null) {
            SearchFrequentHistoryHelper.LIZIZ().erase(strLIZ3);
        }
        ArrayList arrayList = null;
        if (SearchLiveStatusTouchPrefetch.LIZ()) {
            List<C1167240gN5> listLIZ = c1167230gN4.LIZ();
            if (listLIZ != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listLIZ) {
                    C1167240gN5 c1167240gN5 = (C1167240gN5) obj;
                    if (c1167240gN5.LIZIZ() && StringExtKt.isNotNullOrEmpty(c1167240gN5.LIZ())) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1167240gN5) it.next()).LIZ());
                }
            }
            Lazy lazy = SearchFrequentHistoryHelper.LIZ;
            if (arrayList != null && (strLIZ2 = SearchFrequentHistoryHelper.LIZ()) != null) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (next != null) {
                        linkedHashSet.add(next);
                    }
                }
                SearchFrequentHistoryHelper.LIZIZ().storeStringSet(strLIZ2, linkedHashSet);
            }
        } else if (c1167230gN4 != null && (listLIZIZ = c1167230gN4.LIZIZ()) != null && (strLIZ = SearchFrequentHistoryHelper.LIZ()) != null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<T> it3 = listLIZIZ.iterator();
            while (it3.hasNext()) {
                String strLIZ4 = ((C1167250gN6) it3.next()).LIZ();
                if (strLIZ4 != null) {
                    linkedHashSet2.add(strLIZ4);
                }
            }
            SearchFrequentHistoryHelper.LIZIZ().storeStringSet(strLIZ, linkedHashSet2);
        }
        return Unit.INSTANCE;
    }

    public ACallableS11S1000000_26(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
