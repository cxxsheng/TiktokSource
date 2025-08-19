package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04n2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1243704n2 extends RecyclerView.ViewHolder {
    public final DuxTextView a;
    public final DmtStatusView b;

    public final void h2(boolean z) {
        if (z) {
            DuxTextView duxTextView = this.a;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            DmtStatusView dmtStatusView = this.b;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
                return;
            }
            return;
        }
        DuxTextView duxTextView2 = this.a;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.b;
        if (dmtStatusView2 == null) {
            return;
        }
        dmtStatusView2.reset();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1243704n2(View itemView, Function0<Unit> function0) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_i_res_0x7f0a6584);
        this.b = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uje);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(this, function0, 1275));
    }
}
