package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.absettings.EcomSearchCardBcmSupport;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.CardBtm;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.anchor.NormalAnchorMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Y1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC871750Y1q extends SearchBasePresenter {
    public C871780Y1t i;
    public final ViewOnAttachStateChangeListenerC871770Y1s j = new View.OnAttachStateChangeListener() { // from class: X.0Y1s
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            final AbstractC871750Y1q abstractC871750Y1q = this.a;
            C1192970h2a.LIZ(abstractC871750Y1q.getQContext().getUiManager().rootView(), new Runnable() { // from class: X.0Y1r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Aweme aweme;
                    SearchExtraStruct searchExtraStruct;
                    NormalAnchorInfo normalAnchorInfo;
                    NormalAnchorInfo.AnchorStatus anchorStatus;
                    Integer numIsNormalTrack;
                    Aweme aweme2;
                    SearchExtraStruct searchExtraStruct2;
                    NormalAnchorInfo normalAnchorInfo2;
                    NormalAnchorInfo.TrackInfo trackInfo;
                    NormalAnchorInfo.TrackEventInfo[] showEventInfo;
                    Aweme aweme3;
                    ItemMobParam itemMobParam;
                    String btm;
                    C871780Y1t c871780Y1t = abstractC871750Y1q.i;
                    if (c871780Y1t != null && (aweme = c871780Y1t.a) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null && (anchorStatus = normalAnchorInfo.getAnchorStatus()) != null && (numIsNormalTrack = anchorStatus.isNormalTrack()) != null && numIsNormalTrack.intValue() == 1) {
                        C871780Y1t c871780Y1t2 = abstractC871750Y1q.i;
                        if (c871780Y1t2 != null && (aweme2 = c871780Y1t2.a) != null && (searchExtraStruct2 = aweme2.getSearchExtraStruct()) != null && (normalAnchorInfo2 = searchExtraStruct2.getNormalAnchorInfo()) != null && (trackInfo = normalAnchorInfo2.getTrackInfo()) != null && (showEventInfo = trackInfo.getShowEventInfo()) != null) {
                            AbstractC871750Y1q abstractC871750Y1q2 = abstractC871750Y1q;
                            for (NormalAnchorInfo.TrackEventInfo trackEventInfo : showEventInfo) {
                                String trackName = trackEventInfo.getTrackName();
                                if (trackName != null) {
                                    NormalAnchorMobEvent normalAnchorMobEvent = new NormalAnchorMobEvent(trackName);
                                    C871780Y1t c871780Y1t3 = abstractC871750Y1q2.i;
                                    if (c871780Y1t3 != null) {
                                        aweme3 = c871780Y1t3.a;
                                        itemMobParam = c871780Y1t3.b;
                                    } else {
                                        aweme3 = null;
                                        itemMobParam = null;
                                    }
                                    normalAnchorMobEvent.LJLJLLL(aweme3, itemMobParam, trackInfo, trackEventInfo.getTrackDict());
                                    HashMap<String, Object> trackDict = trackEventInfo.getTrackDict();
                                    if (trackDict != null) {
                                        for (Map.Entry<String, Object> entry : trackDict.entrySet()) {
                                            if (!entry.getValue().getClass().isPrimitive() && !(entry.getValue() instanceof String)) {
                                                normalAnchorMobEvent.LIZLLL(entry.getKey(), FormatExtensionKtKt.toJSONString(entry.getValue()));
                                            } else {
                                                normalAnchorMobEvent.LIZLLL(entry.getKey(), entry.getValue().toString());
                                            }
                                        }
                                    }
                                    if (abstractC871750Y1q2.f0() && (btm = trackInfo.getBtm()) != null) {
                                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                                        PageFinder pageFinderVia = PageFinder.via(abstractC871750Y1q2.getView());
                                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                                        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(btm, pageFinderVia);
                                        if (mapCreateReportParams != null) {
                                            for (Map.Entry<String, Object> entry2 : mapCreateReportParams.entrySet()) {
                                                normalAnchorMobEvent.LJJI(entry2.getKey(), String.valueOf(entry2.getValue()));
                                            }
                                        }
                                    }
                                    normalAnchorMobEvent.post();
                                }
                            }
                            return;
                        }
                        return;
                    }
                    abstractC871750Y1q.getClass();
                }
            });
        }
    };

    public void c0() {
    }

    public void d0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void e0() {
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        getView().removeOnAttachStateChangeListener(this.j);
    }

    public final boolean f0() {
        String anchorCardName;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        if (EcomSearchCardBcmSupport.LIZ()) {
            C871780Y1t c871780Y1t = this.i;
            if (c871780Y1t != null && (aweme = c871780Y1t.a) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null) {
                anchorCardName = normalAnchorInfo.getAnchorCardName();
            } else {
                anchorCardName = null;
            }
            if (Intrinsics.areEqual(anchorCardName, "ANCHOR_SHOP")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i0() {
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        NormalAnchorInfo.AnchorStatus anchorStatus;
        Integer numIsNormalTrack;
        C871780Y1t c871780Y1t;
        Aweme aweme2;
        SearchExtraStruct searchExtraStruct2;
        NormalAnchorInfo normalAnchorInfo2;
        NormalAnchorInfo.TrackInfo trackInfo;
        NormalAnchorInfo.TrackEventInfo[] clickEventInfo;
        Aweme aweme3;
        ItemMobParam itemMobParam;
        String btm;
        C871780Y1t c871780Y1t2 = this.i;
        if (c871780Y1t2 != null && (aweme = c871780Y1t2.a) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null && (anchorStatus = normalAnchorInfo.getAnchorStatus()) != null && (numIsNormalTrack = anchorStatus.isNormalTrack()) != null && numIsNormalTrack.intValue() == 1 && (c871780Y1t = this.i) != null && (aweme2 = c871780Y1t.a) != null && (searchExtraStruct2 = aweme2.getSearchExtraStruct()) != null && (normalAnchorInfo2 = searchExtraStruct2.getNormalAnchorInfo()) != null && (trackInfo = normalAnchorInfo2.getTrackInfo()) != null && (clickEventInfo = trackInfo.getClickEventInfo()) != null) {
            for (NormalAnchorInfo.TrackEventInfo trackEventInfo : clickEventInfo) {
                String trackName = trackEventInfo.getTrackName();
                if (trackName != null) {
                    NormalAnchorMobEvent normalAnchorMobEvent = new NormalAnchorMobEvent(trackName);
                    C871780Y1t c871780Y1t3 = this.i;
                    if (c871780Y1t3 != null) {
                        aweme3 = c871780Y1t3.a;
                        itemMobParam = c871780Y1t3.b;
                    } else {
                        aweme3 = null;
                        itemMobParam = null;
                    }
                    normalAnchorMobEvent.LJLJLLL(aweme3, itemMobParam, trackInfo, trackEventInfo.getTrackDict());
                    HashMap<String, Object> trackDict = trackEventInfo.getTrackDict();
                    if (trackDict != null) {
                        for (Map.Entry<String, Object> entry : trackDict.entrySet()) {
                            if (!entry.getValue().getClass().isPrimitive() && !(entry.getValue() instanceof String)) {
                                normalAnchorMobEvent.LIZLLL(entry.getKey(), FormatExtensionKtKt.toJSONString(entry.getValue()));
                            } else {
                                normalAnchorMobEvent.LIZLLL(entry.getKey(), entry.getValue().toString());
                            }
                        }
                    }
                    if (f0() && (btm = trackInfo.getBtm()) != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via(getView());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(btm, pageFinderVia);
                        if (mapCreateReportParams != null) {
                            for (Map.Entry<String, Object> entry2 : mapCreateReportParams.entrySet()) {
                                normalAnchorMobEvent.LJJI(entry2.getKey(), String.valueOf(entry2.getValue()));
                            }
                        }
                    }
                    normalAnchorMobEvent.post();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ItemMobParam itemMobParamLIZJ = model.LIZJ();
        Aweme aweme = model.f8617m;
        if (aweme != null && itemMobParamLIZJ != null) {
            this.i = new C871780Y1t(aweme, itemMobParamLIZJ);
        }
        if (this.i == null) {
            getView().setVisibility(8);
            return;
        }
        getView().setVisibility(0);
        e0();
        c0();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS40S0100000_2(this, 1477));
        getView().removeOnAttachStateChangeListener(this.j);
        getView().addOnAttachStateChangeListener(this.j);
    }

    public void k0(Context context) {
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        NormalAnchorInfo.AnchorStatus anchorStatus;
        Integer numIsNormalJump;
        Aweme aweme2;
        SearchExtraStruct searchExtraStruct2;
        NormalAnchorInfo normalAnchorInfo2;
        String openUrl;
        String btm;
        BcmParams bcmParams;
        JSONObject jSONObject;
        Aweme aweme3;
        SearchExtraStruct searchExtraStruct3;
        CardBtm cardBtm;
        Map<String, String> bcm;
        Aweme aweme4;
        SearchExtraStruct searchExtraStruct4;
        NormalAnchorInfo normalAnchorInfo3;
        NormalAnchorInfo.TrackInfo trackInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        C871780Y1t c871780Y1t = this.i;
        if (c871780Y1t != null && (aweme = c871780Y1t.a) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null && (anchorStatus = normalAnchorInfo.getAnchorStatus()) != null && (numIsNormalJump = anchorStatus.isNormalJump()) != null && numIsNormalJump.intValue() == 1) {
            C871780Y1t c871780Y1t2 = this.i;
            if (c871780Y1t2 != null && (aweme2 = c871780Y1t2.a) != null && (searchExtraStruct2 = aweme2.getSearchExtraStruct()) != null && (normalAnchorInfo2 = searchExtraStruct2.getNormalAnchorInfo()) != null && (openUrl = normalAnchorInfo2.getOpenUrl()) != null) {
                C871780Y1t c871780Y1t3 = this.i;
                if (c871780Y1t3 == null || (aweme4 = c871780Y1t3.a) == null || (searchExtraStruct4 = aweme4.getSearchExtraStruct()) == null || (normalAnchorInfo3 = searchExtraStruct4.getNormalAnchorInfo()) == null || (trackInfo = normalAnchorInfo3.getTrackInfo()) == null || (btm = trackInfo.getBtm()) == null) {
                    btm = "";
                }
                if (f0()) {
                    C871780Y1t c871780Y1t4 = this.i;
                    if (c871780Y1t4 == null || (aweme3 = c871780Y1t4.a) == null || (searchExtraStruct3 = aweme3.getSearchExtraStruct()) == null || (cardBtm = searchExtraStruct3.getCardBtm()) == null || (bcm = cardBtm.getBcm()) == null || (jSONObject = FormatExtensionKtKt.toJSONObject(bcm)) == null) {
                        jSONObject = new JSONObject();
                    }
                    bcmParams = new BcmParams();
                    bcmParams.put("search_params", jSONObject);
                    SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
                    if (searchBcmServiceLIZJ != null) {
                        searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObject);
                    }
                } else {
                    bcmParams = null;
                }
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(getView());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(btm, pageFinderVia, bcmParams);
                if (f0()) {
                    Uri.Builder builderBuildUpon = Uri.parse(openUrl).buildUpon();
                    builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                    SearchRouter searchRouter = SearchRouter.LIZ;
                    String string = builderBuildUpon.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    SearchRouter.LIZ(searchRouter, context, string).LIZ();
                    return;
                }
                C0YXW c0yxwLIZ = SearchRouter.LIZ(SearchRouter.LIZ, context, openUrl);
                Bundle bundle = new Bundle();
                FragmentBundleDataDelegateKt.put(bundle, "source_btm_token", strCreateJumpSourceBtmToken);
                c0yxwLIZ.LIZIZ(bundle);
                c0yxwLIZ.LIZ();
                return;
            }
            return;
        }
        d0(context);
    }
}
