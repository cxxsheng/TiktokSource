package X;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.android.marketing.sdk.impl.data.RitDataWrapper;
import com.bytedance.android.marketing.sdk.impl.data.TrackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1GaW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339091GaW {
    public final String LIZ;
    public final Map<String, RitDataWrapper> LIZIZ;
    public WeakReference<FrameLayout> LIZJ;
    public Function1<? super String, Unit> LIZLLL;
    public Object LJ;
    public Map<String, ? extends Object> LJFF;
    public Map<String, ? extends Object> LJI;
    public boolean LJII;
    public final TrackData LJIIIIZZ;

    public final void LJFF() {
        Map<String, C2339101GaX> map;
        Iterator it = ((LinkedHashMap) this.LIZIZ).keySet().iterator();
        while (it.hasNext()) {
            RitDataWrapper ritDataWrapper = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(it.next());
            if (ritDataWrapper != null && (map = ritDataWrapper.LIZJ) != null) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                Iterator it2 = linkedHashMap.keySet().iterator();
                while (it2.hasNext()) {
                    C2339101GaX c2339101GaX = (C2339101GaX) linkedHashMap.get(it2.next());
                    if (c2339101GaX != null) {
                        c2339101GaX.LIZJ();
                    }
                }
            }
        }
    }

    public C2339091GaW(String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.LIZ = pageId;
        this.LIZIZ = new LinkedHashMap();
        this.LJIIIIZZ = new TrackData();
    }

    public final RitDataWrapper LIZJ(String rit) {
        Intrinsics.checkNotNullParameter(rit, "rit");
        RitDataWrapper ritDataWrapper = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(rit);
        if (ritDataWrapper == null) {
            RitDataWrapper ritDataWrapper2 = new RitDataWrapper(this.LIZ, rit, this);
            this.LIZIZ.put(rit, ritDataWrapper2);
            return ritDataWrapper2;
        }
        return ritDataWrapper;
    }

    public final void LJIIIIZZ(String str) {
        JSONObject jSONObjectLIZJ = C2339251Gam.LIZJ(str);
        if (jSONObjectLIZJ == null) {
            return;
        }
        Iterator<String> itKeys = jSONObjectLIZJ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                LJIIJ(next, null, jSONObjectLIZJ.optJSONObject(next));
            }
        }
    }

    public final void LJI(String str) {
        RitDataWrapper ritDataWrapper;
        JSONObject jSONObjectLIZJ = C2339251Gam.LIZJ(str);
        if (jSONObjectLIZJ == null) {
            return;
        }
        Iterator<String> itKeys = jSONObjectLIZJ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null && (ritDataWrapper = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(next)) != null) {
                Iterator it = ((LinkedHashMap) ritDataWrapper.LIZJ).entrySet().iterator();
                while (it.hasNext()) {
                    ((C2339101GaX) ((Map.Entry) it.next()).getValue()).LIZJ();
                }
                ((LinkedHashMap) ritDataWrapper.LIZJ).clear();
            }
        }
    }

    public final C2339101GaX LIZIZ(String rit, String compName) {
        Map<String, C2339101GaX> map;
        Intrinsics.checkNotNullParameter(rit, "rit");
        Intrinsics.checkNotNullParameter(compName, "compName");
        RitDataWrapper ritDataWrapper = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(rit);
        if (ritDataWrapper != null && (map = ritDataWrapper.LIZJ) != null) {
            return (C2339101GaX) ((LinkedHashMap) map).get(compName);
        }
        return null;
    }

    public static void LJIIIZ(C2339091GaW c2339091GaW, ServiceBuilder serviceBuilder) {
        RitDataWrapper ritDataWrapper;
        JSONObject jSONObjectLIZJ;
        Iterator<String> itKeys;
        JSONObject jSONObject;
        c2339091GaW.getClass();
        FrameLayout pageContainer = serviceBuilder.getPageContainer();
        if (pageContainer != null) {
            c2339091GaW.LIZJ = new WeakReference<>(pageContainer);
        }
        Map<String, ? extends Object> map = serviceBuilder.LJFF;
        if (map != null) {
            c2339091GaW.LJFF = map;
        }
        Map<String, ? extends Object> map2 = serviceBuilder.LJI;
        if (map2 != null) {
            c2339091GaW.LJI = map2;
        }
        String pageData = serviceBuilder.getPageData();
        if (pageData != null && (jSONObjectLIZJ = C2339251Gam.LIZJ(pageData)) != null && (itKeys = jSONObjectLIZJ.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && (!C2339251Gam.LIZ(null) || Intrinsics.areEqual(next, (Object) null))) {
                    if (jSONObjectLIZJ.optJSONObject(next) != null) {
                        jSONObject = jSONObjectLIZJ.optJSONObject(next);
                    } else {
                        String strOptString = jSONObjectLIZJ.optString(next);
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0) {
                            try {
                                jSONObject = new JSONObject(strOptString);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.dat.PageDataWrapper", "updatePageData", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        } else {
                            jSONObject = null;
                        }
                    }
                    RitDataWrapper ritDataWrapperLIZJ = c2339091GaW.LIZJ(next);
                    ritDataWrapperLIZJ.LJIIIIZZ = serviceBuilder.getRitCommonLogData(next);
                    ritDataWrapperLIZJ.LJII = serviceBuilder.getRitExtraData(next);
                    c2339091GaW.LJIIJ(next, null, jSONObject);
                }
            }
        }
        for (Object obj : serviceBuilder.getRitContainer().keySet()) {
            FrameLayout frameLayout = serviceBuilder.getRitContainer().get(obj);
            if (frameLayout != null && (ritDataWrapper = (RitDataWrapper) ((LinkedHashMap) c2339091GaW.LIZIZ).get(obj)) != null) {
                ritDataWrapper.LJFF = new WeakReference<>(frameLayout);
            }
        }
        for (Object obj2 : serviceBuilder.getRitContainerLayoutInfo().keySet()) {
            RitDataWrapper ritDataWrapper2 = (RitDataWrapper) ((LinkedHashMap) c2339091GaW.LIZIZ).get(obj2);
            if (ritDataWrapper2 != null) {
                ritDataWrapper2.LJI = serviceBuilder.getRitContainerLayoutInfo().get(obj2);
            }
        }
    }

    public final void LIZ(String str, String str2, boolean z) {
        Map<String, C2339101GaX> map;
        Map<String, C2339101GaX> map2;
        Map<String, C2339101GaX> map3;
        C2339101GaX c2339101GaX;
        if (str != null && str.length() != 0) {
            if (str2 != null && str2.length() != 0) {
                RitDataWrapper ritDataWrapper = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(str);
                if (ritDataWrapper != null && (map3 = ritDataWrapper.LIZJ) != null && (c2339101GaX = (C2339101GaX) ((LinkedHashMap) map3).get(str2)) != null) {
                    c2339101GaX.LJIILJJIL(z);
                    return;
                }
                return;
            }
            RitDataWrapper ritDataWrapper2 = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(str);
            if (ritDataWrapper2 == null || (map2 = ritDataWrapper2.LIZJ) == null) {
                return;
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                C2339101GaX c2339101GaX2 = (C2339101GaX) linkedHashMap.get(it.next());
                if (c2339101GaX2 != null) {
                    c2339101GaX2.LJIILJJIL(z);
                }
            }
            return;
        }
        Iterator it2 = ((LinkedHashMap) this.LIZIZ).keySet().iterator();
        while (it2.hasNext()) {
            RitDataWrapper ritDataWrapper3 = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(it2.next());
            if (ritDataWrapper3 != null && (map = ritDataWrapper3.LIZJ) != null) {
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
                Iterator it3 = linkedHashMap2.keySet().iterator();
                while (it3.hasNext()) {
                    C2339101GaX c2339101GaX3 = (C2339101GaX) linkedHashMap2.get(it3.next());
                    if (c2339101GaX3 != null) {
                        c2339101GaX3.LJIILJJIL(z);
                    }
                }
            }
        }
    }

    public final void LJIIJ(String rit, String str, JSONObject jSONObject) {
        int length;
        String str2;
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        String strOptString;
        String string;
        Intrinsics.checkNotNullParameter(rit, "rit");
        if (jSONObject != null) {
            RitDataWrapper ritDataWrapperLIZJ = LIZJ(rit);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("root");
            JSONArray jSONArrayOptJSONArray = null;
            if (jSONObjectOptJSONObject != null) {
                jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("views");
            }
            int i = 0;
            if (jSONArrayOptJSONArray != null) {
                length = jSONArrayOptJSONArray.length();
            } else {
                length = 0;
            }
            while (true) {
                str2 = "";
                if (i >= length) {
                    break;
                }
                if (jSONArrayOptJSONArray != null && (string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i)) != null) {
                    str2 = string;
                }
                linkedHashSet.add(str2);
                i++;
            }
            ritDataWrapperLIZJ.LJ = linkedHashSet;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("root");
            if (jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString("default")) != null) {
                str2 = strOptString;
            }
            ritDataWrapperLIZJ.LIZLLL = str2;
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("extra_data");
            if (jSONObjectOptJSONObject3 != null) {
                Map<? extends String, ? extends Object> mapLIZIZ = C496101pk.LIZIZ(jSONObjectOptJSONObject3);
                Map linkedHashMap = ritDataWrapperLIZJ.LJII;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
                mutableMap.putAll(mapLIZIZ);
                ritDataWrapperLIZJ.LJII = mutableMap;
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("common_log_params");
            if (jSONObjectOptJSONObject4 != null) {
                Map<? extends String, ? extends Object> mapLIZIZ2 = C496101pk.LIZIZ(jSONObjectOptJSONObject4);
                Map linkedHashMap2 = ritDataWrapperLIZJ.LJIIIIZZ;
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                Map<String, ? extends Object> mutableMap2 = MapsKt__MapsKt.toMutableMap(linkedHashMap2);
                mutableMap2.putAll(mapLIZIZ2);
                ritDataWrapperLIZJ.LJIIIIZZ = mutableMap2;
            }
            String strOptString2 = jSONObject.optString("version");
            ritDataWrapperLIZJ.LJIIIZ = strOptString2;
            if (Intrinsics.areEqual(strOptString2, "v4")) {
                ritDataWrapperLIZJ.LJIIJ = jSONObject;
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("view_config");
                if (jSONObjectOptJSONObject5 != null && (itKeys2 = jSONObjectOptJSONObject5.keys()) != null) {
                    while (itKeys2.hasNext()) {
                        String next = itKeys2.next();
                        if (!C2339251Gam.LIZ(str) || Intrinsics.areEqual(next, str)) {
                            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(next);
                            Intrinsics.checkNotNull(next);
                            ritDataWrapperLIZJ.LIZJ(rit, next, jSONObjectOptJSONObject6);
                        }
                    }
                    return;
                }
                return;
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject7 != null && (itKeys = jSONObjectOptJSONObject7.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next2 = itKeys.next();
                    if (!C2339251Gam.LIZ(str) || Intrinsics.areEqual(next2, str)) {
                        JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject7.optJSONObject(next2);
                        Intrinsics.checkNotNull(next2);
                        ritDataWrapperLIZJ.LIZJ(rit, next2, jSONObjectOptJSONObject8);
                    }
                }
            }
        }
    }

    public static void LJ(C2339091GaW c2339091GaW, String str, Map map, int i) {
        Object obj;
        String str2;
        Object obj2;
        String str3;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        if (C2339251Gam.LIZ(str)) {
            c2339091GaW.getClass();
            JSONObject jSONObjectLIZJ = C2339251Gam.LIZJ(str);
            if (jSONObjectLIZJ != null) {
                Iterator<String> itKeys = jSONObjectLIZJ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null) {
                        if (map != null && (obj2 = map.get(next)) != null) {
                            if (obj2 instanceof Map) {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject((Map) obj2));
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                RitDataWrapper ritDataWrapper = (RitDataWrapper) ((LinkedHashMap) c2339091GaW.LIZIZ).get(next);
                                if (ritDataWrapper != null) {
                                    ritDataWrapper.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                }
                            } else {
                                if (!(obj2 instanceof String) || (str3 = (String) obj2) == null) {
                                    str3 = "";
                                }
                                RitDataWrapper ritDataWrapper2 = (RitDataWrapper) ((LinkedHashMap) c2339091GaW.LIZIZ).get(next);
                                if (ritDataWrapper2 != null) {
                                    ritDataWrapper2.LIZIZ(str3);
                                }
                            }
                        } else {
                            RitDataWrapper ritDataWrapper3 = (RitDataWrapper) ((LinkedHashMap) c2339091GaW.LIZIZ).get(next);
                            if (ritDataWrapper3 != null) {
                                ritDataWrapper3.LIZIZ(null);
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) c2339091GaW.LIZIZ).entrySet()) {
            if (map != null && (obj = map.get(entry.getKey())) != null) {
                if (obj instanceof Map) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject((Map) obj));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                    RitDataWrapper ritDataWrapper4 = (RitDataWrapper) entry.getValue();
                    if (!(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 instanceof String)) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
                    }
                    ritDataWrapper4.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                } else {
                    if (!(obj instanceof String) || (str2 = (String) obj) == null) {
                        str2 = "";
                    }
                    ((RitDataWrapper) entry.getValue()).LIZIZ(str2);
                }
            } else {
                ((RitDataWrapper) entry.getValue()).LIZIZ(null);
            }
        }
    }

    public final void LJII(Object obj, String eventName, String str, String str2) {
        Map<String, C2339101GaX> map;
        Map<String, C2339101GaX> map2;
        Map<String, C2339101GaX> map3;
        C2339101GaX c2339101GaX;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (str != null && str.length() != 0) {
            if (str2 != null && str2.length() != 0) {
                RitDataWrapper ritDataWrapper = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(str);
                if (ritDataWrapper != null && (map3 = ritDataWrapper.LIZJ) != null && (c2339101GaX = (C2339101GaX) ((LinkedHashMap) map3).get(str2)) != null) {
                    c2339101GaX.LJIILIIL(obj, eventName);
                    return;
                }
                return;
            }
            RitDataWrapper ritDataWrapper2 = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(str);
            if (ritDataWrapper2 == null || (map2 = ritDataWrapper2.LIZJ) == null) {
                return;
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                C2339101GaX c2339101GaX2 = (C2339101GaX) linkedHashMap.get(it.next());
                if (c2339101GaX2 != null) {
                    c2339101GaX2.LJIILIIL(obj, eventName);
                }
            }
            return;
        }
        Iterator it2 = ((LinkedHashMap) this.LIZIZ).keySet().iterator();
        while (it2.hasNext()) {
            RitDataWrapper ritDataWrapper3 = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(it2.next());
            if (ritDataWrapper3 != null && (map = ritDataWrapper3.LIZJ) != null) {
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
                Iterator it3 = linkedHashMap2.keySet().iterator();
                while (it3.hasNext()) {
                    C2339101GaX c2339101GaX3 = (C2339101GaX) linkedHashMap2.get(it3.next());
                    if (c2339101GaX3 != null) {
                        c2339101GaX3.LJIILIIL(obj, eventName);
                    }
                }
            }
        }
    }

    public final void LIZLLL(ServiceBuilder builder, Map<String, ? extends Object> map, String str, String str2) {
        boolean z;
        Object obj;
        String str3;
        Object obj2;
        String str4;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && (str2 == null || str2.length() == 0)) {
            LJI(builder.getPageData());
            LJIIIZ(this, builder);
            LJ(this, null, map, 1);
            TrackData trackData = this.LJIIIIZZ;
            String strLIZJ = C2339071GaU.LIZJ(builder);
            Map<String, RitDataWrapper> map2 = this.LIZIZ;
            ArrayList arrayList = new ArrayList(map2.size());
            Iterator it = ((LinkedHashMap) map2).entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getKey());
            }
            C2339041GaR.LIZIZ(trackData, strLIZJ, arrayList, 1, "");
            return;
        }
        LJI(builder.getPageData());
        LJIIIZ(this, builder);
        if (C2339251Gam.LIZ(null)) {
            JSONObject jSONObjectLIZJ = C2339251Gam.LIZJ(null);
            if (jSONObjectLIZJ != null) {
                Iterator<String> itKeys = jSONObjectLIZJ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && (!C2339251Gam.LIZ(str) || Intrinsics.areEqual(next, str))) {
                        if (map != null && (obj2 = map.get(next)) != null) {
                            if (obj2 instanceof Map) {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject((Map) obj2));
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                RitDataWrapper ritDataWrapper = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(next);
                                if (ritDataWrapper != null) {
                                    ritDataWrapper.LIZ(str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                }
                            } else {
                                if (!(obj2 instanceof String) || (str4 = (String) obj2) == null) {
                                    str4 = "";
                                }
                                RitDataWrapper ritDataWrapper2 = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(next);
                                if (ritDataWrapper2 != null) {
                                    ritDataWrapper2.LIZ(str2, str4);
                                }
                            }
                        } else {
                            RitDataWrapper ritDataWrapper3 = (RitDataWrapper) ((LinkedHashMap) this.LIZIZ).get(next);
                            if (ritDataWrapper3 != null) {
                                ritDataWrapper3.LIZ(str2, null);
                            }
                        }
                    }
                }
            }
        } else {
            for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
                if (!C2339251Gam.LIZ(str) || Intrinsics.areEqual(entry.getKey(), str)) {
                    if (map != null && (obj = map.get(entry.getKey())) != null) {
                        if (obj instanceof Map) {
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject((Map) obj));
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                            RitDataWrapper ritDataWrapper4 = (RitDataWrapper) entry.getValue();
                            if (!(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 instanceof String)) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
                            }
                            ritDataWrapper4.LIZ(str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                        } else {
                            if (!(obj instanceof String) || (str3 = (String) obj) == null) {
                                str3 = "";
                            }
                            ((RitDataWrapper) entry.getValue()).LIZ(str2, str3);
                        }
                    } else {
                        ((RitDataWrapper) entry.getValue()).LIZ(str2, null);
                    }
                }
            }
        }
        TrackData trackData2 = this.LJIIIIZZ;
        String strLIZJ2 = C2339071GaU.LIZJ(builder);
        Map<String, RitDataWrapper> map3 = this.LIZIZ;
        ArrayList arrayList2 = new ArrayList(map3.size());
        Iterator it2 = ((LinkedHashMap) map3).entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Map.Entry) it2.next()).getKey());
        }
        C2339041GaR.LIZIZ(trackData2, strLIZJ2, arrayList2, 1, "");
    }
}
