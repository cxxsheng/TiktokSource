package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponC2FeedsCommonSettings;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2RefreshFeedToppingExperiment;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983820bbF extends AbstractC982660bZN implements InterfaceC983730bb6 {
    public int h;
    public boolean i;

    @Override // X.InterfaceC983730bb6
    public final String G7() {
        return "";
    }

    @Override // X.InterfaceC983730bb6
    public final boolean Jd(String poiId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        return false;
    }

    @Override // X.InterfaceC983730bb6
    public final int Ui() {
        return 0;
    }

    @Override // X.InterfaceC983730bb6
    public final boolean bj(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return false;
    }

    @Override // X.InterfaceC983730bb6
    public final boolean eb(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        return false;
    }

    @Override // X.InterfaceC983730bb6
    public final void Vi() {
        this.h++;
    }

    @Override // X.InterfaceC983730bb6
    public final RecyclerView Wi() {
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null) {
            return interfaceC982810bZc.getRecyclerView();
        }
        return null;
    }

    @Override // X.InterfaceC983730bb6
    public final Integer LJII() {
        GuessLikeRecyclerView recyclerView;
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null && (recyclerView = interfaceC982810bZc.getRecyclerView()) != null) {
            return Integer.valueOf(recyclerView.getScrollState());
        }
        return null;
    }

    @Override // X.InterfaceC983730bb6
    public final C978060bRx ta() {
        C973470bKY value = this.a.LIZ.LJIIL.getValue();
        if (value != null) {
            return value.LJI;
        }
        return null;
    }

    @Override // X.InterfaceC983730bb6
    public final int getScrollOffset() {
        GuessLikeRecyclerView recyclerView;
        int iComputeVerticalScrollOffset = -1;
        try {
            InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
            if (interfaceC982810bZc == null || (recyclerView = interfaceC982810bZc.getRecyclerView()) == null) {
                return -1;
            }
            iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            return iComputeVerticalScrollOffset;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.mul.abi.gue.GuessLikeFeedInfoAbility", "getScrollOffset", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return iComputeVerticalScrollOffset;
        }
    }

    @Override // X.InterfaceC983730bb6
    public final Pair<Integer, Integer> Ri() {
        GuessLikeRecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null && (recyclerView = interfaceC982810bZc.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
                iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int spanCount = staggeredGridLayoutManager.getSpanCount();
                int[] iArr = new int[spanCount];
                int spanCount2 = staggeredGridLayoutManager.getSpanCount();
                int[] iArr2 = new int[spanCount2];
                staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
                staggeredGridLayoutManager.findLastVisibleItemPositions(iArr2);
                iFindFirstVisibleItemPosition = iArr[0];
                iFindLastVisibleItemPosition = iArr2[0];
                for (int i = 1; i < spanCount; i++) {
                    int i2 = iArr[i];
                    if (iFindFirstVisibleItemPosition > i2) {
                        iFindFirstVisibleItemPosition = i2;
                    }
                }
                for (int i3 = 1; i3 < spanCount2; i3++) {
                    int i4 = iArr2[i3];
                    if (iFindLastVisibleItemPosition < i4) {
                        iFindLastVisibleItemPosition = i4;
                    }
                }
            }
            return TuplesKt.to(Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition));
        }
        return null;
    }

    @Override // X.InterfaceC983730bb6
    public final boolean Si() {
        int iLIZJ;
        NearbyHalfDialogManager nearbyHalfDialogManager;
        if (!((Boolean) NearbyC2RefreshFeedToppingExperiment.LIZ.getValue()).booleanValue()) {
            return false;
        }
        C08DK c08dk = (C08DK) GrouponC2FeedsCommonSettings.LIZ.getValue();
        if (c08dk != null) {
            iLIZJ = c08dk.LIZJ();
        } else {
            iLIZJ = 1;
        }
        if (iLIZJ > this.h) {
            return false;
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.d.LIZ();
        NearbyC2DialogHelper nearbyC2DialogHelperLJIIIZ = null;
        if (interfaceC981650bXkLIZ != null) {
            nearbyC2DialogHelperLJIIIZ = interfaceC981650bXkLIZ.LJIIIZ();
        }
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.d.getPageType());
        if ((nearbyBottomDialogStructLJIIIZ != null && nearbyBottomDialogStructLJIIIZ.getHalfScreen() != null) || (nearbyC2DialogHelperLJIIIZ != null && (nearbyHalfDialogManager = nearbyC2DialogHelperLJIIIZ.LIZIZ) != null && nearbyHalfDialogManager.LJFF())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    @Override // X.InterfaceC983730bb6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Ti() {
        /*
            r4 = this;
            boolean r0 = r4.i
            if (r0 != 0) goto L43
            X.0bZO r0 = r4.a
            X.0bae r0 = r0.LIZ
            int r1 = r0.LIZ
            com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab r0 = com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab.RECOMMEND
            int r0 = r0.getTabId()
            r3 = 1
            if (r1 != r0) goto L46
            X.0bZO r0 = r4.a
            X.0bae r0 = r0.LIZ
            com.google.android.material.appbar.AppBarLayout r0 = r0.LJIIJ
            if (r0 == 0) goto L3b
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            boolean r0 = r2 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
            r1 = 0
            if (r0 == 0) goto L2c
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r2
            if (r2 == 0) goto L2c
            androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r1 = r2.getBehavior()
        L2c:
            boolean r0 = r1 instanceof com.google.android.material.appbar.AppBarLayout.Behavior
            if (r0 == 0) goto L3b
            com.google.android.material.appbar.ViewOffsetBehavior r1 = (com.google.android.material.appbar.ViewOffsetBehavior) r1
            if (r1 == 0) goto L3b
            int r0 = r1.getTopAndBottomOffset()
            int r0 = -r0
            if (r0 > 0) goto L41
        L3b:
            int r0 = r4.getScrollOffset()
            if (r0 <= 0) goto L4d
        L41:
            r4.i = r3
        L43:
            boolean r0 = r4.i
            return r0
        L46:
            int r0 = r4.getScrollOffset()
            if (r0 <= 0) goto L4d
            goto L41
        L4d:
            r3 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C983820bbF.Ti():boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C983820bbF(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC983730bb6
    public final View F5(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null) {
            return interfaceC982810bZc.LIZJ(aid);
        }
        return null;
    }

    @Override // X.InterfaceC983730bb6
    public final boolean i5(String aid) {
        Integer numLJIILJJIL;
        int iIntValue;
        RecyclerView.LayoutManager layoutManager;
        InterfaceC981650bXk interfaceC981650bXkLIZ;
        InterfaceC981130bWu interfaceC981130bWuLJ;
        ViewGroup viewGroupLIZLLL;
        GuessLikeRecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(aid, "aid");
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        Pair pair = null;
        if (interfaceC982810bZc != null) {
            numLJIILJJIL = interfaceC982810bZc.LJIILJJIL(aid);
        } else {
            numLJIILJJIL = null;
        }
        if (numLJIILJJIL != null) {
            iIntValue = numLJIILJJIL.intValue();
        } else {
            iIntValue = -1;
        }
        InterfaceC982810bZc interfaceC982810bZc2 = this.a.LJIIL;
        if (interfaceC982810bZc2 != null && (recyclerView = interfaceC982810bZc2.getRecyclerView()) != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            pair = TuplesKt.to(Integer.valueOf(linearLayoutManager.findFirstCompletelyVisibleItemPosition()), Integer.valueOf(linearLayoutManager.findLastCompletelyVisibleItemPosition()));
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArrFindFirstCompletelyVisibleItemPositions = staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstCompletelyVisibleItemPositions, "findFirstCompletelyVisibleItemPositions(...)");
            int iLIZIZ = C547560LSt.LIZIZ(-1, ArraysKt___ArraysKt.minOrNull(iArrFindFirstCompletelyVisibleItemPositions));
            int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastCompletelyVisibleItemPositions, "findLastCompletelyVisibleItemPositions(...)");
            pair = TuplesKt.to(Integer.valueOf(iLIZIZ), Integer.valueOf(C547560LSt.LIZIZ(-1, ArraysKt___ArraysKt.maxOrNull(iArrFindLastCompletelyVisibleItemPositions))));
        }
        if (pair == null || iIntValue < 0) {
            return false;
        }
        int iIntValue2 = ((Number) pair.getFirst()).intValue();
        if (iIntValue > ((Number) pair.getSecond()).intValue() || iIntValue2 > iIntValue || (interfaceC981650bXkLIZ = this.d.LIZ()) == null || (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) == null || (viewGroupLIZLLL = interfaceC981130bWuLJ.LIZLLL()) == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroupLIZLLL, iArr);
        View viewF5 = F5(aid);
        if (viewF5 == null) {
            return false;
        }
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewF5, iArr2);
        if (iArr2[1] + viewF5.getHeight() >= iArr[1] + viewGroupLIZLLL.getHeight()) {
            return false;
        }
        return true;
    }
}
