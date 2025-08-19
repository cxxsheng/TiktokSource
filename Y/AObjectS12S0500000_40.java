package Y;

import X.C20293114Lu;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.PageReportPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.WidgetOuterGuidePresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.PageHeaderVM;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutWidgetGuideServiceImpl;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public class AObjectS12S0500000_40 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static final void onChanged$0(AObjectS12S0500000_40 aObjectS12S0500000_40, Object obj) {
        MotionEvent ev = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    return;
                }
            } else {
                ((Ref.BooleanRef) aObjectS12S0500000_40.l0).element = true;
                return;
            }
        }
        ((Ref.BooleanRef) aObjectS12S0500000_40.l0).element = false;
        if (!((Ref.BooleanRef) aObjectS12S0500000_40.l1).element) {
            return;
        }
        C20293114Lu c20293114Lu = (C20293114Lu) ((PageReportPresenter) aObjectS12S0500000_40.l2).h.getValue();
        c20293114Lu.getClass();
        c20293114Lu.e.removeObserver(aObjectS12S0500000_40);
        PageHeaderVM pageHeaderVM = (PageHeaderVM) ((PageReportPresenter) aObjectS12S0500000_40.l2).i.getValue();
        Observer observer = (Observer) aObjectS12S0500000_40.l3;
        pageHeaderVM.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        pageHeaderVM.a.removeObserver(observer);
        RecyclerView recyclerView = ((PageReportPresenter) aObjectS12S0500000_40.l2).k;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.removeOnScrollListener((RecyclerView.OnScrollListener) aObjectS12S0500000_40.l4);
    }

    public static final void onChanged$1(AObjectS12S0500000_40 aObjectS12S0500000_40, Object obj) {
        int action = ((MotionEvent) obj).getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return;
                    }
                } else {
                    ((Ref.BooleanRef) aObjectS12S0500000_40.l1).element = true;
                    return;
                }
            }
            ((Ref.BooleanRef) aObjectS12S0500000_40.l0).element = false;
            HangoutWidgetGuideServiceImpl hangoutWidgetGuideServiceImpl = HangoutWidgetGuideServiceImpl.a;
            if (((Ref.IntRef) aObjectS12S0500000_40.l3).element != 0) {
                z = true;
            }
            HangoutWidgetGuideServiceImpl.c = z;
            if (!((Ref.BooleanRef) aObjectS12S0500000_40.l1).element || !((Ref.BooleanRef) aObjectS12S0500000_40.l2).element) {
                return;
            }
            ((WidgetOuterGuidePresenter) aObjectS12S0500000_40.l4).LLL("head");
            return;
        }
        ((Ref.BooleanRef) aObjectS12S0500000_40.l0).element = true;
        HangoutWidgetGuideServiceImpl.c = true;
        ((Ref.BooleanRef) aObjectS12S0500000_40.l1).element = false;
        ((Ref.BooleanRef) aObjectS12S0500000_40.l2).element = false;
    }

    public AObjectS12S0500000_40(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
