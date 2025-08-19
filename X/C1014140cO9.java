package X;

import O.O;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.BottomBar;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyChannelGuideStruct;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0cO9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014140cO9 extends FeedBottomBasePresenter {
    public BottomBar s;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final boolean LJJJJLL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final boolean LJJLI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("outer_store_bar_click", LJJLIIIJLJLI().builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomNearbyChannelGuidePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomNearbyChannelGuidePresenter", "mobClickImpl", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("outer_store_bar_show", LJJLIIIJLJLI().builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomNearbyChannelGuidePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomNearbyChannelGuidePresenter", "mobShowRealImpl", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.app.event.EventMapBuilder LJJLIIIJLJLI() {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1014140cO9.LJJLIIIJLJLI():com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        NearbyChannelGuideStruct nearbyChannelGuideStruct;
        super.LJJJJJL(qModel);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        BottomBar bottomBar = null;
        if (awemeLJJIJLIJ != null && (nearbyChannelGuideStruct = awemeLJJIJLIJ.channelGuideStruct) != null) {
            bottomBar = nearbyChannelGuideStruct.getBottomBar();
        }
        this.s = bottomBar;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void onClick(View view) {
        String detailUrl;
        BottomBar bottomBar;
        String detailUrl2;
        String nameL3;
        super.onClick(view);
        BottomBar bottomBar2 = this.s;
        if (bottomBar2 != null && (detailUrl = bottomBar2.getDetailUrl()) != null && !StringsKt__StringsKt.isBlank(detailUrl) && (bottomBar = this.s) != null && (detailUrl2 = bottomBar.getDetailUrl()) != null) {
            try {
                Uri.Builder builderBuildUpon = Uri.parse(Uri.parse(detailUrl2).getQueryParameter("url")).buildUpon();
                BottomBar bottomBar3 = this.s;
                if (bottomBar3 == null || (nameL3 = bottomBar3.getNameL3()) == null) {
                    nameL3 = "";
                }
                detailUrl2 = new Regex("url=[^&]*").replace(detailUrl2, O.C("url=", Uri.encode(builderBuildUpon.appendQueryParameter("show_name", nameL3).build().toString())));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee239", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            SmartRouter.buildRoute(getQContext().context(), detailUrl2).open();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        String customText;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
        final RemoteImageView remoteImageView = (RemoteImageView) getQuery().LJIIJ(R.id.kj8).LJJIJL();
        if (remoteImageView != null) {
            TimonTransmit.android_view_View_post(remoteImageView, new Runnable() { // from class: X.0Gq2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BottomBar bottomBar = this.a.s;
                    UrlModel icon = null;
                    if (bottomBar != null && bottomBar.getIcon() != null) {
                        RemoteImageView remoteImageView2 = remoteImageView;
                        BottomBar bottomBar2 = this.a.s;
                        if (bottomBar2 != null) {
                            icon = bottomBar2.getIcon();
                        }
                        FrescoHelper.LJIIJJI(icon, remoteImageView2);
                    }
                }
            });
        }
        BottomBar bottomBar = this.s;
        if (bottomBar != null) {
            customText = bottomBar.getCustomText();
        } else {
            customText = null;
        }
        getQuery().LJIIJ(R.id.kk0).LJJIII(customText);
    }
}
