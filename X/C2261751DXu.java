package X;

import Y.ACListenerS0S1200000_2;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261751DXu extends RecyclerView.ViewHolder {
    public final boolean a;
    public int b;

    public final void h2(int i) {
        FixedRatioFrameLayout fixedRatioFrameLayout;
        this.b = i;
        if (this.a && (fixedRatioFrameLayout = (FixedRatioFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.is3)) != null) {
            fixedRatioFrameLayout.setFixRadius(PostTabHolderHelper.LJI());
            PostTabHolderHelper.LJIILLIIL(fixedRatioFrameLayout);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2261751DXu(View itemView, String shootWay, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.a = z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS0S1200000_2(itemView, this, shootWay, 32));
    }
}
