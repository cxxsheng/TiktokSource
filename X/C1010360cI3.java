package X;

import Y.ACListenerS24S0300000_23;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.NearbyC2LPPanel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.ui.RoundStateButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cI3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010360cI3 extends RecyclerView.ViewHolder {
    public final RoundStateButton a;
    public C1010370cI4 b;
    public final /* synthetic */ NearbyC2LPPanel c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1010360cI3(View itemView, NearbyC2LPPanel nearbyC2LPPanel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = nearbyC2LPPanel;
        this.a = (RoundStateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS24S0300000_23(itemView, this, nearbyC2LPPanel, 2));
    }
}
