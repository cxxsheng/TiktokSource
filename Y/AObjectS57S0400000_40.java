package Y;

import X.AbstractC20195513tO;
import X.C20174813q3;
import X.C20195413tN;
import X.C554370Lhw;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.WidgetOuterGuidePresenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class AObjectS57S0400000_40 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS57S0400000_40 aObjectS57S0400000_40, Object obj) {
        if (!((Ref.BooleanRef) aObjectS57S0400000_40.l0).element) {
            ((Ref.BooleanRef) aObjectS57S0400000_40.l1).element = true;
            if (((Ref.BooleanRef) aObjectS57S0400000_40.l2).element) {
                ((WidgetOuterGuidePresenter) aObjectS57S0400000_40.l3).LLJZIJLIL("head");
            }
        }
    }

    public static final void onChanged$2(AObjectS57S0400000_40 aObjectS57S0400000_40, Object obj) {
        boolean z;
        Boolean bool = (Boolean) obj;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) aObjectS57S0400000_40.l0;
        if ((!((C20174813q3) aObjectS57S0400000_40.l1).f.c.a.LIZ || bool.booleanValue()) && !((C20174813q3) aObjectS57S0400000_40.l1).f.c.w.LIZIZ()) {
            z = false;
        } else {
            z = true;
        }
        smartRefreshLayout.setEnableRefresh(z);
        ((SmartRefreshLayout) aObjectS57S0400000_40.l0).LIZIZ(((C20174813q3) aObjectS57S0400000_40.l1).f.c.w.LIZ());
        final RecyclerView recyclerView = (RecyclerView) aObjectS57S0400000_40.l2;
        final C20195413tN c20195413tN = (C20195413tN) aObjectS57S0400000_40.l3;
        final C20174813q3 c20174813q3 = (C20174813q3) aObjectS57S0400000_40.l1;
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.13tK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                C20195413tN c20195413tN2 = c20195413tN;
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(Math.max(CollectionsKt___CollectionsKt.indexOf((List<? extends C20140813kZ>) c20195413tN2.k, c20174813q3.f.Yk1()), 0), 0);
            }
        });
    }

    public static final void onChanged$1(AObjectS57S0400000_40 aObjectS57S0400000_40, Object obj) {
        boolean z;
        C554370Lhw c554370Lhw = (C554370Lhw) obj;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) aObjectS57S0400000_40.l0;
        AbstractC20195513tO abstractC20195513tO = ((C20174813q3) aObjectS57S0400000_40.l1).f.c;
        if ((!abstractC20195513tO.a.LIZ || !Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.FALSE)) && !((C20174813q3) aObjectS57S0400000_40.l1).f.c.w.LIZIZ()) {
            z = false;
        } else {
            z = true;
        }
        smartRefreshLayout.setEnableRefresh(z);
        ((SmartRefreshLayout) aObjectS57S0400000_40.l0).LIZIZ(((C20174813q3) aObjectS57S0400000_40.l1).f.c.w.LIZ());
        final C20195413tN c20195413tN = (C20195413tN) aObjectS57S0400000_40.l2;
        final List<E> data = c554370Lhw.LIZIZ;
        c20195413tN.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        TimonTransmit.android_view_View_post(c20195413tN.e, new Runnable() { // from class: X.13tI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20195413tN c20195413tN2 = c20195413tN;
                c20195413tN2.j = c20195413tN2.k;
                c20195413tN2.k = CollectionsKt___CollectionsKt.toMutableList((Collection) data);
                C20195413tN c20195413tN3 = c20195413tN;
                try {
                    DiffUtil.calculateDiff(c20195413tN3.l).dispatchUpdatesTo(c20195413tN3);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.lis.ListenAwemeListAdapter$setData$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        final C20174813q3 c20174813q3 = (C20174813q3) aObjectS57S0400000_40.l1;
        if (!c20174813q3.d) {
            c20174813q3.d = true;
            final RecyclerView recyclerView = (RecyclerView) aObjectS57S0400000_40.l3;
            final C20195413tN c20195413tN2 = (C20195413tN) aObjectS57S0400000_40.l2;
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.13tJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    C20195413tN c20195413tN3 = c20195413tN2;
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(Math.max(CollectionsKt___CollectionsKt.indexOf((List<? extends C20140813kZ>) c20195413tN3.k, c20174813q3.f.Yk1()), 0), 0);
                }
            });
        }
    }

    public AObjectS57S0400000_40(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, WidgetOuterGuidePresenter widgetOuterGuidePresenter, int i) {
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
        this.l2 = booleanRef3;
        this.l3 = widgetOuterGuidePresenter;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS57S0400000_40(androidx.recyclerview.widget.RecyclerView r2, com.scwang.smartrefresh.layout.SmartRefreshLayout r3, X.C20195413tN r4, X.C20174813q3 r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            int r6 = 1 - r6
            if (r6 == 0) goto L13
            r0 = r1
            r0.l0 = r3
            r0.l1 = r5
            r0.l2 = r2
            r0.l3 = r4
        Lf:
            r0.<init>()
            return
        L13:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r5
            r0.l2 = r4
            r0.l3 = r2
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS57S0400000_40.<init>(androidx.recyclerview.widget.RecyclerView, com.scwang.smartrefresh.layout.SmartRefreshLayout, X.13tN, X.13q3, int):void");
    }
}
