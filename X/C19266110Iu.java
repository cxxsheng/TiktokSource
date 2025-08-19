package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.share.RadiusConstraintLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19266110Iu extends AbstractC1040350d4Q<InterfaceC961310b0w> {
    public RadiusConstraintLayout LJI;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        RadiusConstraintLayout radiusConstraintLayout = (RadiusConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.container);
        this.LJI = radiusConstraintLayout;
        if (radiusConstraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(radiusConstraintLayout, new ACListenerS40S0100000_2(this, 3534));
        }
        RadiusConstraintLayout radiusConstraintLayout2 = this.LJI;
        if (radiusConstraintLayout2 != null) {
            radiusConstraintLayout2.setRadius(PostTabHolderHelper.LJI());
        }
    }
}
