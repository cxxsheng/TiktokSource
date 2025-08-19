package Y;

import X.C1911360zjH;
import X.C1911460zjR;
import X.C1916390zrO;
import X.C1916670zrq;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes32.dex */
public class AObjectS0S0211000_37 implements Observer {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS0S0211000_37 aObjectS0S0211000_37, Object obj) {
        View viewFindViewByPosition;
        int height;
        Integer num = (Integer) obj;
        if (aObjectS0S0211000_37.z2 && num != null && num.intValue() == 0) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) aObjectS0S0211000_37.l0).getLayoutManager();
            if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(aObjectS0S0211000_37.i3)) != null) {
                if (((RecyclerView) aObjectS0S0211000_37.l0).canScrollVertically(-1)) {
                    C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("可以向下滑动不需要处理，view.top:");
                    sb.append(viewFindViewByPosition.getTop());
                    c1916670zrq.d("DynamicFragment", StringBuilderCache.release(sb));
                    ((DitoFragment) aObjectS0S0211000_37.l1).OV().LJJJJLL().removeObserver(aObjectS0S0211000_37);
                    return;
                }
                DitoStickLayout ditoStickLayoutLIZIZ = C1911460zjR.LIZIZ((DitoFragment) aObjectS0S0211000_37.l1);
                if (ditoStickLayoutLIZIZ != null) {
                    height = ditoStickLayoutLIZIZ.getHeight() + ((DitoFragment) aObjectS0S0211000_37.l1).f7654J;
                } else {
                    height = ((DitoFragment) aObjectS0S0211000_37.l1).f7654J;
                }
                C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("topArea:");
                sb2.append(height);
                sb2.append(",view.top:");
                sb2.append(viewFindViewByPosition.getTop());
                c1916670zrq2.d("DynamicFragment", StringBuilderCache.release(sb2));
                if (viewFindViewByPosition.getTop() < height) {
                    c1916670zrq2.d("DynamicFragment", "执行容器滚动");
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = ((DitoFragment) aObjectS0S0211000_37.l1).dW();
                    if (abstractInteractBehaviorDW != null) {
                        abstractInteractBehaviorDW.LJIIJ();
                    }
                } else {
                    c1916670zrq2.d("DynamicFragment", "完全漏出了不用页面容器滚动");
                }
                ((DitoFragment) aObjectS0S0211000_37.l1).OV().LJJJJLL().removeObserver(aObjectS0S0211000_37);
                return;
            }
            return;
        }
        aObjectS0S0211000_37.z2 = true;
    }

    public static final void onChanged$1(AObjectS0S0211000_37 aObjectS0S0211000_37, Object obj) {
        View viewFindViewByPosition;
        int height;
        Integer num = (Integer) obj;
        if (aObjectS0S0211000_37.z2 && num != null && num.intValue() == 0) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) aObjectS0S0211000_37.l0).getLayoutManager();
            if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(aObjectS0S0211000_37.i3)) != null) {
                if (((RecyclerView) aObjectS0S0211000_37.l0).canScrollVertically(-1)) {
                    C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("可以向下滑动不需要处理，view.top:");
                    sb.append(viewFindViewByPosition.getTop());
                    c1916390zrO.d("DynamicFragment", StringBuilderCache.release(sb));
                    ((com.bytedance.locallife.dito.core.DitoFragment) aObjectS0S0211000_37.l1).PV().LJJJJZ().removeObserver(aObjectS0S0211000_37);
                    return;
                }
                com.bytedance.locallife.dito.baseview.DitoStickLayout ditoStickLayoutLIZIZ = C1911360zjH.LIZIZ((com.bytedance.locallife.dito.core.DitoFragment) aObjectS0S0211000_37.l1);
                if (ditoStickLayoutLIZIZ != null) {
                    height = ditoStickLayoutLIZIZ.getHeight() + ((com.bytedance.locallife.dito.core.DitoFragment) aObjectS0S0211000_37.l1).I;
                } else {
                    height = ((com.bytedance.locallife.dito.core.DitoFragment) aObjectS0S0211000_37.l1).I;
                }
                C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("topArea:");
                sb2.append(height);
                sb2.append(",view.top:");
                sb2.append(viewFindViewByPosition.getTop());
                c1916390zrO2.d("DynamicFragment", StringBuilderCache.release(sb2));
                if (viewFindViewByPosition.getTop() < height) {
                    c1916390zrO2.d("DynamicFragment", "执行容器滚动");
                    com.bytedance.locallife.dito.interact.AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = ((com.bytedance.locallife.dito.core.DitoFragment) aObjectS0S0211000_37.l1).gW();
                    if (abstractInteractBehaviorGW != null) {
                        abstractInteractBehaviorGW.LJIIJ();
                    }
                } else {
                    c1916390zrO2.d("DynamicFragment", "完全漏出了不用页面容器滚动");
                }
                ((com.bytedance.locallife.dito.core.DitoFragment) aObjectS0S0211000_37.l1).PV().LJJJJZ().removeObserver(aObjectS0S0211000_37);
                return;
            }
            return;
        }
        aObjectS0S0211000_37.z2 = true;
    }

    public AObjectS0S0211000_37(Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i3 = i;
        this.l1 = obj2;
    }
}
