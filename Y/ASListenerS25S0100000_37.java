package Y;

import X.C1909940zgz;
import X.C1909960zh1;
import X.C1916390zrO;
import X.C1916670zrq;
import X.InterfaceC1362310lRi;
import X.InterfaceC1916920zsF;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerView;
import com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerViewV2;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fps.RecyclerViewFpsMonitor;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.view.SaaSDitoNestedParentRecyclerView;
import com.bytedance.locallife.dito.view.SaaSDitoNestedParentRecyclerViewV2;
import com.bytedance.locallife.poi.dito.container.ui.DitoContainerFragment;
import com.bytedance.locallife.poi.newdetail.component.feed.coi.PoiCoiSingleFeedCard;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessCoiMobPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.newdetail.component.feed.PoiFeedScrollManager;
import com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment;
import com.ss.android.ugc.aweme.poi.utils.FloatWindowHelper;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcFlowFeedMobPlugin;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcVideoPlayPlugin;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes32.dex */
public class ASListenerS25S0100000_37 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 3:
            case 9:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
            case 16:
                onScrollStateChanged$14(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrollStateChanged$15(this, recyclerView, i);
                break;
            case 18:
                onScrollStateChanged$16(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 6:
            case 13:
            case 14:
            case 15:
            case 16:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 7:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$9(this, recyclerView, i, i2);
                break;
            case 11:
                onScrolled$10(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$11(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrolled$12(this, recyclerView, i, i2);
                break;
            case 18:
                onScrolled$13(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS25S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((DitoFragment) aSListenerS25S0100000_37.l0).pW(recyclerView, i);
    }

    public static final void onScrollStateChanged$1(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((DitoFragment) aSListenerS25S0100000_37.l0).pW(recyclerView, i);
    }

    public static final void onScrollStateChanged$6(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((com.bytedance.locallife.dito.core.DitoFragment) aSListenerS25S0100000_37.l0).uW(recyclerView, i);
    }

    public static final void onScrollStateChanged$7(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((com.bytedance.locallife.dito.core.DitoFragment) aSListenerS25S0100000_37.l0).uW(recyclerView, i);
    }

    public static final void onScrollStateChanged$15(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            PoiBusinessUgcFlowFeedMobPlugin poiBusinessUgcFlowFeedMobPlugin = (PoiBusinessUgcFlowFeedMobPlugin) aSListenerS25S0100000_37.l0;
            if (poiBusinessUgcFlowFeedMobPlugin.LJIIZILJ()) {
                poiBusinessUgcFlowFeedMobPlugin.d = true;
            }
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((DitoFragment) aSListenerS25S0100000_37.l0).wV();
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((RecyclerViewFpsMonitor) aSListenerS25S0100000_37.l0).LIZJ();
        } else {
            ((RecyclerViewFpsMonitor) aSListenerS25S0100000_37.l0).LIZIZ();
        }
    }

    public static final void onScrollStateChanged$8(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((com.bytedance.locallife.dito.core.DitoFragment) aSListenerS25S0100000_37.l0).xV();
        }
    }

    public static final void onScrollStateChanged$10(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && !recyclerView.canScrollVertically(-1)) {
            ((SaaSDitoNestedParentRecyclerViewV2) aSListenerS25S0100000_37.l0).setNestedTotalScrollY(0);
        }
        Iterator<T> it = ((SaaSDitoNestedParentRecyclerViewV2) aSListenerS25S0100000_37.l0).getNestedChildScrollListeners().iterator();
        while (it.hasNext()) {
            ((RecyclerView.OnScrollListener) it.next()).onScrollStateChanged(recyclerView, i);
        }
    }

    public static final void onScrollStateChanged$11(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        InterfaceC1916920zsF interfaceC1916920zsF;
        InterfaceC1916920zsF interfaceC1916920zsF2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            DitoContainerFragment ditoContainerFragment = (DitoContainerFragment) aSListenerS25S0100000_37.l0;
            if (ditoContainerFragment.V0 && (interfaceC1916920zsF2 = ditoContainerFragment.P0) != null) {
                interfaceC1916920zsF2.start();
                return;
            }
            return;
        }
        DitoContainerFragment ditoContainerFragment2 = (DitoContainerFragment) aSListenerS25S0100000_37.l0;
        if (!ditoContainerFragment2.V0 || (interfaceC1916920zsF = ditoContainerFragment2.P0) == null) {
            return;
        }
        interfaceC1916920zsF.stop();
    }

    public static final void onScrollStateChanged$13(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        FpsMonitor fpsMonitor;
        FpsMonitor fpsMonitor2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            com.ss.android.ugc.aweme.dito.container.ui.DitoContainerFragment ditoContainerFragment = (com.ss.android.ugc.aweme.dito.container.ui.DitoContainerFragment) aSListenerS25S0100000_37.l0;
            if (ditoContainerFragment.L0 && (fpsMonitor2 = ditoContainerFragment.H0) != null) {
                fpsMonitor2.start();
                return;
            }
            return;
        }
        com.ss.android.ugc.aweme.dito.container.ui.DitoContainerFragment ditoContainerFragment2 = (com.ss.android.ugc.aweme.dito.container.ui.DitoContainerFragment) aSListenerS25S0100000_37.l0;
        if (!ditoContainerFragment2.L0 || (fpsMonitor = ditoContainerFragment2.H0) == null) {
            return;
        }
        fpsMonitor.stop();
    }

    public static final void onScrollStateChanged$14(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        FpsMonitor fpsMonitor;
        FpsMonitor fpsMonitor2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            BaseUgcRateListFragment baseUgcRateListFragment = (BaseUgcRateListFragment) aSListenerS25S0100000_37.l0;
            if (baseUgcRateListFragment.f11752X && (fpsMonitor2 = baseUgcRateListFragment.W) != null) {
                fpsMonitor2.start();
                return;
            }
            return;
        }
        BaseUgcRateListFragment baseUgcRateListFragment2 = (BaseUgcRateListFragment) aSListenerS25S0100000_37.l0;
        if (!baseUgcRateListFragment2.f11752X || (fpsMonitor = baseUgcRateListFragment2.W) == null) {
            return;
        }
        fpsMonitor.stop();
    }

    public static final void onScrollStateChanged$16(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        PoiFeedScrollManager poiFeedScrollManagerLJIIZILJ = ((PoiBusinessUgcVideoPlayPlugin) aSListenerS25S0100000_37.l0).LJIIZILJ();
        if (poiFeedScrollManagerLJIIZILJ.LIZIZ && !FloatWindowHelper.LIZJ()) {
            poiFeedScrollManagerLJIIZILJ.LIZJ = i;
            if (i != 0) {
                if (i == 2) {
                    poiFeedScrollManagerLJIIZILJ.LIZLLL = true;
                }
            } else {
                if (poiFeedScrollManagerLJIIZILJ.LIZLLL) {
                    poiFeedScrollManagerLJIIZILJ.LIZJ(recyclerView);
                }
                poiFeedScrollManagerLJIIZILJ.LIZLLL = false;
            }
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && !recyclerView.canScrollVertically(-1)) {
            ((DitoNestedParentRecyclerViewV2) aSListenerS25S0100000_37.l0).setNestedTotalScrollY(0);
        }
        Iterator<T> it = ((DitoNestedParentRecyclerViewV2) aSListenerS25S0100000_37.l0).getNestedChildScrollListeners().iterator();
        while (it.hasNext()) {
            ((RecyclerView.OnScrollListener) it.next()).onScrollStateChanged(recyclerView, i);
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nested onScrollStateChanged:");
        sb.append(i);
        c1916670zrq.d("NestedParentRecycler", StringBuilderCache.release(sb));
        if (i == 0 && !recyclerView.canScrollVertically(-1)) {
            ((DitoNestedParentRecyclerView) aSListenerS25S0100000_37.l0).setNestedTotalScrollY(0);
        }
        Iterator<T> it = ((DitoNestedParentRecyclerView) aSListenerS25S0100000_37.l0).getNestedChildScrollListeners().iterator();
        while (it.hasNext()) {
            ((RecyclerView.OnScrollListener) it.next()).onScrollStateChanged(recyclerView, i);
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nested onScrollStateChanged:");
        sb.append(i);
        c1916390zrO.d("NestedParentRecycler", StringBuilderCache.release(sb));
        if (i == 0 && !recyclerView.canScrollVertically(-1)) {
            ((SaaSDitoNestedParentRecyclerView) aSListenerS25S0100000_37.l0).setNestedTotalScrollY(0);
        }
        Iterator<T> it = ((SaaSDitoNestedParentRecyclerView) aSListenerS25S0100000_37.l0).getNestedChildScrollListeners().iterator();
        while (it.hasNext()) {
            ((RecyclerView.OnScrollListener) it.next()).onScrollStateChanged(recyclerView, i);
        }
    }

    public static final void onScrollStateChanged$12(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i) {
        int childCount;
        View childAt;
        int iCoerceAtLeast;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0 && (childCount = recyclerView.getChildCount()) > 0) {
            View childAt2 = recyclerView.getChildAt(childCount - 1);
            boolean z = childAt2 instanceof RoundLinearLayout;
            if ((z && ((ViewGroup) childAt2).getChildCount() > 0) || ((childAt2 instanceof RoundFrameLayout) && ((ViewGroup) childAt2).getChildCount() > 0)) {
                if (z || (childAt2 instanceof RoundFrameLayout)) {
                    childAt = ((ViewGroup) childAt2).getChildAt(0);
                } else {
                    childAt = null;
                }
                boolean z2 = childAt instanceof PoiCoiSingleFeedCard;
                ((PoiBusinessCoiMobPlugin) aSListenerS25S0100000_37.l0).e = z2;
                if (z2) {
                    int height = recyclerView.getHeight() - childAt2.getTop();
                    int position = ((BaseDitoView) childAt).getPosition();
                    PoiBusinessCoiMobPlugin poiBusinessCoiMobPlugin = (PoiBusinessCoiMobPlugin) aSListenerS25S0100000_37.l0;
                    if (height > childAt2.getHeight() * 0.5f) {
                        iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((PoiBusinessCoiMobPlugin) aSListenerS25S0100000_37.l0).d, position + 1);
                    } else {
                        iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((PoiBusinessCoiMobPlugin) aSListenerS25S0100000_37.l0).d, position);
                    }
                    poiBusinessCoiMobPlugin.d = iCoerceAtLeast;
                }
            }
        }
    }

    public static final void onScrolled$0(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((DitoFragment) aSListenerS25S0100000_37.l0).rW(0, 0);
    }

    public static final void onScrolled$1(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((DitoFragment) aSListenerS25S0100000_37.l0).rW(i, i2);
    }

    public static final void onScrolled$2(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$3(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C1909940zgz) aSListenerS25S0100000_37.l0).LIZ(recyclerView);
    }

    public static final void onScrolled$6(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((com.bytedance.locallife.dito.core.DitoFragment) aSListenerS25S0100000_37.l0).vW(0, 0);
    }

    public static final void onScrolled$7(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((com.bytedance.locallife.dito.core.DitoFragment) aSListenerS25S0100000_37.l0).vW(i, i2);
    }

    public static final void onScrolled$8(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C1909960zh1) aSListenerS25S0100000_37.l0).LIZ(recyclerView);
    }

    public static final void onScrolled$9(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$11(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        SaaSDitoNestedParentRecyclerViewV2 saaSDitoNestedParentRecyclerViewV2 = (SaaSDitoNestedParentRecyclerViewV2) aSListenerS25S0100000_37.l0;
        saaSDitoNestedParentRecyclerViewV2.setNestedTotalScrollY(saaSDitoNestedParentRecyclerViewV2.getNestedTotalScrollY() + i2);
        Iterator<T> it = ((SaaSDitoNestedParentRecyclerViewV2) aSListenerS25S0100000_37.l0).getNestedChildScrollListeners().iterator();
        while (it.hasNext()) {
            ((RecyclerView.OnScrollListener) it.next()).onScrolled(recyclerView, i, i2);
        }
    }

    public static final void onScrolled$12(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            ((PoiBusinessUgcFlowFeedMobPlugin) aSListenerS25S0100000_37.l0).LJIJ();
            ((PoiBusinessUgcFlowFeedMobPlugin) aSListenerS25S0100000_37.l0).LJ().z.put("has_user_scroll", Boolean.TRUE);
        }
    }

    public static final void onScrolled$5(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        DitoNestedParentRecyclerViewV2 ditoNestedParentRecyclerViewV2 = (DitoNestedParentRecyclerViewV2) aSListenerS25S0100000_37.l0;
        ditoNestedParentRecyclerViewV2.setNestedTotalScrollY(ditoNestedParentRecyclerViewV2.getNestedTotalScrollY() + i2);
        Iterator<T> it = ((DitoNestedParentRecyclerViewV2) aSListenerS25S0100000_37.l0).getNestedChildScrollListeners().iterator();
        while (it.hasNext()) {
            ((RecyclerView.OnScrollListener) it.next()).onScrolled(recyclerView, i, i2);
        }
    }

    public static final void onScrolled$10(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        SaaSDitoNestedParentRecyclerView saaSDitoNestedParentRecyclerView = (SaaSDitoNestedParentRecyclerView) aSListenerS25S0100000_37.l0;
        saaSDitoNestedParentRecyclerView.setNestedTotalScrollY(saaSDitoNestedParentRecyclerView.getNestedTotalScrollY() + i2);
        Iterator<T> it = ((SaaSDitoNestedParentRecyclerView) aSListenerS25S0100000_37.l0).getNestedChildScrollListeners().iterator();
        while (it.hasNext()) {
            ((RecyclerView.OnScrollListener) it.next()).onScrolled(recyclerView, i, i2);
        }
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nested onScrolled dy:");
        sb.append(i2);
        sb.append(", nestedTotalScrollY:");
        sb.append(((SaaSDitoNestedParentRecyclerView) aSListenerS25S0100000_37.l0).getNestedTotalScrollY());
        c1916390zrO.d("NestedParentRecycler", StringBuilderCache.release(sb));
    }

    public static final void onScrolled$13(ASListenerS25S0100000_37 aSListenerS25S0100000_37, final RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        final PoiFeedScrollManager poiFeedScrollManagerLJIIZILJ = ((PoiBusinessUgcVideoPlayPlugin) aSListenerS25S0100000_37.l0).LJIIZILJ();
        if (poiFeedScrollManagerLJIIZILJ.LIZIZ && !FloatWindowHelper.LIZJ()) {
            if (poiFeedScrollManagerLJIIZILJ.LIZJ == 1) {
                poiFeedScrollManagerLJIIZILJ.LIZJ(recyclerView);
            }
            if (poiFeedScrollManagerLJIIZILJ.LIZJ == 0 && i2 == 0) {
                if (recyclerView.getItemAnimator() != null) {
                    RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
                    Intrinsics.checkNotNull(itemAnimator);
                    itemAnimator.isRunning(new InterfaceC1362310lRi() { // from class: X.0zsa
                        @Override // X.InterfaceC1362310lRi
                        public final void LIZ() {
                            poiFeedScrollManagerLJIIZILJ.LIZJ(recyclerView);
                        }
                    });
                } else {
                    poiFeedScrollManagerLJIIZILJ.LIZJ(recyclerView);
                }
            }
            poiFeedScrollManagerLJIIZILJ.LIZIZ(recyclerView);
        }
    }

    public static final void onScrolled$4(ASListenerS25S0100000_37 aSListenerS25S0100000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        DitoNestedParentRecyclerView ditoNestedParentRecyclerView = (DitoNestedParentRecyclerView) aSListenerS25S0100000_37.l0;
        ditoNestedParentRecyclerView.setNestedTotalScrollY(ditoNestedParentRecyclerView.getNestedTotalScrollY() + i2);
        Iterator<T> it = ((DitoNestedParentRecyclerView) aSListenerS25S0100000_37.l0).getNestedChildScrollListeners().iterator();
        while (it.hasNext()) {
            ((RecyclerView.OnScrollListener) it.next()).onScrolled(recyclerView, i, i2);
        }
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nested onScrolled dy:");
        sb.append(i2);
        sb.append(", nestedTotalScrollY:");
        sb.append(((DitoNestedParentRecyclerView) aSListenerS25S0100000_37.l0).getNestedTotalScrollY());
        c1916670zrq.d("NestedParentRecycler", StringBuilderCache.release(sb));
    }
}
