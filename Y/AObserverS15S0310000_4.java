package Y;

import X.C2339108zK;
import X.C2339208zL;
import X.InterfaceC831630Wd4;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AObserverS15S0310000_4 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static final void onChanged$0(AObserverS15S0310000_4 aObserverS15S0310000_4, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC831630Wd4 interfaceC831630Wd4 = (InterfaceC831630Wd4) aObserverS15S0310000_4.l0;
        Aweme aweme = ((LandscapeFeedItem) ((QModel) aObserverS15S0310000_4.l1)).getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (interfaceC831630Wd4.LJFF(aid) && aObserverS15S0310000_4.z3) {
            ((C2339108zK) aObserverS15S0310000_4.l2).getQuery().visible();
        } else {
            ((C2339108zK) aObserverS15S0310000_4.l2).getQuery().gone();
        }
    }

    public static final void onChanged$1(AObserverS15S0310000_4 aObserverS15S0310000_4, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC831630Wd4 interfaceC831630Wd4 = (InterfaceC831630Wd4) aObserverS15S0310000_4.l0;
        Aweme aweme = ((LandscapeFeedItem) ((QModel) aObserverS15S0310000_4.l1)).getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (interfaceC831630Wd4.LJFF(aid) && aObserverS15S0310000_4.z3) {
            ((C2339208zL) aObserverS15S0310000_4.l2).getQuery().visible();
        } else {
            ((C2339208zL) aObserverS15S0310000_4.l2).getQuery().gone();
        }
    }

    public AObserverS15S0310000_4(Object obj, Object obj2, boolean z, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z3 = z;
        this.l2 = obj3;
    }
}
