package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiXBridgeMethodFinderImpl;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.IMannorAdServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.190e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215109190e {
    public static boolean LJIIIIZZ;
    public C202506145l LIZ;
    public Context LIZIZ;
    public Aweme LIZJ;
    public FrameLayout LIZLLL;
    public InterfaceC215114190j LJ;
    public RelativeLayout LJFF;
    public Function2<? super Boolean, ? super String, Unit> LJI;
    public InterfaceC20268214Cf LJII;

    public final void LIZIZ() {
        RelativeLayout relativeLayout = this.LJFF;
        if (relativeLayout != null) {
            PoolUtilKt.removeParent(relativeLayout);
        }
        this.LJFF = null;
        InterfaceC215114190j interfaceC215114190j = this.LJ;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.LIZJ();
        }
        InterfaceC215114190j interfaceC215114190j2 = this.LJ;
        if (interfaceC215114190j2 != null) {
            interfaceC215114190j2.onUnBind();
        }
        this.LJ = null;
    }

    public final void LIZJ(int i) {
        Unit unit;
        ILokiBus iLokiBusLJFF;
        try {
            InterfaceC215114190j interfaceC215114190j = this.LJ;
            if (interfaceC215114190j != null && (iLokiBusLJFF = interfaceC215114190j.LJFF()) != null) {
                iLokiBusLJFF.LJ("onAdCardUpdateWidth", new JSONObject().put("width", i));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.insertionad.man1.InsertCardMannorManager", "updateWidth", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v54, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v30, types: [X.0qpI] */
    public final void LIZ(C202506145l dataProvider, InterfaceC20268214Cf interfaceC20268214Cf) {
        final AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        Integer num;
        StyleTemplate styleTemplate;
        ComponentData componentData;
        ComponentData componentData2;
        Context context;
        Fragment fragment;
        Aweme aweme;
        C21615119bm c21615119bm;
        C202507145m c202507145m;
        int i;
        C1569130qpI c1569130qpI;
        Object creativeId;
        int i2;
        final Integer numValueOf;
        MannorContextProviderFactory mannorContextProviderFactory;
        C1569060qpB c1569060qpB;
        Map<String, ComponentData> componentDataMap;
        String strValueOf;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = dataProvider;
        this.LIZIZ = dataProvider.LIZ;
        this.LIZJ = dataProvider.LIZIZ;
        this.LIZLLL = dataProvider.LJ;
        this.LJII = interfaceC20268214Cf;
        if (!LJIIIIZZ) {
            IMannorAdServiceImpl.LIZJ().LIZIZ();
            LJIIIIZZ = C1565870qk2.LIZ();
        }
        if (this.LJFF == null) {
            this.LJFF = new RelativeLayout(this.LIZIZ);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            FrameLayout frameLayout = this.LIZLLL;
            if (frameLayout != null) {
                frameLayout.addView(this.LJFF, layoutParams);
            }
        }
        Aweme aweme2 = this.LIZJ;
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null) {
            Context context2 = this.LIZIZ;
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            C202506145l c202506145l = this.LIZ;
            if (c202506145l != null) {
                num = c202506145l.LIZLLL;
            } else {
                num = null;
            }
            StyleTemplate styleTemplate2 = awemeRawAdLIZIZ.styleTemplate;
            if (styleTemplate2 == null) {
                styleTemplate = null;
            } else {
                styleTemplate = new StyleTemplate();
                styleTemplate.setTemplateId(styleTemplate2.getTemplateId());
                Map<String, ComponentData> componentDataMap2 = styleTemplate2.getComponentDataMap();
                if (num != null) {
                    if (num.intValue() == 1) {
                        AdALogHelper.LIZIZ("AdSpecialCardComponent", "mapMannorStyleTemplate  手机竖屏情况下，只加载强样式");
                        if (componentDataMap2 != null && componentDataMap2.containsKey("2837") && (componentData2 = componentDataMap2.get("2837")) != null) {
                            HashMap map = new HashMap();
                            map.put("2837", componentData2);
                            styleTemplate.setComponentDataMap(map);
                        }
                    } else if (num.intValue() == 2) {
                        AdALogHelper.LIZIZ("AdSpecialCardComponent", "mapMannorStyleTemplate  手机横屏情况下，只加载弱样式");
                        if (componentDataMap2 != null && componentDataMap2.containsKey("2838") && (componentData = componentDataMap2.get("2838")) != null) {
                            HashMap map2 = new HashMap();
                            map2.put("2838", componentData);
                            styleTemplate.setComponentDataMap(map2);
                        }
                    }
                }
                AdALogHelper.LIZIZ("AdSpecialCardComponent", "mapMannorStyleTemplate " + styleTemplate.getComponentDataMap());
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = "douyin_feed";
            }
            String str = (String) callScope.getCallResult().value;
            RelativeLayout relativeLayout = this.LJFF;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (relativeLayout != null) {
                linkedHashMap.put("default", relativeLayout);
            }
            final C202506145l c202506145l2 = this.LIZ;
            final C1569060qpB c1569060qpB2 = new C1569060qpB();
            if (c202506145l2 != null) {
                context = c202506145l2.LIZ;
            } else {
                context = null;
            }
            c1569060qpB2.LIZIZ = context;
            if (c202506145l2 != null) {
                fragment = c202506145l2.LIZJ;
            } else {
                fragment = null;
            }
            c1569060qpB2.LIZJ = fragment;
            if (c202506145l2 != null) {
                aweme = c202506145l2.LIZIZ;
            } else {
                aweme = null;
            }
            c1569060qpB2.LIZLLL = aweme;
            if (c202506145l2 != null) {
                c21615119bm = c202506145l2.LJIIIIZZ;
            } else {
                c21615119bm = null;
            }
            c1569060qpB2.LJ = c21615119bm;
            if (c202506145l2 != null) {
                c202507145m = c202506145l2.LJII;
            } else {
                c202507145m = null;
            }
            c1569060qpB2.LJFF = c202507145m;
            c1569060qpB2.LIZJ(InterfaceC21491418wv.class, new C215110190f());
            c1569060qpB2.LIZJ(InterfaceC1567060qlx.class, new C1567090qm0(c1569060qpB2));
            final Aweme aweme3 = c1569060qpB2.LIZLLL;
            final Context context3 = c1569060qpB2.LIZIZ;
            final C21615119bm c21615119bm2 = c1569060qpB2.LJ;
            final InterfaceC1564960qiZ interfaceC1564960qiZ = c1569060qpB2.LJFF;
            c1569060qpB2.LIZJ(InterfaceC21501618yZ.class, new InterfaceC21501618yZ() { // from class: X.0qmw
                @Override // X.InterfaceC21501618yZ
                public final void LIZ(String str2, JSONObject params, InterfaceC1565110qio iReturn) {
                    C1567930qnM c1567930qnM;
                    C1673830tYA<Boolean> c1673830tYA;
                    FrameLayout frameLayout2;
                    Integer num2;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    boolean z = false;
                    try {
                        C1569150qpK c1569150qpK = (C1569150qpK) GsonProvider.CC.get().getGson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C1569150qpK.class);
                        if (aweme3 != null && context3 != null && c1569150qpK != null) {
                            try {
                                String strLIZ = c1569150qpK.LIZ();
                                if (strLIZ == null) {
                                    strLIZ = "{}";
                                }
                                JSONObject jSONObject = new JSONObject(strLIZ);
                                jSONObject.put("is_loki", true);
                                jSONObject.put("is_from_component", 1);
                                c1569150qpK.LJIIIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.insertionad.AdLongVideoInsertCardJSBridgeUtils$registerFeedLearnMoreButtonClick$1", "felea3morbutcl", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            C1566350qko c1566350qko = new C1566350qko();
                            C202506145l c202506145l3 = c202506145l2;
                            if (c202506145l3 != null && (num2 = c202506145l3.LIZLLL) != null && num2.intValue() == 2) {
                                z = true;
                            }
                            c1566350qko.LIZ = z;
                            C21615119bm c21615119bm3 = c21615119bm2;
                            if (c21615119bm3 != null) {
                                InterfaceC1564960qiZ interfaceC1564960qiZ2 = interfaceC1564960qiZ;
                                Aweme aweme4 = aweme3;
                                C202506145l c202506145l4 = c202506145l2;
                                Context context4 = context3;
                                if (interfaceC1564960qiZ2 != null) {
                                    IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
                                    String strLJII = c1569150qpK.LJII();
                                    if (c202506145l4 != null) {
                                        frameLayout2 = c202506145l4.LJ;
                                    } else {
                                        frameLayout2 = null;
                                    }
                                    String strLJJIJL = iAdOpenUtilsServiceLIZ.LJJIJL(frameLayout2, aweme4, strLJII);
                                    AdLynxCardManager.LIZ.getClass();
                                    AdLynxCardManager.LJIIJJI(c1569150qpK, aweme4, context4, strLJJIJL, c21615119bm3, interfaceC1564960qiZ2, c1566350qko);
                                }
                            }
                            iReturn.onSuccess(null);
                            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1569060qpB2.LIZJ, null, true);
                            if (viewModelProviderLIZ != null && (c1567930qnM = (C1567930qnM) viewModelProviderLIZ.get(C1567930qnM.class)) != null && (c1673830tYA = c1567930qnM.b) != null) {
                                c1673830tYA.setValue(Boolean.TRUE);
                                return;
                            }
                            return;
                        }
                        iReturn.onFailed(0, "aweme or context or model is null");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.insertionad.AdLongVideoInsertCardJSBridgeUtils$registerFeedLearnMoreButtonClick$1", "felea3morbutcl", "java/lang/Exception", ProfileManager.VERSION);
                        iReturn.onFailed(0, "params parse error");
                    }
                }
            });
            final Context context4 = this.LIZIZ;
            if (context4 != null) {
                final LokiXBridgeMethodFinderImpl lokiXBridgeMethodFinderImpl = new LokiXBridgeMethodFinderImpl();
                ?? r2 = new AbstractC1520880pZT(context4, lokiXBridgeMethodFinderImpl) { // from class: X.0qpI
                    @Override // X.InterfaceC1519330pWy
                    public final Map<String, InterfaceC1519340pWz> LIZIZ() {
                        return new ArrayMap();
                    }
                };
                i = 1;
                c1569130qpI = r2;
            } else {
                i = 1;
                c1569130qpI = null;
            }
            final Integer num2 = null;
            C21510218zx c21510218zx = new C21510218zx(false ? 1 : 0, c1569060qpB2, c1569130qpI, i);
            int rit = awemeRawAdLIZIZ.getRit();
            AwemeAdData awemeAdData2 = awemeRawAdLIZIZ.adData;
            if (awemeAdData2 == null || (creativeId = awemeAdData2.getCreativeId()) == null) {
                creativeId = "";
            }
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                CallResult callResult = callScope2.getCallResult();
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("value", creativeId);
                if (rit > 0) {
                    strValueOf = String.valueOf(rit);
                } else {
                    strValueOf = "40001";
                }
                pairArr[1] = TuplesKt.to("rit", strValueOf);
                i2 = 2;
                pairArr[2] = TuplesKt.to("container_type", "mannor");
                callResult.value = MapsKt__MapsKt.mutableMapOf(pairArr);
            } else {
                i2 = 2;
            }
            Map map3 = (Map) callScope2.getCallResult().value;
            C1565490qjQ c1565490qjQ = new C1565490qjQ(C1565550qjW.LIZ(), i2);
            C202506145l c202506145l3 = this.LIZ;
            if (c202506145l3 != null) {
                num2 = c202506145l3.LIZLLL;
                numValueOf = Integer.valueOf(c202506145l3.LJFF);
            } else {
                numValueOf = null;
            }
            final InterfaceC20268214Cf interfaceC20268214Cf2 = this.LJII;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            StyleTemplate styleTemplate3 = awemeRawAdLIZIZ.styleTemplate;
            if (styleTemplate3 != null && (componentDataMap = styleTemplate3.getComponentDataMap()) != null) {
                Iterator<Map.Entry<String, ComponentData>> it = componentDataMap.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (!TextUtils.isEmpty(key)) {
                        linkedHashMap2.put(key, new InterfaceC21504618z3() { // from class: X.190X
                            @Override // X.InterfaceC21504618z3
                            public final void LIZ(InterfaceC21506818zP interfaceC21506818zP) {
                                C879220YUj.LIZJ(this, interfaceC21506818zP);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJIIIIZZ(InterfaceC21506818zP interfaceC21506818zP) {
                                C879220YUj.LJFF(this, interfaceC21506818zP);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJIIJ(InterfaceC21506818zP interfaceC21506818zP) {
                                C879220YUj.LIZIZ(this, interfaceC21506818zP);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LIZIZ(InterfaceC21506818zP mannorComponent) {
                                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                                C879220YUj.LJIIJ(this, mannorComponent);
                                AdALogHelper.LIZIZ("AdSpecialCardComponent", "MannorComponentLifeCycle: onRuntimeReady");
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJII(InterfaceC21506818zP mannorComponent) {
                                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                                C879220YUj.LJII(this, mannorComponent);
                                AdALogHelper.LIZIZ("AdSpecialCardComponent", "MannorComponentLifeCycle: onPerShow");
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJFF(InterfaceC21506818zP mannorComponent, JSONObject extra) {
                                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                                Intrinsics.checkNotNullParameter(extra, "extra");
                                C879220YUj.LJI(this, mannorComponent, extra);
                                AdALogHelper.LIZIZ("AdSpecialCardComponent", "MannorComponentLifeCycle: onLoadSuccess");
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJIIIZ(InterfaceC21506818zP mannorComponent, JSONObject extra) {
                                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                                Intrinsics.checkNotNullParameter(extra, "extra");
                                C879220YUj.LJIIJJI(this, mannorComponent, extra);
                                AdALogHelper.LIZIZ("AdSpecialCardComponent", "MannorComponentLifeCycle: onShow");
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJ(InterfaceC21506818zP mannorComponent, JSONObject extra) {
                                int iIntValue;
                                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                                Intrinsics.checkNotNullParameter(extra, "extra");
                                C879220YUj.LJIIL(this, mannorComponent, extra);
                                AdALogHelper.LIZIZ("AdSpecialCardComponent", "MannorComponentLifeCycle: onStartLoad");
                                Integer num3 = num2;
                                if (num3 != null) {
                                    if (num3.intValue() == 1) {
                                        if (Intrinsics.areEqual(mannorComponent.getType(), "2837")) {
                                            Pair[] pairArr2 = new Pair[1];
                                            Integer num4 = numValueOf;
                                            if (num4 != null) {
                                                iIntValue = num4.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                            pairArr2[0] = TuplesKt.to("ad_card_width", Integer.valueOf(iIntValue));
                                            mannorComponent.setGlobalProps(MapsKt__MapsKt.hashMapOf(pairArr2));
                                            return;
                                        }
                                        return;
                                    }
                                    num3.intValue();
                                }
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJI(InterfaceC21506818zP mannorComponent, JSONObject extra) {
                                InterfaceC20268214Cf interfaceC20268214Cf3;
                                InterfaceC20268214Cf interfaceC20268214Cf4;
                                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                                Intrinsics.checkNotNullParameter(extra, "extra");
                                C879220YUj.LJIIIIZZ(this, mannorComponent, extra);
                                AdALogHelper.LIZIZ("AdSpecialCardComponent", "MannorComponentLifeCycle: onRenderSuccess");
                                AwemeRawAd rawAd = awemeRawAdLIZIZ;
                                Intrinsics.checkNotNullParameter(rawAd, "rawAd");
                                C1033020csb.LIZ(rawAd, "component_render", null);
                                Integer num3 = num2;
                                if (num3 != null) {
                                    if (num3.intValue() == 1) {
                                        if (Intrinsics.areEqual(mannorComponent.getType(), "2837") && (interfaceC20268214Cf4 = interfaceC20268214Cf2) != null) {
                                            interfaceC20268214Cf4.onLoadSuccess();
                                            return;
                                        }
                                        return;
                                    }
                                    if (num3.intValue() != 2 || !Intrinsics.areEqual(mannorComponent.getType(), "2838") || (interfaceC20268214Cf3 = interfaceC20268214Cf2) == null) {
                                        return;
                                    }
                                    interfaceC20268214Cf3.onLoadSuccess();
                                }
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LIZLLL(InterfaceC21506818zP interfaceC21506818zP, String str2, JSONObject jSONObject) {
                                C879220YUj.LIZ(this, interfaceC21506818zP, str2, jSONObject);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LIZJ(InterfaceC21506818zP mannorComponent, int i3, int i4, String str2, JSONObject extra) {
                                InterfaceC20268214Cf interfaceC20268214Cf3;
                                InterfaceC20268214Cf interfaceC20268214Cf4;
                                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                                Intrinsics.checkNotNullParameter(extra, "extra");
                                C879220YUj.LIZLLL(this, mannorComponent, extra);
                                AdALogHelper.LIZIZ("AdSpecialCardComponent", "MannorComponentLifeCycle: onDowngrade");
                                AwemeRawAd rawAd = awemeRawAdLIZIZ;
                                Intrinsics.checkNotNullParameter(rawAd, "rawAd");
                                C1033020csb.LIZ(rawAd, "component_downgrade", null);
                                Integer num3 = num2;
                                if (num3 != null) {
                                    if (num3.intValue() == 1) {
                                        if (Intrinsics.areEqual(mannorComponent.getType(), "2837") && (interfaceC20268214Cf4 = interfaceC20268214Cf2) != null) {
                                            interfaceC20268214Cf4.onLoadFail();
                                            return;
                                        }
                                        return;
                                    }
                                    if (num3.intValue() != 2 || !Intrinsics.areEqual(mannorComponent.getType(), "2838") || (interfaceC20268214Cf3 = interfaceC20268214Cf2) == null) {
                                        return;
                                    }
                                    interfaceC20268214Cf3.onLoadFail();
                                }
                            }
                        });
                    }
                }
            }
            ILokiBus iLokiBusLJFF = null;
            C21505918zG c21505918zG = new C21505918zG(context2, awemeAdData, logExtra, styleTemplate, str, linkedHashMap, null, c21510218zx, map3, c1565490qjQ, null, null, linkedHashMap2, new InterfaceC21506018zH() { // from class: X.14Ce
                @Override // X.InterfaceC21506018zH
                public final void LIZ(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                }

                @Override // X.InterfaceC21506018zH
                public final float getFontScale() {
                    return CommonAdUtilsKt.LIZLLL();
                }

                @Override // X.InterfaceC21506018zH
                public final boolean LIZIZ(Function2<? super Boolean, ? super String, Unit> onShow) {
                    Intrinsics.checkNotNullParameter(onShow, "onShow");
                    AdALogHelper.LIZIZ("AdSpecialCardComponent", "hostStateHelper: handleSetVisible");
                    C215109190e c215109190e = this.LIZ;
                    c215109190e.LJI = onShow;
                    InterfaceC20268214Cf interfaceC20268214Cf3 = c215109190e.LJII;
                    if (interfaceC20268214Cf3 != null) {
                        interfaceC20268214Cf3.LIZ();
                        return true;
                    }
                    return true;
                }
            }, null, true, 372736);
            InterfaceC215114190j interfaceC215114190jLIZJ = C21505118z8.LIZ.LIZJ(c21505918zG);
            this.LJ = interfaceC215114190jLIZJ;
            C21510218zx c21510218zx2 = c21505918zG.LJII;
            if (c21510218zx2 != null) {
                mannorContextProviderFactory = c21510218zx2.LIZIZ;
            } else {
                mannorContextProviderFactory = null;
            }
            if ((mannorContextProviderFactory instanceof C1569060qpB) && (c1569060qpB = (C1569060qpB) mannorContextProviderFactory) != null) {
                if (interfaceC215114190jLIZJ != null) {
                    iLokiBusLJFF = interfaceC215114190jLIZJ.LJFF();
                }
                c1569060qpB.LJI = iLokiBusLJFF;
            }
        }
        InterfaceC215114190j interfaceC215114190j = this.LJ;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.Xd();
        }
    }
}
