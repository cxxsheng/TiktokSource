package X;

import Y.ACListenerS77S0100000_40;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13sQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20189513sQ extends ListenAwemeBasePresenter {
    public DuxImageView i;
    public ValueAnimator j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20189513sQ(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        DuxImageView duxImageView;
        View view = getView();
        if (view instanceof DuxImageView) {
            duxImageView = (DuxImageView) view;
        } else {
            duxImageView = null;
        }
        this.i = duxImageView;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS77S0100000_40(this, 9));
        }
    }
}
