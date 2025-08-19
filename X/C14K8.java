package X;

import Y.ACListenerS16S0200000_2;
import android.content.res.Configuration;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14K8, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14K8 extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public int v;

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIILIL() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService r0 = com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl.LJIIL()
            com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService r4 = r0.LJIIJJI()
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r7.getQContext()
            androidx.fragment.app.FragmentActivity r3 = r0.activity()
            X.14K2 r2 = new X.14K2
            r2.<init>()
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.u
            r6 = 0
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
        L1e:
            r2.LJ = r0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.u
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Ld0
            java.lang.String r0 = r0.getAid()
        L2e:
            r2.LIZJ = r0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.u
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lcd
            int r0 = r0.getAwemeType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L42:
            r2.LIZLLL = r0
            X.1454 r5 = X.AnonymousClass1454.LIZIZ
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.LLJZ()
            java.lang.String r1 = r0.y1
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.u
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.getAweme()
        L54:
            boolean r0 = r5.LJIIJJI(r6, r1)
            if (r0 != 0) goto L8e
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.LLJZ()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.LLIIJLIL()
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.getVideoInfoProvider()
            if (r0 == 0) goto Lca
            long r0 = r0.getCurrentPosition()
        L6e:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LJFF = r0
            r0 = 1
            r2.LJII = r0
            X.10Lq r1 = new X.10Lq
            r1.<init>()
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.LLJZ()
            java.lang.String r0 = r0.g1
            r1.LIZ = r0
            java.lang.String r0 = "lvideo_detail_page"
            r1.LIZIZ = r0
            r2.LIZIZ = r1
            r4.LIZJ(r3, r2)
            return
        L8e:
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.LLJZ()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.LLIIJLIL()
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r1 = r0.getVideoInfoProvider()
            if (r1 == 0) goto Lb5
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.u
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lae
            java.lang.String r0 = r0.getAid()
            if (r0 != 0) goto Lb0
        Lae:
            java.lang.String r0 = ""
        Lb0:
            long r0 = r1.getCurrentPosition(r0)
            goto L6e
        Lb5:
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.LLJZ()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.LLIIJLIL()
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.getVideoInfoProvider()
            if (r0 == 0) goto Lca
            long r0 = r0.getCurrentPosition()
            goto L6e
        Lca:
            r0 = 0
            goto L6e
        Lcd:
            r0 = r6
            goto L42
        Ld0:
            r0 = r6
            goto L2e
        Ld3:
            r0 = r6
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14K8.LLLIILIL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14K8(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = 1;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Intrinsics.checkNotNullParameter(view, "view");
        Aweme aweme = null;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        this.u = landscapeFeedItem;
        C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        }
        if (c1694520u5X.LJIIL(aweme)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 769));
        FragmentActivity activity = getFragment().getActivity();
        if (activity != null) {
            this.v = activity.getResources().getConfiguration().orientation;
            C831880WdT.LIZ(activity, activity, new InterfaceC831900WdV() { // from class: X.14KA
                @Override // X.InterfaceC831900WdV
                public final void LIZ(Configuration configuration) {
                    if (configuration != null) {
                        int i = configuration.orientation;
                        C14K8 c14k8 = this.LIZ;
                        if (i != c14k8.v) {
                            c14k8.v = i;
                        }
                    }
                }
            });
        }
        C2307808uH.LIZ(getQuery(), C2297808sf.LJIIJ);
        AhaUtil.Companion.getClass();
        C0HHR.LIZ(view, C817760Vvn.LJFF(R.string.__res_0x7f11558c));
    }
}
