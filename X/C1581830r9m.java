package X;

import Y.ACListenerS44S0200000_32;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0r9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1581830r9m extends RecyclerView.ViewHolder {
    public final TextView a;

    public C1581830r9m(View view, InterfaceC1581860r9p interfaceC1581860r9p) {
        super(view);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        this.a = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS44S0200000_32(this, interfaceC1581860r9p, 10));
    }
}
