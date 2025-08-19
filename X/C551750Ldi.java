package X;

import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.i18n.NumberFormatWithSpace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ldi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551750Ldi extends AbstractC550300LbN {
    public FeedParam q;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.k = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.vu__res_0x7f0a8f23), new ACListenerS42S0100000_4(this, 247));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.gnb), new ACListenerS42S0100000_4(this, 248));
    }

    @Override // X.AbstractC550510Lbi
    public final void LJI(VideoItemParams videoItemParams) {
        FeedParam feedParamLJJ;
        super.LJI(videoItemParams);
        String string = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        this.q = feedParamLJJ;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.vu__res_0x7f0a8f23);
        if (textView != null) {
            Aweme aweme = this.a;
            if (aweme != null) {
                string = LJIILJJIL().getContext().getString(R.string.__res_0x7f1123ea, NumberFormatWithSpace.getDisplayCount2(aweme.getDuetCount()));
            }
            textView.setText(string);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C551750Ldi(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
    }
}
