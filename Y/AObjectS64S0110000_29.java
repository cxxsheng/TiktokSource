package Y;

import X.C1401250mSW;
import X.C1401310mSc;
import X.C21629519e6;
import X.InterfaceC1400690mRc;
import X.InterfaceC1400720mRf;
import X.InterfaceC1400810mRo;
import com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.component.MomentFeedVideoComponent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes24.dex */
public class AObjectS64S0110000_29 implements Observer {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public AObjectS64S0110000_29(MomentFeedVideoComponent momentFeedVideoComponent, int i) {
        this.$t = i;
        this.l0 = momentFeedVideoComponent;
    }

    public AObjectS64S0110000_29(MomentListFragment momentListFragment, int i) {
        this.$t = i;
        this.l0 = momentListFragment;
        this.z1 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static final void onChanged$0(AObjectS64S0110000_29 aObjectS64S0110000_29, Object obj) {
        ?? EmptyList;
        List list = (List) obj;
        if (aObjectS64S0110000_29.z1) {
            aObjectS64S0110000_29.z1 = false;
            return;
        }
        if (list != null) {
            EmptyList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 != null && !(obj2 instanceof C1401310mSc)) {
                    EmptyList.add(obj2);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ((MomentListFragment) aObjectS64S0110000_29.l0).uV().setData(C1401250mSW.LIZIZ((MomentListFragment) aObjectS64S0110000_29.l0, EmptyList));
    }

    public static final void onChanged$2(AObjectS64S0110000_29 aObjectS64S0110000_29, Object obj) {
        InterfaceC1400690mRc interfaceC1400690mRcLJJZ = ((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).LJJZ();
        if (interfaceC1400690mRcLJJZ != null && (interfaceC1400690mRcLJJZ instanceof InterfaceC1400720mRf) && !(((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).LJJZ() instanceof InterfaceC1400810mRo)) {
            if (obj != MomentPageFloorFloorType.FEED) {
                ((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).a.feedPlayerContext().LJJIJIL(((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).getCurrentAweme(), true);
                aObjectS64S0110000_29.z1 = true;
            } else {
                if (!aObjectS64S0110000_29.z1) {
                    return;
                }
                ((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).a.feedPlayerContext().LJJIL(((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).getCurrentAweme());
                aObjectS64S0110000_29.z1 = false;
            }
        }
    }

    public static final void onChanged$1(AObjectS64S0110000_29 aObjectS64S0110000_29, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            InterfaceC1400690mRc interfaceC1400690mRcLJJZ = ((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).LJJZ();
            if (interfaceC1400690mRcLJJZ != null && (interfaceC1400690mRcLJJZ instanceof InterfaceC1400720mRf) && !(((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).LJJZ() instanceof InterfaceC1400810mRo)) {
                if (bool.booleanValue() && !C21629519e6.LJIJJ(((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).getCurrentAweme())) {
                    ((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).a.feedPlayerContext().LJJIJIL(((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).getCurrentAweme(), true);
                    aObjectS64S0110000_29.z1 = true;
                } else {
                    if (!aObjectS64S0110000_29.z1 || !((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).a.feedPlayerContext().LJIJI(((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).getCurrentAweme())) {
                        return;
                    }
                    ((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).a.feedPlayerContext().LJJIL(((MomentFeedVideoComponent) aObjectS64S0110000_29.l0).getCurrentAweme());
                    aObjectS64S0110000_29.z1 = false;
                }
            }
        }
    }
}
