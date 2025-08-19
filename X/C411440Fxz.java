package X;

import Y.ACallableS396S0100000_9;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.FilterList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.effectmanager.common.utils.CollectionUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Fxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411440Fxz extends AbstractC1023460cdB<Aweme, BatchDetailList> {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public List<Aweme> g = new ArrayList();
    public List<String> h = CollectionsKt__CollectionsKt.emptyList();
    public boolean i = true;
    public boolean j = true;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.g;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.j;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isPreHasMore() {
        return this.i;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        return CollectionUtil.isListEmpty(this.g);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = this.a;
        int i2 = i - 15;
        this.c = i2;
        if (i2 < 0) {
            this.c = 0;
        }
        this.e = this.c;
        this.f = i;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS396S0100000_9(this, 2), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        int size;
        Intrinsics.checkNotNullParameter(params, "params");
        int i = this.b;
        int i2 = i + 15;
        this.d = i2;
        if (i2 > 199) {
            this.d = CameraPositionSearchWaitTime.DEFAULT;
        }
        this.e = i;
        if (this.d < this.h.size()) {
            size = this.d;
        } else {
            size = this.h.size() - 1;
        }
        this.f = size;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS396S0100000_9(this, 3), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<Aweme> items;
        BatchDetailList batchDetailList = (BatchDetailList) obj;
        if (this.mListQueryType == 1) {
            if (batchDetailList != null && !CollectionUtil.isListEmpty(batchDetailList.getItems())) {
                LJIILIIL(batchDetailList);
                List<Aweme> items2 = batchDetailList.getItems();
                Intrinsics.checkNotNull(items2);
                this.g = items2;
                List<Aweme> items3 = batchDetailList.getItems();
                Intrinsics.checkNotNull(items3);
                LJIIJJI(items3, batchDetailList);
                return;
            }
            CrashlyticsWrapper.log(6, "FlashMobFeedModel", "data is null or items null!");
            return;
        }
        LJIILIIL(batchDetailList);
        if (batchDetailList != null) {
            items = batchDetailList.getItems();
        } else {
            items = null;
        }
        int i = this.mListQueryType;
        if (i != 2) {
            if (i == 4 && items != null) {
                this.g.addAll(items);
                int i2 = this.d;
                this.b = i2;
                if (i2 > 199) {
                    this.j = false;
                }
            }
        } else if (items != null) {
            int i3 = 0;
            for (Object obj2 : items) {
                List<Aweme> list = this.g;
                Intrinsics.checkNotNull(obj2);
                list.add(i3, obj2);
                i3++;
            }
            int i4 = this.c;
            this.a = i4;
            if (i4 <= 0) {
                this.i = false;
            }
        }
        if (CollectionUtil.isListEmpty(items)) {
            return;
        }
        Intrinsics.checkNotNull(items);
        LJIIJJI(items, batchDetailList);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        int size;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.param.FeedParam");
        FeedParam feedParam = (FeedParam) obj;
        String ids = feedParam.getIds();
        Intrinsics.checkNotNullExpressionValue(ids, "getIds(...)");
        this.h = StringsKt__StringsKt.split$default((CharSequence) ids, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        String ids2 = feedParam.getIds();
        Intrinsics.checkNotNullExpressionValue(ids2, "getIds(...)");
        int iIndexOf = StringsKt__StringsKt.split$default((CharSequence) ids2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).indexOf(feedParam.getAid());
        if (iIndexOf < 4) {
            this.i = false;
            this.j = true;
            this.a = 0;
            this.b = 4;
        } else if (iIndexOf >= 196) {
            this.i = true;
            this.j = false;
            this.a = 195;
            this.b = CameraPositionSearchWaitTime.DEFAULT;
        } else {
            this.i = true;
            this.j = true;
            this.a = iIndexOf;
            this.b = iIndexOf + 4;
        }
        this.e = this.a;
        if (this.b < this.h.size()) {
            size = this.b;
        } else {
            size = this.h.size();
        }
        this.f = size;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS396S0100000_9(this, 4), 0);
    }

    public final void LJIILIIL(BatchDetailList batchDetailList) {
        List<FilterList> filterList;
        String awemeId;
        int size;
        FilterList filterList2;
        FilterList filterList3;
        FilterList filterList4;
        if (batchDetailList != null && batchDetailList.getFilterList() != null && (filterList = batchDetailList.getFilterList()) != null && (!filterList.isEmpty())) {
            List<FilterList> filterList5 = batchDetailList.getFilterList();
            if (filterList5 != null && (filterList4 = (FilterList) CollectionsKt___CollectionsKt.getOrNull(filterList5, 0)) != null) {
                awemeId = filterList4.getAwemeId();
            } else {
                awemeId = null;
            }
            if (!TextUtils.isEmpty(awemeId)) {
                List<String> listSubList = this.h.subList(this.e, this.f);
                HashMap map = new HashMap();
                List<FilterList> filterList6 = batchDetailList.getFilterList();
                Intrinsics.checkNotNull(filterList6);
                for (FilterList filterList7 : filterList6) {
                    String awemeId2 = filterList7.getAwemeId();
                    if (awemeId2 != null) {
                        map.put(awemeId2, Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends String>) listSubList, filterList7.getAwemeId())));
                    }
                }
                Set setEntrySet = map.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                for (Map.Entry entry : CollectionsKt___CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: X.02Br
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Map.Entry) t2).getValue(), (Integer) ((Map.Entry) t3).getValue());
                    }
                })) {
                    int iIntValue = ((Number) entry.getValue()).intValue();
                    List<Aweme> items = batchDetailList.getItems();
                    if (items != null) {
                        size = items.size();
                    } else {
                        size = CameraPositionSearchWaitTime.DEFAULT;
                    }
                    if (iIntValue < size) {
                        List<Aweme> items2 = batchDetailList.getItems();
                        if (items2 != null) {
                            Object value = entry.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                            int iIntValue2 = ((Number) value).intValue();
                            Aweme aweme = new Aweme();
                            Object value2 = entry.getValue();
                            Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                            String awemeId3 = (String) CollectionsKt___CollectionsKt.getOrNull(listSubList, ((Number) value2).intValue());
                            if (awemeId3 == null) {
                                List<FilterList> filterList8 = batchDetailList.getFilterList();
                                if (filterList8 != null && (filterList2 = (FilterList) CollectionsKt___CollectionsKt.getOrNull(filterList8, 0)) != null) {
                                    awemeId3 = filterList2.getAwemeId();
                                } else {
                                    awemeId3 = null;
                                }
                            }
                            aweme.setAid(awemeId3);
                            items2.add(iIntValue2, aweme);
                        }
                    } else {
                        List<Aweme> items3 = batchDetailList.getItems();
                        if (items3 != null) {
                            Aweme aweme2 = new Aweme();
                            Object value3 = entry.getValue();
                            Intrinsics.checkNotNullExpressionValue(value3, "<get-value>(...)");
                            String awemeId4 = (String) CollectionsKt___CollectionsKt.getOrNull(listSubList, ((Number) value3).intValue());
                            if (awemeId4 == null) {
                                List<FilterList> filterList9 = batchDetailList.getFilterList();
                                if (filterList9 != null && (filterList3 = (FilterList) CollectionsKt___CollectionsKt.getOrNull(filterList9, 0)) != null) {
                                    awemeId4 = filterList3.getAwemeId();
                                } else {
                                    awemeId4 = null;
                                }
                            }
                            aweme2.setAid(awemeId4);
                            items3.add(aweme2);
                        }
                    }
                }
            }
        }
    }

    public final void LJIIJJI(List<? extends Aweme> list, BatchDetailList batchDetailList) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(list.get(i));
            Intrinsics.checkNotNull(awemeLLIIIZ);
            String requestId = batchDetailList.getRequestId();
            if (TextUtils.isEmpty(requestId) && batchDetailList.getLogPbBean() != null) {
                LogPbBean logPbBean = batchDetailList.getLogPbBean();
                Intrinsics.checkNotNull(logPbBean);
                requestId = logPbBean.getImprId();
            }
            IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(awemeLLIIIZ.getAid());
            sb.append("36000");
            iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), requestId);
        }
    }
}
