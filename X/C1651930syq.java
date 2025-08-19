package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0syq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651930syq {
    public static final ArrayList<PluginInfo> LJFF(DIYGiftCardInfo dIYGiftCardInfo) {
        Intrinsics.checkNotNullParameter(dIYGiftCardInfo, "<this>");
        return new ArrayList<>(CollectionsKt___CollectionsKt.toList(dIYGiftCardInfo.getPluginsFlex()));
    }

    public static final ArrayList<PluginInfo> LIZJ(JSONArray jSONArray) {
        try {
            if (jSONArray.length() == 0) {
                return new ArrayList<>();
            }
            ArrayList<PluginInfo> arrayList = new ArrayList<>();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                PluginInfo pluginInfo = (PluginInfo) ((FlexModel) C21248617yr.LIZLLL(PluginInfo.class));
                Object obj = jSONArray.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                LIZIZ(pluginInfo, (JSONObject) obj);
                arrayList.add(pluginInfo);
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.mo.ut.plu4", "con1jtar", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("convertJsonToArray： ");
            sb.append(e.getMessage());
            C21223317um.LIZJ(4, "PluginInfo", StringBuilderCache.release(sb), null);
            return new ArrayList<>();
        }
    }

    public static final JSONObject LIZLLL(PluginInfo pluginInfo) throws JSONException {
        Map<String, String> itemPotentialValueHint;
        Set<String> setKeySet;
        String str;
        Intrinsics.checkNotNullParameter(pluginInfo, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("plugin_id", pluginInfo.getPluginId());
        JSONObject jSONObject2 = new JSONObject();
        if (pluginInfo.getItemPotentialValueHint() != null && (!r0.isEmpty()) && (itemPotentialValueHint = pluginInfo.getItemPotentialValueHint()) != null && (setKeySet = itemPotentialValueHint.keySet()) != null) {
            for (String str2 : setKeySet) {
                Map<String, String> itemPotentialValueHint2 = pluginInfo.getItemPotentialValueHint();
                if (itemPotentialValueHint2 == null || (str = itemPotentialValueHint2.get(str2)) == null) {
                    str = "";
                }
                jSONObject2.put(str2, str);
            }
        }
        jSONObject.put("item_potential_value_hint", jSONObject2);
        return jSONObject;
    }

    public static final String LIZ(int i, ArrayList arrayList) {
        if (i != 0) {
            if (i != 1) {
                return "";
            }
            JSONArray jSONArray = new JSONArray();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(LIZLLL((PluginInfo) it.next()));
                }
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZLLL((PluginInfo) it2.next())));
            }
        }
        String string2 = arrayList2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public static final void LIZIZ(PluginInfo pluginInfo, JSONObject target) throws JSONException {
        Iterator<String> itKeys;
        String string;
        Intrinsics.checkNotNullParameter(pluginInfo, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            pluginInfo.setPluginId(JSONObjectProtectorUtils.getInt(target, "plugin_id"));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(target, "item_potential_value_hint");
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    Object obj = jSONObject.get(next);
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(next, string);
                }
            }
            pluginInfo.setItemPotentialValueHint(linkedHashMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.mo.ut.plu4", "con1fjson", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("convertFromJSON： ");
            sb.append(e.getMessage());
            C21223317um.LIZJ(4, "PluginInfo", StringBuilderCache.release(sb), null);
        }
    }

    public static final boolean LJI(ArrayList<PluginInfo> arrayList, ArrayList<PluginInfo> arrayList2) {
        Integer numValueOf;
        Integer numValueOf2;
        int size;
        PluginInfo pluginInfo;
        Integer numValueOf3;
        Integer numValueOf4;
        Set<String> setKeySet;
        Set<String> setKeySet2;
        Map<String, String> itemPotentialValueHint;
        String str;
        String str2;
        if (arrayList != null) {
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        if (arrayList2 != null) {
            numValueOf2 = Integer.valueOf(arrayList2.size());
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2) || (arrayList != null && arrayList.size() == 0)) {
            return false;
        }
        if (arrayList2 != null) {
            size = arrayList2.size();
        } else {
            size = 0;
        }
        if (arrayList != null) {
            Iterator<PluginInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                PluginInfo next = it.next();
                for (int i = 0; i < size; i++) {
                    if (arrayList2 != null) {
                        pluginInfo = arrayList2.get(i);
                    } else {
                        pluginInfo = null;
                    }
                    Intrinsics.checkNotNullParameter(next, "<this>");
                    if (pluginInfo != null && pluginInfo.getPluginId() == next.getPluginId()) {
                        Map<String, String> itemPotentialValueHint2 = pluginInfo.getItemPotentialValueHint();
                        if (itemPotentialValueHint2 != null) {
                            numValueOf3 = Integer.valueOf(itemPotentialValueHint2.size());
                        } else {
                            numValueOf3 = null;
                        }
                        Map<String, String> itemPotentialValueHint3 = next.getItemPotentialValueHint();
                        if (itemPotentialValueHint3 != null) {
                            numValueOf4 = Integer.valueOf(itemPotentialValueHint3.size());
                        } else {
                            numValueOf4 = null;
                        }
                        if (Intrinsics.areEqual(numValueOf3, numValueOf4)) {
                            Map<String, String> itemPotentialValueHint4 = pluginInfo.getItemPotentialValueHint();
                            if (itemPotentialValueHint4 != null) {
                                setKeySet = itemPotentialValueHint4.keySet();
                            } else {
                                setKeySet = null;
                            }
                            Map<String, String> itemPotentialValueHint5 = next.getItemPotentialValueHint();
                            if (itemPotentialValueHint5 != null) {
                                setKeySet2 = itemPotentialValueHint5.keySet();
                            } else {
                                setKeySet2 = null;
                            }
                            if (setKeySet != null) {
                                boolean z = true;
                                for (Object obj : setKeySet) {
                                    if (setKeySet2 != null && setKeySet2.contains(obj) && (itemPotentialValueHint = pluginInfo.getItemPotentialValueHint()) != null && (str = itemPotentialValueHint.get(obj)) != null) {
                                        Map<String, String> itemPotentialValueHint6 = next.getItemPotentialValueHint();
                                        if (itemPotentialValueHint6 != null) {
                                            str2 = itemPotentialValueHint6.get(obj);
                                        } else {
                                            str2 = null;
                                        }
                                        if (str.equals(str2)) {
                                        }
                                    }
                                    z = false;
                                }
                                if (z) {
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static final String LJ(String cardName, String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(String.valueOf(((PluginInfo) it.next()).getPluginId()));
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList2);
        mutableSet.add(cardName);
        if (str != null) {
            mutableSet.add(str);
        }
        return String.valueOf(mutableSet.hashCode());
    }
}
