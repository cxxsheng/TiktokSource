package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19272210Ld extends AbstractC1328450kZ6 {
    public final InterfaceC1276704sM B;
    public boolean C;
    public C1334180kiL D;

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
        this.D = (C1334180kiL) viewHolderOnCreateFooterViewHolder;
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113111);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        LLLLLIL(strLJFF);
        C1334180kiL c1334180kiL = this.D;
        if (c1334180kiL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreViewHolder");
            c1334180kiL = null;
        }
        View view = c1334180kiL.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        View statusView = ((DmtStatusView) view).getStatusView(1);
        Intrinsics.checkNotNull(statusView, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) statusView;
        textView.setTextColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060098));
        textView.setText(strLJFF);
        C1334180kiL c1334180kiL2 = this.D;
        if (c1334180kiL2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreViewHolder");
            return null;
        }
        return c1334180kiL2;
    }

    public C19272210Ld(InterfaceC830090Waa searchListener, C19264710Ig videoClickListener) {
        Intrinsics.checkNotNullParameter(searchListener, "searchListener");
        Intrinsics.checkNotNullParameter(videoClickListener, "videoClickListener");
        this.B = videoClickListener;
        this.C = true;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11c3, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C19272110Lc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02c7  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r9, int r10) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19272210Ld.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
