package X;

import Y.ACListenerS5S0210000_43;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.17KM, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17KM extends RecyclerView.ViewHolder {
    public final TextView a;
    public final ImageView b;

    public C17KM(View view, InterfaceC21055817Ld interfaceC21055817Ld, boolean z) {
        super(view);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_j_res_0x7f0ab77e);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.myf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS5S0210000_43(this, z, interfaceC21055817Ld, 1));
    }
}
