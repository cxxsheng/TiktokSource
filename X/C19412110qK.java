package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.CardEntryEditWrapModel;
import com.ss.android.ugc.aweme.profile.ui.CardEntryEditActivity;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.10qK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19412110qK extends RecyclerView.Adapter<AbstractC19411910qI> implements C0BR6 {
    public List<Integer> a;
    public List<CardEntryEditWrapModel> b;
    public List<CardEntryEditWrapModel> c;
    public List<CardEntry> d;
    public int e;
    public int f;
    public CardEntryEditWrapModel g;
    public CardEntryEditWrapModel h;
    public InterfaceC19414310qg i;
    public InterfaceC19416510r2 j;
    public int k;
    public final CardEntryManager l;

    /* renamed from: m, reason: collision with root package name */
    public List<CardEntry> f3960m;
    public List<CardEntry> n;
    public CardEntryEditActivity o;
    public final C19409210pr p = new C19409210pr("personal_used_functions_all_page");

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<CardEntryEditWrapModel> list = this.b;
        if (list == null) {
            return 0;
        }
        return ((ArrayList) list).size();
    }

    public final List<CardEntry> LLLLJI() {
        ArrayList arrayList = new ArrayList();
        for (int i = this.e + 1; i < this.f; i++) {
            CardEntry cardEntryLIZ = this.b.get(i).LIZ();
            if (this.b.get(i).LJ() == 1 && cardEntryLIZ != null) {
                arrayList.add(cardEntryLIZ);
            }
        }
        return arrayList;
    }

    public final boolean LLLLIL() {
        if (((ArrayList) this.b).size() != ((ArrayList) this.c).size()) {
            return true;
        }
        for (int i = 0; i < ((ArrayList) this.b).size(); i++) {
            if (((CardEntryEditWrapModel) ((ArrayList) this.b).get(i)).LJ() != ((CardEntryEditWrapModel) ((ArrayList) this.c).get(i)).LJ() || ((CardEntryEditWrapModel) ((ArrayList) this.b).get(i)).LIZ() != ((CardEntryEditWrapModel) ((ArrayList) this.c).get(i)).LIZ()) {
                return true;
            }
        }
        return false;
    }

    public C19412110qK(CardEntryManager cardEntryManager) {
        this.l = cardEntryManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((CardEntryEditWrapModel) ((ArrayList) this.b).get(i)).LJ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.10qa
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.getItemViewType(i) != 4 && this.LIZ.getItemViewType(i) != 3) {
                        return 1;
                    }
                    return 2;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((AbstractC19411910qI) viewHolder).h2((CardEntryEditWrapModel) ((ArrayList) this.b).get(i));
    }

    @Override // X.C0BR6
    public final void LJIJI(int i, int i2) {
        final ArrayList arrayList = new ArrayList(this.b);
        ((ArrayList) this.b).add(i2, ((ArrayList) this.b).remove(i));
        InterfaceC19416510r2 interfaceC19416510r2 = this.j;
        if (interfaceC19416510r2 != null) {
            interfaceC19416510r2.k0(LLLLIL());
        }
        this.k = 1;
        DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.10qW
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return arrayList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                List<CardEntryEditWrapModel> list = this.b.b;
                if (list == null) {
                    return 0;
                }
                return ((ArrayList) list).size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i3, int i4) {
                if (this.b.b == null || arrayList.get(i3) != ((ArrayList) this.b.b).get(i4)) {
                    return false;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i3, int i4) {
                if (this.b.b == null || arrayList.get(i3) != ((ArrayList) this.b.b).get(i4)) {
                    return false;
                }
                return true;
            }
        }).dispatchUpdatesTo(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        switch (i) {
            case 1:
            case 2:
            case 5:
            case 6:
                FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
                return new C19410310q2(frameLayout, this.l, this.i, new C19413810qb(this));
            case 3:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b04, viewGroup, false);
                return new AbstractC19411910qI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.10qT
                    public final DmtTextView a;

                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j1w);
                    }

                    @Override // X.AbstractC19411910qI
                    public final void h2(CardEntryEditWrapModel cardEntryEditWrapModel) {
                        this.a.setText(cardEntryEditWrapModel.LIZIZ());
                        if (cardEntryEditWrapModel.LJFF()) {
                            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0601c0));
                        }
                    }
                };
            case 4:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b02, viewGroup, false);
                return new AbstractC19411910qI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.10qT
                    public final DmtTextView a;

                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.j1w);
                    }

                    @Override // X.AbstractC19411910qI
                    public final void h2(CardEntryEditWrapModel cardEntryEditWrapModel) {
                        this.a.setText(cardEntryEditWrapModel.LIZIZ());
                        if (cardEntryEditWrapModel.LJFF()) {
                            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0601c0));
                        }
                    }
                };
            default:
                CrashlyticsWrapper.log("CardEntryEditListAdapter", "type do not match any holder, void type holder has been returned.");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b04, viewGroup, false);
                return new AbstractC19411910qI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.10qT
                    public final DmtTextView a;

                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.j1w);
                    }

                    @Override // X.AbstractC19411910qI
                    public final void h2(CardEntryEditWrapModel cardEntryEditWrapModel) {
                        this.a.setText(cardEntryEditWrapModel.LIZIZ());
                        if (cardEntryEditWrapModel.LJFF()) {
                            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0601c0));
                        }
                    }
                };
        }
    }
}
