package Y;

import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesource.broadcast.preview.widget.focus.CardScrollerView;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public class ASListenerS0S0300000_6 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onScrollStateChanged$0(ASListenerS0S0300000_6 aSListenerS0S0300000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((Ref.IntRef) aSListenerS0S0300000_6.l2).element = i;
    }

    public static final void onScrollStateChanged$1(ASListenerS0S0300000_6 aSListenerS0S0300000_6, RecyclerView recyclerView, int i) {
        View viewFindSnapView;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (viewFindSnapView = ((LinearSnapHelper) aSListenerS0S0300000_6.l1).findSnapView(recyclerView.getLayoutManager())) != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager);
            int position = layoutManager.getPosition(viewFindSnapView);
            CardScrollerView cardScrollerView = (CardScrollerView) aSListenerS0S0300000_6.l0;
            if (position != cardScrollerView.b) {
                cardScrollerView.b = position;
                ((Function1) aSListenerS0S0300000_6.l2).invoke(Integer.valueOf(position));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS0S0300000_6(Object obj, CardScrollerView cardScrollerView, LinearSnapHelper linearSnapHelper, Function1<? super Integer, Unit> function1) {
        this.$t = function1;
        this.l0 = obj;
        this.l1 = cardScrollerView;
        this.l2 = linearSnapHelper;
    }

    public static final void onScrolled$0(ASListenerS0S0300000_6 aSListenerS0S0300000_6, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        QmiHandler.removeCallbacks2((Handler) aSListenerS0S0300000_6.l0, (Runnable) aSListenerS0S0300000_6.l1);
        if (((Ref.IntRef) aSListenerS0S0300000_6.l2).element == 2) {
            ((Handler) aSListenerS0S0300000_6.l0).postDelayed((Runnable) aSListenerS0S0300000_6.l1, 50L);
        }
    }

    public static final void onScrolled$1(ASListenerS0S0300000_6 aSListenerS0S0300000_6, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        CardScrollerView cardScrollerView = (CardScrollerView) aSListenerS0S0300000_6.l0;
        float width = cardScrollerView.getWidth() / 2.0f;
        int childCount = cardScrollerView.a.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = cardScrollerView.a.getChildAt(i3);
            float fAbs = 1.0f - ((Math.abs(width - ((childAt.getLeft() + childAt.getRight()) / 2.0f)) / width) * 0.2f);
            childAt.setScaleX(fAbs);
            childAt.setScaleY(fAbs);
        }
    }
}
