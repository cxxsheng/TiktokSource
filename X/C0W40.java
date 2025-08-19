package X;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS293S0300000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0W40, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W40 extends FeedKtAsyncPresenter {
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        getQuery().LJJ(new ALambdaS850S0100000_19(this, 427));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJIZL(int i) {
        getQuery().LJJ(new ALambdaS850S0100000_19(this, 427));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJJJJLI(java.lang.String r6) {
        /*
            r5 = this;
            r1 = 0
            if (r6 == 0) goto Lb
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L21
            if (r0 != 0) goto Lb
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            if (r0 == 0) goto L14
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L21
            r0.<init>()     // Catch: java.lang.Exception -> L21
            goto L1d
        L14:
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> L21
            r0.<init>(r6)     // Catch: java.lang.Exception -> L21
            org.json.JSONObject r0 = r0.optJSONObject(r1)     // Catch: java.lang.Exception -> L21
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L21
            return r0
        L21:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.eco.fri5.eco25"
            java.lang.String r0 = "gjsonobj1fjsonar"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0W40.LJJJJLI(java.lang.String):org.json.JSONObject");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        CommerceLabelStruct ecomFriendBoughtLabel;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (ecomFriendBoughtLabel = aweme.getEcomFriendBoughtLabel()) != null) {
            getQuery().LJJ(new ALambdaS293S0300000_19(this, qModel, ecomFriendBoughtLabel, 9));
        }
    }

    public final void LJJJJLL(final QModel qModel, final CommerceLabelStruct commerceLabelStruct) throws Resources.NotFoundException {
        VideoItemParams videoItemParams;
        Aweme aweme;
        AnchorInfo anchorInfo;
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(getQContext().activity(), R.style.__res_0x7f1206ec);
        bottomSheetDialog.setContentView(R.layout.__res_0x7f0d08d6);
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.xzr);
        Context context = getQContext().context();
        if (context != null) {
            try {
                Object systemService = context.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getRealMetrics(displayMetrics);
                int i = displayMetrics.heightPixels;
                Object systemService2 = context.getSystemService("window");
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay2 = ((WindowManager) systemService2).getDefaultDisplay();
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                defaultDisplay2.getMetrics(displayMetrics2);
                if (i != displayMetrics2.heightPixels) {
                    Context context2 = getQContext().context();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    int i2 = Settings.Secure.getInt(context2.getContentResolver(), "navigation_gesture_on", 0);
                    int i3 = Settings.Global.getInt(context2.getContentResolver(), "force_fsg_nav_bar", 0);
                    if (i2 == 0 && i3 == 0 && viewFindViewById != null) {
                        viewFindViewById.setPadding(0, 0, 0, viewFindViewById.getPaddingBottom() / 2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.eco.fri5.win4", "isnavbars", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        TextView textView = (TextView) bottomSheetDialog.findViewById(R.id.jk__res_0x7f0a4192);
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setHighlightColor(0);
        }
        String string = getQContext().context().getResources().getString(R.string.__res_0x7f111be6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String extra = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            extra = anchorInfo.getExtra();
        }
        final JSONObject jSONObjectLJJJJLI = LJJJJLI(extra);
        if (textView != null) {
            SpannableString spannableString = new SpannableString(string);
            final Context context3 = getQContext().context();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(context3, bottomSheetDialog, qModel, jSONObjectLJJJJLI, commerceLabelStruct) { // from class: X.0W63
                public final Context a;
                public final BottomSheetDialog b;
                public final QModel c;
                public final JSONObject d;
                public final CommerceLabelStruct e;

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f0608ec));
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View p0) {
                    Aweme aweme2;
                    String string2;
                    String aid;
                    String str;
                    String strOptString;
                    String strOptString2;
                    String strOptString3;
                    VideoItemParams videoItemParams2;
                    VideoItemParams videoItemParams3;
                    Aweme aweme3;
                    VideoItemParams videoItemParams4;
                    Aweme aweme4;
                    Long l;
                    VideoItemParams videoItemParams5;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.b.dismiss();
                    C0W64 shareEventDataService = C1027220cjF.LIZIZ().getShareEventDataService();
                    QModel qModel2 = this.c;
                    Aweme aweme5 = null;
                    if ((qModel2 instanceof VideoItemParams) && (videoItemParams5 = (VideoItemParams) qModel2) != null) {
                        aweme2 = videoItemParams5.getAweme();
                    } else {
                        aweme2 = null;
                    }
                    String strLIZ = shareEventDataService.LIZ(aweme2);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
                    QModel qModel3 = this.c;
                    if ((qModel3 instanceof VideoItemParams) && (videoItemParams4 = (VideoItemParams) qModel3) != null && (aweme4 = videoItemParams4.getAweme()) != null && (l = aweme4.authorUserId) != null) {
                        string2 = l.toString();
                    } else {
                        string2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", string2);
                    QModel qModel4 = this.c;
                    if ((qModel4 instanceof VideoItemParams) && (videoItemParams3 = (VideoItemParams) qModel4) != null && (aweme3 = videoItemParams3.getAweme()) != null) {
                        aid = aweme3.getAid();
                    } else {
                        aid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    CommerceLabelStruct commerceLabelStruct2 = this.e;
                    if (commerceLabelStruct2 != null) {
                        str = commerceLabelStruct2.labelText;
                    } else {
                        str = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("tag_name", str);
                    JSONObject jSONObject = this.d;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("product_id");
                    } else {
                        strOptString = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("product_id", strOptString);
                    JSONObject jSONObject2 = this.d;
                    if (jSONObject2 != null) {
                        strOptString2 = jSONObject2.optString(MiPushMessage.KEY_TITLE);
                    } else {
                        strOptString2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("product_name", strOptString2);
                    JSONObject jSONObject3 = this.d;
                    if (jSONObject3 != null) {
                        strOptString3 = jSONObject3.optString("elastic_title");
                    } else {
                        strOptString3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("cart_name", strOptString3);
                    eventMapBuilderNewBuilder.appendParam("enter_from", strLIZ);
                    C0W64 shareEventDataService2 = C1027220cjF.LIZIZ().getShareEventDataService();
                    QModel qModel5 = this.c;
                    if ((qModel5 instanceof VideoItemParams) && (videoItemParams2 = (VideoItemParams) qModel5) != null) {
                        aweme5 = videoItemParams2.getAweme();
                    }
                    eventMapBuilderNewBuilder.appendParam("shop_id", shareEventDataService2.LJII(aweme5));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_friends_ecom_tag_settings", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ecom.friend.EcomTagFriendPresenter", "com.ss.android.ugc.aweme.feed.ecom.friend.EcomTagFriendPresenter$TextClick", "onClick", "(Landroid/view/View;)V", "0");
                    Intent intent = new Intent(this.a, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
                    intent.setData(Uri.parse(O.C("aweme://privacy/setting?default_open=live_privacy_setting_goods_to_friend&previous_page=homepage_hot&enter_from=", strLIZ)));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a, intent);
                }

                {
                    Intrinsics.checkNotNullParameter(context3, "context");
                    Intrinsics.checkNotNullParameter(bottomSheetDialog, "dialog");
                    this.a = context3;
                    this.b = bottomSheetDialog;
                    this.c = qModel;
                    this.d = jSONObjectLJJJJLI;
                    this.e = commerceLabelStruct;
                }
            }, string.length() - 3, string.length(), 33);
            textView.setText(spannableString);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
    }
}
