package X;

import android.app.Application;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.Button;
import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.GrouponInnerPushStruct;
import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.GrouponInnerPushWidgetData;
import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.TopBannerType;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009700cGz extends BaseBannerViewNormative {
    public final InterfaceC1009710cH0 a;
    public GrouponInnerPushWidgetData b;
    public boolean c;
    public boolean d;
    public C0YU2 e;
    public final Function0<Unit> f;

    public final InterfaceC1009710cH0 getCallback() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0YU2 c0yu2 = this.e;
        if (c0yu2 != null) {
            c0yu2.LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0YU2 c0yu2 = this.e;
        if (c0yu2 != null) {
            c0yu2.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        GrouponInnerPushStruct grouponInnerPushStruct;
        super.onWindowShow();
        GrouponInnerPushWidgetData grouponInnerPushWidgetData = this.b;
        GrouponInnerPushStruct grouponInnerPushStruct2 = null;
        if (grouponInnerPushWidgetData != null && (grouponInnerPushStruct = grouponInnerPushWidgetData.getGrouponInnerPushStruct()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, String> trackParams = grouponInnerPushStruct.getTrackParams();
            if (trackParams != null) {
                linkedHashMap.putAll(trackParams);
            }
            C1002310c54.LIZJ("life_bar_show", linkedHashMap);
        }
        GrouponInnerPushWidgetData grouponInnerPushWidgetData2 = this.b;
        if (grouponInnerPushWidgetData2 != null) {
            grouponInnerPushStruct2 = grouponInnerPushWidgetData2.getGrouponInnerPushStruct();
        }
        LIZIZ(grouponInnerPushStruct2, ImpressionData.Type.EXPOSE);
        InterfaceC1009710cH0 interfaceC1009710cH0 = this.a;
        if (interfaceC1009710cH0 != null) {
            interfaceC1009710cH0.onWindowShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        return new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
    }

    public final void LIZ(View view) {
        if (getContext() == null || view == null) {
            return;
        }
        int iDip2Px = (int) UIUtils.dip2Px(view.getContext(), 42);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iDip2Px;
        layoutParams.width = iDip2Px;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.inn.GrouponInnerPushWidget", "com_ss_android_ugc_aweme_bizmodule_common_innerpush_GrouponInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        String str;
        GrouponInnerPushStruct grouponInnerPushStruct;
        super.onWindowDismiss(z);
        if (this.c) {
            str = "click";
        } else if (z) {
            str = "slide";
        } else if (this.d) {
            str = "others";
        } else {
            str = "auto";
        }
        GrouponInnerPushWidgetData grouponInnerPushWidgetData = this.b;
        if (grouponInnerPushWidgetData != null) {
            grouponInnerPushStruct = grouponInnerPushWidgetData.getGrouponInnerPushStruct();
        } else {
            grouponInnerPushStruct = null;
        }
        if (grouponInnerPushStruct != null) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("bar_notice_disappear_reason", str));
            Map<String, String> trackParams = grouponInnerPushStruct.getTrackParams();
            if (trackParams != null) {
                mapMutableMapOf.putAll(trackParams);
            }
            C1002310c54.LIZJ("life_bar_disappear", mapMutableMapOf);
        }
        InterfaceC1009710cH0 interfaceC1009710cH0 = this.a;
        if (interfaceC1009710cH0 != null) {
            interfaceC1009710cH0.onWindowDismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        String text;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof GrouponInnerPushWidgetData)) {
            this.b = null;
            return;
        }
        GrouponInnerPushWidgetData grouponInnerPushWidgetData = (GrouponInnerPushWidgetData) content;
        this.b = grouponInnerPushWidgetData;
        String icon = grouponInnerPushWidgetData.getGrouponInnerPushStruct().getIcon();
        Integer topBannerType = grouponInnerPushWidgetData.getGrouponInnerPushStruct().getTopBannerType();
        int type = TopBannerType.LIVE.getType();
        if (topBannerType != null && topBannerType.intValue() == type) {
            View viewInflate = FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d2696, null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bd5);
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3z6_res_0x7f0ac27b);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o3z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            LiveCircleView liveCircleView = (LiveCircleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            Intrinsics.checkNotNull(viewInflate);
            setAvatarCustomView(viewInflate, 0.0d);
            LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            LIZ(simpleDraweeView);
            liveCircleView.l = true;
            liveCircleView.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"));
            ImFrescoUtils.INSTANCE.bindImage(simpleDraweeView, icon, "GrouponInnerPushWidget");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f084a18);
            C0YU2 c0yu2 = new C0YU2();
            this.e = c0yu2;
            c0yu2.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, liveCircleView);
            C0YU2 c0yu22 = this.e;
            if (c0yu22 != null) {
                c0yu22.LIZLLL(0);
            }
            C0YU2 c0yu23 = this.e;
            if (c0yu23 != null) {
                c0yu23.LJI();
            }
        } else {
            SmartImageView smartImageView = new SmartImageView(getContext());
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setBackground(AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f0849da));
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            frameLayout2.addView(smartImageView, new FrameLayout.LayoutParams(DuxUnitExtensionKt.dp2px(42), DuxUnitExtensionKt.dp2px(42), 17));
            frameLayout2.addView(frameLayout, new FrameLayout.LayoutParams(DuxUnitExtensionKt.dp2px(42), DuxUnitExtensionKt.dp2px(42), 17));
            setAvatarCustomView(frameLayout2, 0.0d);
            if (icon != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(icon);
                lightenImageRequestBuilderLoad.into(smartImageView);
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(DuxUnitExtensionKt.dp2px(4.0f));
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.display();
            }
        }
        String title = grouponInnerPushWidgetData.getGrouponInnerPushStruct().getTitle();
        String str = "";
        if (title == null) {
            title = "";
        }
        BaseBannerViewNormative.setTitleMain$default(this, title, 0, 2, null);
        String tagText = grouponInnerPushWidgetData.getGrouponInnerPushStruct().getTagText();
        if (tagText == null) {
            tagText = "";
        }
        BaseBannerViewNormative.setTitleNameTag$default(this, tagText, 0, 2, null);
        String description = grouponInnerPushWidgetData.getGrouponInnerPushStruct().getDescription();
        if (description != null) {
            str = description;
        }
        BaseBannerViewNormative.setDescriptionMain$default(this, str, false, 0, 6, null);
        Button button = grouponInnerPushWidgetData.getGrouponInnerPushStruct().getButton();
        if (button != null && (text = button.getText()) != null) {
            BaseBannerViewNormative.setTailText$default(this, text, false, false, 6, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1009700cGz(C1009730cH2 innerPushHandler, C978580bSn c978580bSn) {
        super(innerPushHandler);
        Intrinsics.checkNotNullParameter(innerPushHandler, "innerPushHandler");
        this.a = c978580bSn;
        this.f = new ALambdaS854S0100000_23(this, 258);
    }

    public static void LIZIZ(GrouponInnerPushStruct grouponInnerPushStruct, ImpressionData.Type type) {
        Boolean boolValueOf;
        FrequencyInfo frequencyData;
        String objectType;
        String objectSvrData;
        FrequencyInfo frequencyData2;
        List<String> actions;
        String objectIndex = null;
        if (grouponInnerPushStruct != null && (frequencyData2 = grouponInnerPushStruct.getFrequencyData()) != null && (actions = frequencyData2.getActions()) != null) {
            String lowerCase = type.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolValueOf = Boolean.valueOf(actions.contains(lowerCase));
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false)) {
            if (grouponInnerPushStruct != null) {
                frequencyData = grouponInnerPushStruct.getFrequencyData();
            } else {
                frequencyData = null;
            }
            if (frequencyData != null) {
                objectType = frequencyData.getObjectType();
            } else {
                objectType = null;
            }
            String strLJFF = C547560LSt.LJFF(objectType);
            if (frequencyData != null) {
                objectIndex = frequencyData.getObjectIndex();
            }
            String str = "";
            if (objectIndex == null) {
                objectIndex = "";
            }
            if (frequencyData != null && (objectSvrData = frequencyData.getObjectSvrData()) != null) {
                str = objectSvrData;
            }
            C984160bbn c984160bbnLIZ = C984150bbm.LIZ(new ImpressionData(type, strLJFF, objectIndex, str), 7);
            MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            msgUploadManager.LIZIZ(application, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c984160bbnLIZ.LIZ));
        }
    }
}
