package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565260qj3 extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1565260qj3(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "ecommercePageToLive";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException, NumberFormatException {
        boolean z;
        String str;
        boolean z2;
        Long lValueOf;
        String queryParameter;
        View viewRealView;
        IKitViewService kitView;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("open_url");
        if (!TextUtils.isEmpty(strOptString)) {
            if (params.optInt("ad_source_type") == 2) {
                z = true;
            } else {
                z = false;
            }
            String strOptString2 = params.optString("btm");
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("bcm");
            Uri.Builder builderAppendQueryParameter = Uri.parse(strOptString).buildUpon().appendQueryParameter("creative_id", params.optString("creative_id")).appendQueryParameter("log_extra", params.optString("log_extra")).appendQueryParameter("ad_id", params.optString("ad_id")).appendQueryParameter("live.intent.extra.ENTER_AWEME_ID", params.optString("aweme_id"));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("logExtra", params.optString("log_extra"));
                jSONObject.put("creativeID", params.optString("creative_id"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.com207", "giek", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("IESLiveEffectAdTrackExtraServiceKey", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (z) {
                str = "dou_plus";
            } else {
                str = "effective_ad";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("is_other_channel", str).appendQueryParameter("live_ad_type", "0");
            if (strOptString2 != null && strOptString2.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            Long lValueOf2 = null;
            if (!z2) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmModel btmModel = new BtmModel();
                btmModel.setBtm(strOptString2);
                btmModel.setBcm(BcmParams.Companion.fromJSON(jSONObjectOptJSONObject));
                IBulletContainer kitContainerApi = getKitContainerApi();
                if (kitContainerApi != null && (kitView = kitContainerApi.getKitView()) != null) {
                    viewRealView = kitView.realView();
                } else {
                    viewRealView = null;
                }
                PageFinder pageFinderVia = PageFinder.via(viewRealView);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                btmModel.setPageFinder(pageFinderVia);
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(btmModel);
                if (strCreateJumpSourceBtmToken != null && strCreateJumpSourceBtmToken.length() != 0) {
                    builderAppendQueryParameter3.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                }
            }
            Uri uriBuild = builderAppendQueryParameter3.build();
            if (TextUtils.equals("direct_live", params.optString("type"))) {
                uriBuild = uriBuild.buildUpon().appendQueryParameter("direct_live_ad", "direct_live_ad").build();
            }
            String string = uriBuild.toString();
            AwemeRawAd awemeRawAd = new AwemeRawAd();
            String strOptString3 = params.optString("creative_id");
            if (strOptString3 != null) {
                lValueOf = Long.valueOf(Long.parseLong(strOptString3));
            } else {
                lValueOf = null;
            }
            awemeRawAd.setCreativeId(lValueOf);
            awemeRawAd.setLogExtra(params.optString("log_extra"));
            String strOptString4 = params.optString("ad_id");
            if (strOptString4 != null) {
                lValueOf2 = Long.valueOf(Long.parseLong(strOptString4));
            }
            awemeRawAd.setAdId(lValueOf2);
            awemeRawAd.setOpenUrl(params.optString("open_url"));
            String strOptString5 = params.optString("live_action_extra");
            if (!TextUtils.isEmpty(strOptString5)) {
                awemeRawAd.setActionExtra(strOptString5);
            }
            Intrinsics.checkNotNull(uriBuild);
            C19GM c19gm = C928880aAd.LIZ;
            if (c19gm.LIZIZ() != null && (queryParameter = uriBuild.getQueryParameter("room_id")) != null) {
                long j = Long.parseLong(queryParameter);
                InterfaceC927250a80 interfaceC927250a80LIZIZ = c19gm.LIZIZ();
                if (interfaceC927250a80LIZIZ != null) {
                    interfaceC927250a80LIZIZ.putFeedRawAdStr(j, GsonUtil.toJson(awemeRawAd));
                }
            }
            C215288197b.LIZIZ.startAdsAppActivity(getContext(), string);
        }
    }
}
