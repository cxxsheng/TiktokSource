package Y;

import X.C02A8;
import X.C1015280cPz;
import X.C1494030osA;
import X.C1510820pJF;
import X.C1510980pJV;
import X.C1511300pK1;
import X.C1565020qif;
import X.C1569230qpS;
import X.C1569460qpp;
import X.C1569760qqJ;
import X.C1906380zbF;
import X.C1909880zgt;
import X.C1916040zqp;
import X.RunnableC1494040osB;
import X.RunnableC1494050osC;
import android.content.res.Resources;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.experiment.LifeLynxOptExperiment;
import com.bytedance.locallife.biz.perf.PoiPredecodeExperimentV2;
import com.bytedance.locallife.biz.plugin.LynxTemplateDecodePlugin;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager;
import com.bytedance.locallife.poi.poidetail.container.plugin.delivery.PoiDeliveryMobPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.lynx.PoiLynxLifecycleEventPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfGoodsDetailPredecodePlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.RouterType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AObserverS261S0100000_31 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException, Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
        }
    }

    public AObserverS261S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1906380zbF it = (C1906380zbF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIIL(it);
    }

    public static final void onChanged$10(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1906380zbF it = (C1906380zbF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIILL(it);
    }

    public static final void onChanged$11(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1906380zbF it = (C1906380zbF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIILJJIL(it);
    }

    public static final void onChanged$12(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1906380zbF it = (C1906380zbF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIIZILJ(it);
    }

    public static final void onChanged$13(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1906380zbF it = (C1906380zbF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIILIIL(it);
    }

    public static final void onChanged$2(AObserverS261S0100000_31 aObserverS261S0100000_31, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).getClass();
    }

    public static final void onChanged$3(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        ((Boolean) obj).booleanValue();
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).getClass();
    }

    public static final void onChanged$4(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1916040zqp it = (C1916040zqp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIIIIZZ(it);
    }

    public static final void onChanged$5(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1906380zbF it = (C1906380zbF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIIJ(it);
    }

    public static final void onChanged$6(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1906380zbF it = (C1906380zbF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIIJJI(it);
    }

    public static final void onChanged$7(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1906380zbF it = (C1906380zbF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIJ(it);
    }

    public static final void onChanged$8(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1906380zbF it = (C1906380zbF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIIIZ(it);
    }

    public static final void onChanged$9(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1906380zbF it = (C1906380zbF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aObserverS261S0100000_31.l0).LJIILLIIL(it);
    }

    public static final void onChanged$14(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1510980pJV c1510980pJV;
        HashMap<String, Object> map = (HashMap) obj;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(((GoodsShelvesContentFragment) aObserverS261S0100000_31.l0).c);
        if (liveLocalLifeViewModelLIZ != null && (c1510980pJV = (C1510980pJV) liveLocalLifeViewModelLIZ.f8021t.getValue()) != null) {
            c1510980pJV.LIZ("openLiveLifePopup", map);
        }
    }

    public static final void onChanged$21(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        if (dDoubleValue >= 0.0d) {
            ((C1569760qqJ) aObserverS261S0100000_31.l0).D = dDoubleValue;
        }
    }

    public static final void onChanged$15(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) throws Resources.NotFoundException {
        int i;
        Boolean changeErrMsg = (Boolean) obj;
        Intrinsics.checkNotNullExpressionValue(changeErrMsg, "changeErrMsg");
        if (changeErrMsg.booleanValue()) {
            i = R.string.__res_0x7f11695a;
        } else {
            i = R.string.__res_0x7f116a5a;
        }
        String string = HostServiceUtilsKt.LJJII().getApplicationContext().getResources().getString(i);
        TextView textView = ((GoodsShelvesContentFragment) aObserverS261S0100000_31.l0).o;
        if (textView != null) {
            textView.setText(string);
        }
    }

    public static final void onChanged$16(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        MutableLiveData<C1510820pJF> mutableLiveData;
        C1510820pJF c1510820pJF = (C1510820pJF) obj;
        if (c1510820pJF.LIZ) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(((GoodsShelvesDialogFragment) aObserverS261S0100000_31.l0).getUniqueKey());
            if (liveLocalLifeViewModelLIZ != null) {
                liveLocalLifeViewModelLIZ.N = c1510820pJF.LIZIZ;
            }
            ((GoodsShelvesDialogFragment) aObserverS261S0100000_31.l0).dismissPage();
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(((GoodsShelvesDialogFragment) aObserverS261S0100000_31.l0).getUniqueKey());
            if (liveLocalLifeViewModelLIZ2 != null && (mutableLiveData = liveLocalLifeViewModelLIZ2.i) != null) {
                mutableLiveData.postValue(new C1510820pJF(2));
            }
        }
    }

    public static final void onChanged$17(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        if (((Number) obj).intValue() == 5 && !Intrinsics.areEqual(((PoiDetailBizContainerFragment) aObserverS261S0100000_31.l0).eW().A.get("delay_close_by_nearby"), Boolean.TRUE)) {
            PoiDetailNewPageManager.LIZ(((PoiDetailBizContainerFragment) aObserverS261S0100000_31.l0).M);
        }
    }

    public static final void onChanged$18(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        String str;
        JSONObject jSONObject = (JSONObject) obj;
        PoiBundle poiBundleLJIJJLI = ((PoiDeliveryMobPlugin) aObserverS261S0100000_31.l0).LJIJJLI();
        if (poiBundleLJIJJLI != null && (str = poiBundleLJIJJLI.sessionId) != null) {
            PoiDeliveryMobPlugin poiDeliveryMobPlugin = (PoiDeliveryMobPlugin) aObserverS261S0100000_31.l0;
            if (Intrinsics.areEqual(jSONObject.optString("has_delivery", "0"), ProfileManager.VERSION) && !poiDeliveryMobPlugin.d) {
                JSONObject jSONObjectLIZJ = HostServiceUtilsKt.LJJJJL().LIZJ(str);
                if (jSONObjectLIZJ != null) {
                    C1015280cPz.LIZLLL("poi_has_delivery", jSONObjectLIZJ);
                }
                poiDeliveryMobPlugin.d = true;
            }
        }
    }

    public static final void onChanged$19(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) throws JSONException {
        String str;
        ((Number) obj).intValue();
        PoiLynxLifecycleEventPlugin poiLynxLifecycleEventPlugin = (PoiLynxLifecycleEventPlugin) aObserverS261S0100000_31.l0;
        poiLynxLifecycleEventPlugin.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        PoiBundle poiBundleLJIJJLI = poiLynxLifecycleEventPlugin.LJIJJLI();
        if (poiBundleLJIJJLI == null || (str = poiBundleLJIJJLI.sessionId) == null) {
            str = "";
        }
        jSONObject.put("session_id", str);
        EventCenter.enqueueEvent(new Event("poi_half_container_start_close", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
    }

    public static final void onChanged$22(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        String string;
        Long creativeId;
        if (!((Boolean) obj).booleanValue()) {
            C1569230qpS c1569230qpS = (C1569230qpS) aObserverS261S0100000_31.l0;
            if (c1569230qpS.A) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c1569230qpS.a.getAweme());
                if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                    string = creativeId.toString();
                } else {
                    string = null;
                }
                C1565020qif.LIZIZ(string, RouterType.OUTSIDE, new HashMap());
            }
        }
    }

    public static final void onChanged$23(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) throws JSONException {
        Aweme aweme;
        Triple triple = (Triple) obj;
        if (((Boolean) triple.getFirst()).booleanValue() && (aweme = ((C1569460qpp) aObserverS261S0100000_31.l0).LIZJ) != null && aweme.getAid().equals(triple.getThird())) {
            ((C1569460qpp) aObserverS261S0100000_31.l0).LJIIZILJ = ((Double) triple.getSecond()).doubleValue();
            C1569460qpp c1569460qpp = (C1569460qpp) aObserverS261S0100000_31.l0;
            c1569460qpp.LJIJI(c1569460qpp.LIZJ, true);
        }
    }

    public static final void onChanged$0(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        C1909880zgt ditoParams = (C1909880zgt) obj;
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        LynxTemplateDecodePlugin lynxTemplateDecodePlugin = (LynxTemplateDecodePlugin) aObserverS261S0100000_31.l0;
        lynxTemplateDecodePlugin.e = ditoParams.LIZ;
        lynxTemplateDecodePlugin.f = lynxTemplateDecodePlugin.g.invoke();
        if (!Intrinsics.areEqual(HostServiceUtilsKt.LJIJJ().getValue("poi_lynx_decode_policy"), (Object) 1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((LynxTemplateDecodePlugin) aObserverS261S0100000_31.l0).e);
            sb.append(((LynxTemplateDecodePlugin) aObserverS261S0100000_31.l0).f);
            String strRelease = StringBuilderCache.release(sb);
            Map<String, Integer> map = LynxTemplateDecodePlugin.h;
            if (!map.containsKey(strRelease) || LifeLynxOptExperiment.LIZ().LIZ()) {
                LynxTemplateDecodePlugin lynxTemplateDecodePlugin2 = (LynxTemplateDecodePlugin) aObserverS261S0100000_31.l0;
                String page = lynxTemplateDecodePlugin2.e;
                String bizCode = lynxTemplateDecodePlugin2.f;
                ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(lynxTemplateDecodePlugin2, 104);
                Intrinsics.checkNotNullParameter(page, "page");
                Intrinsics.checkNotNullParameter(bizCode, "bizCode");
                ThreadPoolHelper.getIOExecutor().execute(new RunnableC1494040osB(page, bizCode, aLambdaS915S0100000_31));
                if (LifeLynxOptExperiment.LIZ().LJFF()) {
                    LynxTemplateDecodePlugin lynxTemplateDecodePlugin3 = (LynxTemplateDecodePlugin) aObserverS261S0100000_31.l0;
                    String page2 = lynxTemplateDecodePlugin3.e;
                    String bizCode2 = lynxTemplateDecodePlugin3.f;
                    ALambdaS915S0100000_31 aLambdaS915S0100000_312 = new ALambdaS915S0100000_31(lynxTemplateDecodePlugin3, 105);
                    Intrinsics.checkNotNullParameter(page2, "page");
                    Intrinsics.checkNotNullParameter(bizCode2, "bizCode");
                    ThreadPoolHelper.getIOExecutor().execute(new RunnableC1494050osC(page2, bizCode2, aLambdaS915S0100000_312));
                }
                map.put(strRelease, 0);
            }
        }
    }

    public static final void onChanged$20(AObserverS261S0100000_31 aObserverS261S0100000_31, Object obj) {
        String strLIZ;
        String str;
        Map<String, C1494030osA> map = PoiPredecodeExperimentV2.LIZJ;
        String str2 = null;
        if (map.containsKey("poi_lynx_decode_after_fmp_poi_detail_ng")) {
            C1494030osA c1494030osA = (C1494030osA) ((LinkedHashMap) map).get("poi_lynx_decode_after_fmp_poi_detail_ng");
            if (c1494030osA != null) {
                strLIZ = c1494030osA.LIZ();
            } else {
                return;
            }
        } else {
            try {
                Object value = HostServiceUtilsKt.LJIJJ().getValue("poi_lynx_opt");
                if (value == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(value.toString());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    if (Intrinsics.areEqual(itKeys.next(), "poi_lynx_decode_after_fmp_poi_detail_ng")) {
                        C1494030osA c1494030osA2 = (C1494030osA) C02A8.LIZ(jSONObject.optString("poi_lynx_decode_after_fmp_poi_detail_ng"), C1494030osA.class);
                        PoiPredecodeExperimentV2.LIZJ.put("poi_lynx_decode_after_fmp_poi_detail_ng", c1494030osA2);
                        if (c1494030osA2 == null) {
                            return;
                        } else {
                            strLIZ = c1494030osA2.LIZ();
                        }
                    }
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.biz.per1.poi226", "getPageForAfterFmp", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        if (strLIZ != null) {
            PoiPerfGoodsDetailPredecodePlugin poiPerfGoodsDetailPredecodePlugin = (PoiPerfGoodsDetailPredecodePlugin) aObserverS261S0100000_31.l0;
            PoiBundle poiBundleLJIJJLI = poiPerfGoodsDetailPredecodePlugin.LJIJJLI();
            if (poiBundleLJIJJLI != null) {
                str2 = poiBundleLJIJJLI.bizCode;
            }
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            AFLambdaS356S0000000_4 enableCodeCache = AFLambdaS356S0000000_4.get$arr$(152);
            Intrinsics.checkNotNullParameter(enableCodeCache, "enableCodeCache");
            ThreadPoolHelper.getIOExecutor().execute(new RunnableC1494040osB(strLIZ, str2, enableCodeCache));
            if (LifeLynxOptExperiment.LIZ().LJ()) {
                PoiBundle poiBundleLJIJJLI2 = poiPerfGoodsDetailPredecodePlugin.LJIJJLI();
                if (poiBundleLJIJJLI2 != null && (str = poiBundleLJIJJLI2.bizCode) != null) {
                    str3 = str;
                }
                AFLambdaS356S0000000_4 enableCodeCache2 = AFLambdaS356S0000000_4.get$arr$(153);
                Intrinsics.checkNotNullParameter(enableCodeCache2, "enableCodeCache");
                ThreadPoolHelper.getIOExecutor().execute(new RunnableC1494050osC(strLIZ, str3, enableCodeCache2));
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(34:7|(33:9|(1:11)|12|(1:14)(1:18)|15|153|(4:21|(1:23)|24|(3:44|(1:46)|47)(2:28|(3:40|(2:43|41)|167)))(1:(4:49|(1:51)|52|(2:56|(2:64|(3:78|(2:81|79)|166))(3:60|(1:62)|63))(0))(1:82))|85|(4:88|(3:157|90|160)(1:159)|158|86)|156|(2:92|(1:137)(1:96))(0)|(1:136)(1:100)|101|(1:103)|104|(1:134)(1:108)|109|(1:111)(1:133)|112|(1:114)|115|(1:117)|118|(1:120)(1:132)|121|(1:123)(1:131)|124|(1:126)(1:130)|127|(5:154|138|139|(4:142|(3:162|144|165)(1:164)|163|140)|161)|(1:151)|149|150)(1:19)|20|12|(0)(0)|15|153|(0)(0)|85|(1:86)|156|(0)(0)|(2:98|136)(1:136)|101|(0)|104|(2:106|134)(0)|109|(0)(0)|112|(0)|115|(0)|118|(0)(0)|121|(0)(0)|124|(0)(0)|127|(0)|(1:151)(0)|149|150) */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0178, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0179, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.u.aw.p.an.mon.pre.LifeAnchorShouldShowPresenter", "bulex", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r12 = new org.json.JSONObject();
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0270 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064 A[Catch: Exception -> 0x0178, TRY_ENTER, TryCatch #0 {Exception -> 0x0178, blocks: (B:49:0x00e1, B:52:0x00ea, B:54:0x00f9, B:60:0x010d, B:63:0x011e, B:56:0x00ff, B:58:0x0107, B:64:0x0126, B:66:0x012e, B:68:0x0134, B:70:0x013a, B:72:0x013e, B:74:0x0144, B:76:0x014a, B:78:0x0150, B:79:0x0158, B:81:0x015e, B:82:0x0172, B:21:0x0064, B:24:0x006b, B:26:0x0078, B:28:0x0080, B:30:0x0088, B:32:0x008e, B:34:0x0092, B:36:0x0098, B:38:0x009e, B:40:0x00a4, B:41:0x00ac, B:43:0x00b2, B:44:0x00c6, B:47:0x00d7), top: B:153:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010d A[Catch: Exception -> 0x0178, TryCatch #0 {Exception -> 0x0178, blocks: (B:49:0x00e1, B:52:0x00ea, B:54:0x00f9, B:60:0x010d, B:63:0x011e, B:56:0x00ff, B:58:0x0107, B:64:0x0126, B:66:0x012e, B:68:0x0134, B:70:0x013a, B:72:0x013e, B:74:0x0144, B:76:0x014a, B:78:0x0150, B:79:0x0158, B:81:0x015e, B:82:0x0172, B:21:0x0064, B:24:0x006b, B:26:0x0078, B:28:0x0080, B:30:0x0088, B:32:0x008e, B:34:0x0092, B:36:0x0098, B:38:0x009e, B:40:0x00a4, B:41:0x00ac, B:43:0x00b2, B:44:0x00c6, B:47:0x00d7), top: B:153:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$24(Y.AObserverS261S0100000_31 r17, java.lang.Object r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS261S0100000_31.onChanged$24(Y.AObserverS261S0100000_31, java.lang.Object):void");
    }
}
