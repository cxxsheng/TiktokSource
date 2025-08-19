package X;

import X.InterfaceC551120Lch;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.o.c2feed.core.mob.C2RequestMethod;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC555750LkA<PARAM extends InterfaceC551120Lch, K extends FlowAwemeSet> extends C2FeedAbsFlow<PARAM, FeedItemList, K> {
    public AbstractC555750LkA() {
        this(null, new C554320Lhr(true, true, false, false, 16), new C555760LkB(null, null, null, false, false, 31));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final void Vl1(FeedItemList feedItemList) {
        String requestId;
        List<Aweme> items;
        LogPbBean logPb;
        FeedItemList feedItemList2 = feedItemList;
        LogPbBean logPb2 = null;
        if (feedItemList2 == null || ((requestId = feedItemList2.getRequestId()) == null && ((logPb = feedItemList2.getLogPb()) == null || (requestId = logPb.getImprId()) == null))) {
            requestId = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (feedItemList2 != null && (items = feedItemList2.getItems()) != null) {
            int i = 0;
            for (Object obj : items) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                Intrinsics.checkNotNull(aweme);
                C552300Leb.LJFF(jCurrentTimeMillis, aweme);
                aweme.setRequestId(requestId);
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                if (iRequestIdServiceLJ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aweme.getAid());
                    sb.append(getEventType());
                    iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), requestId);
                }
                i = i2;
            }
        }
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (feedItemList2 != null) {
            logPb2 = feedItemList2.getLogPb();
        }
        c882420Ycn.LJII(logPb2, requestId);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final void Rl1(InterfaceC551120Lch requestParams, Object obj) {
        FeedItemList response = (FeedItemList) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        List<Aweme> items = response.getItems();
        if (items != null) {
            for (Aweme aweme : items) {
                Intrinsics.checkNotNull(aweme);
                C552300Leb.LJ(aweme, C2RequestMethod.LOAD_MORE.getValue());
            }
        }
        List items2 = response.getItems();
        boolean z = true;
        if (response.getHasMore() != 1) {
            z = false;
        }
        yl1(items2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public void Xl1(FeedItemList response, PARAM requestParams) {
        List<Aweme> mutableList;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        List<Aweme> items = response.getItems();
        boolean z = true;
        if (items != null && !items.isEmpty()) {
            mutableList = response.getItems();
            if (mutableList != null) {
                for (Aweme aweme : mutableList) {
                    Intrinsics.checkNotNull(aweme);
                    C552300Leb.LJ(aweme, C2RequestMethod.REFRESH.getValue());
                }
            } else {
                mutableList = null;
            }
        } else {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) nl1());
        }
        if (response.getHasMore() != 1) {
            z = false;
        }
        Dl1(mutableList, z, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC555750LkA(C1B9D c1b9d, C554320Lhr config, C555760LkB c2Config) {
        super(c1b9d, config, c2Config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(c2Config, "c2Config");
    }
}
