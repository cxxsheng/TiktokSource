package X;

import Y.ACListenerS37S0200000_24;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0deG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062570deG extends RecyclerView.ViewHolder {
    public final InterfaceC1059790dZm a;
    public final DuxTextView b;
    public final DoubleColorBallAnimationView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1062570deG(View view, InterfaceC1059790dZm adapter) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1zp_res_0x7f0ab5cc);
        this.b = duxTextView;
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4o__res_0x7f0ac70d);
        this.c = doubleColorBallAnimationView;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(this, view, 58));
            duxTextView.setVisibility(0);
        }
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(8);
        }
    }
}
