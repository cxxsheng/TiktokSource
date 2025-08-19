package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.poi.bridge.MethodType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16BK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16BK implements InterfaceC1489010ok4 {
    public IBulletContainer a;
    public MethodType b;

    @Override // X.InterfaceC1489010ok4
    public final void LIZ(Context context, JSONObject jSONObject, InterfaceC1489130okG iBridgeCallback, Map<String, Object> map, ContextProviderFactory contextProviderFactory) {
        Object obj;
        IBulletContainer iBulletContainer;
        Object obj2;
        MethodType methodType;
        boolean z;
        String sessionId;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        int iIntValue;
        Intrinsics.checkNotNullParameter(iBridgeCallback, "iBridgeCallback");
        if (map != null) {
            obj = map.get("kitContainerApi_key");
        } else {
            obj = null;
        }
        if (obj instanceof IBulletContainer) {
            iBulletContainer = (IBulletContainer) obj;
        } else {
            iBulletContainer = null;
        }
        this.a = iBulletContainer;
        if (map != null) {
            obj2 = map.get("method_type_key");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof MethodType) || (methodType = (MethodType) obj2) == null) {
            methodType = MethodType.CROSSPLATFORM_METHOD;
        }
        Intrinsics.checkNotNullParameter(methodType, "<set-?>");
        this.b = methodType;
        if (jSONObject != null) {
            C16DW c16dw = new C16DW();
            Bundle bundle = new Bundle();
            String strOptString5 = jSONObject.optString("aweme_id");
            String strOptString6 = jSONObject.optString("initial_time");
            String strOptString7 = jSONObject.optString("video_style");
            String strOptString8 = jSONObject.optString("poi_info");
            String strOptString9 = jSONObject.optString("extra_params");
            String strOptString10 = jSONObject.optString("poi_id");
            String strOptString11 = jSONObject.optString("initial_cursor");
            String strOptString12 = jSONObject.optString("scene_type");
            String strOptString13 = jSONObject.optString("initial_count");
            String strOptString14 = jSONObject.optString("page_count");
            String strOptString15 = jSONObject.optString("tracker_data");
            String awemeList = jSONObject.optString("aweme_list");
            String strOptString16 = jSONObject.optString("video_count");
            String strOptString17 = jSONObject.optString("session_id");
            if (jSONObject.optInt("disable_slider_poi_detail", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            if (strOptString5 != null && strOptString5.length() != 0) {
                Intrinsics.checkNotNull(strOptString5);
                bundle.putString("id", strOptString5);
            }
            if (strOptString6 != null && strOptString6.length() != 0) {
                Intrinsics.checkNotNull(strOptString6);
                bundle.putString("video_current_position", strOptString6);
            }
            MethodType methodType2 = this.b;
            if (methodType2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("methodType");
                methodType2 = null;
            }
            if (methodType2 == MethodType.CROSSPLATFORM_METHOD) {
                String strOptString18 = jSONObject.optString("react_id");
                if (strOptString18 != null && strOptString18.length() != 0) {
                    Intrinsics.checkNotNull(strOptString18);
                    bundle.putString("react_session_id", strOptString18);
                }
            } else {
                IBulletContainer iBulletContainer2 = this.a;
                if (iBulletContainer2 != null && (sessionId = iBulletContainer2.getSessionId()) != null && sessionId.length() != 0) {
                    Intrinsics.checkNotNull(sessionId);
                    bundle.putString("react_session_id", sessionId);
                }
            }
            if (strOptString5 != null && strOptString5.length() != 0) {
                Intrinsics.checkNotNull(strOptString5);
                c16dw.LJIILIIL = strOptString5;
            }
            Intrinsics.checkNotNull(strOptString7);
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString7);
            if (intOrNull != null) {
                c16dw.LJJJJZI = intOrNull.intValue();
            }
            if (strOptString8 != null && strOptString8.length() != 0) {
                Intrinsics.checkNotNull(strOptString8);
                c16dw.LJJJLIIL = (PoiStruct) GsonUtil.fromJson(strOptString8, PoiStruct.class);
            }
            if (strOptString9 != null && strOptString9.length() != 0) {
                Intrinsics.checkNotNull(strOptString9);
                c16dw.LJJJLL = strOptString9;
            }
            if (strOptString10 != null && strOptString10.length() != 0) {
                Intrinsics.checkNotNull(strOptString10);
                c16dw.LJIIL = strOptString10;
            }
            if (strOptString17 != null && strOptString17.length() != 0) {
                Intrinsics.checkNotNull(strOptString17);
                c16dw.LJLIIL = strOptString17;
            }
            Integer numLIZ = C400050Ffc.LIZ(strOptString11);
            if (numLIZ != null) {
                c16dw.LJJJJZ = Integer.valueOf(numLIZ.intValue());
            }
            Intrinsics.checkNotNull(strOptString12);
            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString12);
            if (intOrNull2 != null) {
                int iIntValue2 = intOrNull2.intValue();
                c16dw.LJJJLZIJ = iIntValue2;
                if (iIntValue2 == 14) {
                    c16dw.LJJLIIIJJI = true;
                    Integer[] numArr = new Integer[1];
                    Intrinsics.checkNotNull(strOptString16);
                    Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString16);
                    if (intOrNull3 != null) {
                        iIntValue = intOrNull3.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    numArr[0] = Integer.valueOf(iIntValue);
                    c16dw.LJJLIIIJJIZ = SetsKt__SetsKt.mutableSetOf(numArr);
                }
            }
            Integer numLIZ2 = C400050Ffc.LIZ(strOptString13);
            if (numLIZ2 != null) {
                c16dw.LJJL = numLIZ2.intValue();
            }
            Integer numLIZ3 = C400050Ffc.LIZ(strOptString14);
            if (numLIZ3 != null) {
                c16dw.LJJLI = numLIZ3.intValue();
            }
            if (awemeList != null && awemeList.length() != 0) {
                Intrinsics.checkNotNull(awemeList);
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                c16dw.LJJJZ = awemeList;
            }
            if (strOptString15 != null && strOptString15.length() != 0) {
                Intrinsics.checkNotNull(strOptString15);
                try {
                    HashMap map2 = (HashMap) GsonUtil.fromJson(strOptString15, (Class) new HashMap().getClass());
                    String str = (String) map2.get("extra_params");
                    if (str != null && str.length() != 0) {
                        Intrinsics.checkNotNull(str);
                        c16dw.LJJJLL = str;
                    }
                    Intrinsics.checkNotNull(map2);
                    c16dw.LJJLIIIJ = map2;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.met.ope171", "inbun", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            bundle.putString("enter_from", "from_fe_to_feed");
            bundle.putString("video_from", "from_fe_to_feed");
            Map<String, String> map3 = c16dw.LJJLIIIJ;
            String str2 = map3.get("enter_from");
            if (str2 != null && str2.length() != 0) {
                Intrinsics.checkNotNull(str2);
                if (str2 != null) {
                    bundle.putString("refer", str2);
                    if (bundle.equals("poi_hotel_general_search") && strOptString5 != null && strOptString5.length() != 0) {
                        bundle.putString("list_item_id", strOptString5);
                    }
                }
            }
            String str3 = map3.get("search_id");
            if (str3 != null && str3.length() != 0) {
                Intrinsics.checkNotNull(str3);
                bundle.putString("search_id", str3);
            }
            String str4 = map3.get("search_result_id");
            if (str4 != null && str4.length() != 0) {
                Intrinsics.checkNotNull(str4);
                bundle.putString("search_result_id", str4);
            }
            String str5 = map3.get("trace_session_id");
            if (str5 != null && str5.length() != 0) {
                Intrinsics.checkNotNull(str5);
                JSONObject jSONObjectLJ = C167H.LJ(str5);
                if (jSONObjectLJ != null) {
                    strOptString2 = jSONObjectLJ.optString("poi_enter_page");
                } else {
                    strOptString2 = null;
                }
                bundle.putString("previous_page", strOptString2);
                if (jSONObjectLJ != null) {
                    strOptString3 = jSONObjectLJ.optString("poi_backend_type");
                } else {
                    strOptString3 = null;
                }
                c16dw.LJJIIJZLJL = strOptString3;
                if (jSONObjectLJ != null) {
                    strOptString4 = jSONObjectLJ.optString("poi_device_samecity");
                } else {
                    strOptString4 = null;
                }
                c16dw.LJJIIZ = strOptString4;
            }
            String str6 = map3.get("enter_hot_item_feed_page");
            if (str6 != null && str6.length() != 0) {
                Intrinsics.checkNotNull(str6);
                c16dw.LJLIL = str6;
            }
            String str7 = c16dw.LJJLIIIJ.get("challenge_id");
            if (str7 != null && str7.length() != 0) {
                Intrinsics.checkNotNull(str7);
                bundle.putString("challenge_id", str7);
            }
            String str8 = c16dw.LJJLIIIJ.get("trace_session_id");
            if (C041T.LIZ(str8)) {
                c16dw.LJJLIIIJL = str8;
                String str9 = "";
                if (str8 == null) {
                    str8 = "";
                }
                JSONObject jSONObjectLJ2 = C167H.LJ(str8);
                if (jSONObjectLJ2 != null && (strOptString = jSONObjectLJ2.optString("previous_enter_from", "")) != null) {
                    str9 = strOptString;
                }
                c16dw.LJIIIZ = str9;
            } else {
                String str10 = c16dw.LJJLIIIJ.get("enter_from");
                if (str10 != null && str10.length() != 0) {
                    Intrinsics.checkNotNull(str10);
                    if (str10 != null) {
                        c16dw.LJJLIIIJL = C167H.LIZLLL(MapsKt__MapsKt.hashMapOf(TuplesKt.to("detail_enter_page", str10)));
                    }
                }
            }
            PoiFeedParam poiFeedParamLIZIZ = c16dw.LIZIZ();
            bundle.putSerializable("poi_feed_param", poiFeedParamLIZIZ);
            if (poiFeedParamLIZIZ.isShowFlippedRestaurant() || poiFeedParamLIZIZ.isShowRoomBook()) {
                z = false;
            }
            bundle.putBoolean("disable_swipe_to_left", z);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/detail");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        }
    }
}
