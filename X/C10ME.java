package X;

import Y.ACListenerS43S0100000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ME, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ME extends RecyclerView.ViewHolder {
    public final DmtStatusView a;
    public InterfaceC1334200kiN b;
    public final int c;

    public final void onViewAttachedToWindow() {
        if (this.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10ME(ViewGroup parent, DmtStatusView statusView) {
        super(statusView);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        this.a = statusView;
        this.c = ResUtilKt.getColor(R.color.TextPrimary);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(statusView, new RecyclerView.LayoutParams(-1, (int) UIUtils.dip2Px(parent.getContext(), 46.0f)));
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        if (textView != null) {
            textView.setGravity(17);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewInflate2;
        textView2.setText(R.string.load_status_click_retry);
        textView2.setGravity(17);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(parent.getContext());
        builderCreateDefaultBuilder.setEmptyView(textView);
        builderCreateDefaultBuilder.setErrorView(textView2);
        statusView.setBuilder(builderCreateDefaultBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(this, 651));
        statusView.setStartAnimationAfterAttach(true);
    }
}
