package Y;

import X.C2001707m0;
import X.InterfaceC831630Wd4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AObserverS212S0300000_4 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void onChanged$0(AObserverS212S0300000_4 aObserverS212S0300000_4, Object obj) {
        ((BaseListFragmentPanel) aObserverS212S0300000_4.l0).lambda$addInterceptListener$8((Fragment) aObserverS212S0300000_4.l1, (C2001707m0) aObserverS212S0300000_4.l2, (Pair) obj);
    }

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

    public static final void onChanged$1(AObserverS212S0300000_4 aObserverS212S0300000_4, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC831630Wd4 interfaceC831630Wd4 = (InterfaceC831630Wd4) aObserverS212S0300000_4.l0;
        Aweme aweme = ((LandscapeFeedItem) aObserverS212S0300000_4.l1).getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        ((ODanmakuEntrancePresenter2) aObserverS212S0300000_4.l2).LLLILZ(interfaceC831630Wd4.LJFF(aid));
    }

    public AObserverS212S0300000_4(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
