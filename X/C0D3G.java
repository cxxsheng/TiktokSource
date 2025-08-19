package X;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECDetailParamsCheckHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.ProductLeaderBoardEntryStruct;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.model.ECAnchorV3ExtraData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D3G, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D3G extends ConstraintLayout implements InterfaceC339800DDr {
    public final SimpleDraweeView a;
    public final TextView b;
    public final TextView c;
    public final LinearLayout d;
    public final SimpleDraweeView e;
    public final SimpleDraweeView f;
    public final TextView g;
    public String h;
    public final View i;
    public final ViewGroup j;
    public Function0<Unit> k;

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    public final void setOnClickCallBack(Function0<Unit> function0) {
        this.k = function0;
    }

    public /* synthetic */ C0D3G(Context context) {
        this(context, null, 0);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.AnchorV3RankInfoLayout", "com_bytedance_android_shopping_anchorv3_detail_widget_AnchorV3RankInfoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D3G(Context context, AttributeSet attributeSet, int i) {
        View viewLIZ;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C337190D3q.LIZ()) {
            viewLIZ = ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0cb0, this, true);
        } else {
            viewLIZ = C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0cb0, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.rmz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.aqe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.a = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.aq8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.aq6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.aq7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.aqf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.e = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.ap__res_0x7f0a091f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aqh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.aq9);
    }

    public final void D1(ProductLeaderBoardEntryStruct leaderBoardEntry, final AnchorV3Param anchorV3Param, boolean z, final String str) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(leaderBoardEntry, "leaderBoardEntry");
        this.h = leaderBoardEntry.getSchema();
        ECUrlModel icon = leaderBoardEntry.getIcon();
        if (icon != null) {
            ViewGroup.LayoutParams layoutParams4 = this.a.getLayoutParams();
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams3.height = C357840Dtj.LIZIZ(Integer.valueOf(icon.getHeight()));
                layoutParams3.width = C357840Dtj.LIZIZ(Integer.valueOf(icon.getWidth()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams3);
            }
            ECFrescoHelper.bindImage(this.a, icon);
        } else {
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06081f));
            this.b.setTypeface(Typeface.DEFAULT_BOLD);
            TextView textView = this.b;
            ViewGroup.LayoutParams layoutParams5 = textView.getLayoutParams();
            if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                marginLayoutParams.leftMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
            }
        }
        if (leaderBoardEntry.getRankIcon() != null) {
            this.d.setVisibility(8);
            ECUrlModel rankIcon = leaderBoardEntry.getRankIcon();
            if (rankIcon != null) {
                ViewGroup.LayoutParams layoutParams6 = this.e.getLayoutParams();
                if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                    layoutParams2.height = C357840Dtj.LIZIZ(Integer.valueOf(rankIcon.getHeight()));
                    layoutParams2.width = C357840Dtj.LIZIZ(Integer.valueOf(rankIcon.getWidth()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams2);
                }
                ECFrescoHelper.bindImage(this.e, rankIcon);
                Integer rankStyle = leaderBoardEntry.getRankStyle();
                if (rankStyle != null && rankStyle.intValue() != 0) {
                    TextView textView2 = this.g;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    TextView textView3 = this.g;
                    if (textView3 != null) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context), R.color.__res_0x7f06087b));
                    }
                    TextView textView4 = this.g;
                } else {
                    TextView textView5 = this.g;
                    if (textView5 != null) {
                        textView5.setVisibility(8);
                    }
                }
            }
        } else {
            Integer rank = leaderBoardEntry.getRank();
            if (rank != null && (iIntValue = rank.intValue()) > 0 && C337620D5h.LIZJ(leaderBoardEntry.getSchema())) {
                this.c.setText("TOP" + iIntValue);
                this.c.setTypeface(Typeface.DEFAULT_BOLD);
                this.d.setVisibility(0);
            }
        }
        TextView textView6 = this.b;
        String content = leaderBoardEntry.getContent();
        if (content == null) {
            content = "";
        }
        textView6.setText(content);
        if (!z) {
            ECUrlModel bgIcon = leaderBoardEntry.getBgIcon();
            if (bgIcon != null) {
                ViewGroup.LayoutParams layoutParams7 = this.f.getLayoutParams();
                if ((layoutParams7 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams7) != null) {
                    layoutParams.width = (layoutParams.height * bgIcon.getWidth()) / bgIcon.getHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams);
                }
                ECFrescoHelper.bindImage(this.f, bgIcon);
                this.f.setVisibility(0);
                TextView textView7 = this.b;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context2), R.color.__res_0x7f06087b));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0D3E
                @Override // X.AbstractViewOnClickListenerC324150CgU
                public final void LIZ(View v) throws JSONException {
                    ECAnchorV3ExtraData anchorV3ExtraData;
                    String promotionLogId;
                    Intrinsics.checkNotNullParameter(v, "v");
                    C0D3G c0d3g = this.g;
                    ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                    String str2 = c0d3g.h;
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    c0d3g.h = eCUrlUtil.replaceOrAppend(str2, "enter_from", "product_detail");
                    AnchorV3Param anchorV3Param2 = anchorV3Param;
                    String entranceInfo = null;
                    if (anchorV3Param2 != null) {
                        entranceInfo = anchorV3Param2.getEntranceInfo();
                    }
                    C0D3G c0d3g2 = this.g;
                    try {
                        JSONObject jSONObject = new JSONObject(entranceInfo);
                        String str4 = c0d3g2.h;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String strOptString = jSONObject.optString("carrier_source", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String strReplaceOrAppend = eCUrlUtil.replaceOrAppend(str4, "previous_page", strOptString);
                        c0d3g2.h = strReplaceOrAppend;
                        if (strReplaceOrAppend == null) {
                            strReplaceOrAppend = "";
                        }
                        String strOptString2 = jSONObject.optString("search_params", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        c0d3g2.h = eCUrlUtil.replaceOrAppend(strReplaceOrAppend, "search_params", strOptString2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.AnchorV3RankInfoLayout$bind$8", "docl", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c25937.d18117", Boolean.TRUE);
                    btmItemBuilder.withView(v);
                    String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                    ECRouterService.INSTANCE.openSchema(this.g.getContext(), this.g.h);
                    ECDetailParamsCheckHelper eCDetailParamsCheckHelper = ECDetailParamsCheckHelper.INSTANCE;
                    String str5 = this.g.h;
                    AnchorV3Param anchorV3Param3 = anchorV3Param;
                    if (anchorV3Param3 != null && (anchorV3ExtraData = anchorV3Param3.getAnchorV3ExtraData()) != null && (promotionLogId = anchorV3ExtraData.getPromotionLogId()) != null) {
                        str3 = promotionLogId;
                    }
                    eCDetailParamsCheckHelper.checkRankParams(str5, "enter_rank_list", str3, null);
                    C0D4L c0d4l = C0D4L.LIZ;
                    Context context3 = this.g.getContext();
                    c0d4l.getClass();
                    C0D4L.LJFF(context3, strCreateBtmId);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 3);
                }
            });
            return;
        }
        this.f.setVisibility(8);
        if (C337620D5h.LIZJ(leaderBoardEntry.getSchema())) {
            this.i.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0D3F
                @Override // X.AbstractViewOnClickListenerC324150CgU
                public final void LIZ(View v) {
                    String entranceInfo;
                    String strCreateJumpSourceBtmToken;
                    Intrinsics.checkNotNullParameter(v, "v");
                    C0D3G c0d3g = this.g;
                    ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                    String str2 = c0d3g.h;
                    if (str2 == null) {
                        str2 = "";
                    }
                    c0d3g.h = eCUrlUtil.replaceOrAppend(str2, "enter_from", "product_flow_page");
                    AnchorV3Param anchorV3Param2 = anchorV3Param;
                    String string = null;
                    if (anchorV3Param2 != null) {
                        entranceInfo = anchorV3Param2.getEntranceInfo();
                    } else {
                        entranceInfo = null;
                    }
                    C0D3G c0d3g2 = this.g;
                    try {
                        JSONObject jSONObject = new JSONObject(entranceInfo);
                        String str3 = c0d3g2.h;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String strOptString = jSONObject.optString("carrier_source", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String strReplaceOrAppend = eCUrlUtil.replaceOrAppend(str3, "previous_page", strOptString);
                        c0d3g2.h = strReplaceOrAppend;
                        if (strReplaceOrAppend == null) {
                            strReplaceOrAppend = "";
                        }
                        String strOptString2 = jSONObject.optString("search_params", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        c0d3g2.h = eCUrlUtil.replaceOrAppend(strReplaceOrAppend, "search_params", strOptString2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.AnchorV3RankInfoLayout$bind$7", "docl", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    String str4 = str;
                    if (str4 != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via((View) this.g);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str4, pageFinderVia, null);
                    } else {
                        strCreateJumpSourceBtmToken = null;
                    }
                    ECRouterService eCRouterService = ECRouterService.INSTANCE;
                    Context context3 = this.g.getContext();
                    C0D3G c0d3g3 = this.g;
                    String str5 = c0d3g3.h;
                    c0d3g3.getClass();
                    if (str5 != null) {
                        if (strCreateJumpSourceBtmToken == null) {
                            string = str5;
                        } else {
                            Uri.Builder builderBuildUpon = Uri.parse(str5).buildUpon();
                            builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                            string = builderBuildUpon.toString();
                        }
                    }
                    eCRouterService.openSchema(context3, string);
                    Function0<Unit> function0 = this.g.k;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 3);
                }
            });
            return;
        }
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, new ConstraintLayout.LayoutParams(-1, -2));
        }
        this.i.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
    }
}
