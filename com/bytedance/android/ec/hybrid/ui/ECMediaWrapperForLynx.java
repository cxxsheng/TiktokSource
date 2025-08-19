package com.bytedance.android.ec.hybrid.ui;

import X.C0N31;
import X.C0N4V;
import X.C0XNL;
import X.C587570MuO;
import X.C599430NWg;
import X.C626702Pu;
import X.InterfaceC589740Mxt;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.imagepipeline.common.Priority;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMediaWrapperForLynx extends AndroidView {
    public String a;
    public String b;
    public String c;
    public ECMediaType d;
    public final Lazy e;

    private final boolean getGoProductDetailOpt() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    public final void setAweme(String aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.c = aweme;
    }

    public final void setLiveData(String liveData) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        this.a = liveData;
    }

    public final void setVideoData(String videoData) {
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        this.b = videoData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMediaWrapperForLynx(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(107));
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.ui.ECMediaWrapperForLynx", "com_bytedance_android_ec_hybrid_ui_ECMediaWrapperForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMediaType(String mediaType) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        ECMediaType eCMediaType = ECMediaType.LIVE;
        if (Intrinsics.areEqual(mediaType, eCMediaType.getType())) {
            this.d = eCMediaType;
            return;
        }
        ECMediaType eCMediaType2 = ECMediaType.VIDEO;
        if (Intrinsics.areEqual(mediaType, eCMediaType2.getType())) {
            this.d = eCMediaType2;
            return;
        }
        ECMediaType eCMediaType3 = ECMediaType.PRODUCT;
        if (Intrinsics.areEqual(mediaType, eCMediaType3.getType())) {
            this.d = eCMediaType3;
            return;
        }
        ECMediaType eCMediaType4 = ECMediaType.INNERLIST;
        if (Intrinsics.areEqual(mediaType, eCMediaType4.getType())) {
            this.d = eCMediaType4;
            return;
        }
        ECMediaType eCMediaType5 = ECMediaType.DEEP_FEED;
        if (!Intrinsics.areEqual(mediaType, eCMediaType5.getType())) {
            return;
        }
        this.d = eCMediaType5;
    }

    public final void LIZIZ(View view, String str, final HashMap paramsMap) {
        C0N31 c0n31IHybridHostRouterService;
        int i;
        IHybridLynxHostService hybridLynxHostService;
        Context context;
        String str2;
        String str3;
        Map<String, ? extends Object> map;
        String strCreateJumpSourceBtmToken;
        String str4;
        Map map2;
        IHybridHostService iHybridHostServiceObtainECHostService;
        String str5;
        String str6;
        Map<String, ? extends Object> map3;
        String strCreateJumpSourceBtmToken2;
        String str7;
        Map map4;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray2;
        String strOptString;
        IHybridHostService iHybridHostServiceObtainECHostService2;
        InterfaceC589740Mxt iHybridHostFrescoService;
        String str8;
        String str9;
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService3 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService3 != null) {
            c0n31IHybridHostRouterService = iHybridHostServiceObtainECHostService3.IHybridHostRouterService();
        } else {
            c0n31IHybridHostRouterService = null;
        }
        ECMediaType eCMediaType = this.d;
        if (eCMediaType == null) {
            i = -1;
        } else {
            i = C0N4V.LIZ[eCMediaType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            Object obj = paramsMap.get("schema");
                            if ((obj instanceof String) && (str8 = (String) obj) != null) {
                                Object obj2 = paramsMap.get("extraData");
                                if (obj2 instanceof String) {
                                    str9 = (String) obj2;
                                } else {
                                    str9 = null;
                                }
                                Uri.Builder builderBuildUpon = Uri.parse(str8).buildUpon();
                                builderBuildUpon.appendQueryParameter("first_card_data", str9);
                                if (view != null && str != null) {
                                    ViewCompat.setTransitionName(view, str);
                                    int iGenerateViewId = View.generateViewId();
                                    view.setId(iGenerateViewId);
                                    SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.ec.hybrid.ui.ECMediaWrapperForLynx.enterDetail()");
                                    builderBuildUpon.appendQueryParameter("share_element_transition_name", str);
                                    builderBuildUpon.appendQueryParameter("share_element_view_id", String.valueOf(iGenerateViewId));
                                }
                                Uri uriBuild = builderBuildUpon.build();
                                if (c0n31IHybridHostRouterService != null) {
                                    Intrinsics.checkNotNull(uriBuild);
                                    if (c0n31IHybridHostRouterService.LIZ(uriBuild)) {
                                        Context context2 = getContext();
                                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                        if (c0n31IHybridHostRouterService.LIZJ(context2, uriBuild, false)) {
                                            return;
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                        }
                    } else {
                        Object obj3 = paramsMap.get("schema");
                        if ((obj3 instanceof String) && (str5 = (String) obj3) != null) {
                            Object obj4 = paramsMap.get("btm");
                            if (obj4 instanceof String) {
                                str6 = (String) obj4;
                            } else {
                                str6 = null;
                            }
                            Object obj5 = paramsMap.get("bcm");
                            if (obj5 instanceof Map) {
                                map3 = (Map) obj5;
                            } else {
                                map3 = null;
                            }
                            PageFinder pageFinderVia = PageFinder.via((View) this);
                            BcmParams bcmParamsFromMap = BcmParams.Companion.fromMap(map3);
                            if (str6 != null && pageFinderVia != null) {
                                strCreateJumpSourceBtmToken2 = BtmSDK.INSTANCE.createJumpSourceBtmToken(str6, pageFinderVia, bcmParamsFromMap);
                            } else {
                                strCreateJumpSourceBtmToken2 = null;
                            }
                            Uri uri = Uri.parse(str5);
                            Uri.Builder builderBuildUpon2 = uri.buildUpon();
                            if (view != null) {
                                int iGenerateViewId2 = View.generateViewId();
                                view.setId(iGenerateViewId2);
                                SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.ec.hybrid.ui.ECMediaWrapperForLynx.enterDetail()");
                                builderBuildUpon2.appendQueryParameter("share_element_view_id", String.valueOf(iGenerateViewId2));
                                if (strCreateJumpSourceBtmToken2 != null && strCreateJumpSourceBtmToken2.length() != 0) {
                                    builderBuildUpon2.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken2);
                                }
                                Lazy lazy = TransitionAnimationHelper.LIZ;
                                TransitionAnimationHelper.LJII(view, "deepFeed");
                            }
                            Uri uriBuild2 = builderBuildUpon2.build();
                            Object obj6 = paramsMap.get(Scene.SCENE_SERVICE);
                            if (obj6 instanceof String) {
                                str7 = (String) obj6;
                            } else {
                                str7 = null;
                            }
                            Object obj7 = paramsMap.get("extraParams");
                            if (obj7 instanceof Map) {
                                map4 = (Map) obj7;
                            } else {
                                map4 = null;
                            }
                            String queryParameter = uri.getQueryParameter("pre_product");
                            if (queryParameter != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(queryParameter)) != null && (jSONObjectOptJSONObject = jSONObjectOrNull.optJSONObject("cover_info")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("images")) != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("url_list")) != null && (strOptString = jSONArrayOptJSONArray2.optString(0)) != null && (iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService()) != null && (iHybridHostFrescoService = iHybridHostServiceObtainECHostService2.getIHybridHostFrescoService()) != null) {
                                iHybridHostFrescoService.LJFF(strOptString, Priority.IMMEDIATE, "ec_mall_infeed", "mall_infeed_product_image", new HashMap<>(), true, null, null, null);
                            }
                            if (c0n31IHybridHostRouterService != null) {
                                Intrinsics.checkNotNull(uriBuild2);
                                if (c0n31IHybridHostRouterService.LIZ(uriBuild2)) {
                                    Context context3 = getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                    if (c0n31IHybridHostRouterService.LIZJ(context3, uriBuild2, false)) {
                                        String string = uriBuild2.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        C626702Pu.LIZIZ(string, str7, map4);
                                        return;
                                    }
                                }
                                c0n31IHybridHostRouterService.LIZIZ(getContext(), uriBuild2.toString(), null);
                            }
                            String string2 = uriBuild2.toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            C626702Pu.LIZIZ(string2, str7, map4);
                            return;
                        }
                        return;
                    }
                } else {
                    Object obj8 = paramsMap.get("autoGoProductDetail");
                    if (!(obj8 instanceof Boolean)) {
                        obj8 = null;
                    }
                    if (view != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    Activity activityLIZ = C599430NWg.LIZ(context);
                    if (getGoProductDetailOpt() && Intrinsics.areEqual(obj8, Boolean.TRUE) && (iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService()) != null && !iHybridHostServiceObtainECHostService.isInMallTab(activityLIZ)) {
                        Lazy lazy2 = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LIZLLL(C587570MuO.LIZIZ, "auto go product detail failed, is not in mall tab");
                        return;
                    }
                    Object obj9 = paramsMap.get("schema");
                    if ((obj9 instanceof String) && (str2 = (String) obj9) != null) {
                        Object obj10 = paramsMap.get("btm");
                        if (obj10 instanceof String) {
                            str3 = (String) obj10;
                        } else {
                            str3 = null;
                        }
                        Object obj11 = paramsMap.get("bcm");
                        if (obj11 instanceof Map) {
                            map = (Map) obj11;
                        } else {
                            map = null;
                        }
                        PageFinder pageFinderVia2 = PageFinder.via((View) this);
                        BcmParams bcmParamsFromMap2 = BcmParams.Companion.fromMap(map);
                        if (str3 != null && pageFinderVia2 != null) {
                            strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken(str3, pageFinderVia2, bcmParamsFromMap2);
                        } else {
                            strCreateJumpSourceBtmToken = null;
                        }
                        Uri.Builder builderBuildUpon3 = Uri.parse(str2).buildUpon();
                        if (view != null) {
                            int iGenerateViewId3 = View.generateViewId();
                            view.setId(iGenerateViewId3);
                            SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.ec.hybrid.ui.ECMediaWrapperForLynx.enterDetail()");
                            builderBuildUpon3.appendQueryParameter("share_element_view_id", String.valueOf(iGenerateViewId3));
                            if (strCreateJumpSourceBtmToken != null && strCreateJumpSourceBtmToken.length() != 0) {
                                builderBuildUpon3.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                            }
                            Lazy lazy3 = TransitionAnimationHelper.LIZ;
                            TransitionAnimationHelper.LJII(view, "product");
                        }
                        Uri uriBuild3 = builderBuildUpon3.build();
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        Object obj12 = paramsMap.get(Scene.SCENE_SERVICE);
                        if (obj12 instanceof String) {
                            str4 = (String) obj12;
                        } else {
                            str4 = null;
                        }
                        Object obj13 = paramsMap.get("extraParams");
                        if (obj13 instanceof Map) {
                            map2 = (Map) obj13;
                        } else {
                            map2 = null;
                        }
                        if (c0n31IHybridHostRouterService != null) {
                            Intrinsics.checkNotNull(uriBuild3);
                            if (c0n31IHybridHostRouterService.LIZ(uriBuild3)) {
                                Context context4 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                if (c0n31IHybridHostRouterService.LIZJ(context4, uriBuild3, false)) {
                                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0Mw7
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Double d;
                                            Long lValueOf;
                                            Long l;
                                            C0N50 iHybridHostEventService;
                                            Double d2;
                                            HashMap<String, Object> map5 = paramsMap;
                                            long j = jCurrentTimeMillis2;
                                            long j2 = jCurrentTimeMillis;
                                            try {
                                                Object obj14 = map5.get("openTime");
                                                Unit unit = null;
                                                if ((obj14 instanceof Double) && (d = (Double) obj14) != null) {
                                                    long jDoubleValue = (long) d.doubleValue();
                                                    if (jDoubleValue <= 0) {
                                                        return;
                                                    }
                                                    Object obj15 = map5.get("jsbStartTime");
                                                    if ((obj15 instanceof Double) && (d2 = (Double) obj15) != null) {
                                                        lValueOf = Long.valueOf((long) d2.doubleValue());
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    Object obj16 = map5.get("jsb_end_time");
                                                    if (obj16 instanceof Long) {
                                                        l = (Long) obj16;
                                                    } else {
                                                        l = null;
                                                    }
                                                    IHybridHostService iHybridHostServiceObtainECHostService4 = ECHybrid.INSTANCE.obtainECHostService();
                                                    if (iHybridHostServiceObtainECHostService4 != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService4.getIHybridHostEventService()) != null) {
                                                        JSONObject jSONObject = new JSONObject();
                                                        jSONObject.putOpt("open_time", Long.valueOf(jDoubleValue));
                                                        jSONObject.putOpt("jsb_start_time", lValueOf);
                                                        jSONObject.putOpt("jsb_end_time", l);
                                                        jSONObject.putOpt("router_end_time", Long.valueOf(j));
                                                        jSONObject.putOpt(Scene.SCENE_SERVICE, "go_product_detail");
                                                        jSONObject.putOpt("page_name", map5.get("page_name"));
                                                        jSONObject.putOpt("router_start_time", Long.valueOf(j2));
                                                        jSONObject.putOpt("type", "use_method");
                                                        iHybridHostEventService.logV3("mall_enter_detail_time", jSONObject);
                                                        unit = Unit.INSTANCE;
                                                    }
                                                    Result.m1866constructorimpl(unit);
                                                }
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.ui.ECMediaWrapperForLynx$reportEnterProductTime$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                    });
                                    String string3 = uriBuild3.toString();
                                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                    C626702Pu.LIZIZ(string3, str4, map2);
                                    return;
                                }
                            }
                        }
                        if (c0n31IHybridHostRouterService != null) {
                            c0n31IHybridHostRouterService.LIZIZ(getContext(), uriBuild3.toString(), null);
                        }
                        String string4 = uriBuild3.toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                        C626702Pu.LIZIZ(string4, str4, map2);
                        return;
                    }
                    return;
                }
            } else {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if (childAt instanceof IHybridVideoBoxView) {
                        IHybridVideoBoxView iHybridVideoBoxView = (IHybridVideoBoxView) childAt;
                        if (iHybridVideoBoxView.LJ()) {
                            iHybridVideoBoxView.LIZIZ(null, paramsMap);
                            return;
                        }
                    }
                }
            }
        } else {
            int childCount2 = getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2 instanceof IHybridLiveBoxView) {
                    IHybridLiveBoxView iHybridLiveBoxView = (IHybridLiveBoxView) childAt2;
                    if (iHybridLiveBoxView.playing()) {
                        iHybridLiveBoxView.enterDetail(paramsMap);
                        return;
                    }
                }
            }
        }
        IHybridHostService iHybridHostServiceObtainECHostService4 = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService4 != null && (hybridLynxHostService = iHybridHostServiceObtainECHostService4.getHybridLynxHostService()) != null) {
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            ECMediaType eCMediaType2 = this.d;
            if (eCMediaType2 == null) {
                eCMediaType2 = ECMediaType.VIDEO;
            }
            String type = eCMediaType2.getType();
            String str10 = this.a;
            String str11 = "";
            if (str10 == null) {
                str10 = "";
            }
            String str12 = this.b;
            if (str12 == null) {
                str12 = "";
            }
            String str13 = this.c;
            if (str13 != null) {
                str11 = str13;
            }
            hybridLynxHostService.enterDetailByMediaWrapper(paramsMap, this, context5, type, str10, str12, str11);
        }
    }
}
