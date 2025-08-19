package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEventKt;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.newdetail.component.PoiMerchantFollowData;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0957, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0957 extends BaseDitoView<C946703gE> {
    public int A;
    public View B;
    public DmtTextView C;
    public AppCompatImageView D;
    public LinearLayout E;
    public CircleImageView F;
    public AppCompatImageView G;
    public DmtTextView H;
    public DmtTextView I;

    /* renamed from: J, reason: collision with root package name */
    public DmtTextView f1311J;
    public PoiBundle v;
    public PoiDetail w;
    public C1909420zg9 x;
    public boolean y;
    public boolean z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final String getCollectSchema() {
        String strLIZLLL;
        String string;
        View view = this.B;
        if (view != null) {
            strLIZLLL = C1008860cFd.LIZLLL(view, "c915985.d10027", null, null, false, false, 60);
        } else {
            strLIZLLL = null;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to("card_type", "follow_business"));
        if (C207531162s.LIZJ(getDitoViewModel().z) && (string = PublishEventKt.getString(getDitoViewModel().z, "guide_schema")) != null) {
            return C028Y.LIZIZ(AnonymousClass0958.LIZ(string, "source_btm_token", strLIZLLL), listListOf);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://favorite?enter_from=poi_page&enter_method=click_favourite_hint&tab_name=location&source_btm_token=");
        sb.append(strLIZLLL);
        return C028Y.LIZ(StringBuilderCache.release(sb), listListOf);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        PoiMerchantFollowData poiMerchantFollowDataLIZJ;
        PoiMerchantFollowData poiMerchantFollowDataLIZJ2;
        super.LJJJJI();
        getDataCenter().LJJJJZ(1, "insert_component_type").setValue(new JSONObject().put("insert_component_type", "poi_detail_merchant_follow"));
        boolean followed = false;
        if (this.z) {
            this.z = false;
            C946703gE model = getModel();
            if (model != null && (poiMerchantFollowDataLIZJ2 = model.LIZJ()) != null) {
                DmtTextView dmtTextView = this.C;
                if (dmtTextView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS18S0200000_4(dmtTextView, this, 275));
                }
                AppCompatImageView appCompatImageView = this.D;
                if (appCompatImageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS16S0200000_2(appCompatImageView, this, 833));
                }
                LinearLayout linearLayout = this.E;
                if (linearLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS6S0300000_4(linearLayout, this, poiMerchantFollowDataLIZJ2, 64));
                }
                FrescoHelper.bindGifImage((RemoteImageView) this.F, poiMerchantFollowDataLIZJ2.getAvatarUrl(), (ControllerListener<ImageInfo>) null, true);
                if (poiMerchantFollowDataLIZJ2.getCertified()) {
                    AppCompatImageView appCompatImageView2 = this.G;
                    if (appCompatImageView2 != null) {
                        appCompatImageView2.setVisibility(0);
                    }
                } else {
                    AppCompatImageView appCompatImageView3 = this.G;
                    if (appCompatImageView3 != null) {
                        appCompatImageView3.setVisibility(4);
                    }
                }
                DmtTextView dmtTextView2 = this.H;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(poiMerchantFollowDataLIZJ2.getName());
                }
                DmtTextView dmtTextView3 = this.I;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(poiMerchantFollowDataLIZJ2.getContent());
                }
                LJJJLL(poiMerchantFollowDataLIZJ2.getFollowed());
                DmtTextView dmtTextView4 = this.f1311J;
                if (dmtTextView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS18S0200000_4(dmtTextView4, this, 276));
                }
            }
            TimonTransmit.android_view_View_post(this, new RunnableC1423505aw(this));
            return;
        }
        C946703gE model2 = getModel();
        if (model2 != null && (poiMerchantFollowDataLIZJ = model2.LIZJ()) != null) {
            followed = poiMerchantFollowDataLIZJ.getFollowed();
        }
        LJJJLL(followed);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        C1909420zg9 c1909420zg9;
        View viewLIZ;
        DmtTextView dmtTextView;
        AppCompatImageView appCompatImageView;
        LinearLayout linearLayout;
        CircleImageView circleImageView;
        AppCompatImageView appCompatImageView2;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        DmtTextView dmtTextView4;
        Paint paint;
        Paint paint2;
        DmtTextView dmtTextView5;
        RoundedLinearLayout roundedLinearLayout;
        C1299540joT c1299540joT;
        super.onCreate();
        EventBusWrapper.register(this);
        Object obj = getDitoViewModel().z.get("poi_bundle");
        Paint paint3 = null;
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
        Object obj4 = getDitoViewModel().z.get("inflater_manager");
        if ((obj4 instanceof C1299540joT) && (c1299540joT = (C1299540joT) obj4) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewLIZ = c1299540joT.LIZ(context, R.layout.__res_0x7f0d2891, this);
        } else {
            viewLIZ = null;
        }
        this.B = viewLIZ;
        if (viewLIZ != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t61);
        } else {
            dmtTextView = null;
        }
        this.C = dmtTextView;
        View view = this.B;
        if (view != null) {
            appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t6x);
        } else {
            appCompatImageView = null;
        }
        this.D = appCompatImageView;
        View view2 = this.B;
        if (view2 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t6y);
        } else {
            linearLayout = null;
        }
        this.E = linearLayout;
        View view3 = this.B;
        if (view3 != null) {
            circleImageView = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.t6u);
        } else {
            circleImageView = null;
        }
        this.F = circleImageView;
        View view4 = this.B;
        if (view4 != null) {
            appCompatImageView2 = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.t6w);
        } else {
            appCompatImageView2 = null;
        }
        this.G = appCompatImageView2;
        View view5 = this.B;
        if (view5 != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.t60);
        } else {
            dmtTextView2 = null;
        }
        this.H = dmtTextView2;
        View view6 = this.B;
        if (view6 != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.t6z);
        } else {
            dmtTextView3 = null;
        }
        this.I = dmtTextView3;
        View view7 = this.B;
        if (view7 != null) {
            dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.t6v);
        } else {
            dmtTextView4 = null;
        }
        this.f1311J = dmtTextView4;
        int[] iArrLIZ = C095L.LIZ(this.x);
        int[] iArrLIZIZ = C095L.LIZIZ(this.x);
        int iLIZJ = C095L.LIZJ(this.x);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        addView(this.B, layoutParams);
        View view8 = this.B;
        if (view8 != null) {
            view8.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view9 = this.B;
        if ((view9 instanceof RoundedLinearLayout) && (roundedLinearLayout = (RoundedLinearLayout) view9) != null) {
            roundedLinearLayout.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        DmtTextView dmtTextView6 = this.C;
        if (dmtTextView6 != null) {
            paint = dmtTextView6.getPaint();
        } else {
            paint = null;
        }
        LJJJLIIL(LivePhotoEditExperiments.DEFAULT, paint);
        DmtTextView dmtTextView7 = this.H;
        if (dmtTextView7 != null) {
            paint2 = dmtTextView7.getPaint();
        } else {
            paint2 = null;
        }
        LJJJLIIL(LivePhotoEditExperiments.DEFAULT, paint2);
        DmtTextView dmtTextView8 = this.f1311J;
        if (dmtTextView8 != null) {
            paint3 = dmtTextView8.getPaint();
        }
        LJJJLIIL(LivePhotoEditExperiments.DEFAULT, paint3);
        DmtTextView dmtTextView9 = this.C;
        if (dmtTextView9 != null) {
            C1111404Gf.LIZ(dmtTextView9, 12.0f);
        }
        DmtTextView dmtTextView10 = this.H;
        if (dmtTextView10 != null) {
            C1111404Gf.LIZ(dmtTextView10, 14.0f);
        }
        DmtTextView dmtTextView11 = this.I;
        if (dmtTextView11 != null) {
            C1111404Gf.LIZ(dmtTextView11, 12.0f);
        }
        DmtTextView dmtTextView12 = this.f1311J;
        if (dmtTextView12 != null) {
            C1111404Gf.LIZ(dmtTextView12, 14.0f);
        }
        if (AnonymousClass0979.LIZ() && (dmtTextView5 = this.f1311J) != null) {
            C1111104Gc.LIZ(64, 28, dmtTextView5);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C20744015zf event) {
        String str;
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        PoiBundle poiBundle = this.v;
        if (poiBundle == null || event.LIZ == 0 || !event.LJ) {
            return;
        }
        PoiStruct poiStruct = event.LIZIZ;
        if (poiStruct != null) {
            str = poiStruct.poiId;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, poiBundle.poiId) && (view = this.B) != null && view.getVisibility() == 8) {
            TimonTransmit.android_view_View_post(this, new RunnableC1423505aw(this));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiMerchantFollowDitoView", "com_ss_android_ugc_aweme_newdetail_component_PoiMerchantFollowDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJLL(boolean z) {
        Drawable drawableShapeDrawable;
        DmtTextView dmtTextView = this.f1311J;
        if (dmtTextView != null) {
            if (z) {
                drawableShapeDrawable = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(this, 527));
            } else {
                drawableShapeDrawable = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(this, 528));
            }
            dmtTextView.setBackground(drawableShapeDrawable);
        }
        CharSequence text = null;
        if (z) {
            DmtTextView dmtTextView2 = this.f1311J;
            if (dmtTextView2 != null) {
                Context context = getContext();
                if (context != null) {
                    text = context.getText(R.string.__res_0x7f116916);
                }
                dmtTextView2.setText(text);
            }
            DmtTextView dmtTextView3 = this.f1311J;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06023b));
                return;
            }
            return;
        }
        DmtTextView dmtTextView4 = this.f1311J;
        if (dmtTextView4 != null) {
            Context context2 = getContext();
            if (context2 != null) {
                text = context2.getText(R.string.__res_0x7f116914);
            }
            dmtTextView4.setText(text);
        }
        DmtTextView dmtTextView5 = this.f1311J;
        if (dmtTextView5 == null) {
            return;
        }
        dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060226));
    }

    public final void LJJJJZI(String str) {
        String str2;
        String str3;
        String str4;
        String backendType;
        String poiId;
        String merchantUserid;
        String merchantUserid2;
        PoiMerchantFollowData poiMerchantFollowDataLIZJ;
        PoiMerchantFollowData poiMerchantFollowDataLIZJ2;
        PoiMerchantFollowData poiMerchantFollowDataLIZJ3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_button");
        PoiBundle poiBundle = this.v;
        String merchantAccountId = null;
        if (poiBundle != null) {
            str2 = poiBundle.from;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str2);
        PoiBundle poiBundle2 = this.v;
        if (poiBundle2 != null) {
            str3 = poiBundle2.enterMethod;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", str3);
        PoiBundle poiBundle3 = this.v;
        if (poiBundle3 != null) {
            str4 = poiBundle3.sessionId;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str4);
        PoiDetail poiDetail = this.w;
        if (poiDetail != null) {
            backendType = poiDetail.getBackendType();
        } else {
            backendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendType);
        PoiDetail poiDetail2 = this.w;
        if (poiDetail2 != null) {
            poiId = poiDetail2.getPoiId();
        } else {
            poiId = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
        C946703gE model = getModel();
        if (model != null && (poiMerchantFollowDataLIZJ3 = model.LIZJ()) != null) {
            merchantUserid = poiMerchantFollowDataLIZJ3.getMerchantUserid();
        } else {
            merchantUserid = null;
        }
        eventMapBuilderNewBuilder.appendParam("merchant_user_id", merchantUserid);
        C946703gE model2 = getModel();
        if (model2 != null && (poiMerchantFollowDataLIZJ2 = model2.LIZJ()) != null) {
            merchantUserid2 = poiMerchantFollowDataLIZJ2.getMerchantUserid();
        } else {
            merchantUserid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", merchantUserid2);
        C946703gE model3 = getModel();
        if (model3 != null && (poiMerchantFollowDataLIZJ = model3.LIZJ()) != null) {
            merchantAccountId = poiMerchantFollowDataLIZJ.getMerchantAccountId();
        }
        eventMapBuilderNewBuilder.appendParam("account_id", merchantAccountId);
        eventMapBuilderNewBuilder.appendParam("button_type", "follow_type");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    public final void LJJJLIIL(int i, Paint paint) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 28 && paint != null) {
            Typeface typeface = paint.getTypeface();
            Typeface typeface2 = paint.getTypeface();
            if (typeface2 != null && typeface2.getStyle() == 2) {
                z = true;
            } else {
                z = false;
            }
            paint.setTypeface(Typeface.create(typeface, LivePhotoEditExperiments.DEFAULT, z));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0957(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = true;
    }
}
