package X;

import Y.ACListenerS57S0100000_20;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0XLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851500XLt extends RecyclerView.ViewHolder {
    public final TextView a;
    public final View b;
    public final InterfaceC851510XLu c;

    public C851500XLt(View view, InterfaceC851510XLu interfaceC851510XLu) {
        super(view);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1xs_res_0x7f0ab57f);
        this.a = textView;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divide_line);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS57S0100000_20(this, 194));
        this.c = interfaceC851510XLu;
    }
}
