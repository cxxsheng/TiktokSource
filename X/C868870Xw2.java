package X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.BrandCooperationConfig;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggData;
import com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder;
import com.ss.android.ugc.aweme.commercialize.search.viewmodel.SearchAdEggViewModel;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Xw2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C868870Xw2 extends SearchMixAdVideoViewHolder {
    public SearchAdEggViewModel c8;
    public final TransmitHandler d8;

    @Override // X.C868340XvB
    public final void pauseVideo() {
        super.pauseVideo();
        LJJLJLI(1);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.InterfaceC887490Yky
    public void LLLLZIL() {
        C869900Xxh.LIZ(this.P);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB
    public final void i4() throws JSONException {
        super.i4();
        QmiHandler.removeCallbacksAndMessages2(this.d8, null);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public final void Q4() {
        super.Q4();
        SearchAdEggViewModel searchAdEggViewModel = this.c8;
        if (searchAdEggViewModel != null && searchAdEggViewModel.isShowing()) {
            this.d8.postDelayed(new Runnable() { // from class: X.0Xw3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchAdEggViewModel searchAdEggViewModel2 = this.a.c8;
                    if (searchAdEggViewModel2 != null && searchAdEggViewModel2.isShowing()) {
                        this.a.U4.LJIIIIZZ();
                    }
                }
            }, 1000L);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void L2() {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchAdEggData searchAdEggData;
        FragmentActivity fragmentActivity;
        k3();
        g4();
        Y3();
        Z6();
        h2();
        Aweme aweme = this.b;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAdEggData = awemeRawAdLIZIZ.getSearchAdEggData()) != null) {
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                SearchAdEggViewModel searchAdEggViewModel = (SearchAdEggViewModel) ViewModelProviders.of(fragmentActivity).get(SearchAdEggViewModel.class);
                this.c8 = searchAdEggViewModel;
                if (searchAdEggViewModel != null) {
                    searchAdEggViewModel.Yk1(searchAdEggData, false);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        super.onPlayCompleted(str);
        l7(true);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        super.onRenderReady(playerEvent);
        l7(false);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        super.onResumePlay(str);
        l7(false);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        super.onPausePlay(str);
        QmiHandler.removeCallbacksAndMessages2(this.d8, null);
    }

    public final void l7(boolean z) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchAdEggData searchAdEggData;
        BrandCooperationConfig brandCooperationConfig;
        long currentPosition;
        if (this.c8 != null && Intrinsics.areEqual((Object) null, (Object) null)) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(this.d8, null);
        Aweme aweme = this.b;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAdEggData = awemeRawAdLIZIZ.getSearchAdEggData()) != null && (brandCooperationConfig = searchAdEggData.getBrandCooperationConfig()) != null) {
            if (z) {
                currentPosition = 0;
            } else {
                currentPosition = q4().getCurrentPosition();
            }
            Integer brandVideoPlaySeconds = brandCooperationConfig.getBrandVideoPlaySeconds();
            if (brandVideoPlaySeconds != null) {
                long jIntValue = brandVideoPlaySeconds.intValue() * 1000;
                Runnable runnable = new Runnable() { // from class: X.0Xw5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C868870Xw2 c868870Xw2;
                        SearchAdEggViewModel searchAdEggViewModel;
                        if ((this.a.c8 != null && Intrinsics.areEqual((Object) null, (Object) null)) || (searchAdEggViewModel = (c868870Xw2 = this.a).c8) == null) {
                            return;
                        }
                        searchAdEggViewModel.b = new Runnable() { // from class: X.0Xqi
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c868870Xw2.U4.LJIIJ();
                                c868870Xw2.C1 = false;
                            }
                        };
                        C0YXN c0yxn = searchAdEggViewModel.a;
                        if (c0yxn == null) {
                            return;
                        }
                        c0yxn.show();
                    }
                };
                if (jIntValue >= currentPosition) {
                    this.d8.postDelayed(runnable, jIntValue - currentPosition);
                }
            }
            Integer videoFrozenSeconds = brandCooperationConfig.getVideoFrozenSeconds();
            if (videoFrozenSeconds != null) {
                long jIntValue2 = videoFrozenSeconds.intValue() * 1000;
                Runnable runnable2 = new Runnable() { // from class: X.0Xw4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchAdEggViewModel searchAdEggViewModel = this.a.c8;
                        if (searchAdEggViewModel != null && searchAdEggViewModel.isShowing()) {
                            this.a.U4.LJIIIIZZ();
                        }
                    }
                };
                if (jIntValue2 >= currentPosition) {
                    this.d8.postDelayed(runnable2, jIntValue2 - currentPosition);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void i3(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        C1167820gO1 c1167820gO1 = new C1167820gO1(root.getContext());
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_k_res_0x7f0aa506);
        viewStub.setLayoutInflater(c1167820gO1);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d118e);
        viewStub.inflate().setVisibility(8);
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_e_res_0x7f0aa500);
        viewStub2.setLayoutInflater(c1167820gO1);
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d117d);
        o2(0.0f, 0.0f, viewStub2.inflate());
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_g_res_0x7f0aa502);
        viewStub3.setLayoutInflater(c1167820gO1);
        viewStub3.setLayoutResource(R.layout.__res_0x7f0d3165);
        o2(12.0f, 0.0f, viewStub3.inflate());
        ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zac);
        viewStub4.setLayoutInflater(c1167820gO1);
        viewStub4.setLayoutResource(R.layout.__res_0x7f0d1195);
        this.J7 = viewStub4.inflate();
        ViewStub viewStub5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zaj);
        viewStub5.setLayoutInflater(c1167820gO1);
        viewStub5.setLayoutResource(R.layout.__res_0x7f0d1186);
        viewStub5.inflate().setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject playinfo) {
        Intrinsics.checkNotNullParameter(playinfo, "playinfo");
        super.onPlayStop(str, playinfo);
        QmiHandler.removeCallbacksAndMessages2(this.d8, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C868870Xw2(FollowFeedLayout itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, InterfaceC872790Y5q interfaceC872790Y5q, SearchRecomWordModel searchRecomWordModel) {
        super(itemView, interfaceC872300Y3t, a0Var, interfaceC872790Y5q, searchRecomWordModel, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchAdVideoModuleViewHolder_<init>_handler");
        this.d8 = transmitHandler;
    }
}
