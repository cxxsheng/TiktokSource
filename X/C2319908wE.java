package X;

import Y.AObjectS144S0100000_4;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.OSeekbarContainerUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.08wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2319908wE extends AbsLVFeedPresenter {
    public final OSeekbarContainerUIModule b;
    public final QUIManager c;
    public C2337208z1 d;
    public final AObjectS144S0100000_4 e;
    public final AObjectS144S0100000_4 f;
    public final AObjectS144S0100000_4 g;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() throws JSONException {
        super.onUnBind();
        this.c.unbind(OSeekbarContainerUIModule.class);
    }

    public C2319908wE() {
        C1682540tmD c1682540tmD = new C1682540tmD(0);
        c1682540tmD.LJIL(2);
        c1682540tmD.LJJ(2);
        c1682540tmD.LJJJJ(true);
        this.b = c1682540tmD.LJIILIIL();
        this.c = new QUIManager();
        this.e = new AObjectS144S0100000_4(this, 176);
        this.f = new AObjectS144S0100000_4(this, 175);
        this.g = new AObjectS144S0100000_4(this, 174);
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        this.d = (C2337208z1) C09CR.LIZ(this.c, C2337208z1.class);
        if (fragment != null) {
            C2145808Mb.LIZ(fragment).d.observe(fragment, this.e);
            C2145808Mb.LIZ(fragment).f.observe(fragment, this.f);
            C2145808Mb.LIZ(fragment).e.observe(fragment, this.g);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.c.init(this.b, getQContext().context());
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        viewGroup.addView(this.c.rootView());
        this.c.bind(OSeekbarContainerUIModule.class, videoItemParams);
        if (!videoItemParams.isFeedLongVideoCardCanOperate) {
            ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.08wF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.c.rootView(), R.id.srd);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setEnabled(false);
                    }
                }
            });
        }
    }
}
