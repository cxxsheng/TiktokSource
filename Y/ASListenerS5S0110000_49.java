package Y;

import X.C1EMY;
import X.C1EMZ;
import X.C2284061ELp;
import X.C2284171EMa;
import X.C2288981Ebt;
import X.C286220B3p;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.bytedance.android.livesdk.feed.widget.LiveFeedFloatTabView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ASListenerS5S0110000_49 extends RecyclerView.OnScrollListener {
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
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$5(this, recyclerView, i);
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
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS5S0110000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && aSListenerS5S0110000_49.z1) {
            aSListenerS5S0110000_49.z1 = false;
            ((SnapHelper) aSListenerS5S0110000_49.l0).snapToTargetExistingView();
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && aSListenerS5S0110000_49.z1) {
            aSListenerS5S0110000_49.z1 = false;
            ((com.bytedance.android.livesdk.widget.pager.SnapHelper) aSListenerS5S0110000_49.l0).snapToTargetExistingView();
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            aSListenerS5S0110000_49.z1 = true;
        } else {
            if (i != 0 || !aSListenerS5S0110000_49.z1) {
                return;
            }
            aSListenerS5S0110000_49.z1 = false;
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i) {
        C1EMZ c1emz = (C1EMZ) aSListenerS5S0110000_49.l0;
        if (c1emz.I != null && i == 0) {
            if (c1emz.E.findFirstVisibleItemPosition() <= ((C1EMZ) aSListenerS5S0110000_49.l0).I.intValue()) {
                LiveFeedFloatTabView liveFeedFloatTabView = ((C1EMZ) aSListenerS5S0110000_49.l0).z;
                if (liveFeedFloatTabView.j) {
                    liveFeedFloatTabView.LIZLLL();
                    aSListenerS5S0110000_49.z1 = false;
                    return;
                }
            }
            aSListenerS5S0110000_49.z1 = true;
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i) {
        C1EMY c1emy = (C1EMY) aSListenerS5S0110000_49.l0;
        if (c1emy.H != null && i == 0) {
            if (C2284061ELp.LIZIZ(c1emy.E) <= ((C1EMY) aSListenerS5S0110000_49.l0).H.intValue()) {
                LiveFeedFloatTabView liveFeedFloatTabView = ((C1EMY) aSListenerS5S0110000_49.l0).z;
                if (liveFeedFloatTabView.j) {
                    liveFeedFloatTabView.LIZLLL();
                    aSListenerS5S0110000_49.z1 = false;
                    return;
                }
            }
            aSListenerS5S0110000_49.z1 = true;
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i) {
        C2284171EMa c2284171EMa = (C2284171EMa) aSListenerS5S0110000_49.l0;
        if (c2284171EMa.f4791J != null && i == 0) {
            if (c2284171EMa.I.findFirstVisibleItemPosition() <= ((C2284171EMa) aSListenerS5S0110000_49.l0).f4791J.intValue()) {
                LiveFeedFloatTabView liveFeedFloatTabView = ((C2284171EMa) aSListenerS5S0110000_49.l0).z;
                if (liveFeedFloatTabView.j) {
                    liveFeedFloatTabView.LIZLLL();
                    aSListenerS5S0110000_49.z1 = false;
                    return;
                }
            }
            aSListenerS5S0110000_49.z1 = true;
        }
    }

    public static final void onScrolled$0(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i, int i2) {
        if (i != 0 || i2 != 0) {
            aSListenerS5S0110000_49.z1 = true;
        }
    }

    public static final void onScrolled$3(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i, int i2) {
        if (i != 0 || i2 != 0) {
            aSListenerS5S0110000_49.z1 = true;
        }
    }

    public static final void onScrolled$1(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        if (((C1EMZ) aSListenerS5S0110000_49.l0).L) {
            RxBus.LIZJ().LIZ(new C286220B3p(0L));
            ((C1EMZ) aSListenerS5S0110000_49.l0).L = false;
        }
        if (!aSListenerS5S0110000_49.z1) {
        }
    }

    public static final void onScrolled$4(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C2288981Ebt c2288981Ebt = (C2288981Ebt) aSListenerS5S0110000_49.l0;
        c2288981Ebt.LJII += i;
        c2288981Ebt.LJIIIIZZ += i2;
        if (aSListenerS5S0110000_49.z1) {
            c2288981Ebt.LJFF += i;
            c2288981Ebt.LJI += i2;
        }
    }

    public static final void onScrolled$5(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i, int i2) {
        Integer num;
        super.onScrolled(recyclerView, i, i2);
        if (!aSListenerS5S0110000_49.z1 || (num = ((C2284171EMa) aSListenerS5S0110000_49.l0).f4791J) == null) {
            return;
        }
        if (i2 < 0) {
            if (num.intValue() >= 0) {
                int iFindFirstVisibleItemPosition = ((C2284171EMa) aSListenerS5S0110000_49.l0).I.findFirstVisibleItemPosition();
                if (iFindFirstVisibleItemPosition > ((C2284171EMa) aSListenerS5S0110000_49.l0).f4791J.intValue()) {
                    if (i2 < -5) {
                        ((C2284171EMa) aSListenerS5S0110000_49.l0).z.LJ();
                        return;
                    }
                    return;
                } else {
                    if (iFindFirstVisibleItemPosition >= ((C2284171EMa) aSListenerS5S0110000_49.l0).f4791J.intValue()) {
                        return;
                    }
                    ((C2284171EMa) aSListenerS5S0110000_49.l0).z.LIZLLL();
                    return;
                }
            }
            return;
        }
        if (i2 <= 5 || ((C2284171EMa) aSListenerS5S0110000_49.l0).f4791J.intValue() < 0) {
            return;
        }
        ((C2284171EMa) aSListenerS5S0110000_49.l0).z.LIZJ();
    }

    public static final void onScrolled$2(ASListenerS5S0110000_49 aSListenerS5S0110000_49, RecyclerView recyclerView, int i, int i2) {
        Integer num;
        super.onScrolled(recyclerView, i, i2);
        if (((C1EMY) aSListenerS5S0110000_49.l0).I) {
            RxBus.LIZJ().LIZ(new C286220B3p(0L));
            ((C1EMY) aSListenerS5S0110000_49.l0).I = false;
        }
        if (!aSListenerS5S0110000_49.z1 || (num = ((C1EMY) aSListenerS5S0110000_49.l0).H) == null) {
            return;
        }
        if (i2 < 0) {
            if (num.intValue() >= 0) {
                int iLIZIZ = C2284061ELp.LIZIZ(((C1EMY) aSListenerS5S0110000_49.l0).E);
                if (iLIZIZ > ((C1EMY) aSListenerS5S0110000_49.l0).H.intValue()) {
                    if (i2 < -5) {
                        ((C1EMY) aSListenerS5S0110000_49.l0).z.LJ();
                        return;
                    }
                    return;
                } else {
                    if (iLIZIZ >= ((C1EMY) aSListenerS5S0110000_49.l0).H.intValue()) {
                        return;
                    }
                    ((C1EMY) aSListenerS5S0110000_49.l0).z.LIZLLL();
                    return;
                }
            }
            return;
        }
        if (i2 <= 5 || ((C1EMY) aSListenerS5S0110000_49.l0).H.intValue() < 0) {
            return;
        }
        ((C1EMY) aSListenerS5S0110000_49.l0).z.LIZJ();
    }
}
