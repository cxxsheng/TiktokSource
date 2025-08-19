package X;

import Y.ACListenerS18S0200000_4;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponCodeStatus;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiActivityInfo;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiCommodity;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiDetailCouponShareSetting;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiJoinActivityResponse;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.share.CouponSharePackage;
import com.ss.android.ugc.aweme.poi.share.shareParams.CouponCommandParams;
import com.ss.android.ugc.aweme.poi.ui.coupon.CouponReceiveSuccessTipDialog;
import com.ss.android.ugc.aweme.poi.ui.coupon.CouponShareDialog;
import com.ss.android.ugc.aweme.poi.ui.coupon.PoiExpCouponLayout;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.15zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20745015zp extends BaseDitoView<C947003gH> implements InterfaceC20745515zu, InterfaceC2217008fd {
    public PoiBundle v;
    public PoiDetail w;
    public C1909420zg9 x;
    public C13468058t y;
    public C20745415zt z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        C20745415zt c20745415zt = this.z;
        if (c20745415zt != null) {
            c20745415zt.unBindView();
        }
        C20745415zt c20745415zt2 = this.z;
        if (c20745415zt2 != null) {
            c20745415zt2.unBindModel();
        }
    }

    @Override // X.InterfaceC2217008fd
    public final void LJJIFFI() {
        PoiDetail poiDetail;
        final PoiStruct poiStruct;
        PoiActivityInfo poiActivityInfo;
        String shareUrl;
        Activity activityLIZ = C2320308wI.LIZ(this);
        if (activityLIZ != null && (poiDetail = this.w) != null && (poiStruct = poiDetail.poiStruct) != null && (poiActivityInfo = poiDetail.getPoiActivityInfo()) != null) {
            CouponInfo couponInfo = poiActivityInfo.getCouponInfo();
            Intrinsics.checkNotNullExpressionValue(couponInfo, "getCouponInfo(...)");
            PoiBundle poiBundle = this.v;
            String str = "";
            if (poiBundle != null) {
                String str2 = poiBundle.poiId;
            }
            String activityId = String.valueOf(poiActivityInfo.getCouponInfo().getActivityId());
            String couponId = String.valueOf(poiActivityInfo.getCouponInfo().getCouponId());
            PoiBundle poiBundle2 = this.v;
            Intrinsics.checkNotNull(poiBundle2);
            Intrinsics.checkNotNullParameter(activityId, "activityId");
            Intrinsics.checkNotNullParameter(couponId, "couponId");
            Intrinsics.checkNotNullParameter(poiBundle2, "poiBundle");
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("coupon");
            ShareInfo shareInfo = poiStruct.shareInfo;
            if (shareInfo != null) {
                shareUrl = shareInfo.getShareUrl();
            } else {
                shareUrl = null;
            }
            String strLIZ = C1280360jJX.LIZ(shareUrl);
            if (strLIZ == null) {
                strLIZ = "";
            }
            builder.getClass();
            builder.LJ = strLIZ;
            String str3 = poiStruct.poiName;
            if (str3 == null) {
                str3 = "";
            }
            builder.LIZJ = str3;
            String title = couponInfo.getTitle();
            if (title == null) {
                title = "";
            }
            builder.LIZLLL = title;
            String str4 = poiStruct.poiId;
            if (str4 != null) {
                str = str4;
            }
            builder.LIZIZ = str;
            CouponSharePackage couponSharePackage = new CouponSharePackage(builder, poiStruct, couponId, poiBundle2);
            Bundle extras = couponSharePackage.getExtras();
            extras.putString("app_name", activityLIZ.getString(R.string.app_name));
            extras.putString("thumb_url", FrescoHelper.LJIILL(couponInfo.getLogoImageUrl()));
            extras.putSerializable("video_cover", couponInfo.getLogoImageUrl());
            String string = activityLIZ.getString(R.string.__res_0x7f111f98);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str5 = String.format(string, Arrays.copyOf(new Object[]{poiStruct.poiName, couponInfo.getTitle()}, 2));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            extras.putString("share_text", str5);
            extras.putString("poi_id", poiStruct.poiId);
            extras.putString("enter_from", "poi_page");
            extras.putString("poi_name", poiStruct.poiName);
            extras.putString("activity_id", String.valueOf(couponInfo.getActivityId()));
            extras.putString("coupon_id", String.valueOf(couponInfo.getCouponId()));
            extras.putString("coupon_desc", couponInfo.getTitle());
            extras.putString("panel_name", "share_3row_panel");
            extras.putString("schema_type", "39");
            couponSharePackage.getExtras().putString("activity_id", activityId);
            SharePanelConfig.Builder builder2 = new SharePanelConfig.Builder();
            ShareDependService.LIZ.getClass();
            C20664215mn.LIZ(builder2, C1081320e8V.LIZ().LJJJI(couponSharePackage, "", -1, null));
            ShareProxyService.shareService().injectUniversalConfig(builder2, C1280360jJX.LIZIZ(activityLIZ), true);
            WechatChannel wechatChannel = new WechatChannel();
            CouponCommandParams couponCommandParams = CouponCommandParams.INSTANCE;
            builder2.addChannel(new CommandSharePlatformChannel(22, couponSharePackage, wechatChannel, (C20662215mT) null, couponCommandParams));
            builder2.addChannel(new CommandSharePlatformChannel(22, couponSharePackage, new QQChannel(), (C20662215mT) null, couponCommandParams));
            builder2.sharePackage(couponSharePackage);
            builder2.setSchemeType(22);
            builder2.listener(new C1094410eTc() { // from class: X.0eTg
                @Override // X.C1094410eTc, X.InterfaceC1093660eSP
                public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(context, "context");
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("share_poi_page");
                    mobClickObtain.setLabelName(channel.key());
                    EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                    eventJsonBuilder.addValuePair("poi_id", poiStruct.poiId);
                    mobClickObtain.setJsonObject(eventJsonBuilder.build());
                    MobClickHelper.onEvent(mobClickObtain);
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(C1280360jJX.LIZIZ(activityLIZ), builder2.build(), R.style.__res_0x7f120718));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        PoiActivityInfo poiActivityInfo;
        PoiStruct poiStruct;
        PoiExtension poiExtension;
        String str;
        PoiActivityInfo poiActivityInfo2;
        CouponInfo couponInfo;
        List<String> voucherReleaseAreas;
        String str2;
        PoiActivityInfo poiActivityInfo3;
        String str3;
        PoiExtension poiExtension2;
        super.LJJJJI();
        PoiDetail poiDetail = this.w;
        String str4 = null;
        t = 0;
        T t2 = 0;
        if (poiDetail != null && (poiExtension2 = poiDetail.poiExtension) != null) {
            poiActivityInfo = poiExtension2.poiActivityInfo;
        } else {
            poiActivityInfo = null;
        }
        if (poiActivityInfo != null) {
            C13468058t c13468058t = this.y;
            if (c13468058t != null) {
                if (poiDetail != null) {
                    poiStruct = poiDetail.poiStruct;
                    poiExtension = poiDetail.poiExtension;
                } else {
                    poiStruct = null;
                    poiExtension = null;
                }
                PoiBundle poiBundle = this.v;
                InterfaceC20745315zs interfaceC20745315zs = new InterfaceC20745315zs() { // from class: X.15zr
                    @Override // X.InterfaceC20745315zs
                    public final void LIZ(int i, String poiId) {
                        Intrinsics.checkNotNullParameter(poiId, "poiId");
                        C20745415zt c20745415zt = this.LIZ.z;
                        if (c20745415zt != null) {
                            c20745415zt.sendRequest(poiId, Integer.valueOf(i));
                        }
                    }
                };
                if (poiBundle != null) {
                    str = poiBundle.activityId;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    if (poiExtension != null && (poiActivityInfo3 = poiExtension.poiActivityInfo) != null) {
                        if (poiActivityInfo3.getCouponInfo() != null) {
                            String strValueOf = String.valueOf(poiActivityInfo3.getCouponInfo().getActivityId());
                            if (poiBundle != null) {
                                str3 = poiBundle.activityId;
                            } else {
                                str3 = null;
                            }
                            if (!TextUtils.equals(strValueOf, str3)) {
                                DmtToast.makeNeutralToast(c13468058t.getContext(), R.string.__res_0x7f111f8e).show();
                            }
                        }
                    } else {
                        DmtToast.makeNeutralToast(c13468058t.getContext(), R.string.__res_0x7f111f8e).show();
                        return;
                    }
                }
                if (poiExtension != null && (poiActivityInfo2 = poiExtension.poiActivityInfo) != null && (couponInfo = poiActivityInfo2.getCouponInfo()) != null) {
                    c13468058t.LIZ().setVisibility(0);
                    PoiExpCouponLayout poiExpCouponLayout = (PoiExpCouponLayout) c13468058t.LIZ();
                    if (poiStruct != null) {
                        voucherReleaseAreas = poiStruct.getVoucherReleaseAreas();
                    } else {
                        voucherReleaseAreas = null;
                    }
                    poiExpCouponLayout.getClass();
                    if (!C467460IEr.LIZ(C1006140cBF.LIZJ(), voucherReleaseAreas)) {
                        poiExpCouponLayout.setVisibility(8);
                        return;
                    }
                    poiExpCouponLayout.i = interfaceC20745315zs;
                    poiExpCouponLayout.h = poiBundle;
                    poiExpCouponLayout.g = couponInfo;
                    poiExpCouponLayout.b.setVisibility(0);
                    if (!TextUtils.isEmpty(couponInfo.validDateText)) {
                        poiExpCouponLayout.c.setVisibility(0);
                        poiExpCouponLayout.c.setText(couponInfo.validDateText);
                    } else {
                        poiExpCouponLayout.c.setVisibility(8);
                    }
                    poiExpCouponLayout.d.setText(couponInfo.getTitle());
                    if (couponInfo.getStatus() == CouponCodeStatus.StatusUnReceived.value) {
                        poiExpCouponLayout.e.setText(poiExpCouponLayout.getContext().getString(R.string.__res_0x7f111f9e));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiExpCouponLayout, new ACListenerS18S0200000_4(poiExpCouponLayout, poiExpCouponLayout, 301));
                    } else {
                        poiExpCouponLayout.LJ(couponInfo);
                    }
                    if (poiExpCouponLayout.f) {
                        return;
                    }
                    poiExpCouponLayout.f = true;
                    C20745815zx c20745815zx = new C20745815zx();
                    PoiBundle poiBundle2 = poiExpCouponLayout.h;
                    Intrinsics.checkNotNull(poiBundle2);
                    c20745815zx.LJI = poiBundle2.poiId;
                    c20745815zx.LIZLLL = "poi_page";
                    PoiBundle poiBundle3 = poiExpCouponLayout.h;
                    Intrinsics.checkNotNull(poiBundle3);
                    c20745815zx.LJIILJJIL = poiBundle3.previousPageExtra;
                    c20745815zx.LJIILLIIL = String.valueOf(couponInfo.getCouponId());
                    c20745815zx.LJIILL = "click_button";
                    c20745815zx.LJIIZILJ = C160P.LIZIZ(couponInfo.getStatus(), poiExpCouponLayout.getContext(), true);
                    c20745815zx.LJJI = C160P.LIZ(couponInfo);
                    PoiBundle poiBundle4 = poiExpCouponLayout.h;
                    Intrinsics.checkNotNull(poiBundle4);
                    c20745815zx.LIZ(poiBundle4.backendType);
                    PoiBundle poiBundle5 = poiExpCouponLayout.h;
                    Intrinsics.checkNotNull(poiBundle5);
                    c20745815zx.LJJIJ = poiBundle5.cityCode;
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        PoiBundle poiBundle6 = poiExpCouponLayout.h;
                        if (poiBundle6 != null && (str2 = poiBundle6.searchParams) != null) {
                            c20745815zx.LJJIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_params", str2));
                            t2 = c20745815zx;
                        }
                        callResult.value = t2;
                    }
                    callScope.getCallResult();
                    PoiMobUtils.LJJIIJ(new C20745915zy(c20745815zx));
                    return;
                }
                return;
            }
            return;
        }
        PoiBundle poiBundle7 = this.v;
        if (poiBundle7 != null) {
            str4 = poiBundle7.activityId;
        }
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f111f8e).show();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        C1909420zg9 c1909420zg9;
        PoiExtension poiExtension;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.w = poiDetail;
        Object obj3 = getDitoViewModel().z.get("card_style");
        if (obj3 instanceof C1909420zg9) {
            c1909420zg9 = (C1909420zg9) obj3;
        } else {
            c1909420zg9 = null;
        }
        this.x = c1909420zg9;
        PoiDetail poiDetail2 = this.w;
        if (poiDetail2 != null && (poiExtension = poiDetail2.poiExtension) != null && poiExtension.poiActivityInfo != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.y = new C13468058t(context);
            int[] iArrLIZ = C095L.LIZ(this.x);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            addView(this.y, layoutParams);
            C13468058t c13468058t = this.y;
            if (c13468058t != null) {
                c13468058t.setCardPadding(C095L.LIZIZ(this.x));
            }
            C13468058t c13468058t2 = this.y;
            if (c13468058t2 != null) {
                c13468058t2.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C095L.LIZJ(this.x), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            C20745415zt c20745415zt = new C20745415zt();
            this.z = c20745415zt;
            c20745415zt.bindModel(new C411670FyM());
            C20745415zt c20745415zt2 = this.z;
            if (c20745415zt2 != null) {
                c20745415zt2.LJJ(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20745015zp(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20745515zu
    public final void h60(Exception exc) {
        Activity activityLIZ = C2320308wI.LIZ(this);
        if (activityLIZ == null) {
            return;
        }
        if (exc instanceof ApiServerException) {
            DmtToast.makeNeutralToast(activityLIZ, ((ApiServerException) exc).getErrorMsg()).show();
        } else {
            DmtToast.makeNeutralToast(activityLIZ, activityLIZ.getString(R.string.__res_0x7f111f82)).show();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailCouponView", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC20745515zu
    public final void wR(PoiJoinActivityResponse poiJoinActivityResponse) {
        C20745115zq c20745115zqLIZJ;
        String str;
        CouponInfo couponInfo;
        Activity activityLIZ;
        boolean z;
        Boolean boolValueOf;
        PoiDetailCouponShareSetting poiDetailCouponShareSettingLIZ;
        PoiDetailCouponShareSetting poiDetailCouponShareSettingLIZ2;
        PoiCommodity poiCommodityLIZIZ;
        C947003gH model = getModel();
        String str2 = null;
        if (model != null) {
            c20745115zqLIZJ = model.LIZJ();
            if (c20745115zqLIZJ != null && (poiCommodityLIZIZ = c20745115zqLIZJ.LIZIZ()) != null) {
                str = poiCommodityLIZIZ.book_url;
            }
            if (poiJoinActivityResponse != null || (couponInfo = poiJoinActivityResponse.getCouponInfo()) == null || (activityLIZ = C2320308wI.LIZ(this)) == null) {
                return;
            }
            if (c20745115zqLIZJ != null && (poiDetailCouponShareSettingLIZ2 = c20745115zqLIZJ.LIZ()) != null && poiDetailCouponShareSettingLIZ2.shareFlag == 1) {
                z = true;
            } else {
                z = false;
            }
            boolean zLIZ = C041T.LIZ(str);
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            IMusicService iMusicService = (IMusicService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IMusicService.class));
            if (iMusicService != null) {
                boolValueOf = Boolean.valueOf(iMusicService.LJIL());
            } else {
                boolValueOf = null;
            }
            if (zLIZ) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CouponReceiveSuccessTipDialog(activityLIZ, couponInfo, true, str, z, this.v, this));
            } else if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CouponReceiveSuccessTipDialog(activityLIZ, couponInfo, false, str, z, this.v, this));
            } else if (z) {
                if (c20745115zqLIZJ != null && (poiDetailCouponShareSettingLIZ = c20745115zqLIZJ.LIZ()) != null) {
                    str2 = poiDetailCouponShareSettingLIZ.shareText;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CouponShareDialog(activityLIZ, str2, String.valueOf(couponInfo.getCouponId()), this.v, this));
            } else {
                DmtToast.makeNeutralToast(activityLIZ, activityLIZ.getString(R.string.__res_0x7f111f9b)).show();
            }
            ServiceManager serviceManager2 = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
            IMusicService iMusicService2 = (IMusicService) ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(IMusicService.class));
            if (iMusicService2 != null) {
                iMusicService2.LJIJJLI();
            }
            C13468058t c13468058t = this.y;
            if (c13468058t != null) {
                ((PoiExpCouponLayout) c13468058t.LIZ()).LJ(couponInfo);
                return;
            }
            return;
        }
        c20745115zqLIZJ = null;
        str = null;
        if (poiJoinActivityResponse != null) {
        }
    }
}
