package Y;

import X.AbstractC620810OGm;
import X.C2180171AEa;
import X.C620800OGl;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.fluent.datasource.FluentDataSource;
import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.ies.fluent2.builder.LogConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ARunnableS41S0400000_46 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS41S0400000_46 aRunnableS41S0400000_46) {
        FluentDataSource this$0 = (FluentDataSource) aRunnableS41S0400000_46.l0;
        RequestType requestType = (RequestType) aRunnableS41S0400000_46.l1;
        C620800OGl params = (C620800OGl) aRunnableS41S0400000_46.l2;
        AbstractC620810OGm callback = (AbstractC620810OGm) aRunnableS41S0400000_46.l3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(requestType, "$requestType");
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        this$0.LJIJJLI(requestType, params, callback);
    }

    public static final void run$1(ARunnableS41S0400000_46 aRunnableS41S0400000_46) {
        RecyclerView recyclerView = (RecyclerView) aRunnableS41S0400000_46.l0;
        RecyclerView.LayoutManager layoutManager = (RecyclerView.LayoutManager) aRunnableS41S0400000_46.l1;
        C2180171AEa this$0 = (C2180171AEa) aRunnableS41S0400000_46.l2;
        Ref.ObjectRef task = (Ref.ObjectRef) aRunnableS41S0400000_46.l3;
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(task, "$task");
        if (!recyclerView.hasPendingAdapterUpdates()) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            staggeredGridLayoutManager.scrollToPositionWithOffset(0, 0);
            staggeredGridLayoutManager.invalidateSpanAssignments();
            recyclerView.invalidateItemDecorations();
            LogConfig<Item> logConfig = this$0.b;
            if (logConfig != 0) {
                logConfig.LIZ("FluentRecyclerAdapter", "修复数据刷新 —— staggeredGridLayoutManager，在 postOnAnimation 后");
                return;
            }
            return;
        }
        TimonTransmit.android_view_View_postOnAnimation(recyclerView, (Runnable) task.element);
        LogConfig<Item> logConfig2 = this$0.b;
        if (logConfig2 == 0) {
            return;
        }
        logConfig2.LIZ("FluentRecyclerAdapter", "修复数据刷新 —— staggeredGridLayoutManager，有 pending 的 AdapterUpdate，延迟");
    }

    public ARunnableS41S0400000_46(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
