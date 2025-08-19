package X;

import Y.ACListenerS80S0100000_43;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1777, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1777 extends RecyclerView.ViewHolder {
    public final TextView a;
    public final ImageView b;
    public final AnonymousClass1784 c;

    public AnonymousClass1777(View view, AnonymousClass1784 anonymousClass1784) {
        super(view);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h2o);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h2n);
        this.c = anonymousClass1784;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS80S0100000_43(this, 103));
    }
}
