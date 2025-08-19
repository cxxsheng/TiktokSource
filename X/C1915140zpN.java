package X;

import X.C028L;
import X.C1915140zpN;
import X.C1GFB;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.dito.util.DitoCubeUtilsKt;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0zpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915140zpN extends BaseDitoView<C1008490cF2> {
    public View A;
    public final int v;
    public IPoiLynxKitDelegate w;
    public String x;
    public ViewGroup y;
    public PoiDetail z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJIIL(this.w);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        PoiDetail poiDetail;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("poi_detail");
        View view = null;
        if (obj instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj;
        } else {
            poiDetail = null;
        }
        this.z = poiDetail;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2928, this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j_d_res_0x7f0a4585);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.y = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.A;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.height = this.v;
            }
        } else {
            marginLayoutParams = null;
        }
        View view3 = this.A;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
        View view4 = this.A;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
        } else {
            view = view4;
        }
        addView(view);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        PoiLynxStruct poiLynxStructLIZJ;
        String lynxUrl;
        String rawData;
        String rawData2;
        PoiLynxStruct poiLynxStructLIZJ2;
        PoiLynxStruct poiLynxStructLIZJ3;
        PoiLynxStruct poiLynxStructLIZJ4;
        super.LJJJJI();
        C1008490cF2 model = getModel();
        if (model != null && (poiLynxStructLIZJ = model.LIZJ()) != null && (lynxUrl = poiLynxStructLIZJ.getLynxUrl()) != null) {
            if (this.w == null) {
                C1GFB c1gfb = C1GFB.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1gfb.getClass();
                this.w = DitoCubeUtilsKt.LIZ(this, "new_poi_detail_lynx_cube_cache_key", "cube_new_poi_detail", C1GFB.LIZLLL(jCurrentTimeMillis, lynxUrl));
            }
            if (this.w != null) {
                String str = this.x;
                C1008490cF2 model2 = getModel();
                ViewGroup viewGroup = null;
                if (model2 != null && (poiLynxStructLIZJ4 = model2.LIZJ()) != null) {
                    rawData = poiLynxStructLIZJ4.getRawData();
                } else {
                    rawData = null;
                }
                if (!Intrinsics.areEqual(str, rawData)) {
                    C1008490cF2 model3 = getModel();
                    if (model3 != null && (poiLynxStructLIZJ3 = model3.LIZJ()) != null) {
                        rawData2 = poiLynxStructLIZJ3.getRawData();
                    } else {
                        rawData2 = null;
                    }
                    this.x = rawData2;
                    C1008490cF2 model4 = getModel();
                    if (model4 != null && (poiLynxStructLIZJ2 = model4.LIZJ()) != null) {
                        ViewGroup viewGroup2 = this.y;
                        if (viewGroup2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lynxContainer");
                            viewGroup2 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                        final IPoiLynxKitDelegate iPoiLynxKitDelegate = this.w;
                        Intrinsics.checkNotNull(iPoiLynxKitDelegate);
                        final String lynxUrl2 = poiLynxStructLIZJ2.getLynxUrl();
                        final String rawData3 = poiLynxStructLIZJ2.getRawData();
                        if (iPoiLynxKitDelegate.getDelegateStatus() == DelegateStatus.SUCCESS) {
                            IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, null, LJJJJZI(rawData3), null, 4, null);
                            ViewGroup viewGroup3 = this.y;
                            if (viewGroup3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("lynxContainer");
                            } else {
                                viewGroup = viewGroup3;
                            }
                            viewGroup.addView(iPoiLynxKitDelegate.realView(), -1, -1);
                        } else {
                            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.ss.android.ugc.aweme.newdetail.component.feed.grid.PoiGridFeedBannerLynxView$loadOrUpdate$1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ViewGroup viewGroup4;
                                    List<String> list = C028L.LIZ;
                                    String str2 = lynxUrl2;
                                    Pair[] pairArr = new Pair[2];
                                    String str3 = this.getDitoViewModel().y.get("dito_trace_session_id");
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    pairArr[0] = TuplesKt.to("trace_session_id", str3);
                                    pairArr[1] = TuplesKt.to("font_scale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
                                    ViewGroup viewGroup5 = null;
                                    String strLIZ = C028L.LIZ(str2, MapsKt__MapsKt.mapOf(pairArr), null, 12);
                                    if (strLIZ == null) {
                                        return;
                                    }
                                    C1GFB c1gfb2 = C1GFB.LIZ;
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    c1gfb2.getClass();
                                    CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis2, strLIZ);
                                    IPoiLynxKitDelegate iPoiLynxKitDelegate2 = iPoiLynxKitDelegate;
                                    C1915140zpN c1915140zpN = this;
                                    String str4 = rawData3;
                                    iPoiLynxKitDelegate2.updateGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appTheme", "light")), cubeInternalSchemaModelLIZLLL);
                                    iPoiLynxKitDelegate2.load(cubeInternalSchemaModelLIZLLL, new ALambdaS162S1100000_37(c1915140zpN, str4, 20));
                                    View viewRealView = iPoiLynxKitDelegate.realView();
                                    if (viewRealView != null) {
                                        C1915140zpN c1915140zpN2 = this;
                                        ViewParent parent = viewRealView.getParent();
                                        if ((parent instanceof ViewGroup) && (viewGroup4 = (ViewGroup) parent) != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, viewRealView);
                                        }
                                        ViewGroup viewGroup6 = c1915140zpN2.y;
                                        if (viewGroup6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("lynxContainer");
                                        } else {
                                            viewGroup5 = viewGroup6;
                                        }
                                        viewGroup5.addView(viewRealView, -1, -1);
                                    }
                                }
                            });
                        }
                    }
                    final int dp = DimensUtilKt.getDp(Double.valueOf(1.5d));
                    final int dp2 = DimensUtilKt.getDp(8);
                    final int dp3 = DimensUtilKt.getDp(3);
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0ziF
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ int c = 0;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StaggeredGridLayoutManager.LayoutParams layoutParams;
                            ViewGroup.MarginLayoutParams marginLayoutParams;
                            int i;
                            Object parent = this.a.getParent();
                            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                            ViewGroup.LayoutParams layoutParams2 = ((View) parent).getLayoutParams();
                            View view = null;
                            if (layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) {
                                layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2;
                            } else {
                                layoutParams = null;
                            }
                            int i2 = 0;
                            if (layoutParams != null) {
                                C1915140zpN c1915140zpN = this.a;
                                int i3 = this.c;
                                int i4 = dp;
                                int i5 = dp3;
                                if (layoutParams.getSpanIndex() == 0) {
                                    i = i3;
                                } else {
                                    i = i4;
                                }
                                if (layoutParams.getSpanIndex() == 0) {
                                    i3 = i4;
                                }
                                c1915140zpN.setPadding(i, 0, i3, i5);
                            }
                            if (this.a.getPosition() == 0 || this.a.getPosition() == 1) {
                                this.a.getClass();
                                i2 = dp2;
                            }
                            View view2 = this.a.A;
                            if (view2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                                view2 = null;
                            }
                            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                                if (marginLayoutParams != null) {
                                    marginLayoutParams.topMargin = i2;
                                }
                            } else {
                                marginLayoutParams = null;
                            }
                            View view3 = this.a.A;
                            if (view3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                            } else {
                                view = view3;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                        }
                    });
                }
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.gri.PoiGridFeedBannerLynxView", "com_ss_android_ugc_aweme_newdetail_component_feed_grid_PoiGridFeedBannerLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final Map<String, Object> LJJJJZI(String str) {
        String poiId;
        String backendType;
        int iPx2dip = UIUtils.px2dip(getContext(), getWidth());
        float f = iPx2dip * 1.4545455f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("raw_data", str);
        linkedHashMap.put("enter_from", "poi_page");
        linkedHashMap.put("force_theme", "dark");
        linkedHashMap.put("card_width", Integer.valueOf(iPx2dip));
        linkedHashMap.put("card_height", Float.valueOf(f));
        PoiDetail poiDetail = this.z;
        if (poiDetail == null || (poiId = poiDetail.getPoiId()) == null) {
            poiId = "";
        }
        linkedHashMap.put("poi_id", poiId);
        PoiDetail poiDetail2 = this.z;
        if (poiDetail2 != null && (backendType = poiDetail2.getBackendType()) != null) {
            str2 = backendType;
        }
        linkedHashMap.put("poi_backend_type", str2);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1915140zpN(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = (int) (((ScreenUtils.getScreenWidth(context) - UnitUtils.dp2px(20.0d)) / 2) * 1.4545455f);
    }
}
