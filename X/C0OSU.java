package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.livesdk.livecommerce.eventcenter.LiveEventCenter;
import com.bytedance.android.livesdk.livecommerce.utils.LiveBstReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.kmp.shopping.live.api.pop_card.model.Card;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardProduct;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.json.JsonObject;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OSU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OSU implements ISlcActionHandler {
    public final View a;
    public final C0OUA b;
    public final SlcRenderContext c;
    public final InterfaceC623690ORo d;
    public String e;
    public final Lazy f;

    public final C0OQ1 LIZIZ() throws JSONException {
        CardProduct cardProduct;
        String string;
        JsonObject jsonObject;
        Object obj;
        Card card = this.b.LJIIJJI;
        if (card != null) {
            cardProduct = card.LJ;
        } else {
            cardProduct = null;
        }
        if (cardProduct != null && (jsonObject = cardProduct.LIZLLL) != null && (obj = jsonObject.get((Object) "cover")) != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        C0OQ1 c0oq1 = new C0OQ1(string, null);
        if (new FromType(this.b.LIZIZ).isFromLive()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ecom_scene_id", C0OTZ.LIZIZ());
            jSONObject.put("anchor_id", this.b.LIZLLL.LJJJJI());
            jSONObject.put("room_id", this.b.LIZLLL.LJJJJJL());
            c0oq1.setExtraTransmissibleLogParams(jSONObject);
        }
        return c0oq1;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0169 A[PHI: r14
      0x0169: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v7 java.lang.String), (r14v7 java.lang.String) binds: [B:98:0x0165, B:55:0x00b3, B:57:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016f A[PHI: r14 r15
      0x016f: PHI (r14v2 java.lang.String) = (r14v1 java.lang.String), (r14v6 java.lang.String) binds: [B:101:0x016b, B:60:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r15v1 java.lang.Integer) = (r15v0 java.lang.Integer), (r15v5 java.lang.Integer) binds: [B:101:0x016b, B:60:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0175 A[PHI: r6 r14 r15
      0x0175: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String), (r6v3 java.lang.String) binds: [B:104:0x0171, B:63:0x00ca, B:65:0x00ce] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r14v3 java.lang.String) = (r14v2 java.lang.String), (r14v5 java.lang.String), (r14v5 java.lang.String) binds: [B:104:0x0171, B:63:0x00ca, B:65:0x00ce] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r15v2 java.lang.Integer) = (r15v1 java.lang.Integer), (r15v4 java.lang.Integer), (r15v4 java.lang.Integer) binds: [B:104:0x0171, B:63:0x00ca, B:65:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0187 A[PHI: r8
      0x0187: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String) binds: [B:110:0x0183, B:29:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c2 A[PHI: r14 r15
      0x00c2: PHI (r14v6 java.lang.String) = (r14v1 java.lang.String), (r14v7 java.lang.String) binds: [B:101:0x016b, B:58:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00c2: PHI (r15v5 java.lang.Integer) = (r15v0 java.lang.Integer), (r15v6 java.lang.Integer) binds: [B:101:0x016b, B:58:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0OSC LIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r34) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OSU.LIZ(java.util.Map):X.0OSC");
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
    public final void handleAction(IAction action, View targetView) {
        List<Map> list;
        Object obj;
        String str;
        Object obj2;
        Map map;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (action.getDisable()) {
            return;
        }
        try {
            if (Intrinsics.areEqual(action.getType(), "group")) {
                Map<String, Object> params = action.getParams();
                if (params != null) {
                    Object obj3 = params.get("events");
                    if ((obj3 instanceof List) && (list = (List) obj3) != null) {
                        for (Map map2 : list) {
                            if (map2 != null) {
                                obj = map2.get("type");
                            } else {
                                obj = null;
                            }
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            if (map2 == null) {
                                obj2 = null;
                            } else {
                                obj2 = map2.get("params");
                            }
                            if (obj2 instanceof Map) {
                                map = (Map) obj2;
                            } else {
                                map = null;
                            }
                            LIZJ(targetView, str, map);
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            LIZJ(targetView, action.getType(), action.getParams());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.bottom_right_kmp.sl.BottomRightSlcPopCardActionHandler", "hact", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZJ(final View view, String str, final Map map) throws JSONException {
        InterfaceC624660OVh interfaceC624660OVh;
        JSONObject jSONObjectOrNull;
        InterfaceC624660OVh interfaceC624660OVh2;
        String strLIZ;
        String strRoomId;
        int i;
        String strLIZ2;
        BtmModel btmModelLIZJ;
        String str2;
        C0OPC c0opcLIZLLL;
        C389030F7a.LIZ("handleSliceAction", String.valueOf(str));
        if (str == null) {
            return;
        }
        switch (str.hashCode()) {
            case 94750088:
                if (str.equals("click")) {
                    Context contextLJJIJL = this.b.LIZLLL.LJJIJL();
                    if (contextLJJIJL == null) {
                        contextLJJIJL = ECBaseHostService.INSTANCE.getIECHostAppInfo().getApplicationContext();
                    }
                    if (contextLJJIJL != null) {
                        C0OSC c0oscLIZ = LIZ(map);
                        C0OSE c0oseLJI = c0oscLIZ.LJI();
                        if (c0oseLJI != null && (c0opcLIZLLL = c0oseLJI.LIZLLL()) != null) {
                            strLIZ = c0opcLIZLLL.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        this.e = strLIZ;
                        PageFinder pageFinderVia = PageFinder.via(view);
                        PageFinder pageFinderVia2 = PageFinder.via(view);
                        BcmParams bcmParams = new BcmParams();
                        bcmParams.put("bst_group_type", "live");
                        EcomBcmTracker.setUnitParams(pageFinderVia2, bcmParams);
                        C0OQ1 c0oq1LIZIZ = LIZIZ();
                        if (c0oscLIZ.LIZIZ() != null) {
                            C0OXX c0oxxLIZ = this.b.LIZLLL.LJJIIJ().LJJIIJZLJL().LJJJJ().LIZ("livesdk_slice_card", null);
                            IPromotionJumpDispatcher iPromotionJumpDispatcher = (IPromotionJumpDispatcher) this.f.getValue();
                            String strLIZLLL = c0oscLIZ.LIZLLL();
                            if (strLIZLLL == null) {
                                strLIZLLL = "blank";
                            }
                            Integer numLJ = c0oscLIZ.LJ();
                            KClass modelClass = Reflection.getOrCreateKotlinClass(C0OML.class);
                            C0OMM c0omm = new C0OMM(new FromType(this.b.LIZIZ), null, AFLambdaS311S0000000_14.get$arr$(187));
                            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                            c0oscLIZ.LJII = new Pair<>(modelClass, c0omm);
                            Intrinsics.checkNotNull(pageFinderVia);
                            PromotionParams promotionParamsLIZ = c0oscLIZ.LIZ(pageFinderVia, c0oq1LIZIZ);
                            if (c0oxxLIZ != null) {
                                c0oxxLIZ.LJI = promotionParamsLIZ;
                            }
                            C0A42 c0a42LIZIZ = c0oscLIZ.LIZIZ();
                            int iLJFF = c0oscLIZ.LJFF();
                            int iLJII = c0oscLIZ.LJII();
                            C0OEX c0oexLIZJ = c0oscLIZ.LIZJ();
                            if (c0oexLIZJ != null) {
                                btmModelLIZJ = c0oexLIZJ.LIZJ(pageFinderVia);
                            } else {
                                btmModelLIZJ = null;
                            }
                            if (c0oxxLIZ != null) {
                                c0oxxLIZ.LIZIZ = btmModelLIZJ;
                            }
                            iPromotionJumpDispatcher.LIZIZ(0, iLJFF, iLJII, contextLJJIJL, btmModelLIZJ, null, promotionParamsLIZ, c0a42LIZIZ, null, c0oxxLIZ, numLJ, strLIZLLL);
                            String strLIZLLL2 = c0oscLIZ.LIZLLL();
                            String str3 = "";
                            if (Intrinsics.areEqual(strLIZLLL2, "blank")) {
                                str2 = "name";
                            } else {
                                str2 = "button";
                                if (!Intrinsics.areEqual(strLIZLLL2, "button")) {
                                    str2 = "";
                                }
                            }
                            if (c0oscLIZ.LIZIZ().LIZJ() == null) {
                                c0oscLIZ.LIZIZ().getClass();
                                str3 = "shop_ad";
                            }
                            LiveRoomParams liveRoomParamsLJJJIL = this.b.LIZLLL.LJJJIL();
                            if (liveRoomParamsLJJJIL != null && liveRoomParamsLJJJIL.isDisplayRoom()) {
                                this.b.LIZLLL.LJJIIJ().LJJIIZ().LJJJJIZL(c0oq1LIZIZ, str2, str3, true);
                            }
                        }
                        Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
                        C0OTT c0ottLIZ = C0OOI.LIZ();
                        InterfaceC624370OUe interfaceC624370OUe = this.b.LIZ;
                        if (interfaceC624370OUe != null) {
                            strRoomId = interfaceC624370OUe.roomId();
                        } else {
                            strRoomId = null;
                        }
                        InterfaceC624370OUe interfaceC624370OUe2 = this.b.LIZ;
                        if (interfaceC624370OUe2 != null) {
                            strLIZ2 = interfaceC624370OUe2.LIZ();
                            i = 2;
                        } else {
                            i = 2;
                            strLIZ2 = null;
                        }
                        c0ottLIZ.sendEvent("product_click", new C623810OSa(strRoomId, strLIZ2, c0oq1LIZIZ, i));
                        break;
                    }
                }
                break;
            case 94756344:
                if (str.equals("close") && (interfaceC624660OVh2 = this.b.LIZJ) != null) {
                    interfaceC624660OVh2.LIZIZ("close_card", null);
                    break;
                }
                break;
            case 110621003:
                if (str.equals("track")) {
                    Single.fromCallable(new Callable() { // from class: X.0OSV
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Map<String, String> map2;
                            Map<String, String> map3;
                            String string;
                            Integer numValueOf;
                            String strLIZ3;
                            C0OSU c0osu = this.a;
                            Map<String, ? extends Object> map4 = map;
                            View view2 = view;
                            c0osu.getClass();
                            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(map4);
                            Card card = c0osu.b.LJIIJJI;
                            String strOptString = jSONObjectAnyToJSONObject.optString("track_name");
                            String strLIZ4 = null;
                            if (StringUtilsKt.isNonNullOrEmpty(strOptString) && strOptString != null) {
                                C389030F7a.LIZ("handleTrackAction", strOptString);
                                C0OSC c0oscLIZ2 = c0osu.LIZ(map4);
                                PageFinder pageFinderVia3 = PageFinder.via(view2);
                                JSONObject jSONObjectOptJSONObject = jSONObjectAnyToJSONObject.optJSONObject("bst");
                                if (jSONObjectOptJSONObject != null) {
                                    map2 = StringExtensionsKt.toMap(jSONObjectOptJSONObject);
                                } else {
                                    map2 = null;
                                }
                                KClass modelClass2 = Reflection.getOrCreateKotlinClass(C0OML.class);
                                C0OMM c0omm2 = new C0OMM(new FromType(c0osu.b.LIZIZ), null, AFLambdaS311S0000000_14.get$arr$(188));
                                Intrinsics.checkNotNullParameter(modelClass2, "modelClass");
                                c0oscLIZ2.LJII = new Pair<>(modelClass2, c0omm2);
                                Intrinsics.checkNotNull(pageFinderVia3);
                                PromotionParams promotionParamsLIZ2 = c0oscLIZ2.LIZ(pageFinderVia3, c0osu.LIZIZ());
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectAnyToJSONObject.optJSONObject("track_params");
                                if (jSONObjectOptJSONObject2 != null) {
                                    map3 = StringExtensionsKt.toMap(jSONObjectOptJSONObject2);
                                } else {
                                    map3 = null;
                                }
                                C622230OLy c622230OLy = new C622230OLy(strOptString, promotionParamsLIZ2);
                                c622230OLy.LIZLLL(map3);
                                Object service = c0osu.c.getService("ec_live_popup_scene");
                                if (service != null) {
                                    string = service.toString();
                                } else {
                                    string = null;
                                }
                                c622230OLy.LIZJ("popup_scene", string);
                                if (map2 != null && !map2.isEmpty()) {
                                    BstItemBuilder bstItemBuilder = new BstItemBuilder(c0osu.a);
                                    bstItemBuilder.setEvent(strOptString);
                                    String str4 = map2.get("bst_model");
                                    if (str4 == null) {
                                        str4 = "live_shopping";
                                    }
                                    bstItemBuilder.setRuleKey(str4);
                                    if (card != null) {
                                        numValueOf = Integer.valueOf(card.hashCode());
                                    } else {
                                        numValueOf = null;
                                    }
                                    bstItemBuilder.setUniqueKey(numValueOf);
                                    bstItemBuilder.setBusinessTagId(R.id.grq);
                                    C0OEX c0oexLIZJ2 = c0oscLIZ2.LIZJ();
                                    if (c0oexLIZJ2 == null || (strLIZ3 = c0oexLIZJ2.LIZ()) == null) {
                                        strLIZ3 = "";
                                    }
                                    bstItemBuilder.setBtm(strLIZ3);
                                    bstItemBuilder.setReporter(new LiveBstReport(new ALambdaS845S0100000_14(c622230OLy, 199), null));
                                    int iOptInt = jSONObjectAnyToJSONObject.optInt("track_type");
                                    if (iOptInt != 1) {
                                        if (iOptInt != 2) {
                                            ECExceptionMonitor.ensureNotReachHere("bst auto_track: miss track type!");
                                        } else {
                                            BstSDK.INSTANCE.autoShowTrack(BtmUtilsKt.LJII(bstItemBuilder));
                                        }
                                    } else {
                                        BstSDK.INSTANCE.clickTrack(BtmUtilsKt.LJII(bstItemBuilder));
                                    }
                                } else {
                                    C0OEX c0oexLIZJ3 = c0oscLIZ2.LIZJ();
                                    if (c0oexLIZJ3 != null) {
                                        strLIZ4 = c0oexLIZJ3.LIZ();
                                    }
                                    c622230OLy.LJII(strLIZ4);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }).subscribeOn(Schedulers.io()).subscribe();
                    break;
                }
                break;
            case 277119533:
                if (str.equals("auction_end_time") && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(GsonProtectorUtils.toJson(GsonHelper.get(), map))) != null) {
                    long jOptLong = jSONObjectOrNull.optLong("auction_end_time");
                    InterfaceC624660OVh interfaceC624660OVh3 = this.b.LIZJ;
                    if (interfaceC624660OVh3 != null) {
                        interfaceC624660OVh3.LIZIZ("auction_end_time", GsonProtectorUtils.toJson(GsonHelper.get(), MapsKt__MapsKt.mapOf(TuplesKt.to("auction_start_time", Long.valueOf(this.c.getCurrentServerTimeMs())), TuplesKt.to("auction_end_time", Long.valueOf(jOptLong)))));
                        break;
                    }
                }
                break;
            case 1931899044:
                if (str.equals("delay_update_data") && (interfaceC624660OVh = this.b.LIZJ) != null) {
                    interfaceC624660OVh.LIZIZ("delay_update_data", GsonProtectorUtils.toJson(GsonHelper.get(), map));
                    break;
                }
                break;
        }
    }

    public C0OSU(View rootView, C0OUA cardManager, SlcRenderContext slcRenderContext, C624810OVw disposable) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(cardManager, "cardManager");
        Intrinsics.checkNotNullParameter(slcRenderContext, "slcRenderContext");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a = rootView;
        this.b = cardManager;
        this.c = slcRenderContext;
        this.d = disposable;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 198));
    }
}
