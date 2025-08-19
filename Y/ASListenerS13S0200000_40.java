package Y;

import X.C20199013tx;
import X.C202450143h;
import X.InterfaceC202452143j;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class ASListenerS13S0200000_40 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (1 - this.$t != 0) {
            super.onScrollStateChanged(recyclerView, i);
        } else {
            onScrollStateChanged$0(this, recyclerView, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (this.$t != 0) {
            super.onScrolled(recyclerView, i, i2);
        } else {
            onScrolled$0(this, recyclerView, i, i2);
        }
    }

    public ASListenerS13S0200000_40(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$0(ASListenerS13S0200000_40 aSListenerS13S0200000_40, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            TimonTransmit.android_view_View_postDelayed((RecyclerView) aSListenerS13S0200000_40.l0, ((C20199013tx) aSListenerS13S0200000_40.l1).LIZ, PageSessionHandleDelay.DEFAULT);
        } else {
            TimonTransmit.android_view_View_removeCallbacks((RecyclerView) aSListenerS13S0200000_40.l0, ((C20199013tx) aSListenerS13S0200000_40.l1).LIZ);
        }
    }

    public static final void onScrolled$0(ASListenerS13S0200000_40 aSListenerS13S0200000_40, RecyclerView recyclerView, int i, int i2) {
        View viewFindViewByPosition;
        InterfaceC202452143j customOnScrollListener;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        BdpLogger.d("RecyclerViewWithIndicator", "onScrolled");
        int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) aSListenerS13S0200000_40.l0).findFirstCompletelyVisibleItemPosition();
        if (((C202450143h) aSListenerS13S0200000_40.l1).getNeedIndicator()) {
            C202450143h c202450143h = (C202450143h) aSListenerS13S0200000_40.l1;
            if (iFindFirstCompletelyVisibleItemPosition != c202450143h.i && iFindFirstCompletelyVisibleItemPosition != -1) {
                c202450143h.i = iFindFirstCompletelyVisibleItemPosition;
                c202450143h.LIZ(iFindFirstCompletelyVisibleItemPosition);
            }
        }
        if (i != 0 && (customOnScrollListener = ((C202450143h) aSListenerS13S0200000_40.l1).getCustomOnScrollListener()) != null) {
            customOnScrollListener.LIZ();
        }
        C202450143h c202450143h2 = (C202450143h) aSListenerS13S0200000_40.l1;
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) aSListenerS13S0200000_40.l0).findLastVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition < 0) {
            c202450143h2.getClass();
            return;
        }
        RecyclerView.LayoutManager layoutManager = c202450143h2.d.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(iFindLastVisibleItemPosition)) == null) {
            return;
        }
        Rect rect = new Rect();
        viewFindViewByPosition.getGlobalVisibleRect(rect);
        if (viewFindViewByPosition.getWidth() / 2 > rect.right - rect.left) {
            iFindLastVisibleItemPosition--;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visible children range [");
        sb.append(iFindFirstCompletelyVisibleItemPosition);
        sb.append(", ");
        sb.append(iFindLastVisibleItemPosition);
        sb.append(']');
        BdpLogger.d("RecyclerViewWithIndicator", StringBuilderCache.release(sb));
        if (iFindFirstCompletelyVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            InterfaceC202452143j interfaceC202452143j = c202450143h2.f;
            if (interfaceC202452143j != null) {
                interfaceC202452143j.LIZIZ(iFindFirstCompletelyVisibleItemPosition);
            }
            if (iFindFirstCompletelyVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstCompletelyVisibleItemPosition++;
            }
        }
    }
}
