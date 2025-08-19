package X;

import Y.ACallableS2S2100000_9;
import Y.ACallableS396S0100000_9;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.VideoDiaryData;
import com.ss.android.ugc.aweme.detail.model.VideoDiaryResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.effectmanager.common.utils.CollectionUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410060Fvl extends AbstractC1023460cdB<Aweme, BatchDetailList> {
    public List<Aweme> a = new ArrayList();
    public boolean b = true;
    public boolean c = true;
    public String d = "";
    public String e = "";
    public String f = "";

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.a;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.c;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        return CollectionUtil.isListEmpty(this.a);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS2S2100000_9(this, this.d, ProfileManager.VERSION, 0), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS2S2100000_9(this, this.e, "0", 0), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.param.FeedParam");
        FeedParam feedParam = (FeedParam) obj;
        String minCursor = feedParam.getMinCursor();
        String str = "";
        if (minCursor == null) {
            minCursor = "";
        }
        this.d = minCursor;
        String maxCursor = feedParam.getMaxCursor();
        if (maxCursor == null) {
            maxCursor = "";
        }
        this.e = maxCursor;
        String videoDiaryUrl = feedParam.getVideoDiaryUrl();
        if (videoDiaryUrl != null) {
            str = videoDiaryUrl;
        }
        this.f = str;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS396S0100000_9(feedParam, 1), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<? extends Aweme> listLIZ;
        boolean zAreEqual;
        VideoDiaryData videoDiaryDataLJJLIIIJLJLI;
        VideoDiaryData videoDiaryDataLJJLIIIJLJLI2;
        VideoDiaryData videoDiaryDataLJJLIIIJLJLI3;
        BatchDetailList batchDetailList = (BatchDetailList) obj;
        if (this.mListQueryType == 1) {
            if (batchDetailList != null && !CollectionUtil.isListEmpty(batchDetailList.getItems())) {
                List<Aweme> items = batchDetailList.getItems();
                Intrinsics.checkNotNull(items);
                this.a = items;
                List<? extends Aweme> items2 = batchDetailList.getItems();
                Intrinsics.checkNotNull(items2);
                LJIIJJI(items2, batchDetailList);
                return;
            }
            CrashlyticsWrapper.log(6, "VideoDiaryModel", "data is null or items null!");
            return;
        }
        Intrinsics.checkNotNull(batchDetailList, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.model.VideoDiaryResponse");
        VideoDiaryResponse videoDiaryResponse = (VideoDiaryResponse) batchDetailList;
        String strLJ = null;
        if (videoDiaryResponse != null && (videoDiaryDataLJJLIIIJLJLI3 = videoDiaryResponse.LJJLIIIJLJLI()) != null) {
            listLIZ = videoDiaryDataLJJLIIIJLJLI3.LIZ();
        } else {
            listLIZ = null;
        }
        int i = this.mListQueryType;
        boolean zAreEqual2 = false;
        if (i != 2) {
            if (i == 4) {
                if (videoDiaryResponse != null && (videoDiaryDataLJJLIIIJLJLI2 = videoDiaryResponse.LJJLIIIJLJLI()) != null) {
                    zAreEqual2 = Intrinsics.areEqual(videoDiaryDataLJJLIIIJLJLI2.LIZIZ(), Boolean.TRUE);
                }
                this.c = zAreEqual2;
                if (listLIZ != null) {
                    this.a.addAll(listLIZ);
                    VideoDiaryData videoDiaryDataLJJLIIIJLJLI4 = videoDiaryResponse.LJJLIIIJLJLI();
                    if (videoDiaryDataLJJLIIIJLJLI4 != null) {
                        strLJ = videoDiaryDataLJJLIIIJLJLI4.LIZLLL();
                    }
                    String strValueOf = String.valueOf(strLJ);
                    if (Intrinsics.areEqual(strValueOf, "0")) {
                        strValueOf = String.valueOf(this.a.get(r1.size() - 1).getCreateTime());
                    }
                    this.e = strValueOf;
                }
            }
        } else {
            if (videoDiaryResponse != null && (videoDiaryDataLJJLIIIJLJLI = videoDiaryResponse.LJJLIIIJLJLI()) != null) {
                zAreEqual = Intrinsics.areEqual(videoDiaryDataLJJLIIIJLJLI.LIZJ(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            this.b = zAreEqual;
            if (listLIZ != null) {
                Iterator<T> it = listLIZ.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    this.a.add(i2, it.next());
                    i2++;
                }
                VideoDiaryData videoDiaryDataLJJLIIIJLJLI5 = videoDiaryResponse.LJJLIIIJLJLI();
                if (videoDiaryDataLJJLIIIJLJLI5 != null) {
                    strLJ = videoDiaryDataLJJLIIIJLJLI5.LJ();
                }
                String strValueOf2 = String.valueOf(strLJ);
                if (Intrinsics.areEqual(strValueOf2, "0")) {
                    strValueOf2 = String.valueOf(this.a.get(0).getCreateTime());
                }
                this.d = strValueOf2;
            }
        }
        if (CollectionUtil.isListEmpty(listLIZ)) {
            return;
        }
        Intrinsics.checkNotNull(listLIZ);
        LJIIJJI(listLIZ, videoDiaryResponse);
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
            sb.append("30000");
            iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), requestId);
        }
    }
}
