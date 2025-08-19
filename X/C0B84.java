package X;

import Y.ACListenerS43S0100000_6;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B84, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B84 extends RecyclerView.ViewHolder {
    public final C0B85 a;
    public final DmtTextView b;
    public C1DMK c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B84(View itemView, C2258841DMp c2258841DMp) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c2258841DMp;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3ch_res_0x7f0abebd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = dmtTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS43S0100000_6(this, 532));
    }
}
