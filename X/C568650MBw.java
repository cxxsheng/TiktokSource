package X;

import Y.ACListenerS14S0300000_13;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MoreIconAB;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568650MBw extends AbstractC2204171B8i {
    public View a;

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        DuxImageView duxImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        View rootView = getRootView();
        if ((rootView instanceof DuxImageView) && (duxImageView = (DuxImageView) rootView) != null) {
            View view = this.a;
            if (view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l3z)) == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = duxImageView;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS14S0300000_13(duxImageView, this, aweme, 28));
            if (MoreIconAB.LIZ()) {
                duxImageView.setImageResource(R.drawable.__res_0x7f0848ec);
                UIUtils.expandClickRegion(duxImageView, 0, UtilityKotlinExtentionsKt.getDpInt(5), UtilityKotlinExtentionsKt.getDpInt(16), UtilityKotlinExtentionsKt.getDpInt(5));
            } else {
                if (JXHomePageC2UIExp.LIZ()) {
                    duxImageView.setImageResource(R.drawable.__res_0x7f0848da);
                } else {
                    duxImageView.setImageResource(R.drawable.__res_0x7f0848d9);
                }
                UIUtils.expandClickRegion(duxImageView, UtilityKotlinExtentionsKt.getDpInt(7), UtilityKotlinExtentionsKt.getDpInt(5), UtilityKotlinExtentionsKt.getDpInt(9), UtilityKotlinExtentionsKt.getDpInt(5));
            }
            C1BG0.LIZIZ(duxImageView);
        }
    }
}
