package com.bytedance.android.ec.hybrid.list.view;

import X.C5643021u;
import X.C619560OBr;
import X.InterfaceC584160Mot;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECVirtualLayoutManager extends VirtualLayoutManager {
    public final List<InterfaceC584160Mot> I;

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findFirstCompletelyVisibleItemPosition() {
        return ((Number) C5643021u.LIZ(0, new ALambdaS845S0100000_14(this, 34))).intValue();
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager
    public int findFirstVisibleItemPosition() {
        return ((Number) C5643021u.LIZ(0, new ALambdaS845S0100000_14(this, 35))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findLastCompletelyVisibleItemPosition() {
        return ((Number) C5643021u.LIZ(0, new ALambdaS845S0100000_14(this, 36))).intValue();
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager
    public final int findLastVisibleItemPosition() {
        return ((Number) C5643021u.LIZ(0, new ALambdaS845S0100000_14(this, 37))).intValue();
    }

    @Override // com.bytedance.android.ec.vlayout.VirtualLayoutManager
    public final List<View> getFixedViews() {
        return (List) C5643021u.LIZ(new ArrayList(), new ALambdaS845S0100000_14(this, 38));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECVirtualLayoutManager(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.I = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) C5643021u.LIZ(0, new ALambdaS539S0200000_14(this, state, 11))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) C5643021u.LIZ(0, new ALambdaS539S0200000_14(this, state, 12))).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager, com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final int getPosition(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return ((Number) C5643021u.LIZ(0, new ALambdaS539S0200000_14(this, view, 13))).intValue();
    }

    @Override // com.bytedance.android.ec.vlayout.VirtualLayoutManager, com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        SimpleItemAnimator simpleItemAnimator;
        try {
            RecyclerView recyclerView = this.s;
            RecyclerView.ItemAnimator itemAnimator = null;
            if (recyclerView != null) {
                itemAnimator = recyclerView.getItemAnimator();
            }
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.v.ecv3", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "ECVirtualLayoutManager#onLayoutChildren");
        }
    }

    @Override // com.bytedance.android.ec.vlayout.VirtualLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public final void measureChildWithMargins(View child, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        System.currentTimeMillis();
        super.measureChildWithMargins(child, i, i2);
    }

    @Override // com.bytedance.android.ec.vlayout.VirtualLayoutManager, com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx
    public final int scrollInternalBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollInternalBy(i, recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.v.ecv3", "scr1int1b", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "ECVirtualLayoutManager#scrollInternalBy");
            return 0;
        }
    }

    @Override // com.bytedance.android.ec.vlayout.VirtualLayoutManager
    public final void LJIJJ(C619560OBr c619560OBr, View view, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.LJIJJ(c619560OBr, view, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addChildView: ");
        sb.append(view.getTag());
        sb.append(" time: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            Iterator it = ((ArrayList) this.I).iterator();
            while (it.hasNext()) {
                ((InterfaceC584160Mot) it.next()).LIZ(i);
            }
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.v.ecv3", "com_bytedance_android_ec_hybrid_list_view_ECVirtualLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.bytedance.android.ec.vlayout.VirtualLayoutManager, com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final void layoutChildWithMargins(View view, int i, int i2, int i3, int i4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.layoutChildWithMargins(view, i, i2, i3, i4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("layoutChildWithMargins: ");
        sb.append(view.getTag());
        sb.append(" time: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        StringBuilderCache.release(sb);
    }
}
