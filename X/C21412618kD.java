package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.18kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21412618kD extends RecyclerView.ViewHolder {
    public final TextView a;

    public C21412618kD(ViewOnClickListenerC21412218k9 viewOnClickListenerC21412218k9, View view) {
        super(view);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.soo);
        this.a = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, viewOnClickListenerC21412218k9.f);
    }
}
