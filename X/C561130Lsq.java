package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewViewHolder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lsq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561130Lsq extends BaseAdapter<Object> {
    public final Function1<Boolean, Unit> A;
    public final C561090Lsm B;
    public final Set<Long> C;
    public final Set<Long> D;
    public final String x;
    public final Function0<Unit> y;
    public final Function0<Unit> z;

    public final int LLLLZIL() {
        List<T> list = this.mItems;
        if (list != 0) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next() instanceof C557240LmZ) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (this.mItems.get(i) instanceof C557240LmZ) {
            return BuildConfig.VERSION_CODE;
        }
        return 10001;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<Object> list) {
        super.setData(list);
        C561090Lsm c561090Lsm = this.B;
        List<T> list2 = this.mItems;
        Intrinsics.checkNotNullExpressionValue(list2, "getData(...)");
        c561090Lsm.il1(list2, false);
    }

    public final void LLLLZLL(C561140Lsr c561140Lsr) {
        if (c561140Lsr == null) {
            return;
        }
        List<T> list = this.mItems;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((next instanceof C561140Lsr) && ((C561140Lsr) next).LJ == c561140Lsr.LJ) {
                if (i >= 0) {
                    this.mItems.remove(i);
                    notifyItemRemoved(i);
                    C561090Lsm c561090Lsm = this.B;
                    List<T> list2 = this.mItems;
                    Intrinsics.checkNotNullExpressionValue(list2, "getData(...)");
                    c561090Lsm.il1(list2, false);
                }
            } else {
                i++;
            }
        }
        if (this.mItems.size() == 0) {
            this.y.invoke();
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f060198);
        this.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(parent);
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        DmtTextView dmtTextView = new DmtTextView(parent.getContext());
        dmtTextView.setGravity(17);
        dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        dmtTextView.setTextSize(12.0f);
        dmtTextView.setText(R.string.__res_0x7f114558);
        builderNewBuilder.setEmptyView(dmtTextView);
        dmtStatusView.setBuilder(builderNewBuilder);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof EnterGroupReviewViewHolder) {
            EnterGroupReviewViewHolder enterGroupReviewViewHolder = (EnterGroupReviewViewHolder) holder;
            C561140Lsr c561140Lsr = enterGroupReviewViewHolder.f10730t;
            boolean z = false;
            if (c561140Lsr != null && (str5 = c561140Lsr.LJIIJ) != null && str5.length() != 0 && !c561140Lsr.LJIIIZ) {
                c561140Lsr.LJIIIZ = true;
                if (!((HashSet) this.C).contains(Long.valueOf(c561140Lsr.LJ))) {
                    ((HashSet) this.C).add(Long.valueOf(c561140Lsr.LJ));
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("from_user_id", c561140Lsr.LIZIZ);
                    c1849320y7D.LJJIFFI("to_user_id", C0FQE.LIZIZ().getUid());
                    c1849320y7D.LJJIFFI("group_id", c561140Lsr.LIZLLL);
                    C1866710yZG.LJFF("group_apply_hint_show", c1849320y7D.builder());
                }
            }
            C561140Lsr c561140Lsr2 = enterGroupReviewViewHolder.f10730t;
            if (c561140Lsr2 != null) {
                if (!((HashSet) this.D).contains(Long.valueOf(c561140Lsr2.LJ))) {
                    ((HashSet) this.D).add(Long.valueOf(c561140Lsr2.LJ));
                    if (c561140Lsr2.LJII != null && (!r0.isEmpty())) {
                        z = true;
                    }
                    String str6 = "0";
                    if (z) {
                        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                        Map<String, String> map = c561140Lsr2.LJIJI;
                        if (map == null || (str3 = map.get("with_common_label")) == null) {
                            str3 = "0";
                        }
                        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
                        c1849320y7D2.LJJIFFI("is_common_label", str3);
                        Map<String, String> map2 = c561140Lsr2.LJIJI;
                        if (map2 == null || (str4 = map2.get("with_interactive_label")) == null) {
                            str4 = "0";
                        }
                        c1849320y7D2.LJJIFFI("is_interactive_label", str4);
                        C1866710yZG.LJFF("group_apply_interaction_show", c1849320y7D2.builder());
                    }
                    if (c561140Lsr2.LJIIJJI != null) {
                        InterfaceC559030LpS interfaceC559030LpSLIZLLL2 = C1866710yZG.LIZLLL();
                        Map<String, String> map3 = c561140Lsr2.LJIJI;
                        if (map3 == null || (str = map3.get("is_ad_user")) == null) {
                            str = "0";
                        }
                        C1849320y7D c1849320y7D3 = (C1849320y7D) interfaceC559030LpSLIZLLL2;
                        c1849320y7D3.LJJIFFI("is_ad_user", str);
                        Map<String, String> map4 = c561140Lsr2.LJIJI;
                        if (map4 == null || (str2 = map4.get("is_praise_user")) == null) {
                            str2 = "0";
                        }
                        c1849320y7D3.LJJIFFI("is_praise_user", str2);
                        C1866710yZG.LJFF("group_apply_bad_user_show", c1849320y7D3.builder());
                    }
                    String str7 = this.B.a;
                    if (str7 == null) {
                        str7 = "";
                    }
                    String str8 = c561140Lsr2.LIZIZ;
                    boolean zLIZ = C1748690vUu.LIZ(c561140Lsr2.LJIILL);
                    String str9 = C1848800y6N.LIZ;
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(str7);
                    C1849320y7D c1849320y7D4 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D4.LJJIFFI("cell_type", "apply_for_group");
                    c1849320y7D4.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversationLJII));
                    c1849320y7D4.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
                    c1849320y7D4.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
                    c1849320y7D4.LJJIFFI("conversation_id", str7);
                    c1849320y7D4.LJJIFFI("to_user_id", str8);
                    if (zLIZ) {
                        str6 = ProfileManager.VERSION;
                    }
                    c1849320y7D4.LJJIFFI("is_show_group_entry_answer", str6);
                    C1866710yZG.LJFF("apply_enter_group_chat_cell_show", c1849320y7D4.builder());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 10002) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d17d0, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new ViewOnClickListenerC1243904n4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.z);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d17cf, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new EnterGroupReviewViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this, this.x);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03af  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r20, int r21) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C561130Lsq.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 1 && (holder instanceof EnterGroupReviewViewHolder)) {
            if (Intrinsics.areEqual(payloads.get(0), (Object) 0)) {
                ((EnterGroupReviewViewHolder) holder).i2();
                return;
            } else if (Intrinsics.areEqual(payloads.get(0), (Object) 1)) {
                ((EnterGroupReviewViewHolder) holder).h2();
                return;
            } else {
                super.onBindViewHolder(holder, i, payloads);
                return;
            }
        }
        super.onBindViewHolder(holder, i, payloads);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C561130Lsq(String enterFrom, Function0<Unit> showEmpty, Function0<Unit> loadAllReview, Function1<? super Boolean, Unit> clickListener, C561090Lsm enterGroupReviewViewModel) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(showEmpty, "showEmpty");
        Intrinsics.checkNotNullParameter(loadAllReview, "loadAllReview");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(enterGroupReviewViewModel, "enterGroupReviewViewModel");
        this.x = enterFrom;
        this.y = showEmpty;
        this.z = loadAllReview;
        this.A = clickListener;
        this.B = enterGroupReviewViewModel;
        this.C = new HashSet();
        this.D = new HashSet();
    }
}
