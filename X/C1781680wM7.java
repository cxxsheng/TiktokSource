package X;

import Y.ACListenerS72S0100000_35;
import android.view.View;
import android.widget.AbsListView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0wM7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1781680wM7 extends RecyclerView.ViewHolder {
    public final TextView a;
    public final /* synthetic */ C1782170wMu b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1781680wM7(C1782170wMu c1782170wMu, View view) {
        super(view);
        this.b = c1782170wMu;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new AbsListView.LayoutParams(-1, c1782170wMu.getItemWidth()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS72S0100000_35(this, 40));
    }
}
