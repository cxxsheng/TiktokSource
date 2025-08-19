package Y;

import X.C1073560dvz;
import X.C882640Yd9;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.view.c;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;

/* loaded from: classes15.dex */
public class ASListenerS0S0110000_21 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public ASListenerS0S0110000_21(C882640Yd9 c882640Yd9, int i) {
        this.$t = i;
        this.l0 = c882640Yd9;
        this.z1 = false;
    }

    public ASListenerS0S0110000_21(C1073560dvz c1073560dvz, int i) {
        this.$t = i;
        this.l0 = c1073560dvz;
    }

    public static final void onScrollStateChanged$1(ASListenerS0S0110000_21 aSListenerS0S0110000_21, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        WrapLinearLayoutManager wrapLinearLayoutManager = ((c) aSListenerS0S0110000_21.l0).e;
        if (!(wrapLinearLayoutManager instanceof LinearLayoutManager) || wrapLinearLayoutManager.findLastVisibleItemPosition() >= ((c) aSListenerS0S0110000_21.l0).e.getItemCount() - 5) {
        }
        boolean z = aSListenerS0S0110000_21.z1;
    }

    public static final void onScrollStateChanged$0(ASListenerS0S0110000_21 aSListenerS0S0110000_21, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        C882640Yd9 c882640Yd9 = (C882640Yd9) aSListenerS0S0110000_21.l0;
        c882640Yd9.LIZJ = i;
        c882640Yd9.LJII = false;
        if (i == 2 || i != 0 || c882640Yd9.LIZLLL()) {
            return;
        }
        if (((C882640Yd9) aSListenerS0S0110000_21.l0).LJI()) {
            C882640Yd9 c882640Yd92 = (C882640Yd9) aSListenerS0S0110000_21.l0;
            c882640Yd92.LJII = true;
            c882640Yd92.LJIIIIZZ();
        } else {
            C882640Yd9 c882640Yd93 = (C882640Yd9) aSListenerS0S0110000_21.l0;
            if (c882640Yd93.LJFF || c882640Yd93.LJ()) {
                ((C882640Yd9) aSListenerS0S0110000_21.l0).LJIIIZ();
            }
        }
        ((C882640Yd9) aSListenerS0S0110000_21.l0).LJI = 0;
    }

    public static final void onScrolled$1(ASListenerS0S0110000_21 aSListenerS0S0110000_21, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        aSListenerS0S0110000_21.z1 = z;
    }

    public static final void onScrolled$0(ASListenerS0S0110000_21 aSListenerS0S0110000_21, RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        C882640Yd9 c882640Yd9 = (C882640Yd9) aSListenerS0S0110000_21.l0;
        c882640Yd9.LJI = i2;
        if (c882640Yd9.LIZLLL()) {
            C882640Yd9 c882640Yd92 = (C882640Yd9) aSListenerS0S0110000_21.l0;
            if (!CollectionUtils.isEmpty(c882640Yd92.LIZIZ)) {
                for (ScrollStateObserver scrollStateObserver : c882640Yd92.LIZIZ) {
                    if (!scrollStateObserver.LJIILL()) {
                        scrollStateObserver.LJJIIJZLJL();
                    }
                }
            }
        }
        C882640Yd9 c882640Yd93 = (C882640Yd9) aSListenerS0S0110000_21.l0;
        if (c882640Yd93.LJIIL != -1) {
            if (!c882640Yd93.LIZJ()) {
                C882640Yd9 c882640Yd94 = (C882640Yd9) aSListenerS0S0110000_21.l0;
                c882640Yd94.LJIIJ(c882640Yd94.LJIIL);
            }
            ((C882640Yd9) aSListenerS0S0110000_21.l0).LJIIL = -1;
            return;
        }
        if (aSListenerS0S0110000_21.z1 && Math.abs(i2) < 100) {
            if (((C882640Yd9) aSListenerS0S0110000_21.l0).LJI()) {
                C882640Yd9 c882640Yd95 = (C882640Yd9) aSListenerS0S0110000_21.l0;
                c882640Yd95.LJII = true;
                c882640Yd95.LJIIIIZZ();
            } else {
                C882640Yd9 c882640Yd96 = (C882640Yd9) aSListenerS0S0110000_21.l0;
                if (!c882640Yd96.LJFF && !c882640Yd96.LJ()) {
                    return;
                }
                ((C882640Yd9) aSListenerS0S0110000_21.l0).LJIIIZ();
            }
        }
    }
}
