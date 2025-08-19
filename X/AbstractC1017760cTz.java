package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.ui.WrapNearbyStaggeredGridLayoutManager;
import org.json.JSONException;

/* renamed from: X.0cTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1017760cTz extends AbstractC1017750cTy {
    @Override // X.AbstractC1017770cU0
    public final boolean LLII() {
        return true;
    }

    @Override // X.AbstractC1017750cTy, X.AbstractC1017770cU0
    public RecyclerView.ItemDecoration LLIFFJFJJ() {
        return new C290930BLs();
    }

    @Override // X.AbstractC1017750cTy, X.AbstractC1017770cU0
    public final RecyclerView.LayoutManager getLayoutManager() {
        WrapNearbyStaggeredGridLayoutManager wrapNearbyStaggeredGridLayoutManager = new WrapNearbyStaggeredGridLayoutManager();
        wrapNearbyStaggeredGridLayoutManager.setGapStrategy(0);
        return wrapNearbyStaggeredGridLayoutManager;
    }

    @Override // X.AbstractC1017750cTy, X.InterfaceC869940Xxl
    public /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) throws JSONException {
        LJFF((AbstractC874350YBq) viewHolder);
    }

    public AbstractC1017760cTz(InterfaceC1477705jg interfaceC1477705jg, InterfaceC1017920cUF interfaceC1017920cUF) {
        super(interfaceC1477705jg, interfaceC1017920cUF);
    }

    @Override // X.AbstractC1017750cTy, X.AbstractC1017770cU0, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1970207gv
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewLIZ;
        Context context = getContext();
        if (context instanceof C0QLV) {
            InterfaceC1017790cU2 inflater = ((C0QLV) context).getInflater();
            if (inflater == null || !inflater.hasView(R.layout.nearby_fragment_timeline) || (viewLIZ = inflater.LIZ(R.layout.nearby_fragment_timeline)) == null) {
                CrashlyticsWrapper.log("onCreateView use asyncInflater is null, try use AndInflater");
                View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.nearby_fragment_timeline, null, false, -1);
                if (viewLIZIZ != null) {
                    return viewLIZIZ;
                }
            } else {
                return viewLIZ;
            }
        }
        CrashlyticsWrapper.log("onCreateView view is null, try use default");
        return C2234501CQz.LIZIZ(context, R.layout.nearby_fragment_timeline, null, false, -1);
    }
}
