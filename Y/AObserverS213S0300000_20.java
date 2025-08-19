package Y;

import X.AbstractC21647719h2;
import X.AbstractC850240XGx;
import X.C21626919dg;
import X.C850470XHu;
import X.C850510XHy;
import X.C858740Xfh;
import android.app.Activity;
import androidx.lifecycle.Observer;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public class AObserverS213S0300000_20 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onChanged$1(AObserverS213S0300000_20 aObserverS213S0300000_20, Object obj) {
        int i;
        EzListAdapter<C850470XHu, ?> ezListAdapter;
        C850510XHy it = (C850510XHy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.LIZ, ((AlbumQModel) aObserverS213S0300000_20.l0).b) && (i = ((AbstractC850240XGx) aObserverS213S0300000_20.l1).h) >= 0 && (ezListAdapter = ((BaseEzListPresenter) aObserverS213S0300000_20.l2).c) != null) {
            ezListAdapter.notifyItemChanged(i, "payload");
        }
    }

    public static final void onChanged$0(AObserverS213S0300000_20 aObserverS213S0300000_20, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObserverS213S0300000_20.l0;
        if (booleanRef.element) {
            booleanRef.element = false;
            return;
        }
        String pagerNameByIndex = ((AbstractC21647719h2) aObserverS213S0300000_20.l1).getPagerNameByIndex(iIntValue);
        if (Intrinsics.areEqual(pagerNameByIndex, "page_feed")) {
            DialogMonitorOccasionManager dialogMonitorOccasionManager = DialogMonitorOccasionManager.LIZ;
            Activity activity = (Activity) aObserverS213S0300000_20.l2;
            dialogMonitorOccasionManager.getClass();
            DialogMonitorOccasionManager.LIZJ(activity);
            return;
        }
        if (!Intrinsics.areEqual(pagerNameByIndex, "page_profile")) {
            return;
        }
        DialogMonitorOccasionManager.LIZ.getClass();
        DialogMonitorOccasionManager.LIZLLL("others_homepage");
    }

    public static final void onChanged$2(AObserverS213S0300000_20 aObserverS213S0300000_20, Object obj) {
        List value = (List) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        ((C21626919dg) aObserverS213S0300000_20.l0).q.removeObserver(aObserverS213S0300000_20);
        if ((value instanceof Collection) && value.isEmpty()) {
            return;
        }
        Iterator it = value.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((C858740Xfh) it.next()).LIZIZ, "page_setting")) {
                ((AbstractC21647719h2) aObserverS213S0300000_20.l1).Hl1((TabRouteConfig) aObserverS213S0300000_20.l2, "page_setting", false);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObserverS213S0300000_20(Object obj, AlbumQModel albumQModel, AbstractC850240XGx<?, ?> abstractC850240XGx, BaseEzListPresenter baseEzListPresenter) {
        this.$t = baseEzListPresenter;
        this.l0 = obj;
        this.l1 = albumQModel;
        this.l2 = abstractC850240XGx;
    }
}
