package Y;

import X.AbstractC984520bcN;
import X.C012R;
import X.C013P;
import X.C1002310c54;
import X.C1007470cDO;
import X.C934270aJK;
import X.C972830bJW;
import X.C983130ba8;
import X.C983160baB;
import X.C983180baD;
import X.C984690bce;
import X.C985020bdB;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.controller.NearbyC2RefreshPlayController;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ASListenerS1S0110000_23 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public boolean z1 = true;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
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
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS1S0110000_23(AbstractC984520bcN abstractC984520bcN, AbstractC984520bcN<C2Model, Object> abstractC984520bcN2) {
        this.$t = abstractC984520bcN2;
        this.l0 = abstractC984520bcN;
    }

    public ASListenerS1S0110000_23(C983180baD c983180baD, int i) {
        this.$t = i;
        this.l0 = c983180baD;
    }

    public static final void onScrollStateChanged$1(ASListenerS1S0110000_23 aSListenerS1S0110000_23, RecyclerView recyclerView, int i) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        int iIntValue;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
            C983180baD c983180baD = (C983180baD) aSListenerS1S0110000_23.l0;
            int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
            Intrinsics.checkNotNull(iArrFindFirstVisibleItemPositions);
            Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArrFindFirstVisibleItemPositions);
            int iIntValue2 = 0;
            if (numMinOrNull != null) {
                iIntValue = numMinOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            Intrinsics.checkNotNull(iArrFindLastVisibleItemPositions);
            Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
            if (numMaxOrNull != null) {
                iIntValue2 = numMaxOrNull.intValue();
            }
            if (i == 0 && aSListenerS1S0110000_23.z1) {
                C983160baB.LIZ(iIntValue2, c983180baD.f.getPageType());
            }
            if (C013P.LIZ && iIntValue2 < NearbyC2Search.z && iIntValue <= 1) {
                NearbyC2Search.z = 1;
            }
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS1S0110000_23 aSListenerS1S0110000_23, RecyclerView recyclerView, int i) {
        boolean z;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        int iIntValue;
        int iIntValue2;
        HashMap<String, String> mapLJ;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        AbstractC984520bcN abstractC984520bcN = (AbstractC984520bcN) aSListenerS1S0110000_23.l0;
        int iIntValue3 = 0;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        abstractC984520bcN.F = z;
        C934270aJK c934270aJK = abstractC984520bcN.H;
        if (c934270aJK != null) {
            c934270aJK.LIZ(recyclerView, i);
        }
        if (i == 0) {
            NearbyC2RefreshPlayController nearbyC2RefreshPlayController = NearbyC2RefreshPlayController.LIZ;
            NearbyC2RefreshPlayController.LIZJ(NearbyC2RefreshPlayController.AffectScene.SCROLL);
            ((AbstractC984520bcN) aSListenerS1S0110000_23.l0).y.LJII(false);
            AbstractC984520bcN abstractC984520bcN2 = (AbstractC984520bcN) aSListenerS1S0110000_23.l0;
            NearbyPageType pageType = abstractC984520bcN2.a;
            C984690bce c984690bce = abstractC984520bcN2.C;
            if (c984690bce != null && (mutableLiveData = c984690bce.b) != null && (value = mutableLiveData.getValue()) != null) {
                iIntValue2 = value.intValue();
            } else {
                iIntValue2 = 0;
            }
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            if (pageType == NearbyPageType.TAB_NEARBY) {
                C1007470cDO c1007470cDO = new C1007470cDO();
                C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
                NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(pageType);
                if (nearbyMobCommonManagerLIZ != null) {
                    mapLJ = nearbyMobCommonManagerLIZ.LJ();
                } else {
                    mapLJ = null;
                }
                c1007470cDO.LJ(mapLJ);
                c1007470cDO.LIZ(iIntValue2, "slide_distance");
                Map<String, String> map = c1007470cDO.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                C1002310c54.LIZJ("fresh_client_slide", map);
            }
        }
        C984690bce c984690bce2 = ((AbstractC984520bcN) aSListenerS1S0110000_23.l0).C;
        if (c984690bce2 != null) {
            c984690bce2.al1(i);
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
            AbstractC984520bcN abstractC984520bcN3 = (AbstractC984520bcN) aSListenerS1S0110000_23.l0;
            int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
            Intrinsics.checkNotNull(iArrFindFirstVisibleItemPositions);
            Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArrFindFirstVisibleItemPositions);
            if (numMinOrNull != null) {
                iIntValue = numMinOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            Intrinsics.checkNotNull(iArrFindLastVisibleItemPositions);
            Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
            if (numMaxOrNull != null) {
                iIntValue3 = numMaxOrNull.intValue();
            }
            if (i == 0 && aSListenerS1S0110000_23.z1) {
                C983160baB.LIZ(iIntValue3, abstractC984520bcN3.g.getPageType());
            }
            if (C013P.LIZ && iIntValue3 < NearbyC2Search.z && iIntValue <= 1) {
                NearbyC2Search.z = 1;
            }
        } else {
            C984690bce c984690bce3 = ((AbstractC984520bcN) aSListenerS1S0110000_23.l0).C;
            if (c984690bce3 != null) {
                c984690bce3.bl1(0);
            }
        }
        ((C983130ba8) ((AbstractC984520bcN) aSListenerS1S0110000_23.l0).p.getValue()).g.setValue(Unit.INSTANCE);
    }

    public static final void onScrolled$1(ASListenerS1S0110000_23 aSListenerS1S0110000_23, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        aSListenerS1S0110000_23.z1 = z;
    }

    public static final void onScrolled$0(ASListenerS1S0110000_23 aSListenerS1S0110000_23, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        Integer value;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        aSListenerS1S0110000_23.z1 = z;
        ((AbstractC984520bcN) aSListenerS1S0110000_23.l0).c.LJIIIZ(recyclerView.computeVerticalScrollOffset(), ((AbstractC984520bcN) aSListenerS1S0110000_23.l0).f, false);
        C984690bce c984690bce = ((AbstractC984520bcN) aSListenerS1S0110000_23.l0).C;
        if (c984690bce != null) {
            c984690bce.Yk1(i2);
        }
        C984690bce c984690bce2 = ((AbstractC984520bcN) aSListenerS1S0110000_23.l0).C;
        if (c984690bce2 != null) {
            c984690bce2.Zk1(recyclerView.getHeight());
        }
        C934270aJK c934270aJK = ((AbstractC984520bcN) aSListenerS1S0110000_23.l0).H;
        if (c934270aJK != null && !C012R.LIZ) {
            ((ArrayList) c934270aJK.c).add(Integer.valueOf(i2));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrolled ");
        C984690bce c984690bce3 = ((AbstractC984520bcN) aSListenerS1S0110000_23.l0).C;
        if (c984690bce3 != null && (mutableLiveData = c984690bce3.b) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        StringBuilderCache.release(sb);
    }
}
