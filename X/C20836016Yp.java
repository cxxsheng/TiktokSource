package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS48S0200000_36;
import Y.AObjectS168S0100000_31;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.DefaultMainFlavorService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.HotSpotTagPublishModel;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IAnchorExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.util.HotSpotTagResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.16Yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20836016Yp implements IAVPublishExtension<HotSpotTagPublishModel>, InterfaceC1502240p5P, IAnchorExtension {
    public C20835916Yo a;
    public ExtensionMisc b;
    public Context c;
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "HotSpotPublishExtensions";
    }

    @Override // X.InterfaceC1502240p5P
    public final void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void hide() {
        IAVPublishExtension.DefaultImpls.hide(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreateFinish() {
        IAVPublishExtension.DefaultImpls.onCreateFinish(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onResume() {
        IAVPublishExtension.DefaultImpls.onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void show() {
        IAVPublishExtension.DefaultImpls.show(this);
    }

    public final ExtensionMisc LIZIZ() {
        ExtensionMisc extensionMisc = this.b;
        if (extensionMisc != null) {
            return extensionMisc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final HotSpotTagPublishModel provideExtensionData() {
        String str = this.f;
        String str2 = this.g;
        if (str2 == null) {
            str2 = "";
        }
        return new HotSpotTagPublishModel(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        C20835916Yo c20835916Yo = this.a;
        if (c20835916Yo == null) {
            return;
        }
        if (zShouldShowAnchorExtension) {
            i = 0;
        } else {
            i = 8;
        }
        c20835916Yo.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        return DefaultMainFlavorService.LJIILIIL().LIZLLL(LIZIZ().getTransMicroAppInfo());
    }

    public final void LJI() {
        if (this.e.length() == 0) {
            LJFF("未选择");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("可能相关: ");
        sb.append(this.e);
        LJFF(StringBuilderCache.release(sb));
    }

    public final void LIZJ() {
        Context context = this.c;
        if (context != null) {
            Boolean bool = C1270860j4D.LIZ;
            String stringValue = SettingsManager.getInstance().getStringValue("hot_spot_associate_schema", "aweme://lynxview/?use_bdx=1&enable_font_scale=1&channel=fe_reactlynx_discovery&bundle=pages%2Fhot_list%2Ftemplate.js&trans_status_bar=1&dynamic=3&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fhot_spot%2Ffe_reactlynx_discovery%2Fpages%2Fhot_list%2Ftemplate.js");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            Uri.Builder builderBuildUpon = Uri.parse(stringValue).buildUpon();
            builderBuildUpon.appendQueryParameter("zip_uri", LIZIZ().getExtensionDataRepo().getZipUrl().getValue());
            builderBuildUpon.appendQueryParameter("submit_title", this.h);
            SmartRouter.buildRoute(context, builderBuildUpon.toString()).open();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_trending_related_page", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.shortvideo.ui.HotSpotPublichExtension", "com.ss.android.ugc.aweme.shortvideo.ui.HotSpotPublichExtension", "jumptoDialog", "()V", "0");
        }
    }

    public final void LJ() {
        C20835916Yo c20835916Yo = this.a;
        C20835916Yo c20835916Yo2 = null;
        if (c20835916Yo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo = null;
        }
        Object parent = c20835916Yo.getTitleText().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) parent, new LinearLayout.LayoutParams(0, -2, 1.0f));
        C20835916Yo c20835916Yo3 = this.a;
        if (c20835916Yo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo3 = null;
        }
        c20835916Yo3.getTitleText().setText(this.f);
        C20835916Yo c20835916Yo4 = this.a;
        if (c20835916Yo4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo4 = null;
        }
        c20835916Yo4.getSubtitleText().setText("");
        C20835916Yo c20835916Yo5 = this.a;
        if (c20835916Yo5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo5 = null;
        }
        c20835916Yo5.setDrawableRight(R.drawable.__res_0x7f083244);
        C20835916Yo c20835916Yo6 = this.a;
        if (c20835916Yo6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo6 = null;
        }
        c20835916Yo6.setNeedJump(false);
        C20835916Yo c20835916Yo7 = this.a;
        if (c20835916Yo7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
        } else {
            c20835916Yo2 = c20835916Yo7;
        }
        c20835916Yo2.getSubtitleText().setVisibility(8);
    }

    public final void LIZLLL() {
        CommerceModel commerceModel;
        if (!shouldShowAnchorExtension()) {
            return;
        }
        C16YZ publishExtensionDataContainer = LIZIZ().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        if (Intrinsics.areEqual(commerceModel.getRelatedHotSentence(), this.f) && Intrinsics.areEqual(commerceModel.getSentenceId(), this.g)) {
            return;
        }
        commerceModel.setRelatedHotSentence(this.f);
        commerceModel.setSentenceId(this.g);
        C16YZ publishExtensionDataContainer2 = LIZIZ().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer2 != null) {
            publishExtensionDataContainer2.setCommerceModel(commerceModel);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        LIZLLL();
    }

    @Override // X.InterfaceC1502240p5P
    public final void LIZ(HotSpotTagResponse response) {
        String word;
        Intrinsics.checkNotNullParameter(response, "response");
        List<HotSearchItem> recSentences = response.getRecSentences();
        if (recSentences != null) {
            if (recSentences.isEmpty()) {
                word = "";
            } else {
                word = recSentences.get(0).getWord();
                Intrinsics.checkNotNull(word);
            }
            this.e = word;
        }
        if (this.d.length() > 0) {
            return;
        }
        LJI();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        JSONObject jSONObjectOptJSONObject;
        if (c895903Vi == null) {
            return;
        }
        JSONObject jSONObject = c895903Vi.LIZIZ;
        if (!TextUtils.equals("set_post_video_related_hot_spot", jSONObject.optString("eventName")) || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("sentence_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.g = strOptString;
        String strOptString2 = jSONObjectOptJSONObject.optString("trending_topic");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.f = strOptString2;
        LIZLLL();
        LJ();
    }

    public final void LJFF(String str) {
        C20835916Yo c20835916Yo = this.a;
        C20835916Yo c20835916Yo2 = null;
        if (c20835916Yo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo = null;
        }
        c20835916Yo.setTitle("申请关联热点");
        C20835916Yo c20835916Yo3 = this.a;
        if (c20835916Yo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo3 = null;
        }
        c20835916Yo3.setDrawableRight(R.drawable.__res_0x7f08345e);
        C20835916Yo c20835916Yo4 = this.a;
        if (c20835916Yo4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo4 = null;
        }
        Object parent = c20835916Yo4.getTitleText().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) parent, new LinearLayout.LayoutParams(-2, -2));
        C20835916Yo c20835916Yo5 = this.a;
        if (c20835916Yo5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo5 = null;
        }
        c20835916Yo5.setNeedJump(true);
        C20835916Yo c20835916Yo6 = this.a;
        if (c20835916Yo6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo6 = null;
        }
        c20835916Yo6.setSubtitle(str);
        C20835916Yo c20835916Yo7 = this.a;
        if (c20835916Yo7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
        } else {
            c20835916Yo2 = c20835916Yo7;
        }
        c20835916Yo2.getSubtitleText().setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        CommerceModel commerceModel;
        String value;
        C16YZ publishExtensionDataContainer;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = component.getComponentContext();
        this.b = extensionMisc;
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        Context context = extensionWidgetContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.a = new C20835916Yo(context);
        int iDip2Px = (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f);
        C20835916Yo c20835916Yo = this.a;
        String str = null;
        if (c20835916Yo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo = null;
        }
        extensionWidgetContainer.addView(c20835916Yo, new LinearLayout.LayoutParams(-1, iDip2Px));
        C20835916Yo c20835916Yo2 = this.a;
        if (c20835916Yo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo2 = null;
        }
        c20835916Yo2.setGravity(16);
        C20835916Yo c20835916Yo3 = this.a;
        if (c20835916Yo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo3 = null;
        }
        c20835916Yo3.setOrientation(0);
        EventBusWrapper.register(this);
        if (!shouldShowAnchorExtension()) {
            refreshAnchorShow();
            return;
        }
        LinearLayout extensionWidgetContainer2 = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(extensionWidgetContainer2, new ACListenerS40S0100000_2(this, 3982));
        C20835916Yo c20835916Yo4 = this.a;
        if (c20835916Yo4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo4 = null;
        }
        c20835916Yo4.setRightIconListener(new ACListenerS48S0200000_36(this, component, 26));
        C16YZ publishExtensionDataContainer2 = extensionMisc.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer2 == null || (commerceModel = publishExtensionDataContainer2.getCommerceModel()) == null) {
            commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        String relatedHotSentence = commerceModel.getRelatedHotSentence();
        if (relatedHotSentence == null && (!shouldShowAnchorExtension() || (publishExtensionDataContainer = LIZIZ().getPublishExtensionDataContainer()) == null || (relatedHotSentence = publishExtensionDataContainer.getContributionHotSpot()) == null)) {
            relatedHotSentence = "";
        }
        this.d = relatedHotSentence;
        if (relatedHotSentence.length() > 0) {
            this.f = this.d;
            LJ();
        }
        String sentenceId = commerceModel.getSentenceId();
        if (sentenceId != null) {
            this.g = sentenceId;
        }
        if ((contentType == AVPublishContentType.Image || contentType == AVPublishContentType.Photo || contentType == AVPublishContentType.SLIDES) && ((value = extensionMisc.getExtensionDataRepo().getZipUrl().getValue()) == null || value.length() == 0)) {
            new C1502230p5O().LIZ("", this);
        } else {
            extensionMisc.getExtensionDataRepo().getZipUrl().observe(component, new AObjectS168S0100000_31(this, 83));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (this.f.length() > 0) {
            str = this.f;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_related_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.ui.HotSpotPublichExtension", "com.ss.android.ugc.aweme.shortvideo.ui.HotSpotPublichExtension", "onCreate", "(Lcom/ss/android/ugc/aweme/services/publish/AVPublishExtensionComponent;Lcom/ss/android/ugc/aweme/services/publish/AVPublishExtensionUIContainer;Landroid/os/Bundle;Lcom/ss/android/ugc/aweme/services/publish/AVPublishContentType;Lcom/ss/android/ugc/aweme/services/publish/PublishOutput;Lcom/ss/android/ugc/aweme/services/publish/ExtensionMisc;Lcom/ss/android/ugc/aweme/services/publish/IAVPublishExtension$Callback;)V", "0");
    }
}
