package X;

import X.C028M;
import X.C1915420zpp;
import X.C1GFA;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.dito.baseview.RoundRelativeLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.model.poi.resp.PoiCommonEntryStruct;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiLynxStruct;
import com.bytedance.locallife.model.poi.resp.PoiTextTagRateStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0zpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915420zpp extends BaseDitoView<C1909020zfV> {
    public PoiDetail A;
    public PoiBundle B;
    public View C;
    public String D;
    public final int v;
    public final int w;
    public IPoiLynxKitDelegate x;
    public String y;
    public ViewGroup z;

    public final boolean LJJJJJ(int i, int i2) {
        if (i > 0 && i2 > 0) {
            float f = i2 / i;
            if (0.1f <= f && f <= 10.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
        Cube.LJIIJJI(this.x);
    }

    public final int getCardHeight() {
        int i;
        PoiTextTagRateStruct poiTextTagRateStructLIZJ;
        Integer width;
        PoiTextTagRateStruct poiTextTagRateStructLIZJ2;
        Integer height;
        float f;
        C1909020zfV model = getModel();
        if (model != null && (poiTextTagRateStructLIZJ = model.LIZJ()) != null && (width = poiTextTagRateStructLIZJ.getWidth()) != null) {
            int iIntValue = width.intValue();
            C1909020zfV model2 = getModel();
            if (model2 != null && (poiTextTagRateStructLIZJ2 = model2.LIZJ()) != null && (height = poiTextTagRateStructLIZJ2.getHeight()) != null) {
                if (LJJJJJ(iIntValue, height.intValue())) {
                    f = (this.w * r2) / iIntValue;
                } else {
                    f = 1.4545455f * this.v;
                }
                return (int) f;
            }
            i = this.v;
        } else {
            i = this.v;
        }
        return (int) (i * 1.4545455f);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        String rawData;
        String rawData2;
        PoiTextTagRateStruct poiTextTagRateStructLIZJ;
        final String lynxUrl;
        final String rawData3;
        PoiTextTagRateStruct poiTextTagRateStructLIZJ2;
        PoiLynxStruct lynxData;
        PoiTextTagRateStruct poiTextTagRateStructLIZJ3;
        PoiLynxStruct lynxData2;
        super.LJJIL();
        if (this.x != null) {
            String str = this.y;
            C1909020zfV model = getModel();
            ViewGroup viewGroup = null;
            if (model != null && (poiTextTagRateStructLIZJ3 = model.LIZJ()) != null && (lynxData2 = poiTextTagRateStructLIZJ3.getLynxData()) != null) {
                rawData = lynxData2.getRawData();
            } else {
                rawData = null;
            }
            if (!Intrinsics.areEqual(str, rawData)) {
                C1909020zfV model2 = getModel();
                if (model2 != null && (poiTextTagRateStructLIZJ2 = model2.LIZJ()) != null && (lynxData = poiTextTagRateStructLIZJ2.getLynxData()) != null) {
                    rawData2 = lynxData.getRawData();
                } else {
                    rawData2 = null;
                }
                this.y = rawData2;
                C1909020zfV model3 = getModel();
                if (model3 != null && (poiTextTagRateStructLIZJ = model3.LIZJ()) != null) {
                    ViewGroup viewGroup2 = this.z;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lynxContainer");
                        viewGroup2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                    final IPoiLynxKitDelegate iPoiLynxKitDelegate = this.x;
                    Intrinsics.checkNotNull(iPoiLynxKitDelegate);
                    PoiLynxStruct lynxData3 = poiTextTagRateStructLIZJ.getLynxData();
                    if (lynxData3 != null) {
                        lynxUrl = lynxData3.getLynxUrl();
                    } else {
                        lynxUrl = null;
                    }
                    PoiLynxStruct lynxData4 = poiTextTagRateStructLIZJ.getLynxData();
                    if (lynxData4 != null) {
                        rawData3 = lynxData4.getRawData();
                    } else {
                        rawData3 = null;
                    }
                    if (iPoiLynxKitDelegate.getDelegateStatus() == DelegateStatus.SUCCESS && Intrinsics.areEqual(this.D, lynxUrl)) {
                        IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, null, LJJJJIZL(rawData3), null, 4, null);
                        ViewGroup viewGroup3 = this.z;
                        if (viewGroup3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lynxContainer");
                        } else {
                            viewGroup = viewGroup3;
                        }
                        viewGroup.addView(iPoiLynxKitDelegate.realView(), -1, -1);
                    } else {
                        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.bytedance.locallife.poi.newdetail.component.feed.grid.PoiGridFeedCommentLynxView$loadOrUpdate$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup viewGroup4;
                                List<String> list = C028M.LIZ;
                                String str2 = lynxUrl;
                                Pair[] pairArr = new Pair[2];
                                String str3 = this.getDitoViewModel().z.get("dito_trace_session_id");
                                if (str3 == null) {
                                    str3 = "";
                                }
                                pairArr[0] = TuplesKt.to("trace_session_id", str3);
                                pairArr[1] = TuplesKt.to("font_scale", String.valueOf(HostServiceUtilsKt.LJIL().getCurrentFontScale()));
                                String strLIZ = C028M.LIZ(str2, MapsKt__MapsKt.mapOf(pairArr));
                                if (strLIZ == null) {
                                    return;
                                }
                                C1GFA c1gfa = C1GFA.LIZ;
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                c1gfa.getClass();
                                iPoiLynxKitDelegate.load(C1GFA.LIZLLL(jCurrentTimeMillis, strLIZ), new ALambdaS162S1100000_37(this, rawData3, 18));
                                View viewRealView = iPoiLynxKitDelegate.realView();
                                if (viewRealView != null) {
                                    C1915420zpp c1915420zpp = this;
                                    ViewParent parent = viewRealView.getParent();
                                    ViewGroup viewGroup5 = null;
                                    if ((parent instanceof ViewGroup) && (viewGroup4 = (ViewGroup) parent) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, viewRealView);
                                    }
                                    ViewGroup viewGroup6 = c1915420zpp.z;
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
                    this.D = lynxUrl;
                }
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                final int iLIZ = C1906080zal.LIZ(context, 1.5f);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                final int iLIZ2 = C1906080zal.LIZ(context2, 8.0f);
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                final int iLIZ3 = C1906080zal.LIZ(context3, 3.0f);
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0zpq
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ int c = 0;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StaggeredGridLayoutManager.LayoutParams layoutParams;
                        int iIntValue;
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        PoiTextTagRateStruct poiTextTagRateStructLIZJ4;
                        Integer height;
                        PoiTextTagRateStruct poiTextTagRateStructLIZJ5;
                        Integer width;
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
                        int iLIZIZ = 0;
                        if (layoutParams != null) {
                            C1915420zpp c1915420zpp = this.a;
                            int i2 = this.c;
                            int i3 = iLIZ;
                            int i4 = iLIZ3;
                            if (layoutParams.getSpanIndex() == 0) {
                                i = i2;
                            } else {
                                i = i3;
                            }
                            if (layoutParams.getSpanIndex() == 0) {
                                i2 = i3;
                            }
                            c1915420zpp.setPadding(i, 0, i2, i4);
                        }
                        C1909020zfV model4 = this.a.getModel();
                        int iIntValue2 = -1;
                        if (model4 != null && (poiTextTagRateStructLIZJ5 = model4.LIZJ()) != null && (width = poiTextTagRateStructLIZJ5.getWidth()) != null) {
                            iIntValue = width.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        C1909020zfV model5 = this.a.getModel();
                        if (model5 != null && (poiTextTagRateStructLIZJ4 = model5.LIZJ()) != null && (height = poiTextTagRateStructLIZJ4.getHeight()) != null) {
                            iIntValue2 = height.intValue();
                        }
                        if (this.a.LJJJJJ(iIntValue, iIntValue2)) {
                            iLIZIZ = C1906080zal.LIZIZ(4);
                        } else if (this.a.getPosition() == 0 || this.a.getPosition() == 1) {
                            this.a.getClass();
                            iLIZIZ = iLIZ2;
                        }
                        View view2 = this.a.C;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("itemView");
                            view2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                            if (marginLayoutParams != null) {
                                marginLayoutParams.topMargin = iLIZIZ;
                                marginLayoutParams.height = this.a.getCardHeight();
                            }
                        } else {
                            marginLayoutParams = null;
                        }
                        View view3 = this.a.C;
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

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        PoiDetail poiDetail;
        PoiBundle poiBundle;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("poi_detail");
        View view = null;
        if (obj instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj;
        } else {
            poiDetail = null;
        }
        this.A = poiDetail;
        Object obj2 = getDitoViewModel().A.get("poi_bundle");
        if (obj2 instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj2;
        } else {
            poiBundle = null;
        }
        this.B = poiBundle;
        boolean z = getDitoViewModel().A.get("card_style") instanceof C1914320zo3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d32, this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(context)\n          …x_container, this, false)");
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof RoundRelativeLayout) {
            View view2 = this.C;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                view2 = null;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            ((RoundRelativeLayout) view2).setRadius(C1906080zal.LIZ(context, 4.0f));
        }
        View view3 = this.C;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.j_d_res_0x7f0a4585);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.id.group_container)");
        this.z = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view4 = this.C;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view4 = null;
        }
        ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.height = getCardHeight();
            }
        } else {
            marginLayoutParams = null;
        }
        View view5 = this.C;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, marginLayoutParams);
        View view6 = this.C;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
        } else {
            view = view6;
        }
        addView(view);
        this.x = C1915390zpm.LIZ(this);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onResume() {
        Object objOpt;
        Object objOpt2;
        Object objOpt3;
        Object objOpt4;
        String rawData;
        Iterator<String> itKeys;
        PoiTextTagRateStruct poiTextTagRateStructLIZJ;
        PoiLynxStruct lynxData;
        InterfaceC1493080oqd interfaceC1493080oqdLJJJJL = HostServiceUtilsKt.LJJJJL();
        String str = getDitoViewModel().z.get("dito_trace_session_id");
        if (str == null) {
            str = "";
        }
        JSONObject jSONObjectLIZJ = interfaceC1493080oqdLJJJJL.LIZJ(str);
        Map<String, Object> params = getParams();
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from", "poi_page");
        pairArr[1] = TuplesKt.to("enter_method", "banner");
        Unit unit = null;
        if (jSONObjectLIZJ != null) {
            objOpt = jSONObjectLIZJ.opt("poi_id");
        } else {
            objOpt = null;
        }
        pairArr[2] = TuplesKt.to("poi_id", objOpt);
        if (jSONObjectLIZJ != null) {
            objOpt2 = jSONObjectLIZJ.opt("poi_backend_type");
        } else {
            objOpt2 = null;
        }
        pairArr[3] = TuplesKt.to("poi_backend_type", objOpt2);
        if (jSONObjectLIZJ != null) {
            objOpt3 = jSONObjectLIZJ.opt("poi_enter_page");
        } else {
            objOpt3 = null;
        }
        pairArr[4] = TuplesKt.to("poi_enter_page", objOpt3);
        if (jSONObjectLIZJ != null) {
            objOpt4 = jSONObjectLIZJ.opt("city_info");
        } else {
            objOpt4 = null;
        }
        pairArr[5] = TuplesKt.to("city_info", objOpt4);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        try {
            C1909020zfV model = getModel();
            if (model == null || (poiTextTagRateStructLIZJ = model.LIZJ()) == null || (lynxData = poiTextTagRateStructLIZJ.getLynxData()) == null || (rawData = lynxData.getRawData()) == null) {
                rawData = "{}";
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(rawData).optJSONObject("track_params");
            if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    if (C028N.LIZ(key)) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        mapMutableMapOf.put(key, jSONObjectOptJSONObject.opt(key));
                    }
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.f.gri.poi131", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        params.put("component_mob_map", mapMutableMapOf);
        super.onResume();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.gri.poi131", "com_bytedance_locallife_poi_newdetail_component_feed_grid_PoiGridFeedCommentLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final Map<String, Object> LJJJJIZL(String str) {
        String str2;
        String poiId;
        String backendType;
        String schemaUrl;
        String str3;
        String str4;
        String cityCode;
        String str5;
        PoiTextTagRateStruct poiTextTagRateStructLIZJ;
        PoiCommonEntryStruct entry;
        int iPx2dip = UIUtils.px2dip(getContext(), getWidth());
        int cardHeight = getCardHeight();
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        PoiBundle poiBundle = this.B;
        String str6 = null;
        if (poiBundle != null) {
            str6 = poiBundle.cityCode;
        }
        if (interfaceC207658167pLJIILL.LIZ(str6)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str7 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("raw_data", str);
        linkedHashMap.put("enter_from", "poi_page");
        linkedHashMap.put("force_theme", "dark");
        linkedHashMap.put("card_width", Integer.valueOf(iPx2dip));
        linkedHashMap.put("card_height", Integer.valueOf(cardHeight));
        PoiDetail poiDetail = this.A;
        if (poiDetail == null || (poiId = poiDetail.getPoiId()) == null) {
            poiId = "";
        }
        linkedHashMap.put("poi_id", poiId);
        PoiDetail poiDetail2 = this.A;
        if (poiDetail2 == null || (backendType = poiDetail2.getBackendType()) == null) {
            backendType = "";
        }
        linkedHashMap.put("poi_backend_type", backendType);
        C1909020zfV model = getModel();
        if (model == null || (poiTextTagRateStructLIZJ = model.LIZJ()) == null || (entry = poiTextTagRateStructLIZJ.getEntry()) == null || (schemaUrl = entry.getSchemaUrl()) == null) {
            schemaUrl = "";
        }
        linkedHashMap.put("schema_url", schemaUrl);
        PoiBundle poiBundle2 = this.B;
        if (poiBundle2 == null || (str3 = poiBundle2.from) == null) {
            str3 = "";
        }
        linkedHashMap.put("poi_enter_page", str3);
        PoiBundle poiBundle3 = this.B;
        if (poiBundle3 == null || (str4 = poiBundle3.enterMethod) == null) {
            str4 = "";
        }
        linkedHashMap.put("poi_enter_method", str4);
        linkedHashMap.put("poi_device_samecity", str2);
        PoiDetail poiDetail3 = this.A;
        if (poiDetail3 == null || (cityCode = poiDetail3.getCityCode()) == null) {
            cityCode = "";
        }
        linkedHashMap.put("city_info", cityCode);
        PoiBundle poiBundle4 = this.B;
        if (poiBundle4 != null && (str5 = poiBundle4.awemeid) != null) {
            str7 = str5;
        }
        linkedHashMap.put("item_id", str7);
        linkedHashMap.put("comment_mode", "card");
        linkedHashMap.put("ui_efficient_opt", Boolean.TRUE);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1915420zpp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = (ScreenUtils.getScreenWidth(context) - C1906080zal.LIZ(context, 20.0f)) / 2;
        this.w = (ScreenUtils.getScreenWidth(context) - C1906080zal.LIZ(context, 38.0f)) / 2;
    }
}
