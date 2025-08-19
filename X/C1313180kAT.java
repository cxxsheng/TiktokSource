package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313180kAT extends AbstractC1334170kiK {
    public List<? extends BaseNotice> v = new ArrayList();

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.v.size();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        C205137158q generalNoticeStruct = this.v.get(i).getGeneralNoticeStruct();
        if (generalNoticeStruct != null) {
            return generalNoticeStruct.LJIIZILJ();
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        int iLJII = UiExtKt.LJII(R.color.__res_0x7f060198);
        this.b = iLJII;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNull(viewGroup);
        AppCompatTextView appCompatTextView = new AppCompatTextView(viewGroup.getContext());
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextColor(iLJII);
        appCompatTextView.setTextSize(13.0f);
        appCompatTextView.setText(R.string.__res_0x7f11226e);
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        builderNewBuilder.setEmptyView(appCompatTextView);
        dmtStatusView.setBuilder(builderNewBuilder);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateBasicViewHolder(android.view.ViewGroup r5, int r6) throws java.lang.Throwable {
        /*
            r4 = this;
            if (r6 == 0) goto L35
            r0 = 2
            if (r6 == r0) goto L13
            r0 = 4
            if (r6 == r0) goto L35
            r0 = 6
            if (r6 == r0) goto L13
            r0 = 9
            if (r6 == r0) goto L31
            r0 = 11
            if (r6 == r0) goto L31
        L13:
            r3 = 2131572379(0x7f0d369b, float:1.8770468E38)
        L16:
            r2 = 0
            if (r5 == 0) goto L2f
            android.content.Context r0 = r5.getContext()
        L1d:
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 0
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r3, r2, r0)
            com.ss.android.ugc.aweme.teen.notice.message.BasicNoticeViewHolder r0 = new com.ss.android.ugc.aweme.teen.notice.message.BasicNoticeViewHolder
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0.<init>(r1)
            return r0
        L2f:
            r0 = r2
            goto L1d
        L31:
            r3 = 2131572372(0x7f0d3694, float:1.8770453E38)
            goto L16
        L35:
            r3 = 2131572380(0x7f0d369c, float:1.877047E38)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1313180kAT.onCreateBasicViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0296  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r21, int r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1169
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1313180kAT.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
