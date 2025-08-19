package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19267610Jj extends AbstractC1328450kZ6 {
    public boolean B = true;
    public C1334180kiL C;
    public AnonymousClass0582 D;

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
        this.C = (C1334180kiL) viewHolderOnCreateFooterViewHolder;
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113111);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        LLLLLIL(strLJFF);
        C1334180kiL c1334180kiL = this.C;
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
        C1334180kiL c1334180kiL2 = this.C;
        if (c1334180kiL2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreViewHolder");
            return null;
        }
        return c1334180kiL2;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11af, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C19267710Jk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ?? r0;
        ScalingUtils.ScaleType scaleType;
        List<T> list = this.mItems;
        if (list != 0 && i >= 0 && i < list.size()) {
            r0 = (Aweme) this.mItems.get(i);
        } else {
            r0 = 0;
        }
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.screen.viewholder.FlsChallengeViewHolder");
        C19267710Jk c19267710Jk = (C19267710Jk) viewHolder;
        if (r0 == 0) {
            c19267710Jk.getClass();
        } else {
            c19267710Jk.a = r0;
            c19267710Jk.j2();
            if (!C21629519e6.LJJJJI(r0) && !C21629519e6.LJJJLIIL(r0)) {
                scaleType = ScalingUtils.ScaleType.CENTER_CROP;
            } else {
                scaleType = C659670PnO.LIZ;
            }
            c19267710Jk.b.getHierarchy().setActualImageScaleType(scaleType);
            c19267710Jk.g.setVisibility(8);
            c19267710Jk.h.setVisibility(8);
            C2193408bp.LIZ(c19267710Jk.i);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19267710Jk.f, new ACListenerS16S0200000_2(this, (Object) r0, 559));
    }
}
