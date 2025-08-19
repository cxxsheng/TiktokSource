package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.discover.absettings.EcomSearchCardBcmSupport;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.CardBtm;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.anchor.NormalAnchorMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Y1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC871810Y1w extends QPresenter {
    public final View a;
    public C871780Y1t b;

    public void T() {
    }

    public void U(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void V() {
    }

    public final boolean W() {
        String anchorCardName;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        if (EcomSearchCardBcmSupport.LIZ()) {
            C871780Y1t c871780Y1t = this.b;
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

    public final void X() {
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
        C871780Y1t c871780Y1t2 = this.b;
        if (c871780Y1t2 != null && (aweme = c871780Y1t2.a) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null && (anchorStatus = normalAnchorInfo.getAnchorStatus()) != null && (numIsNormalTrack = anchorStatus.isNormalTrack()) != null && numIsNormalTrack.intValue() == 1 && (c871780Y1t = this.b) != null && (aweme2 = c871780Y1t.a) != null && (searchExtraStruct2 = aweme2.getSearchExtraStruct()) != null && (normalAnchorInfo2 = searchExtraStruct2.getNormalAnchorInfo()) != null && (trackInfo = normalAnchorInfo2.getTrackInfo()) != null && (clickEventInfo = trackInfo.getClickEventInfo()) != null) {
            for (NormalAnchorInfo.TrackEventInfo trackEventInfo : clickEventInfo) {
                String trackName = trackEventInfo.getTrackName();
                if (trackName != null) {
                    NormalAnchorMobEvent normalAnchorMobEvent = new NormalAnchorMobEvent(trackName);
                    C871780Y1t c871780Y1t3 = this.b;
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
                    if (W() && (btm = trackInfo.getBtm()) != null) {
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

    public AbstractC871810Y1w(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C871780Y1t c871780Y1t;
        if (qModel instanceof C871780Y1t) {
            c871780Y1t = (C871780Y1t) qModel;
        } else {
            c871780Y1t = null;
        }
        this.b = c871780Y1t;
        V();
        T();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS40S0100000_2(this, 1858));
        final View view = getView();
        if (ViewCompat.isAttachedToWindow(view)) {
            C1192970h2a.LIZ(this.a, new RunnableC871820Y1x(this));
        } else {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y1y
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                    view.removeOnAttachStateChangeListener(this);
                    AbstractC871810Y1w abstractC871810Y1w = this;
                    C1192970h2a.LIZ(abstractC871810Y1w.a, new RunnableC871820Y1x(abstractC871810Y1w));
                }
            });
        }
    }

    public void Y(Context context) {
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
        C871780Y1t c871780Y1t = this.b;
        if (c871780Y1t != null && (aweme = c871780Y1t.a) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null && (anchorStatus = normalAnchorInfo.getAnchorStatus()) != null && (numIsNormalJump = anchorStatus.isNormalJump()) != null && numIsNormalJump.intValue() == 1) {
            C871780Y1t c871780Y1t2 = this.b;
            if (c871780Y1t2 != null && (aweme2 = c871780Y1t2.a) != null && (searchExtraStruct2 = aweme2.getSearchExtraStruct()) != null && (normalAnchorInfo2 = searchExtraStruct2.getNormalAnchorInfo()) != null && (openUrl = normalAnchorInfo2.getOpenUrl()) != null) {
                C871780Y1t c871780Y1t3 = this.b;
                if (c871780Y1t3 == null || (aweme4 = c871780Y1t3.a) == null || (searchExtraStruct4 = aweme4.getSearchExtraStruct()) == null || (normalAnchorInfo3 = searchExtraStruct4.getNormalAnchorInfo()) == null || (trackInfo = normalAnchorInfo3.getTrackInfo()) == null || (btm = trackInfo.getBtm()) == null) {
                    btm = "";
                }
                if (W()) {
                    C871780Y1t c871780Y1t4 = this.b;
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
                if (W()) {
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
        U(context);
    }
}
