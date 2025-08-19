package X;

import Y.ACListenerS42S0300000_46;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.RoundStateButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AU7, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AU7 extends RecyclerView.ViewHolder {
    public final RoundStateButton a;
    public C1AU8 b;
    public final /* synthetic */ ActionPanel c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1AU7(ActionPanel actionPanel, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = actionPanel;
        this.a = (RoundStateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS42S0300000_46(itemView, this, actionPanel, 5));
    }
}
