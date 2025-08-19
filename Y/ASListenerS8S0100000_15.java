package Y;

import X.C0Q9F;
import X.C655690Pgy;
import X.C656710Pic;
import X.C656720Pid;
import X.C656890Piu;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ASListenerS8S0100000_15 extends RecyclerView.OnScrollListener {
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
                onScrollStateChanged$3(this, recyclerView, i);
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
            case 2:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 3:
                onScrolled$1(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS8S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS8S0100000_15 aSListenerS8S0100000_15, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((CommonSongListView) aSListenerS8S0100000_15.l0).LJJ(recyclerView);
    }

    public static final void onScrollStateChanged$1(ASListenerS8S0100000_15 aSListenerS8S0100000_15, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((C0Q9F) aSListenerS8S0100000_15.l0).LJFF.LIZIZ(Boolean.FALSE);
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS8S0100000_15 aSListenerS8S0100000_15, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 && i != 1 && i != 2) {
            return;
        }
        ((C655690Pgy) aSListenerS8S0100000_15.l0).LIZ(true);
    }

    public static final void onScrollStateChanged$2(ASListenerS8S0100000_15 aSListenerS8S0100000_15, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C656710Pic) aSListenerS8S0100000_15.l0).LJIILIIL = Integer.valueOf(i);
        if (i == 0) {
            C656710Pic c656710Pic = (C656710Pic) aSListenerS8S0100000_15.l0;
            if (c656710Pic.LJFF) {
                c656710Pic.LIZ(false);
                C656710Pic c656710Pic2 = (C656710Pic) aSListenerS8S0100000_15.l0;
                C656720Pid c656720Pid = c656710Pic2.LJIILJJIL;
                if (c656720Pid.a) {
                    C656890Piu v = c656710Pic2.LIZ;
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (!c656720Pid.a) {
                        c656720Pid.a = true;
                        v.addOnScrollListener(c656720Pid);
                    }
                }
            }
        }
    }

    public static final void onScrolled$0(ASListenerS8S0100000_15 aSListenerS8S0100000_15, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$1(ASListenerS8S0100000_15 aSListenerS8S0100000_15, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C655690Pgy) aSListenerS8S0100000_15.l0).LIZ(true);
    }
}
