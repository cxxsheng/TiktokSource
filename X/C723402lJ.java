package X;

import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.strategy.utils.RuleParseUtil;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C723402lJ implements InterfaceC724702lW {
    public final Map<String, RuleModel> LIZ = new LinkedHashMap();
    public final Map<String, C723602lL> LIZIZ = new LinkedHashMap();

    public final String toString() {
        try {
            JsonObject jsonObject = new JsonObject();
            Gson gson = new Gson();
            jsonObject.add("policies", gson.toJsonTree(this.LIZ));
            jsonObject.add("strategies", gson.toJsonTree(this.LIZIZ));
            String string = jsonObject.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "json.toString()");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.str.sto.PreParser", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                return "";
            }
            return "";
        }
    }

    @Override // X.InterfaceC724702lW
    public final byte[] LIZIZ() {
        int size;
        int size2;
        int size3;
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
        try {
            Map<String, RuleModel> map = this.LIZ;
            if (map != null) {
                size = map.size();
            } else {
                size = 0;
            }
            parcelObtain.writeInt(size);
            if (size > 0) {
                if (map == null) {
                    Intrinsics.throwNpe();
                }
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    parcelObtain.writeString((String) entry.getKey());
                    ((RuleModel) entry.getValue()).writeToParcel(parcelObtain, 0);
                }
            }
            Map<String, C723602lL> map2 = this.LIZIZ;
            if (map2 != null) {
                size2 = map2.size();
            } else {
                size2 = 0;
            }
            parcelObtain.writeInt(size2);
            if (size2 > 0) {
                if (map2 == null) {
                    Intrinsics.throwNpe();
                }
                for (Map.Entry entry2 : ((LinkedHashMap) map2).entrySet()) {
                    parcelObtain.writeString((String) entry2.getKey());
                    C723602lL c723602lL = (C723602lL) entry2.getValue();
                    parcelObtain.writeInt(c723602lL.LIZ() ? 1 : 0);
                    List<RuleModel> listLIZIZ = c723602lL.LIZIZ();
                    if (listLIZIZ != null) {
                        size3 = listLIZIZ.size();
                    } else {
                        size3 = 0;
                    }
                    parcelObtain.writeInt(size3);
                    if (size3 > 0) {
                        if (listLIZIZ == null) {
                            Intrinsics.throwNpe();
                        }
                        Iterator<T> it = listLIZIZ.iterator();
                        while (it.hasNext()) {
                            parcelObtain.writeString(((RuleModel) it.next()).getKey());
                        }
                    }
                }
            }
            byte[] bArrMarshall = parcelObtain.marshall();
            Intrinsics.checkExpressionValueIsNotNull(bArrMarshall, "dest.marshall()");
            return bArrMarshall;
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // X.InterfaceC724702lW
    public final C723602lL LIZ(String str) {
        return (C723602lL) ((LinkedHashMap) this.LIZIZ).get(str);
    }

    @Override // X.InterfaceC724702lW
    public final void LIZLLL(String str, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            ((LinkedHashMap) this.LIZ).clear();
            int i = parcelObtain.readInt();
            if (i != 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (int i2 = 0; i2 < i; i2++) {
                    String string = parcelObtain.readString();
                    if (string == null) {
                        Intrinsics.throwNpe();
                    }
                    Intrinsics.checkExpressionValueIsNotNull(string, "src.readString()!!");
                    Pair pair = TuplesKt.to(string, RuleModel.CREATOR.createFromParcel(parcelObtain));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                this.LIZ.putAll(linkedHashMap);
            }
            ((LinkedHashMap) this.LIZIZ).clear();
            int i3 = parcelObtain.readInt();
            if (i3 != 0) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (int i4 = 0; i4 < i3; i4++) {
                    String string2 = parcelObtain.readString();
                    if (string2 == null) {
                        Intrinsics.throwNpe();
                    }
                    Intrinsics.checkExpressionValueIsNotNull(string2, "src.readString()!!");
                    Pair pair2 = TuplesKt.to(string2, C720202kn.LIZ(parcelObtain, string2, str, this.LIZ));
                    linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                }
                this.LIZIZ.putAll(linkedHashMap2);
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC724702lW
    public final void LIZJ(JsonObject jsonObject, String str) {
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        JsonArray asJsonArray;
        boolean asBoolean;
        JsonPrimitive asJsonPrimitive;
        Set<Map.Entry<String, JsonElement>> setEntrySet2;
        JsonObject asJsonObject = jsonObject.getAsJsonObject("policies");
        if (asJsonObject != null && (setEntrySet2 = asJsonObject.entrySet()) != null) {
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Gson gson = RuleParseUtil.LIZ;
                RuleModel ruleModelLIZIZ = RuleParseUtil.LIZIZ((JsonElement) entry.getValue());
                if (ruleModelLIZIZ != null) {
                    ruleModelLIZIZ.LJFF((String) entry.getKey());
                    if (((LinkedHashMap) this.LIZ).get(entry.getKey()) != null) {
                        RuleModel ruleModel = (RuleModel) ((LinkedHashMap) this.LIZ).get(entry.getKey());
                        if (ruleModel != null) {
                            C719302ke.LIZ(ruleModel, ruleModelLIZIZ);
                        }
                    } else {
                        Map<String, RuleModel> map = this.LIZ;
                        Object key = entry.getKey();
                        Intrinsics.checkExpressionValueIsNotNull(key, "item.key");
                        map.put(key, ruleModelLIZIZ);
                    }
                }
            }
        }
        JsonObject asJsonObject2 = jsonObject.getAsJsonObject("strategies");
        if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                String key2 = (String) entry2.getKey();
                Object value = entry2.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
                JsonObject asJsonObject3 = ((JsonElement) value).getAsJsonObject();
                if (asJsonObject3 != null) {
                    asJsonArray = asJsonObject3.getAsJsonArray("rules");
                } else {
                    asJsonArray = null;
                }
                Object value2 = entry2.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value2, "entry.value");
                JsonObject asJsonObject4 = ((JsonElement) value2).getAsJsonObject();
                if (asJsonObject4 != null && (asJsonPrimitive = asJsonObject4.getAsJsonPrimitive("exec_all_rules")) != null) {
                    asBoolean = asJsonPrimitive.getAsBoolean();
                } else {
                    asBoolean = false;
                }
                if (asJsonArray != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<JsonElement> it3 = asJsonArray.iterator();
                    while (it3.hasNext()) {
                        JsonElement it4 = it3.next();
                        Intrinsics.checkExpressionValueIsNotNull(it4, "it");
                        String asString = it4.getAsString();
                        if (((LinkedHashMap) this.LIZ).get(asString) != null) {
                            RuleModel ruleModel2 = new RuleModel(null, null, null, null, 0, null, 8191);
                            Object obj = ((LinkedHashMap) this.LIZ).get(asString);
                            if (obj == null) {
                                Intrinsics.throwNpe();
                            }
                            C719302ke.LIZ(ruleModel2, (RuleModel) obj);
                            ruleModel2.j = key2;
                            ruleModel2.k = str;
                            int i = ruleModel2.h;
                            if (i == 2 || i == 1 || i == 0) {
                                arrayList.add(ruleModel2);
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("rule[");
                            sb.append(asString);
                            sb.append("] not found in policies");
                            C723202lH.LIZ(this, null, 303, StringBuilderCache.release(sb));
                        }
                    }
                    Map<String, C723602lL> map2 = this.LIZIZ;
                    Intrinsics.checkExpressionValueIsNotNull(key2, "key");
                    map2.put(key2, new C723602lL(key2, asBoolean, arrayList));
                }
            }
        }
    }
}
