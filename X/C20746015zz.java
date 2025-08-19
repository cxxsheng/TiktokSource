package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapConstants$DistanceType;
import com.ss.android.ugc.aweme.poi.viewmodel.PoiMapParams;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20746015zz extends AbstractC20743315zY {
    public Map<Integer, View> i;
    public String j;
    public BubblePopupWindow k;

    @Override // X.AbstractC20743415zZ
    public int getLayoutId() {
        return R.layout.__res_0x7f0d29c6;
    }

    public final BubblePopupWindow getPopWindow() {
        return this.k;
    }

    public final String getSessionId() {
        return this.j;
    }

    @Override // X.AbstractC20743415zZ
    public CheckableImageView getCollectImageView() {
        return (CheckableImageView) X1(R.id.t47);
    }

    @Override // X.AbstractC20743415zZ
    public DmtTextView getCollectTextView() {
        DmtTextView dmtTextView = (DmtTextView) X1(R.id.t49);
        dmtTextView.setTextSize(14.0f);
        return dmtTextView;
    }

    @Override // X.AbstractC20743415zZ
    public String getAwemeId() {
        JSONObject jSONObjectLJ;
        String str = this.j;
        if (str == null || (jSONObjectLJ = C167H.LJ(str)) == null) {
            return null;
        }
        return jSONObjectLJ.optString("group_id");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a A[PHI: r6
      0x009a: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v6 java.lang.String), (r6v6 java.lang.String) binds: [B:39:0x0097, B:24:0x006e, B:26:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009e A[PHI: r6 r7
      0x009e: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v5 java.lang.String), (r6v5 java.lang.String) binds: [B:42:0x009b, B:29:0x007e, B:31:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String), (r7v4 java.lang.String) binds: [B:42:0x009b, B:29:0x007e, B:31:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC20743315zY, X.AbstractC20743415zZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1() {
        /*
            r10 = this;
            r10.getCollectViewModel()
            r10.getCollectViewModel()
            r10.getCollectViewModel()
            android.content.Context r1 = r10.getContext()
            java.lang.Class<X.160F> r0 = X.C160F.class
            androidx.lifecycle.ViewModel r2 = X.C0XUD.LIZ(r1, r0)
            X.160F r2 = (X.C160F) r2
            com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel r0 = r10.getCollectViewModel()
            if (r0 == 0) goto L95
            androidx.lifecycle.MutableLiveData<X.1600> r0 = r0.b
            if (r0 == 0) goto L95
            java.lang.Object r0 = r0.getValue()
            X.1600 r0 = (X.AnonymousClass1600) r0
            if (r0 == 0) goto L95
            boolean r0 = r0.LIZ
            if (r0 != 0) goto L95
            X.167J r5 = X.C167J.LIZ
            android.content.Context r4 = r10.getContext()
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r10.getPoiBundle()
            r9 = 0
            if (r0 == 0) goto La4
            java.lang.String r0 = r0.awemeid
        L3e:
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r1.LJI(r0)
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r10.getPoiBundle()
            if (r0 == 0) goto La2
            java.lang.String r1 = r0.poiId
        L4a:
            r5.getClass()
            com.ss.android.ugc.aweme.poi.utils.IPoiProxy r0 = X.AnonymousClass1662.LIZIZ()
            r0.LJIIIZ(r4, r3, r1)
            java.lang.String r3 = "map_ad"
            java.lang.String r4 = "poi_map_collect_click"
            java.lang.String r5 = "poi_map_collect"
            if (r2 == 0) goto L96
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r2.g
            if (r0 == 0) goto L96
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r0.adParams
            if (r1 == 0) goto L96
            java.lang.String r0 = "creative_id"
            java.lang.Object r6 = r1.get(r0)
            java.lang.String r6 = (java.lang.String) r6
        L6c:
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r2.g
            if (r0 == 0) goto L9a
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r0.adParams
            if (r1 == 0) goto L9a
            java.lang.String r0 = "log_extra"
            java.lang.Object r7 = r1.get(r0)
            java.lang.String r7 = (java.lang.String) r7
        L7c:
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r2.g
            if (r0 == 0) goto L9e
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r0.adParams
            if (r1 == 0) goto L9e
            java.lang.String r0 = "group_id"
            java.lang.Object r8 = r1.get(r0)
            java.lang.String r8 = (java.lang.String) r8
        L8c:
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r2.g
            if (r0 == 0) goto L92
            java.lang.String r9 = r0.adExtraData
        L92:
            X.C167J.LIZJ(r3, r4, r5, r6, r7, r8, r9)
        L95:
            return
        L96:
            r6 = r9
            if (r2 == 0) goto L9a
            goto L6c
        L9a:
            r7 = r9
            if (r2 == 0) goto L9e
            goto L7c
        L9e:
            r8 = r9
            if (r2 == 0) goto L92
            goto L8c
        La2:
            r1 = r9
            goto L4a
        La4:
            r0 = r9
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20746015zz.D1():void");
    }

    @Override // X.AbstractC20743415zZ
    public final C20745915zy E1() {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String sessionId;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String strOptString9;
        String strOptString10;
        String cityCode;
        String value;
        Double dValueOf;
        PoiMapConstants$DistanceType poiMapConstants$DistanceType;
        PoiMapParams poiMapParams;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        String str = this.j;
        String str2 = null;
        if (str == null) {
            return null;
        }
        JSONObject jSONObjectLJ = C167H.LJ(str);
        C160F c160f = (C160F) C0XUD.LIZ(getContext(), C160F.class);
        PoiBundle poiBundle = getPoiBundle();
        if (poiBundle != null && (map3 = poiBundle.adParams) != null) {
            strOptString = map3.get("creative_id");
        } else {
            strOptString = null;
        }
        PoiBundle poiBundle2 = getPoiBundle();
        if (poiBundle2 != null && (map2 = poiBundle2.adParams) != null) {
            strOptString2 = map2.get("log_extra");
        } else {
            strOptString2 = null;
        }
        PoiBundle poiBundle3 = getPoiBundle();
        if (poiBundle3 != null && (map = poiBundle3.adParams) != null) {
            strOptString3 = map.get("is_other_channel");
        } else {
            strOptString3 = null;
        }
        C20745815zx c20745815zx = new C20745815zx();
        if (jSONObjectLJ != null) {
            strOptString4 = jSONObjectLJ.optString("poi_id");
        } else {
            strOptString4 = null;
        }
        c20745815zx.LJI = strOptString4;
        if (c160f == null || (poiMapParams = c160f.c) == null || (sessionId = poiMapParams.getSessionId()) == null) {
            sessionId = "";
        }
        c20745815zx.LIZIZ = sessionId;
        c20745815zx.LIZLLL = "poi_map";
        if (jSONObjectLJ != null) {
            strOptString5 = jSONObjectLJ.optString("poi_enter_page");
        } else {
            strOptString5 = null;
        }
        c20745815zx.LJIILJJIL = strOptString5;
        c20745815zx.LJIILL = "click_button";
        if (jSONObjectLJ != null) {
            strOptString6 = jSONObjectLJ.optString("group_id");
        } else {
            strOptString6 = null;
        }
        c20745815zx.LJIIIZ = strOptString6;
        if (jSONObjectLJ != null) {
            strOptString7 = jSONObjectLJ.optString("author_id");
        } else {
            strOptString7 = null;
        }
        c20745815zx.LJIJ = strOptString7;
        if (jSONObjectLJ != null) {
            strOptString8 = jSONObjectLJ.optString("poi_backend_type");
        } else {
            strOptString8 = null;
        }
        c20745815zx.LIZ(strOptString8);
        if (jSONObjectLJ != null) {
            strOptString9 = jSONObjectLJ.optString("poi_enter_page");
        } else {
            strOptString9 = null;
        }
        c20745815zx.LJIJJLI = strOptString9;
        if (jSONObjectLJ != null) {
            strOptString10 = jSONObjectLJ.optString("poi_device_samecity");
        } else {
            strOptString10 = null;
        }
        c20745815zx.LJIL = strOptString10;
        PoiDetail poiDetail = getPoiDetail();
        if (poiDetail != null) {
            cityCode = poiDetail.getCityCode();
        } else {
            cityCode = null;
        }
        c20745815zx.LJJIJ = cityCode;
        if (c160f != null && (poiMapConstants$DistanceType = c160f.f4221m) != null) {
            value = poiMapConstants$DistanceType.getValue();
        } else {
            value = null;
        }
        c20745815zx.LJJJIL = value;
        if (c160f != null) {
            dValueOf = Double.valueOf(c160f.l);
        } else {
            dValueOf = null;
        }
        c20745815zx.LJJJI = C160J.LIZJ(dValueOf);
        if ((strOptString == null || strOptString.length() == 0) && (jSONObjectLJ == null || (strOptString = jSONObjectLJ.optString("creative_id")) == null)) {
            strOptString = "";
        }
        c20745815zx.LJJJJZI = strOptString;
        if (strOptString2 == null || strOptString2.length() == 0) {
            if (jSONObjectLJ != null) {
                strOptString2 = jSONObjectLJ.optString("log_extra");
            } else {
                strOptString2 = null;
            }
        }
        c20745815zx.LJJJLIIL = strOptString2;
        if (strOptString3 == null || strOptString3.length() == 0) {
            if (jSONObjectLJ != null) {
                strOptString3 = jSONObjectLJ.optString("is_other_channel");
            } else {
                strOptString3 = null;
            }
        }
        c20745815zx.LJJJLL = strOptString3;
        PoiBundle poiBundle4 = getPoiBundle();
        if (poiBundle4 != null) {
            str2 = poiBundle4.adExtraData;
        }
        c20745815zx.LJJJLZIJ = str2;
        return new C20745915zy(c20745815zx);
    }

    public final void setPopWindow(BubblePopupWindow bubblePopupWindow) {
        this.k = bubblePopupWindow;
    }

    public final void setSessionId(String str) {
        this.j = str;
    }

    @Override // X.AbstractC20743415zZ
    public void setBackground(boolean z) {
        setBackgroundResource(R.drawable.__res_0x7f084ca8);
    }

    @Override // X.AbstractC20743415zZ
    public void setCollectImage(boolean z) {
        int i;
        CheckableImageView collectImageView = getCollectImageView();
        if (collectImageView != null) {
            if (z) {
                i = R.drawable.__res_0x7f084da7;
            } else {
                i = R.drawable.__res_0x7f084da8;
            }
            collectImageView.setImageResource(i);
        }
    }

    public final View X1(int i) {
        if (this.i == null) {
            this.i = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.i.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.i.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC20743315zY, X.AbstractC20743415zZ, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.col.v.PoiMapCollectViewOpt", "com_ss_android_ugc_aweme_poi_collect_view_PoiMapCollectViewOpt_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC20743415zZ
    public void setCollectTxt(boolean z) {
        DmtTextView collectTextView = getCollectTextView();
        if (collectTextView != null) {
            collectTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
        if (z) {
            DmtTextView collectTextView2 = getCollectTextView();
            if (collectTextView2 != null) {
                collectTextView2.setText("已收藏");
                return;
            }
            return;
        }
        DmtTextView collectTextView3 = getCollectTextView();
        if (collectTextView3 == null) {
            return;
        }
        collectTextView3.setText("收藏地点");
    }

    @Override // X.AbstractC20743415zZ
    public final void L1(boolean z, PoiCollectResponse response) {
        String afterGuide;
        String str;
        String previousPage;
        PoiMapParams poiMapParams;
        String afterGuide2;
        PoiStruct poiStruct;
        Intrinsics.checkNotNullParameter(response, "response");
        setCollectUi(z);
        setCollect(z);
        PoiStruct poiStruct2 = null;
        if (!z) {
            DmtToast.makePositiveToast(getContext(), R.string.__res_0x7f116893).show();
        } else {
            final PoiDetail poiDetail = getPoiDetail();
            if (poiDetail != null) {
                Context context = getContext();
                if (context instanceof Activity) {
                    this.k = new BubblePopupWindow((Activity) context, true);
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d29d1, (ViewGroup) null);
                    CollectTextConfig collectTextConfig = poiDetail.collectTextConfig;
                    if (collectTextConfig != null) {
                        afterGuide = collectTextConfig.getAfterGuide();
                    } else {
                        afterGuide = null;
                    }
                    if (!TextUtils.isEmpty(afterGuide)) {
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_z_res_0x7f0aab61);
                        CollectTextConfig collectTextConfig2 = poiDetail.collectTextConfig;
                        if (collectTextConfig2 != null) {
                            afterGuide2 = collectTextConfig2.getAfterGuide();
                        } else {
                            afterGuide2 = null;
                        }
                        textView.setText(afterGuide2);
                    }
                    final C160F c160f = (C160F) C0XUD.LIZ(getContext(), C160F.class);
                    BubblePopupWindow bubblePopupWindow = this.k;
                    if (bubblePopupWindow != null) {
                        bubblePopupWindow.LJIJI = new InterfaceC1254304ok() { // from class: X.0olu
                            @Override // X.InterfaceC1254304ok
                            public final void clickBubble() {
                                String str2;
                                String previousPage2;
                                String schema;
                                String schema2;
                                String strLIZ;
                                PoiMapParams poiMapParams2;
                                BubblePopupWindow popWindow = this.LIZ.getPopWindow();
                                if (popWindow != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(popWindow);
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", "poi_map");
                                eventMapBuilderNewBuilder.appendParam("enter_method", "click_button");
                                eventMapBuilderNewBuilder.appendParam("poi_id", poiDetail.getPoiId());
                                eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiDetail.getBackendType());
                                if (C160M.LIZJ(poiDetail.getCityCode())) {
                                    str2 = ProfileManager.VERSION;
                                } else {
                                    str2 = "0";
                                }
                                eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
                                C160F c160f2 = c160f;
                                String strLIZ2 = null;
                                if (c160f2 != null && (poiMapParams2 = c160f2.c) != null) {
                                    previousPage2 = poiMapParams2.getPreviousPage();
                                } else {
                                    previousPage2 = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("poi_enter_page", previousPage2);
                                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                C1002310c54.LIZJ("click_favourite_hint", mapBuilder);
                                CollectTextConfig collectTextConfig3 = poiDetail.collectTextConfig;
                                if (collectTextConfig3 != null) {
                                    schema = collectTextConfig3.getSchema();
                                } else {
                                    schema = null;
                                }
                                if (!TextUtils.isEmpty(schema)) {
                                    Context context2 = this.LIZ.getContext();
                                    CollectTextConfig collectTextConfig4 = poiDetail.collectTextConfig;
                                    if (collectTextConfig4 != null && (schema2 = collectTextConfig4.getSchema()) != null && (strLIZ = AnonymousClass0958.LIZ(schema2, "enter_from", "poi_page")) != null) {
                                        strLIZ2 = AnonymousClass0958.LIZ(strLIZ, "enter_method", "click_poi_map");
                                    }
                                    SmartRouter.buildRoute(context2, strLIZ2).open();
                                    return;
                                }
                                C2249061Cth.LIZLLL();
                                C2249061Cth.LJFF.LJIIIZ("aweme://favorite?enter_from=poi_map&enter_method=click_favourite_hint&tab_name=location");
                            }
                        };
                    }
                    int iDip2Px = (int) UIUtils.dip2Px(context, 145.0f);
                    int iDip2Px2 = (int) UIUtils.dip2Px(context, 50.0f);
                    BubblePopupWindow bubblePopupWindow2 = this.k;
                    if (bubblePopupWindow2 != null) {
                        bubblePopupWindow2.LJIILJJIL(iDip2Px, iDip2Px2);
                        bubblePopupWindow2.LJIIJ(0);
                        bubblePopupWindow2.LJIIZILJ = 200L;
                        bubblePopupWindow2.LJIJ = 200L;
                        bubblePopupWindow2.LJIIL(viewInflate);
                        bubblePopupWindow2.LJIILJJIL = PageSessionHandleDelay.DEFAULT;
                        bubblePopupWindow2.LJIILL(0.0f, 48, this, true);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "poi_map");
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_button");
                    eventMapBuilderNewBuilder.appendParam("poi_id", poiDetail.getPoiId());
                    eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiDetail.getBackendType());
                    if (C160M.LIZJ(poiDetail.getCityCode())) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
                    if (c160f != null && (poiMapParams = c160f.c) != null) {
                        previousPage = poiMapParams.getPreviousPage();
                    } else {
                        previousPage = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_enter_page", previousPage);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("show_personal_favourite_info", mapBuilder);
                }
            }
        }
        EventBusWrapper.post(new C1341480ku7());
        PoiDetail poiDetail2 = getPoiDetail();
        if (poiDetail2 != null && (poiStruct = poiDetail2.poiStruct) != null) {
            poiStruct.setCollectStatus(z ? 1 : 0);
        }
        PoiDetail poiDetail3 = getPoiDetail();
        if (poiDetail3 != null) {
            poiStruct2 = poiDetail3.poiStruct;
        }
        EventBusWrapper.post(new C20744015zf(z ? 1 : 0, poiStruct2, 6));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20746015zz(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new LinkedHashMap();
    }
}
