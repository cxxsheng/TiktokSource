package X;

import Y.ACListenerS9S0400000_13;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MoreIconAB;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568640MBv implements InterfaceC1687220ttl {
    public final View a;
    public final QUIManager b;
    public final C0M4N c;
    public int d;

    @Override // X.InterfaceC1687220ttl
    public final void unBind() {
    }

    @Override // X.InterfaceC1687220ttl
    public final void LIZ(C2Model c2Model) {
        MLChannelPlayableCardModel mLChannelPlayableCardModel;
        Aweme aweme;
        Fragment fragment;
        if (!(c2Model instanceof MLChannelPlayableCardModel) || (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) c2Model) == null || (aweme = mLChannelPlayableCardModel.a) == null || (fragment = this.b.getFragment()) == null) {
            return;
        }
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.rje);
        if (aweme.lvideoBrief != null) {
            Intrinsics.checkNotNull(duxImageView);
            ViewExtensionsKt.makeGone(duxImageView);
            return;
        }
        if (C1699130uCy.LJ(aweme) && CompilationDistributionStyleExperiment.LIZ()) {
            Intrinsics.checkNotNull(duxImageView);
            ViewExtensionsKt.makeGone(duxImageView);
            return;
        }
        Intrinsics.checkNotNull(duxImageView);
        ViewExtensionsKt.LJIIIIZZ(duxImageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS9S0400000_13(fragment, duxImageView, this, aweme, 4));
        if (MoreIconAB.LIZ()) {
            duxImageView.setImageResource(R.drawable.__res_0x7f0848ec);
            UIUtils.expandClickRegion(duxImageView, 0, UtilityKotlinExtentionsKt.getDpInt(5), UtilityKotlinExtentionsKt.getDpInt(16), UtilityKotlinExtentionsKt.getDpInt(5));
        } else {
            duxImageView.setImageResource(R.drawable.__res_0x7f0848d9);
            UIUtils.expandClickRegion(duxImageView, UtilityKotlinExtentionsKt.getDpInt(7), UtilityKotlinExtentionsKt.getDpInt(5), UtilityKotlinExtentionsKt.getDpInt(9), UtilityKotlinExtentionsKt.getDpInt(5));
        }
        C1BG0.LIZIZ(duxImageView);
    }

    public C568640MBv(View rootView, QUIManager uiManager, C0M4N c0m4n) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        this.a = rootView;
        this.b = uiManager;
        this.c = c0m4n;
        this.d = -1;
    }
}
