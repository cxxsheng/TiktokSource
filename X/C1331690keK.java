package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0keK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1331690keK extends AbstractC1328450kZ6 {
    public final String B;
    public final InterfaceC1477705jg C;
    public final InterfaceC869940Xxl<AbstractC1331410kds> D;
    public final DetailAwemeListFragment.DetailAwemeListProvider E;
    public final RecyclerView F;
    public boolean G;
    public int H;

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.mShowFooter) {
            return getBasicItemCount() + 1;
        }
        return getBasicItemCount();
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        InterfaceC869940Xxl<AbstractC1331410kds> interfaceC869940Xxl;
        super.onViewAttachedToWindow(viewHolder);
        if (this.G && viewHolder.getItemViewType() == 0 && (interfaceC869940Xxl = this.D) != null) {
            interfaceC869940Xxl.LJFF(viewHolder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<Aweme> list) {
        if (TextUtils.equals(this.B, "challenge")) {
            this.mItems = list;
            List<Integer> listLLLZIL = LLLZIL(list);
            super.LLLLZI(list);
            ArrayList arrayList = (ArrayList) listLLLZIL;
            if (arrayList.size() > 0) {
                notifyItemRangeInserted(0, arrayList.size());
            }
            this.H += IHotSpotFeedService.CC.getHotspotLabelHelper().LIZIZ(3 - this.H, list);
            return;
        }
        super.LLLLZI(list);
    }

    public final List<Integer> LLLZIL(List<Aweme> list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i = 0;
        for (int iMax = Math.max(0, this.v - 1); iMax < size; iMax++) {
            Aweme aweme = list.get(iMax);
            aweme.setOriginalPos(iMax);
            if (aweme.getIsTop() == 1) {
                list.remove(aweme);
                list.add(i, aweme);
                i++;
                arrayList.add(Integer.valueOf(iMax));
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        Aweme aweme;
        int basicItemViewType = super.getBasicItemViewType(i);
        if (basicItemViewType == 0) {
            if (LLLLZIL()) {
                i--;
            }
            if (this.E instanceof DetailAwemeListFragment.MultiTypeDetailAwemeListProvider) {
                List<T> list = this.mItems;
                if (list != 0 && list.size() > i) {
                    aweme = (Aweme) this.mItems.get(i);
                } else {
                    aweme = null;
                }
                return ((DetailAwemeListFragment.MultiTypeDetailAwemeListProvider) this.E).getDetailAwemeViewType(i, aweme);
            }
        }
        return basicItemViewType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<Aweme> list) {
        this.v = 0;
        if (TextUtils.equals(this.B, "challenge")) {
            this.mItems = list;
            LLLZIL(list);
            super.setData(this.mItems);
        } else {
            super.setData(list);
        }
        this.H = IHotSpotFeedService.CC.getHotspotLabelHelper().LIZIZ(3, list);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (i == 0 && LLLLZIL()) {
            return;
        }
        if (LLLLZIL()) {
            i--;
        }
        ((AbstractC1331620keD) viewHolder).p2(i, (Aweme) this.mItems.get(i), this.G);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (LLLLZIL() && i == AbstractC1331840keZ.A) {
            return super.onCreateBasicViewHolder(viewGroup, i);
        }
        DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider = this.E;
        if (detailAwemeListProvider instanceof DetailAwemeListFragment.MultiTypeDetailAwemeListProvider) {
            return ((DetailAwemeListFragment.MultiTypeDetailAwemeListProvider) detailAwemeListProvider).onCreateDetailAwemeViewHolder(viewGroup, i, this.B, this.C);
        }
        return this.E.onCreateDetailAwemeViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0b00, viewGroup, false), this.B, this.C);
    }

    public C1331690keK(String str, InterfaceC1477705jg interfaceC1477705jg, InterfaceC869940Xxl<AbstractC1331410kds> interfaceC869940Xxl, DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider, RecyclerView recyclerView) {
        this.B = str;
        this.C = interfaceC1477705jg;
        this.D = interfaceC869940Xxl;
        this.E = detailAwemeListProvider;
        this.F = recyclerView;
    }
}
