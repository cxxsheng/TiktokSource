package X;

import Y.ACallableS133S0200000_40;
import bolts.Task;
import com.bytedance.android.live.core.utils.MaxSizeList;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.data.FeedDataHandleDupOptExp;
import com.ss.android.ugc.aweme.feed.data.FeedDataHandleOptExp;
import com.ss.android.ugc.aweme.feed.data.FeedDataOperation;
import com.ss.android.ugc.aweme.feed.helper.FeedRequestEventData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13Kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20033813Kb implements InterfaceC1024010ce4 {
    public FeedDataOperation LIZIZ;
    public final String LIZ = "homepage_hot";
    public final MaxSizeList<FeedDataOperation> LIZJ = new MaxSizeList<>(100);

    @Override // X.InterfaceC1024010ce4
    public final List<FeedDataOperation> LIZ() {
        return new ArrayList(this.LIZJ);
    }

    @Override // X.InterfaceC1024010ce4
    public final void LIZJ(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Map<String, InterfaceC1024010ce4> map = C1020950cZ8.LIZ;
        if (FeedDataHandleOptExp.LIZ() && ((Boolean) FeedDataHandleDupOptExp.LIZ.getValue()).booleanValue()) {
            Task.callInBackground(new ACallableS133S0200000_40(new ArrayList(list), this, 7));
        }
    }

    @Override // X.InterfaceC1024010ce4
    public final void LJFF(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        FeedDataOperation feedDataOperation = this.LIZIZ;
        if (feedDataOperation != null) {
            feedDataOperation.setSuccess$common_feed_release();
            if (Intrinsics.areEqual(feedDataOperation.getOperation(), "set") || Intrinsics.areEqual(feedDataOperation.getOperation(), "append")) {
                feedDataOperation.end$common_feed_release();
                C20033713Ka.LIZ(C1240930iHw.LIZIZ, feedDataOperation);
                this.LIZIZ = null;
            }
        }
    }

    @Override // X.InterfaceC1024010ce4
    public final FeedDataOperation LJI(String business, String operation) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return new FeedDataOperation(operation, business, this.LIZ);
    }

    @Override // X.InterfaceC1024010ce4
    public final void LIZIZ(int i, List<? extends Aweme> filterResultList) {
        Intrinsics.checkNotNullParameter(filterResultList, "filterResultList");
        FeedDataOperation feedDataOperationLJI = LJI("feed", "filter");
        feedDataOperationLJI.setSuccess$common_feed_release();
        feedDataOperationLJI.appendParam("cost", String.valueOf(i));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterResultList, 10));
        Iterator<T> it = filterResultList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Aweme) it.next()).getAid());
        }
        feedDataOperationLJI.appendParam("aid", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        this.LIZJ.add(feedDataOperationLJI);
        C20033713Ka.LIZ(C1240930iHw.LIZIZ, feedDataOperationLJI);
    }

    @Override // X.InterfaceC1024010ce4
    public final void LIZLLL(FeedDataOperation feedDataOperation, IFeedDataContext feedDataContext) {
        Intrinsics.checkNotNullParameter(feedDataContext, "feedDataContext");
        if (feedDataOperation == null) {
            return;
        }
        if (!Intrinsics.areEqual(this.LIZIZ, feedDataOperation)) {
            FeedDataOperation feedDataOperation2 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDataHandleEnd operation not sequence,");
            sb.append(feedDataOperation.toBusinessInfo());
            LJIIIZ(feedDataOperation2, "mul_thread", StringBuilderCache.release(sb));
        }
        feedDataOperation.end$common_feed_release();
        this.LIZIZ = null;
        feedDataOperation.getParams$common_feed_release().put("current_index", String.valueOf(feedDataContext.getCurrentPosition()));
        feedDataOperation.getParams$common_feed_release().put("count", String.valueOf(feedDataContext.getItemCount()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_data_list_handle", feedDataOperation.getParams$common_feed_release(), "com.ss.android.ugc.aweme.feed.data.FeedDataHandleStreamImpl", "com.ss.android.ugc.aweme.feed.data.FeedDataHandleStreamImpl", "monitorOperation", "(Lcom/ss/android/ugc/aweme/feed/data/FeedDataOperation;)V", "0");
        C20033713Ka.LIZ(C1240930iHw.LIZIZ, feedDataOperation);
    }

    @Override // X.InterfaceC1024010ce4
    public final void LJ(FeedDataOperation feedDataOperation, IFeedDataContext feedDataContext) {
        Intrinsics.checkNotNullParameter(feedDataContext, "feedDataContext");
        if (feedDataOperation == null) {
            return;
        }
        FeedDataOperation feedDataOperation2 = this.LIZIZ;
        if (feedDataOperation2 != null) {
            Intrinsics.checkNotNull(feedDataOperation2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDataHandlePre operation not sequence ");
            sb.append(feedDataOperation.toBusinessInfo());
            LJIIIZ(feedDataOperation2, "mul_thread", StringBuilderCache.release(sb));
            FeedDataOperation feedDataOperation3 = this.LIZIZ;
            if (feedDataOperation3 != null) {
                feedDataOperation3.setUnKnown$common_feed_release();
            }
        }
        C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onBeforeDataHandle ");
        sb2.append(feedDataOperation.toBusinessInfo());
        c1240930iHw.i("FeedDataHandleStreamImpl", StringBuilderCache.release(sb2));
        feedDataOperation.start$common_feed_release();
        this.LIZIZ = feedDataOperation;
        this.LIZJ.add(feedDataOperation);
    }

    @Override // X.InterfaceC1024010ce4
    public final void LJIIIIZZ(int i, List<? extends Aweme> shrinkList) {
        Intrinsics.checkNotNullParameter(shrinkList, "shrinkList");
        FeedDataOperation feedDataOperationLJI = LJI("feed", "shrink");
        feedDataOperationLJI.setSuccess$common_feed_release();
        feedDataOperationLJI.appendParam("cost", String.valueOf(i));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(shrinkList, 10));
        Iterator<? extends Aweme> it = shrinkList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAid());
        }
        feedDataOperationLJI.appendParam("aid", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        this.LIZJ.add(feedDataOperationLJI);
        C20033713Ka.LIZ(C1240930iHw.LIZIZ, feedDataOperationLJI);
    }

    public final void LJIIIZ(FeedDataOperation feedDataOperation, String str, String str2) {
        String eventType;
        String business;
        String operation;
        String business2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.append("message", str2);
        jSONObject.append("type", str);
        String operation2 = null;
        if (feedDataOperation != null) {
            eventType = feedDataOperation.getEventType();
        } else {
            eventType = null;
        }
        jSONObject.append("event_type", eventType);
        if (feedDataOperation != null) {
            business = feedDataOperation.getBusiness();
        } else {
            business = null;
        }
        jSONObject.append("business", business);
        if (feedDataOperation != null) {
            operation = feedDataOperation.getOperation();
        } else {
            operation = null;
        }
        jSONObject.append("operation", operation);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_data_list_error", jSONObject, "com.ss.android.ugc.aweme.feed.data.FeedDataHandleStreamImpl", "com.ss.android.ugc.aweme.feed.data.FeedDataHandleStreamImpl", "monitorOperationError", "(Lcom/ss/android/ugc/aweme/feed/data/FeedDataOperation;Ljava/lang/String;Ljava/lang/String;)V", "0");
        C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
        if (feedDataOperation == null || (business2 = feedDataOperation.getBusiness()) == null) {
            business2 = "unknown";
        }
        String str3 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorOperationError ");
        if (feedDataOperation != null) {
            operation2 = feedDataOperation.getOperation();
        }
        sb.append(operation2);
        sb.append(' ');
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        c1240930iHw.LJI(str3, StringBuilderCache.release(sb), business2, null, null, 5, null);
    }

    @Override // X.InterfaceC1024010ce4
    public final void LJII(FeedRequestEventData feedRequestEventData, String str, List<? extends Aweme> list) {
        AbstractC1020580cYX feedRequestParams;
        AbstractC1020580cYX feedRequestParams2;
        String str2;
        Intrinsics.checkNotNullParameter(feedRequestEventData, "feedRequestEventData");
        Intrinsics.checkNotNullParameter(list, "list");
        AbstractC1020580cYX feedRequestParams3 = feedRequestEventData.getFeedRequestParams();
        if ((feedRequestParams3 != null && feedRequestParams3.LIZJ == 0) || (((feedRequestParams = feedRequestEventData.getFeedRequestParams()) != null && feedRequestParams.LIZJ == 4) || ((feedRequestParams2 = feedRequestEventData.getFeedRequestParams()) != null && feedRequestParams2.LIZJ == 1))) {
            str2 = "set";
        } else {
            str2 = "append";
        }
        FeedDataOperation feedDataOperationLJI = LJI("feed", str2);
        feedDataOperationLJI.setSuccess$common_feed_release();
        feedDataOperationLJI.appendParam("current_size", String.valueOf(feedRequestEventData.getCurrentSize()));
        feedDataOperationLJI.appendParam("current_index", String.valueOf(feedRequestEventData.getCurrentSize()));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<? extends Aweme> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAid());
        }
        feedDataOperationLJI.appendParam("aid", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        if (str == null) {
            str = "";
        }
        feedDataOperationLJI.appendParam("impr", str);
        FeedDataOperation feedDataOperation = this.LIZIZ;
        if (feedDataOperation != null) {
            LJIIIZ(feedDataOperation, "mul_thread", "onMonitorRecommendFetch operation not sequence");
        }
        feedDataOperationLJI.start$common_feed_release();
        this.LIZIZ = feedDataOperationLJI;
        this.LIZJ.add(feedDataOperationLJI);
    }
}
