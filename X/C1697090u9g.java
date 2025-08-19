package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0u9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697090u9g {
    public static final InterfaceC1697150u9m LJI() {
        IEntertainApiMobService iEntertainApiMobService;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            return iEntertainApiMobService.LJIIIIZZ();
        }
        return null;
    }

    public static final void LIZIZ(Map<String, String> map) {
        IEntertainApiMobService iEntertainApiMobService;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            iEntertainApiMobService.LJIIJJI(map);
        }
    }

    public static final boolean LJFF(String str) {
        IEntertainApiMobService iEntertainApiMobService;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            return iEntertainApiMobService.LIZLLL(str);
        }
        return false;
    }

    public static final void LJJII(String eventType) {
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            iEntertainApiMobService.LJII(eventType);
        }
    }

    public static final boolean LJIIL(MixStruct mixStruct) {
        String str;
        String seriesType;
        String seriesType2;
        if (mixStruct != null && (str = mixStruct.mixId) != null && str.length() > 0 && mixStruct != null && (seriesType = mixStruct.getSeriesType()) != null && seriesType.length() != 0) {
            if (mixStruct != null) {
                seriesType2 = mixStruct.getSeriesType();
            } else {
                seriesType2 = null;
            }
            if (!StringsKt__StringsJVMKt.equals$default(seriesType2, "3", false, 2, null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIILIIL(String testStr) {
        Intrinsics.checkNotNullParameter(testStr, "testStr");
        try {
            Uri uri = Uri.parse(testStr);
            if (!uri.isAbsolute()) {
                return false;
            }
            if (!uri.isHierarchical()) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.mob.ent64", "isuri", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static final boolean LJIIJJI(Aweme aweme) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (!aweme.isSeriesAweme() && ((!aweme.isMixAweme() || !LJIIL(aweme.getMixInfo())) && aweme.chargeInfo == null && !aweme.isCopyRightLongVideo())) {
            CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
            if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
                if (commonAnchorBasicInfoStruct.type != 13002 && commonAnchorBasicInfoStruct.type != 11 && commonAnchorBasicInfoStruct.type != 13003 && commonAnchorBasicInfoStruct.type != 13034 && commonAnchorBasicInfoStruct.type != 13061) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static final String LJIIIZ(String str, String str2) {
        IEntertainApiMobService iEntertainApiMobService;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            return iEntertainApiMobService.LJJIIZI(str, str2);
        }
        return null;
    }

    public static final String LJIIJ(String str, String key) {
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(key, "key");
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            return iEntertainApiMobService.LJJIIZI(str, key);
        }
        return null;
    }

    public static final void LJIJJLI(String str, String key) {
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(key, "key");
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            iEntertainApiMobService.LJJIJIIJI(str, key);
        }
    }

    public static final void LJIJI(Bundle bundle, String eventType) {
        String string;
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1697100u9h c1697100u9h = EnterData.Companion;
        String str = null;
        if (bundle != null) {
            string = bundle.getString("initial_data");
        } else {
            string = null;
        }
        if (string instanceof String) {
            str = string;
        }
        c1697100u9h.getClass();
        EnterData enterDataLIZ = C1697100u9h.LIZ(str);
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            iEntertainApiMobService.LJIL(eventType, enterDataLIZ);
        }
    }

    public static final void LJIJJ(String eventType, Map<String, ? extends Object> map) {
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            iEntertainApiMobService.LIZIZ(eventType, new EnterData("", null, null, null, null, null, null, null, map, null));
        }
    }

    public static final void LIZ(String str, String key, String str2) {
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(key, "key");
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            iEntertainApiMobService.LJIILJJIL(str, key, str2);
        }
    }

    public static final void LJ(Aweme aweme, Bundle bundle, String str) {
        String aid;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        HashMap map = new HashMap();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        map.put("from_group_id", aid);
        C1697100u9h c1697100u9h = EnterData.Companion;
        EnterData enterData = new EnterData(str, "", "", "", "", "", "", "", map, null);
        c1697100u9h.getClass();
        bundle.putString("initial_data", C1697100u9h.LIZIZ(enterData));
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, Aweme aweme, String str, String str2) {
        String value = str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if ((value == null || value.length() == 0) && eventMapBuilder.containsKey("enter_from")) {
            value = eventMapBuilder.getValue("enter_from");
        }
        Map<String, String> mapLJII = LJII(value, str2, MapsKt__MapsKt.emptyMap(), aweme, null, Boolean.FALSE);
        if (mapLJII != null) {
            for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
    }

    public static String LJJI(String str, String eventType, Map map, int i) throws JSONException {
        Map mutableMap = null;
        if ((i & 32) != 0) {
            map = null;
        }
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (str != null && !TextUtils.isEmpty(str) && LJIILIIL(str)) {
            Map<String, String> mapLJII = LJII(eventType, "url", new HashMap(), null, null, Boolean.FALSE);
            if (mapLJII != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
                if (mutableMap != null) {
                    mutableMap.put("abkey", String.valueOf(MobExp.LIZ()));
                }
            }
            if (eventType.length() != 0 && mutableMap != null) {
                mutableMap.put("previous_page", eventType);
            }
            if (map != null && mutableMap != null) {
                mutableMap.putAll(map);
            }
            JSONObject jSONObject = new JSONObject(mutableMap);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("mob_extra", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return Uri.parse(str).buildUpon().appendQueryParameter("initial_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).build().toString();
        }
        return str;
    }

    public static final void LJIILJJIL(String str, String str2, Map<String, String> map, Aweme aweme, Object obj) {
        IEntertainApiMobService iEntertainApiMobService;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            iEntertainApiMobService.LJJIFFI(str, str2, map, aweme, obj);
        }
    }

    public static final void LJIILLIIL(String str, String str2, JSONObject jSONObject, boolean z, Aweme aweme) {
        IEntertainApiMobService iEntertainApiMobService;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            iEntertainApiMobService.LJIIIZ(str, str2, jSONObject, z, aweme);
        }
    }

    public static String LJJIFFI(String str, String eventType, Aweme aweme, Map map, int i) {
        Map mutableMap = null;
        if ((i & 32) != 0) {
            map = null;
        }
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (str != null && !TextUtils.isEmpty(str) && LJIILIIL(str)) {
            Map<String, String> mapLJII = LJII(eventType, "url", new HashMap(), aweme, null, Boolean.FALSE);
            if (mapLJII != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
                if (mutableMap != null) {
                    mutableMap.put("abkey", String.valueOf(MobExp.LIZ()));
                }
            }
            if (map != null && mutableMap != null) {
                mutableMap.putAll(map);
            }
            JSONObject jSONObject = new JSONObject(mutableMap);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("mob_extra", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return Uri.parse(str).buildUpon().appendQueryParameter("initial_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).build().toString();
        }
        return str;
    }

    public static final Map<String, String> LJII(String str, String str2, Map<String, String> map, Aweme aweme, List<String> list, Boolean bool) {
        boolean z;
        IEntertainApiMobService iEntertainApiMobService;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            return iEntertainApiMobService.LJIILLIIL(str, str2, map, aweme, list, bool, z);
        }
        return null;
    }

    public static final void LJIILL(String str, String str2, Map<String, String> map, final SeriesStructV2 seriesStructV2, final MixStruct mixStruct, Aweme aweme) {
        IEntertainApiMobService iEntertainApiMobService;
        final String str3;
        IEntertainApiMobService iEntertainApiMobService2;
        if (aweme != null) {
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iEntertainApiMobService2 = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
                iEntertainApiMobService2.LJJIFFI(str, str2, map, aweme, null);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        final String str4 = "";
        if (seriesStructV2 != null) {
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            arrayList.add(new C03O2(seriesStructV2, str3) { // from class: X.03OA
                public final SeriesStructV2 LIZJ;

                @Override // X.C03O2
                public final Map<String, String> LIZIZ() {
                    String str5;
                    String str6;
                    Pair[] pairArr = new Pair[3];
                    SeriesStructV2 seriesStructV22 = this.LIZJ;
                    String str7 = "";
                    if (seriesStructV22 == null || (str5 = seriesStructV22.seriesId) == null) {
                        str5 = "";
                    }
                    pairArr[0] = TuplesKt.to("ce_content_id", str5);
                    pairArr[1] = TuplesKt.to("ce_content_type", "playlet");
                    SeriesStructV2 seriesStructV23 = this.LIZJ;
                    if (seriesStructV23 != null && (str6 = seriesStructV23.seriesId) != null) {
                        str7 = str6;
                    }
                    pairArr[2] = TuplesKt.to("playlet_id", str7);
                    return MapsKt__MapsKt.mapOf(pairArr);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(str3, CollectionsKt__CollectionsKt.emptyList());
                    Intrinsics.checkNotNullParameter(str3, "scene");
                    this.LIZJ = seriesStructV2;
                }
            });
        }
        if (mixStruct != null) {
            if (str != null) {
                str4 = str;
            }
            arrayList.add(new C03O2(mixStruct, str4) { // from class: X.0tzw
                public final MixStruct LIZJ;

                @Override // X.C03O2
                public final Map<String, String> LIZIZ() {
                    String str5;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("ce_content_type", "compilation");
                    MixStruct mixStruct2 = this.LIZJ;
                    if (mixStruct2 == null || (str5 = mixStruct2.mixId) == null) {
                        str5 = "";
                    }
                    pairArr[1] = TuplesKt.to("ce_content_id", str5);
                    return MapsKt__MapsKt.mapOf(pairArr);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(str4, CollectionsKt__CollectionsKt.emptyList());
                    Intrinsics.checkNotNullParameter(str4, "scene");
                    this.LIZJ = mixStruct;
                }
            });
        }
        ServiceManager serviceManager2 = ServiceManager.get();
        if (serviceManager2 == null || (iEntertainApiMobService = (IEntertainApiMobService) serviceManager2.getService(IEntertainApiMobService.class)) == null) {
            return;
        }
        iEntertainApiMobService.LJIILIIL(str, str2, arrayList, map, aweme, null);
    }

    public static final String LJIL(Aweme aweme, String str, String eventType, String str2, String str3, Map map) throws JSONException {
        String str4;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (str == null || TextUtils.isEmpty(str) || !LJIILIIL(str)) {
            return str;
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(new LinkedHashMap());
        if (mutableMap != null) {
            mutableMap.put("abkey", String.valueOf(MobExp.LIZ()));
        }
        if (eventType.length() != 0 && mutableMap != null) {
            mutableMap.put("previous_page", eventType);
        }
        if (str2 != null && str2.length() != 0 && mutableMap != null) {
            mutableMap.put("innerplay_enter_method", str2);
        }
        if (str3 != null && str3.length() != 0 && mutableMap != null) {
            if (str3 == null) {
                str3 = "";
            }
            mutableMap.put("sub_enter_method", str3);
        }
        if (map != null && (!map.isEmpty()) && mutableMap != null) {
            mutableMap.putAll(map);
        }
        Integer numValueOf = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getCeOuterVV());
        }
        if (numValueOf != null && ((Intrinsics.areEqual(eventType, "homepage_hot") || Intrinsics.areEqual(eventType, "homepage_playlet_stream")) && mutableMap != null)) {
            mutableMap.put("ce_outer_vv", String.valueOf(aweme.getCeOuterVV()));
        } else {
            if (aweme != null) {
            }
            JSONObject jSONObject = new JSONObject(mutableMap);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("mob_extra", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return Uri.parse(str).buildUpon().appendQueryParameter("initial_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).build().toString();
        }
        if (Boolean.valueOf(aweme.isOutBlock()) != null && ((Intrinsics.areEqual(eventType, "homepage_hot") || Intrinsics.areEqual(eventType, "homepage_playlet_stream")) && mutableMap != null)) {
            if (aweme.isOutBlock()) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            mutableMap.put("ce_is_out_block", str4);
        }
        JSONObject jSONObject3 = new JSONObject(mutableMap);
        JSONObject jSONObject22 = new JSONObject();
        jSONObject22.put("mob_extra", jSONObject3);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject22);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        return Uri.parse(str).buildUpon().appendQueryParameter("initial_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2).build().toString();
    }
}
