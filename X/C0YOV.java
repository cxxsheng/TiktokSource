package X;

import Y.ACListenerS43S0100000_6;
import Y.AObjectS158S0100000_20;
import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.search.experiment.SearchAdStructureButtonDowngradeExperiment;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxBottomView;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxView;
import com.ss.android.ugc.aweme.commercialize.utils.AdBcmUtilServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YOV, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YOV extends C877570YOa {
    public SearchAdLynxBottomView LJ;

    public final void LJIJJ(String str) {
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", LJIILLIIL(), "othershow_fail", null);
        c19818112ZcLJ.LIZLLL(str, "refer");
        c19818112ZcLJ.LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YOV(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
        C960403iR c960403iR = this.LIZIZ;
        if (c960403iR != null) {
            c960403iR.LIZ("mask_hide", new AObjectS158S0100000_20(this, 18));
            c960403iR.LIZ("mask_show", new AObjectS158S0100000_20(this, 19));
        }
    }

    @Override // X.C877570YOa
    public final void LJIILL(final Aweme aweme) {
        SearchAdLynxView lynxView;
        View coverView;
        View coverView2;
        SearchData searchAdData;
        SearchAdLynxView lynxView2;
        SearchAdLynxView lynxView3;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ = aweme;
        SearchAdLynxBottomView searchAdLynxBottomView = this.LJ;
        if (searchAdLynxBottomView != null) {
            searchAdLynxBottomView.setVisibility(8);
        }
        if (!C879230YUk.LJIIJJI(AwemeRawAdExtensions.LIZIZ(aweme))) {
            return;
        }
        if (this.LJ == null) {
            this.LJ = (SearchAdLynxBottomView) C0YNY.LIZ(R.id.y_8, R.layout.__res_0x7f0d119c, this.LIZLLL);
        }
        SearchAdLynxBottomView searchAdLynxBottomView2 = this.LJ;
        if (searchAdLynxBottomView2 != null) {
            searchAdLynxBottomView2.setVisibility(0);
        }
        SearchAdLynxBottomView searchAdLynxBottomView3 = this.LJ;
        if (searchAdLynxBottomView3 != null && (lynxView3 = searchAdLynxBottomView3.getLynxView()) != null) {
            lynxView3.setVideoFlowFeedCallback(this.LIZ.LIZLLL);
        }
        SearchAdLynxBottomView searchAdLynxBottomView4 = this.LJ;
        if (searchAdLynxBottomView4 != null && (lynxView2 = searchAdLynxBottomView4.getLynxView()) != null) {
            lynxView2.setCallback(new InterfaceC894340Yw1() { // from class: X.0YOW
                @Override // X.InterfaceC894340Yw1
                public final Unit LIZIZ() {
                    boolean z;
                    AwemeRawAd awemeRawAdLJIILLIIL;
                    SearchAdLynxView lynxView4;
                    SearchAdLynxBottomView searchAdLynxBottomView5 = this.LIZ.LJ;
                    if (searchAdLynxBottomView5 != null && (lynxView4 = searchAdLynxBottomView5.getLynxView()) != null && lynxView4.getAdSearchOutflowCouponInfo() != null) {
                        this.LIZ.LJIJJ("card");
                    } else {
                        AwemeRawAd awemeRawAdLJIILLIIL2 = this.LIZ.LJIILLIIL();
                        if (awemeRawAdLJIILLIIL2 != null && awemeRawAdLJIILLIIL2.getOutFlowButtonStyle() == 3 && awemeRawAdLJIILLIIL2.getAdStyleType() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            this.LIZ.LJIJJ("bt_structure_button");
                        } else if (aweme.isAd() && (awemeRawAdLJIILLIIL = this.LIZ.LJIILLIIL()) != null && awemeRawAdLJIILLIIL.getAdStyleType() == 11) {
                            this.LIZ.LJIJJ("bt_structure_button");
                        }
                    }
                    return Unit.INSTANCE;
                }

                @Override // X.InterfaceC894340Yw1
                public final Unit loadSuccess() throws Resources.NotFoundException {
                    boolean z;
                    Integer num;
                    SearchAdLynxView lynxView4;
                    C0YOV c0yov = this.LIZ;
                    SearchAdLynxBottomView searchAdLynxBottomView5 = c0yov.LJ;
                    View view = c0yov.LIZLLL;
                    if (!C879230YUk.LJIIIIZZ(c0yov.LJIILLIIL()) && !SearchAdUtils.supportShowcaseStyle(aweme) && !SearchAdUtils.supportGridsStyle(aweme)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String lynxButtonUrl = null;
                    if (SearchAdUtils.supportShowcaseStyle(aweme)) {
                        num = 0;
                    } else {
                        num = null;
                    }
                    C874940YDx.LIZIZ(searchAdLynxBottomView5, view, z, num);
                    C0YOV c0yov2 = this.LIZ;
                    SearchAdLynxBottomView searchAdLynxBottomView6 = c0yov2.LJ;
                    if (searchAdLynxBottomView6 != null) {
                        c0yov2.LIZ.LIZLLL.LJ(searchAdLynxBottomView6);
                    }
                    SearchAdLynxBottomView searchAdLynxBottomView7 = this.LIZ.LJ;
                    if (searchAdLynxBottomView7 != null && (lynxView4 = searchAdLynxBottomView7.getLynxView()) != null) {
                        lynxButtonUrl = lynxView4.getLynxButtonUrl();
                    }
                    AwemeRawAd awemeRawAdLJIILLIIL = this.LIZ.LJIILLIIL();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("first_screen_duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    C0YOQ.LIZIZ("first_screen_finish", lynxButtonUrl, awemeRawAdLJIILLIIL, null, null, null, linkedHashMap, true, 56);
                    return Unit.INSTANCE;
                }

                @Override // X.InterfaceC894340Yw1
                public final Unit LIZ(Throwable e) {
                    C960403iR c960403iR;
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (((Boolean) SearchAdStructureButtonDowngradeExperiment.LIZ.getValue()).booleanValue() && (c960403iR = this.LIZ.LIZ.LIZIZ) != null) {
                        C960403iR.LIZIZ(c960403iR, "lynx_bottom_load_fail");
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        SearchAdLynxBottomView searchAdLynxBottomView5 = this.LJ;
        String lynxButtonUrl = null;
        if (searchAdLynxBottomView5 != null) {
            searchAdLynxBottomView5.c = AwemeRawAdExtensions.LIZIZ(aweme);
            SearchAdLynxView searchAdLynxView = searchAdLynxBottomView5.b;
            if (searchAdLynxView != null) {
                searchAdLynxView.LJJI(aweme, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 103}));
            }
            AwemeRawAd awemeRawAd = searchAdLynxBottomView5.c;
            if (awemeRawAd != null && (searchAdData = awemeRawAd.getSearchAdData()) != null && !searchAdData.getShowLynxBottomViewMask()) {
                View view = searchAdLynxBottomView5.a;
                if (view != null) {
                    view.setVisibility(8);
                }
                searchAdLynxBottomView5.a = null;
            }
            BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via((View) searchAdLynxBottomView5), AdBcmUtilServiceImpl.LIZIZ().LIZ(aweme), false);
        }
        SearchAdLynxBottomView searchAdLynxBottomView6 = this.LJ;
        if (searchAdLynxBottomView6 != null && (coverView2 = searchAdLynxBottomView6.getCoverView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(coverView2, new ACListenerS43S0100000_6(this, 431));
        }
        SearchAdLynxBottomView searchAdLynxBottomView7 = this.LJ;
        if (searchAdLynxBottomView7 != null && (coverView = searchAdLynxBottomView7.getCoverView()) != null) {
            coverView.setVisibility(8);
        }
        C1678580tfp.LIZIZ(aweme, "show");
        SearchAdLynxBottomView searchAdLynxBottomView8 = this.LJ;
        if (searchAdLynxBottomView8 != null && (lynxView = searchAdLynxBottomView8.getLynxView()) != null) {
            lynxButtonUrl = lynxView.getLynxButtonUrl();
        }
        AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("bind_duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        C0YOQ.LIZIZ("data_bind_end", lynxButtonUrl, awemeRawAdLJIILLIIL, null, null, null, linkedHashMap, true, 56);
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void LIZIZ(View v, Aweme aweme) {
        boolean z;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C879230YUk.LJIIJJI(LJIILLIIL())) {
            SearchAdLynxBottomView searchAdLynxBottomView = this.LJ;
            View view = this.LIZLLL;
            if (!C879230YUk.LJII(LJIILLIIL()) && !SearchAdUtils.supportShowcaseStyle(aweme) && !SearchAdUtils.supportGridsStyle(aweme)) {
                z = false;
            } else {
                z = true;
            }
            C874940YDx.LIZ(searchAdLynxBottomView, view, z);
        }
    }
}
