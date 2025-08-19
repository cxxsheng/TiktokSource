package X;

import Y.ARunnableS357S0100000_21;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;

/* renamed from: X.0YdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC882860YdV<T> extends AbstractC1331840keZ<T> {
    public SearchResultParam B;
    public final C0YJ1 C;
    public final C884720YgV D;
    public boolean E;
    public final TransmitHandler F;

    public AbstractC882860YdV() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchBaseAdapter_<init>_handler");
        this.F = transmitHandler;
    }

    public final String getKeyword() {
        C0YJ1 c0yj1 = this.C;
        if (c0yj1 != null && c0yj1.getKeyword() != null) {
            return this.C.getKeyword().LIZ;
        }
        return "";
    }

    @Override // X.AbstractC1334170kiK
    public int LLLLIL(View view) {
        return (int) UIUtils.dip2Px(view.getContext(), 45.0f);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder instanceof C1334180kiL) {
            C1183110gmg.LIZ.LIZIZ(this.B);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public void setData(List<T> list) {
        super.setData(list);
        this.E = true;
        this.F.post(new ARunnableS357S0100000_21(this, 2));
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIIZZ(this.B).LJ();
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        super.onBindBasicViewHolder(viewHolder, i);
    }

    public AbstractC882860YdV(SearchResultParam searchResultParam, ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter, C0YWK c0ywk, int i) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchBaseAdapter_<init>_handler");
        this.F = transmitHandler;
        this.C = iSearchKeywordContract$IKeywordPresenter;
        this.B = searchResultParam;
        this.D = new C884720YgV(i, c0ywk, this);
    }
}
