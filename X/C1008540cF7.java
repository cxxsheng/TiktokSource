package X;

import Y.ACListenerS60S0100000_23;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0cF7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008540cF7 extends RecyclerView.ViewHolder {
    public final TextView a;
    public final InterfaceC851510XLu b;

    public C1008540cF7(View view, InterfaceC851510XLu interfaceC851510XLu) {
        super(view);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1xs_res_0x7f0ab57f);
        this.a = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS60S0100000_23(this, 7));
        this.b = interfaceC851510XLu;
    }
}
