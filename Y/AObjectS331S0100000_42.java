package Y;

import X.C1002310c54;
import X.C11A6;
import X.C1289540jYL;
import X.C1442240nWd;
import X.C15B5;
import X.C15W7;
import X.C15WD;
import X.C15ZL;
import X.C15ZN;
import X.C16EX;
import X.C16JU;
import X.C1726060uuP;
import X.C1866710yZG;
import X.C20523015Cf;
import X.C20541515Ji;
import X.C20617415fF;
import X.C20617615fH;
import X.C20617715fI;
import X.C20618315fO;
import X.C20618815fT;
import X.C20619115fW;
import X.C20619715fc;
import X.C20620015ff;
import X.C20621115fq;
import X.C20634715i2;
import X.C20796316Ji;
import X.C20796416Jj;
import X.C20871716fA;
import X.C21223317um;
import X.C596270NKc;
import X.InterfaceC1448270ngM;
import X.InterfaceC1641620siD;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.link.biz.component.BreakThroughBarUIOperation;
import com.bytedance.android.shopping.deepfeed.ui.vh.DeepFeedProductVH;
import com.bytedance.android.shopping.deepfeed.viewmodel.DeepFeedProductViewModel;
import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.ui.vh.InFeedProductVH;
import com.bytedance.android.shopping.infeed.viewmodel.InFeedProductViewModel;
import com.bytedance.android.shopping.infeed.weights.InFeedProductHeaderView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityConfigParam;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.ui.AboutActivity;
import com.ss.aweme.paas.CallScope;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class AObjectS331S0100000_42 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$12(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        C20796316Ji.LIZIZ((C20796316Ji) aObjectS331S0100000_42.l0);
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            default:
                return null;
        }
    }

    public AObjectS331S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$11(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        ((C16EX) aObjectS331S0100000_42.l0).LJIILJJIL = (String) obj;
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        ((ObservableEmitter) aObjectS331S0100000_42.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static final Object invoke$16(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        ((ObservableEmitter) aObjectS331S0100000_42.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        ((ObservableEmitter) aObjectS331S0100000_42.l0).onError((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        ((ObservableEmitter) aObjectS331S0100000_42.l0).onNext(obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$19(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        ((ObservableEmitter) aObjectS331S0100000_42.l0).onError((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        ((C20634715i2) aObjectS331S0100000_42.l0).u2 = ((Boolean) obj).booleanValue();
        return null;
    }

    public AObjectS331S0100000_42(C20634715i2 c20634715i2, int i) {
        this.$t = i;
        if (6 - i != 0) {
            this.l0 = c20634715i2;
        } else {
            this.l0 = c20634715i2;
        }
    }

    public static final Object invoke$13(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        String str = ((C20871716fA) aObjectS331S0100000_42.l0).d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sei backup getMultiAnchorList failed ");
        sb.append(obj);
        C21223317um.LIZJ(4, str, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        C15B5 c15b5 = (C15B5) aObjectS331S0100000_42.l0;
        Boolean bool = (Boolean) obj;
        if (c15b5 != null) {
            if (bool.booleanValue()) {
                c15b5.onSuccess();
                return null;
            }
            c15b5.onFail();
            return null;
        }
        return null;
    }

    public static final Object invoke$6(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        C20634715i2 c20634715i2 = (C20634715i2) aObjectS331S0100000_42.l0;
        CallScope callScope = (CallScope) obj;
        c20634715i2.getClass();
        callScope.on(7, new ARunnableS378S0100000_42(c20634715i2, 24));
        return callScope.onDefault(new ARunnableS165S0000000_42(1));
    }

    public static final Object invoke$10(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        BreakThroughBarUIOperation breakThroughBarUIOperation = (BreakThroughBarUIOperation) aObjectS331S0100000_42.l0;
        breakThroughBarUIOperation.getClass();
        String strLIZ = C20523015Cf.LIZ(breakThroughBarUIOperation);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BreakThroughUIOperationImpl load success with ");
        sb.append(obj);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$20(AObjectS331S0100000_42 aObjectS331S0100000_42, Object it) {
        AnchorRtcConnectManager anchorRtcConnectManager = (AnchorRtcConnectManager) aObjectS331S0100000_42.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player onlineList change: ");
        sb.append(it);
        C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
        anchorRtcConnectManager.LJ();
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        PoiStruct poiStruct;
        boolean z;
        InterfaceC1448270ngM interfaceC1448270ngM = (InterfaceC1448270ngM) aObjectS331S0100000_42.l0;
        C16JU c16ju = (C16JU) obj;
        C1442240nWd c1442240nWd = new C1442240nWd();
        if (c16ju != null && (poiStruct = c16ju.LIZIZ) != null) {
            if (c16ju.LIZ != 8 && !TextUtils.isEmpty(poiStruct.getPoiId())) {
                z = true;
            } else {
                z = false;
            }
            c1442240nWd.LIZ = z;
            String str = c16ju.LIZIZ.poiId;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1442240nWd.LIZJ = str;
            String str2 = c16ju.LIZIZ.poiName;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c1442240nWd.LIZIZ = str2;
        }
        interfaceC1448270ngM.LIZ(c1442240nWd);
        return null;
    }

    public static final Object invoke$8(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        AboutActivity aboutActivity = (AboutActivity) aObjectS331S0100000_42.l0;
        CallScope callScope = (CallScope) obj;
        aboutActivity.getClass();
        callScope.on(6, new ARunnableS378S0100000_42(aboutActivity, 25));
        callScope.on(4, new ARunnableS378S0100000_42(aboutActivity, 26));
        callScope.on(5, new ARunnableS378S0100000_42(aboutActivity, 27));
        return callScope.onDefault(new ARunnableS165S0000000_42(2));
    }

    public static final Object invoke$9(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        BreakThroughBarUIOperation breakThroughBarUIOperation = (BreakThroughBarUIOperation) aObjectS331S0100000_42.l0;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS331S0100000_42(breakThroughBarUIOperation, 10));
        componentLifecycle.LIZJ(new AObjectS829S0100000_42(breakThroughBarUIOperation, 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) throws JSONException {
        int iIntValue;
        String str;
        ImSecurityConfigParam configParam = (ImSecurityConfigParam) obj;
        Intrinsics.checkNotNullParameter(configParam, "configParam");
        String strLIZ = configParam.LIZ();
        if (strLIZ != null) {
            C1726060uuP.LIZIZ(strLIZ, "sky_eye");
            JSONObject jSONObject = new JSONObject();
            C20541515Ji c20541515Ji = (C20541515Ji) aObjectS331S0100000_42.l0;
            Integer numLJI = c20541515Ji.LIZ.LJI();
            if (numLJI != null) {
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = -1;
            }
            jSONObject.put("toast_id", iIntValue);
            jSONObject.put("window_type", C11A6.LJ(c20541515Ji.LIZ));
            if (c20541515Ji.LJ) {
                str = "group";
            } else {
                str = "private";
            }
            jSONObject.put("chat_type", str);
            jSONObject.put("conversation_id", c20541515Ji.LJFF);
            jSONObject.put("action_type", "click_link");
            jSONObject.put("link_type", C11A6.LIZLLL(configParam));
            jSONObject.put("skyeye_extra", c20541515Ji.LJII);
            C1866710yZG.LJI("im_warning_chat_bar", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        String strLIZ;
        Integer numLIZIZ;
        String strLIZ2;
        String strLJ;
        List<C15ZL> listLIZJ;
        C15ZL c15zl;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            ((DeepFeedProductVH) aObjectS331S0100000_42.l0).b.getHeaderView().getMuteIcon().setVisibility(8);
            ((DeepFeedProductVH) aObjectS331S0100000_42.l0).b.getHeaderView().getUnmuteIcon().setVisibility(8);
        }
        DeepFeedProductViewModel deepFeedProductViewModelK2 = ((DeepFeedProductVH) aObjectS331S0100000_42.l0).k2();
        InFeedProductV2 inFeedProductV2 = ((DeepFeedProductVH) aObjectS331S0100000_42.l0).g;
        Integer numAl1 = deepFeedProductViewModelK2.al1(inFeedProductV2);
        if (numAl1 != null) {
            int iIntValue = numAl1.intValue();
            C20617415fF c20617415fF = deepFeedProductViewModelK2.d;
            if (c20617415fF != null && inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
                Pair<String, ? extends Object>[] pairArr = new Pair[7];
                pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue));
                C20620015ff c20620015ffLIZ = c20618315fO.LIZ();
                String strLIZLLL = null;
                if (c20620015ffLIZ != null) {
                    strLIZ = c20620015ffLIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                pairArr[1] = TuplesKt.to("product_id", strLIZ);
                C20619115fW respExtra = inFeedProductV2.getRespExtra();
                if (respExtra != null) {
                    numLIZIZ = respExtra.LIZIZ();
                } else {
                    numLIZIZ = null;
                }
                pairArr[2] = TuplesKt.to("inflow_page_number", numLIZIZ);
                C20621115fq custom = inFeedProductV2.getCustom();
                if (custom != null) {
                    strLIZ2 = custom.LIZ();
                } else {
                    strLIZ2 = null;
                }
                pairArr[3] = TuplesKt.to("recommend_info", strLIZ2);
                C20619115fW respExtra2 = inFeedProductV2.getRespExtra();
                if (respExtra2 != null) {
                    strLJ = respExtra2.LJ();
                } else {
                    strLJ = null;
                }
                pairArr[4] = TuplesKt.to("request_id", strLJ);
                C20618815fT c20618815fTLJI = c20618315fO.LJI();
                if (c20618815fTLJI != null && (listLIZJ = c20618815fTLJI.LIZJ()) != null && (c15zl = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
                    strLIZLLL = c15zl.LIZLLL();
                }
                pairArr[5] = TuplesKt.to("video_id", strLIZLLL);
                pairArr[6] = TuplesKt.to("is_play_success", Integer.valueOf(zBooleanValue ? 1 : 0));
                c20617415fF.doEventAction("live_playback_play_start", pairArr);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        Map<Object, Object> dataMapForEditActivity;
        String str;
        String str2;
        C20796416Jj c20796416Jj = (C20796416Jj) aObjectS331S0100000_42.l0;
        c20796416Jj.getClass();
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null) {
            dataMapForEditActivity = iExternalService.infoService().getDataMapForEditActivity(c20796416Jj.getContext());
        } else {
            dataMapForEditActivity = null;
        }
        if (dataMapForEditActivity == null) {
            str = null;
        } else {
            str = (String) dataMapForEditActivity.get("enter_from");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (TextUtils.isEmpty(str)) {
            MobClick mobClick = new MobClick();
            String str3 = "video_publish_page";
            mobClick.setLabelName("video_publish_page");
            mobClick.setEventName("search_poi");
            C1289540jYL c1289540jYL = new C1289540jYL();
            c1289540jYL.LIZIZ("key_word", c20796416Jj.k);
            mobClick.setJsonObject(c1289540jYL.LIZJ());
            MobClickHelper.onEvent(mobClick);
            if (c20796416Jj.h.isFromLive() || c20796416Jj.h.isFromNewLive()) {
                if (c20796416Jj.h.isInRoom()) {
                    str3 = "live_take_detail";
                } else {
                    str3 = "live_take_entrance";
                }
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        } else {
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
        }
        eventMapBuilderNewBuilder.appendParam("publish_type", "store_promotion");
        if (!TextUtils.isEmpty(c20796416Jj.k)) {
            str2 = "search_poi";
        } else {
            str2 = "default_search_poi";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("key_word", c20796416Jj.k);
        eventMapBuilderNewBuilder.appendParam("search_region_type", c20796416Jj.getPoiSearchRegionType());
        PoiSearchDialogParams poiSearchDialogParams = c20796416Jj.h;
        if (poiSearchDialogParams != null) {
            eventMapBuilderNewBuilder.appendParam("creation_id", poiSearchDialogParams.getCreationId());
        }
        C1002310c54.LIZJ("search_poi", eventMapBuilderNewBuilder.builder());
        return null;
    }

    public static final Object invoke$2(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Function1<? super Boolean, Unit> function1 = ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).r;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        if (((ArrayList) ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).u).size() != 0 && !zBooleanValue && (((C15WD) ((ArrayList) ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).u).get(0)).LIZ == HeaderBannerItemType.LivePlayback || ((C15WD) ((ArrayList) ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).u).get(0)).LIZ == HeaderBannerItemType.CoverVideo)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).u).iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                } else {
                    if (i != 0) {
                    }
                    i = i2;
                }
                arrayList.add(next);
                i = i2;
            }
            ((ArrayList) ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).u).clear();
            ((ArrayList) ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).u).addAll(arrayList);
            ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).LIZ(false);
            C15W7 bannerAdapter = ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).getBannerAdapter();
            if (bannerAdapter != null) {
                ((ArrayList) bannerAdapter.d).clear();
                ((ArrayList) bannerAdapter.d).addAll(arrayList);
                bannerAdapter.notifyDataSetChanged();
            }
            InFeedProductHeaderView inFeedProductHeaderView = (InFeedProductHeaderView) aObjectS331S0100000_42.l0;
            inFeedProductHeaderView.b.LIZ(inFeedProductHeaderView.l, ((ArrayList) inFeedProductHeaderView.u).size());
            inFeedProductHeaderView.c.setup(((ArrayList) inFeedProductHeaderView.u).size());
            ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).setIgnoreAnimCall(false);
            ((InFeedProductHeaderView) aObjectS331S0100000_42.l0).LJ();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS331S0100000_42 aObjectS331S0100000_42, Object obj) {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        String strLIZ;
        String strLIZ2;
        String strLJ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Integer numLJI;
        String strLJII;
        List<C15ZL> listLIZJ;
        String str;
        String strLIZ3;
        String strLIZJ;
        String outflowEcomType;
        C15ZN c15znLIZLLL;
        C15ZN c15znLIZLLL2;
        List<C15ZL> listLIZJ2;
        C15ZL c15zl;
        List<C596270NKc> listLIZ;
        C596270NKc c596270NKc;
        List<C596270NKc> listLIZ2;
        C596270NKc c596270NKc2;
        JSONObject jSONObject;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            ((InFeedProductVH) aObjectS331S0100000_42.l0).b.getMuteIcon().setVisibility(8);
            ((InFeedProductVH) aObjectS331S0100000_42.l0).b.getUnmuteIcon().setVisibility(8);
        }
        InFeedProductViewModel inFeedProductViewModelK2 = ((InFeedProductVH) aObjectS331S0100000_42.l0).k2();
        InFeedProductV2 inFeedProductV2 = ((InFeedProductVH) aObjectS331S0100000_42.l0).g;
        Integer numAl1 = inFeedProductViewModelK2.al1(inFeedProductV2);
        if (numAl1 != null) {
            int iIntValue = numAl1.intValue();
            C20617715fI c20617715fI = inFeedProductViewModelK2.d;
            if (c20617715fI != null) {
                InFeedQueryParam inFeedQueryParam = inFeedProductViewModelK2.b;
                if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
                    Pair<String, ? extends Object>[] pairArr = new Pair[13];
                    pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue));
                    C20620015ff c20620015ffLIZ = c20618315fO.LIZ();
                    String strLIZLLL = null;
                    if (c20620015ffLIZ != null) {
                        strLIZ = c20620015ffLIZ.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    pairArr[1] = TuplesKt.to("product_id", strLIZ);
                    C20621115fq custom = inFeedProductV2.getCustom();
                    if (custom != null) {
                        strLIZ2 = custom.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    pairArr[2] = TuplesKt.to("recommend_info", strLIZ2);
                    C20619115fW respExtra = inFeedProductV2.getRespExtra();
                    if (respExtra != null) {
                        strLJ = respExtra.LJ();
                    } else {
                        strLJ = null;
                    }
                    pairArr[3] = TuplesKt.to("request_id", strLJ);
                    C20619715fc c20619715fcLJIIJ = c20618315fO.LJIIJ();
                    if (c20619715fcLJIIJ != null && (jSONObject = ECHybridGsonUtilKt.toJSONObject(c20619715fcLJIIJ)) != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    pairArr[4] = TuplesKt.to("price_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    C20617615fH c20617615fHLJIIJJI = c20618315fO.LJIIJJI();
                    if (c20617615fHLJIIJJI != null && (listLIZ2 = c20617615fHLJIIJJI.LIZ()) != null && (c596270NKc2 = (C596270NKc) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) != null) {
                        numLJI = c596270NKc2.LJI();
                    } else {
                        numLJI = null;
                    }
                    pairArr[5] = TuplesKt.to("reason_type", numLJI);
                    C20617615fH c20617615fHLJIIJJI2 = c20618315fO.LJIIJJI();
                    if (c20617615fHLJIIJJI2 != null && (listLIZ = c20617615fHLJIIJJI2.LIZ()) != null && (c596270NKc = (C596270NKc) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                        strLJII = c596270NKc.LJII();
                    } else {
                        strLJII = null;
                    }
                    pairArr[6] = TuplesKt.to("reason_name", strLJII);
                    C20618815fT c20618815fTLJI = c20618315fO.LJI();
                    if (c20618815fTLJI != null) {
                        listLIZJ = c20618815fTLJI.LIZJ();
                    } else {
                        listLIZJ = null;
                    }
                    String str2 = "";
                    if (listLIZJ != null) {
                        str = "video_playback";
                    } else {
                        C20618815fT c20618815fTLJI2 = c20618315fO.LJI();
                        if (c20618815fTLJI2 == null || c20618815fTLJI2.LIZLLL() == null) {
                            str = "";
                        } else {
                            str = "live_playback";
                        }
                    }
                    pairArr[7] = TuplesKt.to("main_pic_type", str);
                    C20618815fT c20618815fTLJI3 = c20618315fO.LJI();
                    if (c20618815fTLJI3 != null && (listLIZJ2 = c20618815fTLJI3.LIZJ()) != null && (c15zl = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ2)) != null) {
                        strLIZLLL = c15zl.LIZLLL();
                    }
                    pairArr[8] = TuplesKt.to("video_id", strLIZLLL);
                    C20618815fT c20618815fTLJI4 = c20618315fO.LJI();
                    if (c20618815fTLJI4 == null || (c15znLIZLLL2 = c20618815fTLJI4.LIZLLL()) == null || (strLIZ3 = c15znLIZLLL2.LIZ()) == null) {
                        strLIZ3 = "";
                    }
                    pairArr[9] = TuplesKt.to("anchor_id", strLIZ3);
                    C20618815fT c20618815fTLJI5 = c20618315fO.LJI();
                    if (c20618815fTLJI5 == null || (c15znLIZLLL = c20618815fTLJI5.LIZLLL()) == null || (strLIZJ = c15znLIZLLL.LIZJ()) == null) {
                        strLIZJ = "";
                    }
                    pairArr[10] = TuplesKt.to("room_id", strLIZJ);
                    if (inFeedQueryParam != null && (outflowEcomType = inFeedQueryParam.getOutflowEcomType()) != null) {
                        str2 = outflowEcomType;
                    }
                    pairArr[11] = TuplesKt.to("outflow_ecom_type", str2);
                    pairArr[12] = TuplesKt.to("is_play_success", Integer.valueOf(zBooleanValue ? 1 : 0));
                    c20617715fI.doEventAction("live_playback_play_start", pairArr);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
