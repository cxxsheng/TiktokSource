package X;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1702000uHb extends C1B6Z implements ActivityStack.OnAppBackGroundListener {
    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
    }

    @Override // X.C1B6Z
    public final void onCreate() {
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // X.C1B6Z
    public final void onDestroy() {
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        C2Feed c2FeedLIZLLL;
        RecyclerView recyclerView;
        int iFindLastVisibleItemPosition;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        String aid;
        Aweme aweme;
        String aid2;
        if (Intrinsics.areEqual(ActivityStack.getValidTopActivity(), LIZIZ()) && (c2FeedLIZLLL = LIZLLL()) != null && (recyclerView = c2FeedLIZLLL.getRecyclerView()) != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int iFindLastVisibleItemPosition2 = 0;
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
                Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindFirstVisibleItemPositions);
                if (numMaxOrNull != null) {
                    iFindLastVisibleItemPosition = numMaxOrNull.intValue();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
                Integer numMaxOrNull2 = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
                if (numMaxOrNull2 != null) {
                    iFindLastVisibleItemPosition2 = numMaxOrNull2.intValue();
                }
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) layoutManager;
                iFindLastVisibleItemPosition = linearLayoutManager3.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition2 = linearLayoutManager3.findLastVisibleItemPosition();
            } else {
                boolean z = layoutManager instanceof LinearLayoutManager;
                if (z && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                if (z && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
                }
            }
            Pair pair = new Pair(Integer.valueOf(iFindLastVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition2));
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            C03D3 c03d3 = C03D3.c;
            int i = iIntValue2 + 1;
            List<C2Model> list = ((C1701930uHU) C1B5B.LIZ(LJIIIIZZ())).LIZJ;
            ArrayList arrayList = new ArrayList();
            for (C2Model c2Model : list) {
                if (c2Model instanceof MLChannelPlayableCardModel) {
                    String aid3 = ((MLChannelPlayableCardModel) c2Model).a.getAid();
                    if (aid3 != null) {
                        arrayList.add(aid3);
                    }
                } else if (c2Model instanceof MLChannelStaticCardModel) {
                    Aweme aweme2 = ((MLChannelStaticCardModel) c2Model).a;
                    if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                        arrayList.add(aid);
                    }
                } else if ((c2Model instanceof InterfaceC945320ab9) && (aweme = ((InterfaceC942300aWH) c2Model).getAweme()) != null && (aid2 = aweme.getAid()) != null) {
                    arrayList.add(aid2);
                }
            }
            List<String> listLIZLLL = C1688520tvr.LIZLLL(iIntValue, i + 1, arrayList);
            c03d3.getClass();
            Intrinsics.checkNotNullParameter(listLIZLLL, "<set-?>");
            C03D3.d = listLIZLLL;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1702000uHb(InterfaceC2203521B5v mlContext) {
        super(mlContext);
        Intrinsics.checkNotNullParameter(mlContext, "mlContext");
    }
}
