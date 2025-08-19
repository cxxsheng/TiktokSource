package Y;

import X.C0Z49;
import X.C0ZHL;
import X.C0ZJR;
import X.C1894850zIe;
import X.C888520Ymd;
import X.C896350YzG;
import X.C901840ZJj;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.discuss.module.DiscussDynamicInsertModule;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.pushtimecard.PushTimeLynxFeedOutData;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes15.dex */
public class AContinuationS670S0100000_21 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public AContinuationS670S0100000_21(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$0(AContinuationS670S0100000_21 aContinuationS670S0100000_21, Task task) {
        Context applicationContext;
        String strLIZJ;
        DiscussDynamicInsertModule discussDynamicInsertModule = (DiscussDynamicInsertModule) aContinuationS670S0100000_21.l0;
        if (discussDynamicInsertModule.I0(discussDynamicInsertModule.j)) {
            DiscussDynamicInsertModule discussDynamicInsertModule2 = (DiscussDynamicInsertModule) aContinuationS670S0100000_21.l0;
            C0Z49 c0z49 = discussDynamicInsertModule2.j;
            C0ZHL c0zhlB0 = discussDynamicInsertModule2.B0();
            if (c0zhlB0 == null || (applicationContext = c0zhlB0.LIZ) == null) {
                applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            }
            if (NetworkUtils.isNetworkAvailable(applicationContext)) {
                C1894850zIe c1894850zIe = discussDynamicInsertModule2.k;
                if (c1894850zIe != null) {
                    c1894850zIe.cancel();
                }
                C1894850zIe c1894850zIe2 = new C1894850zIe();
                discussDynamicInsertModule2.k = c1894850zIe2;
                SearchApi.RealApi realApiLIZ = SearchApi.LIZ();
                Pair[] pairArr = new Pair[2];
                C896350YzG c896350YzG = c0z49.LIZLLL;
                String strLIZIZ = null;
                if (c896350YzG != null) {
                    strLIZJ = c896350YzG.LIZJ();
                } else {
                    strLIZJ = null;
                }
                pairArr[0] = TuplesKt.to("comment_service_id", strLIZJ);
                C896350YzG c896350YzG2 = c0z49.LIZLLL;
                if (c896350YzG2 != null) {
                    strLIZIZ = c896350YzG2.LIZIZ();
                }
                pairArr[1] = TuplesKt.to("comment_group_id", strLIZIZ);
                realApiLIZ.getDiscussNewestComment(MapsKt__MapsKt.mapOf(pairArr)).continueWith(new AContinuationS307S0200000_21(discussDynamicInsertModule2, c0z49, 0), Task.UI_THREAD_EXECUTOR, c1894850zIe2.LIZ());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS670S0100000_21 aContinuationS670S0100000_21, Task task) {
        C901840ZJj c901840ZJj;
        List<PushTimeLynxFeedOutData> pushTimeLynxFeedOutData;
        List<Object> realTimePushOnCardItems;
        C901840ZJj c901840ZJj2;
        C901840ZJj c901840ZJj3;
        if (task != null && !task.isCancelled() && !task.isFaulted()) {
            if (task.isCompleted()) {
                List<SearchAggregateCommodity> items = ((SearchCommodityAggregateResponse) task.getResult()).getItems();
                if ((items == null || items.isEmpty()) && (((pushTimeLynxFeedOutData = ((SearchCommodityAggregateResponse) task.getResult()).getPushTimeLynxFeedOutData()) == null || pushTimeLynxFeedOutData.isEmpty()) && ((realTimePushOnCardItems = ((SearchCommodityAggregateResponse) task.getResult()).getRealTimePushOnCardItems()) == null || realTimePushOnCardItems.isEmpty()))) {
                    SearchGridCommodityFragment searchGridCommodityFragment = ((C0ZJR) aContinuationS670S0100000_21.l0).o;
                    if (searchGridCommodityFragment != null && (c901840ZJj2 = searchGridCommodityFragment.L4) != null) {
                        c901840ZJj2.x = Boolean.FALSE;
                    }
                } else {
                    SearchGridCommodityFragment searchGridCommodityFragment2 = ((C0ZJR) aContinuationS670S0100000_21.l0).o;
                    if (searchGridCommodityFragment2 != null && (c901840ZJj3 = searchGridCommodityFragment2.L4) != null) {
                        c901840ZJj3.x = Boolean.TRUE;
                    }
                    List<SearchAggregateCommodity> listLIZJ = C888520Ymd.LIZJ(((SearchCommodityAggregateResponse) task.getResult()).getItems());
                    if (!TypeIntrinsics.isMutableList(listLIZJ)) {
                        listLIZJ = null;
                    }
                    List<PushTimeLynxFeedOutData> pushTimeLynxFeedOutData2 = ((SearchCommodityAggregateResponse) task.getResult()).getPushTimeLynxFeedOutData();
                    List<Object> realTimePushOnCardItems2 = ((SearchCommodityAggregateResponse) task.getResult()).getRealTimePushOnCardItems();
                    ((C0ZJR) aContinuationS670S0100000_21.l0).LJJJ(listLIZJ, (SearchCommodityAggregateResponse) task.getResult());
                    SearchGridCommodityFragment searchGridCommodityFragment3 = ((C0ZJR) aContinuationS670S0100000_21.l0).o;
                    if (searchGridCommodityFragment3 != null) {
                        searchGridCommodityFragment3.TX(listLIZJ, pushTimeLynxFeedOutData2, realTimePushOnCardItems2);
                    }
                }
            }
        } else {
            SearchGridCommodityFragment searchGridCommodityFragment4 = ((C0ZJR) aContinuationS670S0100000_21.l0).o;
            if (searchGridCommodityFragment4 != null && (c901840ZJj = searchGridCommodityFragment4.L4) != null) {
                c901840ZJj.x = Boolean.FALSE;
            }
        }
        return Unit.INSTANCE;
    }
}
