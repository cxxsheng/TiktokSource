package X;

import Y.ACListenerS79S0100000_42;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;

/* renamed from: X.16HM, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16HM extends RecyclerView.ViewHolder {
    public final TextView a;
    public final /* synthetic */ C16HI b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16HM(C16HI c16hi, DmtStatusView dmtStatusView, TextView textView) {
        super(dmtStatusView);
        this.b = c16hi;
        this.a = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS79S0100000_42(this, 95));
    }
}
