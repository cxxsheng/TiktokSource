package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20315414Uj {
    public static C20315314Ui LIZ(int i, Object obj, String str, boolean z) throws JSONException {
        C14UX c14uxLIZ;
        Set set;
        C20315314Ui c20315314Ui = new C20315314Ui(i, str, z);
        if (z) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "element.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Map<String, C20315014Uf> map = c20315314Ui.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, key);
                if (jSONObject2 instanceof JSONObject) {
                    int iOptInt = jSONObject2.optInt("sample_rate", 1);
                    int iOptInt2 = jSONObject2.optInt("sample_mode", 0);
                    if (jSONObject2.has("sample_if")) {
                        Object obj2 = jSONObject2.get("sample_if");
                        if (Intrinsics.areEqual(obj2, JSONObject.NULL)) {
                            c14uxLIZ = new C14UX() { // from class: X.14Uk
                                @Override // X.C14UX
                                public final boolean LIZ(JSONObject jSONObject3) {
                                    return true;
                                }
                            };
                        } else if (obj2 instanceof String) {
                            c14uxLIZ = C14UT.LIZ((String) obj2);
                        } else if (obj2 instanceof JSONArray) {
                            JSONArray jSONArray = (JSONArray) obj2;
                            if (jSONArray.length() == 0) {
                                c14uxLIZ = new C14UX() { // from class: X.14Uk
                                    @Override // X.C14UX
                                    public final boolean LIZ(JSONObject jSONObject3) {
                                        return true;
                                    }
                                };
                            } else {
                                Object objOpt = jSONArray.opt(0);
                                if (objOpt instanceof String) {
                                    IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArray.length());
                                    ArrayList arrayList = new ArrayList();
                                    Iterator<Integer> it = intRangeUntil.iterator();
                                    while (it.hasNext()) {
                                        try {
                                            String string = JSONArrayProtectorUtils.getString(jSONArray, ((IntIterator) it).nextInt());
                                            if (string != null) {
                                                arrayList.add(string);
                                            }
                                        } catch (JSONException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.condition.ConditionParser", "paar", "org/json/JSONException", ProfileManager.VERSION);
                                        }
                                    }
                                    c14uxLIZ = C14UZ.LIZ(CollectionsKt___CollectionsKt.toList(arrayList));
                                } else if (objOpt instanceof JSONArray) {
                                    IntRange intRangeUntil2 = RangesKt___RangesKt.until(0, jSONArray.length());
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2, 10));
                                    Iterator<Integer> it2 = intRangeUntil2.iterator();
                                    while (it2.hasNext()) {
                                        JSONArray jSONArray2 = JSONArrayProtectorUtils.getJSONArray(jSONArray, ((IntIterator) it2).nextInt());
                                        IntRange intRangeUntil3 = RangesKt___RangesKt.until(0, jSONArray2.length());
                                        ArrayList arrayList3 = new ArrayList();
                                        Iterator<Integer> it3 = intRangeUntil3.iterator();
                                        while (it3.hasNext()) {
                                            try {
                                                String string2 = JSONArrayProtectorUtils.getString(jSONArray2, ((IntIterator) it3).nextInt());
                                                if (string2 != null) {
                                                    arrayList3.add(string2);
                                                }
                                            } catch (JSONException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.b.sd.ac.mon.condition.ConditionParser", "paar", "org/json/JSONException", ProfileManager.VERSION);
                                            }
                                        }
                                        arrayList2.add(CollectionsKt___CollectionsKt.toList(arrayList3));
                                    }
                                    List list = CollectionsKt___CollectionsKt.toList(arrayList2);
                                    final ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                    Iterator it4 = list.iterator();
                                    while (it4.hasNext()) {
                                        arrayList4.add(C14UZ.LIZ((List) it4.next()));
                                    }
                                    c14uxLIZ = new C14UY(arrayList4) { // from class: X.14Ub
                                        public static final /* synthetic */ int LIZIZ = 0;
                                        public final List<C14UX> LIZ;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.LIZ = arrayList4;
                                        }

                                        @Override // X.C14UX
                                        public final boolean LIZ(JSONObject jSONObject3) {
                                            Iterator<C14UX> it5 = this.LIZ.iterator();
                                            while (it5.hasNext()) {
                                                if (it5.next().LIZ(jSONObject3)) {
                                                    return true;
                                                }
                                            }
                                            return false;
                                        }
                                    };
                                } else {
                                    c14uxLIZ = new C14UX() { // from class: X.14Uk
                                        @Override // X.C14UX
                                        public final boolean LIZ(JSONObject jSONObject3) {
                                            return true;
                                        }
                                    };
                                }
                            }
                        } else {
                            throw new IllegalArgumentException("Unknown condition format");
                        }
                    } else {
                        c14uxLIZ = null;
                    }
                    String it5 = jSONObject2.optString("sample_group", "");
                    Intrinsics.checkExpressionValueIsNotNull(it5, "it");
                    if (it5.length() <= 0) {
                        it5 = null;
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("log_params");
                    if (jSONArrayOptJSONArray != null) {
                        IntRange intRangeUntil4 = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length());
                        ArrayList arrayList5 = new ArrayList();
                        Iterator<Integer> it6 = intRangeUntil4.iterator();
                        while (it6.hasNext()) {
                            String it1 = jSONArrayOptJSONArray.optString(((IntIterator) it6).nextInt());
                            Intrinsics.checkExpressionValueIsNotNull(it1, "it1");
                            if (it1.length() > 0) {
                                arrayList5.add(it1);
                            }
                        }
                        set = CollectionsKt___CollectionsKt.toSet(arrayList5);
                    } else {
                        set = null;
                    }
                    map.put(key, new C20315014Uf(c20315314Ui, iOptInt, iOptInt2, c14uxLIZ, it5, set, jSONObject2.optBoolean("log_all_params", false), 4));
                } else {
                    throw new IllegalArgumentException("Invalid JSON object");
                }
            }
        }
        return c20315314Ui;
    }
}
