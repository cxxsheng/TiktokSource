package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectTabView;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVTab;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08Se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2161708Se extends RecyclerView.ViewHolder {
    public IMVTab a;
    public final TextView b;
    public final View c;
    public final /* synthetic */ MvSelectTabView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2161708Se(MvSelectTabView mvSelectTabView, final View rootView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.d = mvSelectTabView;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x_g_res_0x7f0a9eb0);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zti);
        TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.08Sf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rootView.getWidth(), C652210PbM.LIZ(32.0f));
                layoutParams.gravity = 17;
                View view = this.c;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS18S0200000_4(mvSelectTabView, this, 9));
    }
}
