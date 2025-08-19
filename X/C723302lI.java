package X;

import android.os.Parcel;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.strategy.store.StrategyParseModel;
import com.bytedance.ruler.strategy.store.StrategyStore;
import com.bytedance.ruler.strategy.utils.ConstPoolParser;
import com.bytedance.ruler.strategy.utils.RuleParseUtil;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02lI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C723302lI {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public List<RuleModel> LIZ;
    public List<String> LIZIZ;
    public JsonArray LIZJ;
    public HashMap<Integer, List<String>> LIZLLL;
    public JsonObject LJII;
    public InterfaceC724702lW LJIIIIZZ;
    public JsonObject LJIIIZ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final C722002l5 LJIILIIL;
    public String LJ = "";
    public boolean LJFF = true;
    public boolean LJI = true;
    public final C725002lZ LJIIJ = new C725002lZ();

    public final String toString() {
        try {
            List<RuleModel> list = StrategyStore.LIZ;
            Gson gson = StrategyStore.LJI;
            JsonObject jsonObject = (JsonObject) gson.fromJson(String.valueOf(this.LJIIIIZZ), JsonObject.class);
            jsonObject.add("strategy_map", gson.toJsonTree(this.LIZ));
            jsonObject.add("keys", gson.toJsonTree(this.LIZIZ));
            jsonObject.add("strategy_select_break", gson.toJsonTree(Boolean.valueOf(this.LJI)));
            jsonObject.add("rule_exec_break", gson.toJsonTree(Boolean.valueOf(this.LJFF)));
            String string = jsonObject.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "json.toString()");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.str.sto.StrategySceneStore", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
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

    public C723302lI(String str) {
        this.LJIILIIL = C721202kx.LIZLLL(str);
    }

    public static void LIZIZ(JsonObject jsonObject) {
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Set<Map.Entry<String, JsonElement>> setEntrySet2;
        Set<Map.Entry<String, JsonElement>> setEntrySet3;
        Set<Map.Entry<String, JsonElement>> setEntrySet4 = jsonObject.entrySet();
        if (setEntrySet4 != null) {
            Iterator<T> it = setEntrySet4.iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                Intrinsics.checkExpressionValueIsNotNull(value, "strategy.value");
                JsonObject asJsonObject = ((JsonElement) value).getAsJsonObject();
                if (asJsonObject != null && (setEntrySet = asJsonObject.entrySet()) != null) {
                    Iterator<T> it2 = setEntrySet.iterator();
                    while (it2.hasNext()) {
                        Object value2 = ((Map.Entry) it2.next()).getValue();
                        Intrinsics.checkExpressionValueIsNotNull(value2, "rule.value");
                        JsonObject asJsonObject2 = ((JsonElement) value2).getAsJsonObject();
                        if (asJsonObject2 != null && (setEntrySet2 = asJsonObject2.entrySet()) != null) {
                            Iterator<T> it3 = setEntrySet2.iterator();
                            while (it3.hasNext()) {
                                Map.Entry entry = (Map.Entry) it3.next();
                                JsonObject jsonObject2 = new JsonObject();
                                Object value3 = entry.getValue();
                                Intrinsics.checkExpressionValueIsNotNull(value3, "condition.value");
                                JsonObject asJsonObject3 = ((JsonElement) value3).getAsJsonObject();
                                if (asJsonObject3 != null && (setEntrySet3 = asJsonObject3.entrySet()) != null) {
                                    Iterator<T> it4 = setEntrySet3.iterator();
                                    while (it4.hasNext()) {
                                        Object value4 = ((Map.Entry) it4.next()).getValue();
                                        Intrinsics.checkExpressionValueIsNotNull(value4, "conditionValue.value");
                                        JsonArray asJsonArray = ((JsonElement) value4).getAsJsonArray();
                                        if (asJsonArray != null) {
                                            Iterator<JsonElement> it5 = asJsonArray.iterator();
                                            while (it5.hasNext()) {
                                                JsonElement primitive = it5.next();
                                                Intrinsics.checkExpressionValueIsNotNull(primitive, "primitive");
                                                JsonPrimitive asJsonPrimitive = primitive.getAsJsonPrimitive();
                                                Intrinsics.checkExpressionValueIsNotNull(asJsonPrimitive, "primitive.asJsonPrimitive");
                                                jsonObject2.addProperty(asJsonPrimitive.getAsString(), Boolean.TRUE);
                                            }
                                        }
                                    }
                                }
                                Object value5 = entry.getValue();
                                Intrinsics.checkExpressionValueIsNotNull(value5, "condition.value");
                                JsonObject asJsonObject4 = ((JsonElement) value5).getAsJsonObject();
                                if (asJsonObject4 != null) {
                                    asJsonObject4.add("condition_re_map", jsonObject2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void LJ(Parcel parcel) {
        int size;
        int size2;
        int size3;
        String str = this.LJ;
        int i = 1;
        int i2 = !TextUtils.isEmpty(str) ? 1 : 0;
        parcel.writeInt(i2);
        if (1 == i2) {
            if (str == null) {
                Intrinsics.throwNpe();
            }
            parcel.writeString(str);
        }
        C2283801EKp.LIZIZ(parcel, this.LJII);
        HashMap<Integer, List<String>> map = this.LIZLLL;
        int size4 = 0;
        if ((map == null || map.isEmpty()) && this.LIZJ != null) {
            HashMap<Integer, List<String>> map2 = new HashMap<>();
            JsonArray jsonArray = this.LIZJ;
            if (jsonArray != null) {
                Iterator<JsonElement> it = jsonArray.iterator();
                while (it.hasNext()) {
                    JsonElement it2 = it.next();
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    JsonObject asJsonObject = it2.getAsJsonObject();
                    JsonArray asJsonArray = asJsonObject.getAsJsonArray("strategies");
                    ArrayList arrayList = new ArrayList(asJsonArray.size());
                    Iterator<JsonElement> it3 = asJsonArray.iterator();
                    while (it3.hasNext()) {
                        JsonElement strategy = it3.next();
                        Intrinsics.checkExpressionValueIsNotNull(strategy, "strategy");
                        arrayList.add(strategy.getAsString());
                    }
                    JsonArray asJsonArray2 = asJsonObject.getAsJsonArray("api_ids");
                    Intrinsics.checkExpressionValueIsNotNull(asJsonArray2, "apiStrategy.getAsJsonArray(\"api_ids\")");
                    Iterator<JsonElement> it4 = asJsonArray2.iterator();
                    while (it4.hasNext()) {
                        JsonElement apiId = it4.next();
                        Intrinsics.checkExpressionValueIsNotNull(apiId, "apiId");
                        map2.put(Integer.valueOf(apiId.getAsInt()), arrayList);
                    }
                }
            }
            this.LIZLLL = map2;
            this.LIZJ = null;
        }
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        HashMap<Integer, List<String>> map3 = this.LIZLLL;
        if (map3 != null && !map3.isEmpty()) {
            HashMap<Integer, List<String>> map4 = this.LIZLLL;
            if (map4 != null) {
                size2 = map4.size();
            } else {
                size2 = 0;
            }
            parcel.writeInt(size2);
            if (size2 > 0) {
                if (map4 == null) {
                    Intrinsics.throwNpe();
                }
                Iterator<T> it5 = map4.entrySet().iterator();
                while (it5.hasNext()) {
                    Map.Entry entry = (Map.Entry) it5.next();
                    parcel.writeInt(((Number) entry.getKey()).intValue());
                    List list = (List) entry.getValue();
                    if (list != null) {
                        size3 = list.size();
                    } else {
                        size3 = 0;
                    }
                    parcel.writeInt(size3);
                    if (size3 > 0) {
                        if (list == null) {
                            Intrinsics.throwNpe();
                        }
                        Iterator it6 = list.iterator();
                        while (it6.hasNext()) {
                            parcel.writeString((String) it6.next());
                        }
                    }
                }
            }
            int iDataPosition2 = parcel.dataPosition();
            parcel.setDataPosition(iDataPosition);
            parcel.writeInt(iDataPosition2 - iDataPosition);
            parcel.setDataPosition(iDataPosition2);
        }
        parcel.writeInt(this.LJFF ? 1 : 0);
        parcel.writeInt(this.LJI ? 1 : 0);
        List<RuleModel> list2 = this.LIZ;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        parcel.writeInt(size);
        if (size > 0) {
            if (list2 == null) {
                Intrinsics.throwNpe();
            }
            Iterator<RuleModel> it7 = list2.iterator();
            while (it7.hasNext()) {
                it7.next().writeToParcel(parcel, 0);
            }
        }
        if (this.LJIIIIZZ == null) {
            i = 0;
        }
        parcel.writeInt(i);
        InterfaceC724702lW interfaceC724702lW = this.LJIIIIZZ;
        if (interfaceC724702lW != null) {
            byte[] bArrLIZIZ = interfaceC724702lW.LIZIZ();
            parcel.writeInt(bArrLIZIZ.length);
            parcel.writeByteArray(bArrLIZIZ);
        }
        List<String> list3 = this.LIZIZ;
        if (list3 != null) {
            size4 = list3.size();
        }
        parcel.writeInt(size4);
        if (size4 > 0) {
            if (list3 == null) {
                Intrinsics.throwNpe();
            }
            Iterator<T> it8 = list3.iterator();
            while (it8.hasNext()) {
                parcel.writeString((String) it8.next());
            }
        }
        C2283801EKp.LIZIZ(parcel, this.LJIIIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r9, java.util.Map r10, com.google.gson.JsonObject r11) {
        /*
            r3 = 0
            if (r11 == 0) goto L24
            com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
            if (r1 == 0) goto Lf
            java.lang.String r0 = "condition_re_map"
            com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
        Lf:
            java.lang.String r5 = "include"
            r8 = 0
            r4 = 1
            if (r3 == 0) goto L69
            java.util.Set r0 = r3.entrySet()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L26
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
            return r0
        L24:
            r1 = r3
            goto Lf
        L26:
            java.util.Set r0 = r1.entrySet()
            if (r0 == 0) goto L5e
            java.util.Iterator r2 = r0.iterator()
            r1 = 0
        L31:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            java.lang.Object r0 = r10.get(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.google.gson.JsonElement r0 = r3.get(r0)
            if (r0 == 0) goto L5c
            com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
            if (r0 == 0) goto L5c
            boolean r0 = r0.getAsBoolean()
            if (r0 != r4) goto L5c
            return r4
        L5c:
            r1 = 1
            goto L31
        L5e:
            r1 = 0
        L5f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
            if (r0 == 0) goto L68
            if (r1 != 0) goto L68
            r8 = 1
        L68:
            return r8
        L69:
            if (r1 == 0) goto Ld2
            java.util.Set r0 = r1.entrySet()
            if (r0 == 0) goto L7c
            boolean r0 = r0.isEmpty()
            if (r0 != r4) goto L7c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
            return r0
        L7c:
            java.util.Set r0 = r1.entrySet()
            if (r0 == 0) goto Ld2
            java.util.Iterator r7 = r0.iterator()
            r6 = 0
        L87:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Ld3
            java.lang.Object r3 = r7.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r1 = r3.getValue()
            java.lang.String r0 = "_condition.value"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
            com.google.gson.JsonArray r0 = r1.getAsJsonArray()
            if (r0 == 0) goto L87
            java.util.Iterator r2 = r0.iterator()
        La8:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r1 = r2.next()
            com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.String r1 = r1.getAsString()
            java.lang.Object r0 = r3.getKey()
            java.lang.Object r0 = r10.get(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ld0
            return r4
        Ld0:
            r6 = 1
            goto La8
        Ld2:
            r6 = 0
        Ld3:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
            if (r0 == 0) goto Ldc
            if (r6 != 0) goto Ldc
            r8 = 1
        Ldc:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C723302lI.LIZ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
    }

    public final void LIZJ(String str, Parcel parcel, StrategyParseModel strategyParseModel) {
        String string;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object objCreateFailure;
        Map<String, C723602lL> map;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        Integer numValueOf;
        JsonObject asJsonObject2;
        List<RuleModel> list;
        JsonObject asJsonObject3;
        if (parcel.readInt() == 0 || (string = parcel.readString()) == null) {
            string = "";
        }
        this.LJ = string;
        JsonObject jsonObject = (JsonObject) C2283801EKp.LIZ(parcel);
        this.LJII = jsonObject;
        if (jsonObject != null) {
            if (C721202kx.LJIILIIL) {
                ConstPoolParser.LIZIZ(jsonObject);
            } else {
                ConstPoolParser.LIZ(jsonObject);
            }
        }
        int i = parcel.readInt();
        if (i > 0) {
            parcel.setDataPosition(parcel.dataPosition() + i);
        }
        if (1 == parcel.readInt()) {
            z = true;
        } else {
            z = false;
        }
        this.LJFF = z;
        if (1 == parcel.readInt()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJI = z2;
        int i2 = parcel.readInt();
        if (i2 == 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList.add(RuleModel.CREATOR.createFromParcel(parcel));
            }
        }
        this.LIZ = arrayList;
        if (1 == parcel.readInt()) {
            if (this.LJIIIIZZ == null) {
                this.LJIIIIZZ = new C723402lJ();
            }
            byte[] bArr = new byte[parcel.readInt()];
            parcel.readByteArray(bArr);
            InterfaceC724702lW interfaceC724702lW = this.LJIIIIZZ;
            if (interfaceC724702lW != null) {
                interfaceC724702lW.LIZLLL(str, bArr);
            }
        }
        int i4 = parcel.readInt();
        if (i4 == 0) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            for (int i5 = 0; i5 < i4; i5++) {
                String string2 = parcel.readString();
                if (string2 == null) {
                    Intrinsics.throwNpe();
                }
                arrayList2.add(string2);
            }
        }
        this.LIZIZ = arrayList2;
        this.LJIIIZ = (JsonObject) C2283801EKp.LIZ(parcel);
        try {
            if (this.LJIILIIL.LIZ && C721202kx.LJIILL && (list = this.LIZ) != null) {
                int i6 = 0;
                for (RuleModel ruleModel : list) {
                    List<? extends InterfaceC719102kc> list2 = ruleModel.e;
                    if (list2 != null) {
                        this.LJIIJJI = true;
                        C724902lY c724902lYLIZ = C723702lM.LIZ(list2);
                        C725002lZ c725002lZ = this.LJIIJ;
                        int i7 = UserPublishActiveness.INVALID_VALUE - i6;
                        JsonElement jsonElementLIZIZ = ruleModel.LIZIZ();
                        if (jsonElementLIZIZ != null) {
                            asJsonObject3 = jsonElementLIZIZ.getAsJsonObject();
                        } else {
                            asJsonObject3 = null;
                        }
                        C725102la c725102la = this.LJIIJ.LIZ;
                        c725002lZ.getClass();
                        C725002lZ.LIZ(c724902lYLIZ, i7, asJsonObject3, ruleModel, c725102la);
                    }
                    if (ruleModel.e == null) {
                        this.LJIIJJI = false;
                    } else {
                        i6++;
                    }
                }
            }
            if (this.LJIILIIL.LIZJ && C721202kx.LJIILL && strategyParseModel == StrategyParseModel.PARSE_AT_STORE) {
                InterfaceC724702lW interfaceC724702lW2 = this.LJIIIIZZ;
                if (interfaceC724702lW2 != null && (map = ((C723402lJ) interfaceC724702lW2).LIZIZ) != null) {
                    for (Map.Entry<String, C723602lL> entry : map.entrySet()) {
                        String key = entry.getKey();
                        C723602lL value = entry.getValue();
                        C725102la c725102laLIZJ = this.LJIIJ.LIZJ(key);
                        List<RuleModel> listLIZIZ = value.LIZIZ();
                        if (listLIZIZ != null) {
                            for (RuleModel ruleModel2 : listLIZIZ) {
                                C724902lY c724902lYLIZ2 = C723702lM.LIZ(ruleModel2.e);
                                JsonElement jsonElementLIZIZ2 = ruleModel2.LIZIZ();
                                if (jsonElementLIZIZ2 != null && (asJsonObject2 = jsonElementLIZIZ2.getAsJsonObject()) != null) {
                                    jsonElement = asJsonObject2.get("value");
                                } else {
                                    jsonElement = null;
                                }
                                JsonElement jsonElementLIZIZ3 = ruleModel2.LIZIZ();
                                if (jsonElementLIZIZ3 != null) {
                                    asJsonObject = jsonElementLIZIZ3.getAsJsonObject();
                                } else {
                                    asJsonObject = null;
                                }
                                C725002lZ c725002lZ2 = this.LJIIJ;
                                if (jsonElement != null) {
                                    numValueOf = Integer.valueOf(jsonElement.getAsInt());
                                    if (numValueOf == null) {
                                    }
                                    int iIntValue = numValueOf.intValue();
                                    c725002lZ2.getClass();
                                    C725002lZ.LIZ(c724902lYLIZ2, iIntValue, asJsonObject, ruleModel2, c725102laLIZJ);
                                } else {
                                    numValueOf = null;
                                }
                                Intrinsics.throwNpe();
                                int iIntValue2 = numValueOf.intValue();
                                c725002lZ2.getClass();
                                C725002lZ.LIZ(c724902lYLIZ2, iIntValue2, asJsonObject, ruleModel2, c725102laLIZJ);
                            }
                        }
                    }
                }
                this.LJIIL = true;
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.str.sto.StrategySceneStore", "u", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C723202lH.LIZ(this, thM1869exceptionOrNullimpl, 318, thM1869exceptionOrNullimpl.getLocalizedMessage());
        }
    }

    public final void LIZLLL(String str, JsonObject jsonObject, StrategyParseModel strategyParseModel) {
        Object objCreateFailure;
        String asString;
        JsonElement jsonElement;
        Map<String, C723602lL> map;
        JsonElement jsonElement2;
        JsonObject asJsonObject;
        Integer numValueOf;
        JsonObject asJsonObject2;
        List<RuleModel> list;
        JsonObject asJsonObject3;
        JsonElement jsonElement3;
        InterfaceC724702lW c723402lJ;
        boolean asBoolean;
        boolean asBoolean2;
        try {
            JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive("sub_signature");
            if (asJsonPrimitive == null || (asString = asJsonPrimitive.getAsString()) == null) {
                asString = "";
            }
            this.LJ = asString;
            JsonObject asJsonObject4 = jsonObject.getAsJsonObject("const_pool");
            this.LJII = asJsonObject4;
            if (asJsonObject4 != null) {
                if (C721202kx.LJIILIIL) {
                    ConstPoolParser.LIZIZ(asJsonObject4);
                } else {
                    ConstPoolParser.LIZ(asJsonObject4);
                }
            }
            this.LIZJ = jsonObject.getAsJsonArray("api_strategy_map");
            JsonObject asJsonObject5 = jsonObject.getAsJsonObject("strategy_map");
            if (asJsonObject5 != null) {
                jsonElement = asJsonObject5.get("rules");
            } else {
                jsonElement = null;
            }
            try {
                JsonPrimitive asJsonPrimitive2 = jsonObject.getAsJsonPrimitive("strategy_select_break");
                if (asJsonPrimitive2 != null) {
                    asBoolean = asJsonPrimitive2.getAsBoolean();
                } else {
                    asBoolean = true;
                }
                this.LJI = asBoolean;
                JsonPrimitive asJsonPrimitive3 = jsonObject.getAsJsonPrimitive("rule_exec_break");
                if (asJsonPrimitive3 != null) {
                    asBoolean2 = asJsonPrimitive3.getAsBoolean();
                } else {
                    asBoolean2 = true;
                }
                this.LJFF = asBoolean2;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.rul3.str.sto.StrategySceneStore", "u", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (jsonElement != null) {
                this.LIZ = RuleParseUtil.LIZJ(jsonElement);
            }
            if (this.LJIIIIZZ == null) {
                if (strategyParseModel == StrategyParseModel.PARSE_AT_STORE) {
                    c723402lJ = new C723402lJ();
                } else {
                    c723402lJ = new InterfaceC724702lW() { // from class: X.02lK
                        public String LIZ = "";
                        public JsonObject LIZIZ;
                        public JsonObject LIZJ;

                        @Override // X.InterfaceC724702lW
                        public final byte[] LIZIZ() {
                            C723402lJ c723402lJ2 = new C723402lJ();
                            String str2 = this.LIZ;
                            JsonObject jsonObject2 = new JsonObject();
                            jsonObject2.add("strategies", this.LIZIZ);
                            jsonObject2.add("policies", this.LIZJ);
                            c723402lJ2.LIZJ(jsonObject2, str2);
                            return c723402lJ2.LIZIZ();
                        }

                        public final String toString() {
                            try {
                                JsonObject jsonObject2 = new JsonObject();
                                jsonObject2.add("strategies", this.LIZIZ);
                                jsonObject2.add("policies", this.LIZJ);
                                String string = jsonObject2.toString();
                                Intrinsics.checkExpressionValueIsNotNull(string, "json.toString()");
                                return string;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.rul3.str.sto.RuntimeParser", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure2 = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure2);
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                                if (thM1869exceptionOrNullimpl != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                                    return "";
                                }
                                return "";
                            }
                        }

                        @Override // X.InterfaceC724702lW
                        public final C723602lL LIZ(String str2) {
                            JsonObject asJsonObject6;
                            JsonArray asJsonArray;
                            boolean asBoolean3;
                            JsonElement jsonElement4;
                            JsonObject asJsonObject7;
                            JsonPrimitive asJsonPrimitive4;
                            try {
                                JsonObject jsonObject2 = this.LIZIZ;
                                if (jsonObject2 == null || (asJsonObject6 = jsonObject2.getAsJsonObject(str2)) == null || (asJsonArray = asJsonObject6.getAsJsonArray("rules")) == null) {
                                    return null;
                                }
                                JsonObject jsonObject3 = this.LIZIZ;
                                if (jsonObject3 != null && (asJsonObject7 = jsonObject3.getAsJsonObject(str2)) != null && (asJsonPrimitive4 = asJsonObject7.getAsJsonPrimitive("exec_all_rules")) != null) {
                                    asBoolean3 = asJsonPrimitive4.getAsBoolean();
                                } else {
                                    asBoolean3 = false;
                                }
                                ArrayList arrayList = new ArrayList();
                                Iterator<JsonElement> it = asJsonArray.iterator();
                                while (it.hasNext()) {
                                    JsonElement it2 = it.next();
                                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                                    String asString2 = it2.getAsString();
                                    JsonObject jsonObject4 = this.LIZJ;
                                    if (jsonObject4 != null && (jsonElement4 = jsonObject4.get(asString2)) != null) {
                                        RuleModel ruleModelLIZIZ = RuleParseUtil.LIZIZ(jsonElement4);
                                        if (ruleModelLIZIZ != null) {
                                            ruleModelLIZIZ.LJFF(asString2);
                                            arrayList.add(ruleModelLIZIZ);
                                        }
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("rule[");
                                        sb.append(asString2);
                                        sb.append("] not found in policies");
                                        C723202lH.LIZ(this, null, 303, StringBuilderCache.release(sb));
                                    }
                                }
                                return new C723602lL(str2, asBoolean3, arrayList);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.rul3.str.sto.RuntimeParser", "getRules", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure2 = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure2);
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                                if (thM1869exceptionOrNullimpl != null) {
                                    C723202lH.LIZ(this, thM1869exceptionOrNullimpl, 301, thM1869exceptionOrNullimpl.getLocalizedMessage());
                                }
                                return null;
                            }
                        }

                        @Override // X.InterfaceC724702lW
                        public final void LIZLLL(String str2, byte[] bArr) {
                            throw new UnsupportedOperationException("RuntimeParser not support update(space: String, data: ByteArray)");
                        }

                        @Override // X.InterfaceC724702lW
                        public final void LIZJ(JsonObject jsonObject2, String str2) {
                            this.LIZ = str2;
                            JsonObject asJsonObject6 = jsonObject2.getAsJsonObject("policies");
                            if (asJsonObject6 != null) {
                                if (this.LIZJ != null) {
                                    Set<Map.Entry<String, JsonElement>> setEntrySet = asJsonObject6.entrySet();
                                    Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "tempPolicies.entrySet()");
                                    Iterator<T> it = setEntrySet.iterator();
                                    while (it.hasNext()) {
                                        Map.Entry entry = (Map.Entry) it.next();
                                        JsonObject jsonObject3 = this.LIZJ;
                                        if (jsonObject3 != null) {
                                            jsonObject3.add((String) entry.getKey(), (JsonElement) entry.getValue());
                                        }
                                    }
                                } else {
                                    this.LIZJ = asJsonObject6;
                                }
                            }
                            JsonObject asJsonObject7 = jsonObject2.getAsJsonObject("strategies");
                            if (asJsonObject7 != null) {
                                if (this.LIZIZ != null) {
                                    Set<Map.Entry<String, JsonElement>> setEntrySet2 = asJsonObject7.entrySet();
                                    Intrinsics.checkExpressionValueIsNotNull(setEntrySet2, "tempStrategies.entrySet()");
                                    Iterator<T> it2 = setEntrySet2.iterator();
                                    while (it2.hasNext()) {
                                        Map.Entry entry2 = (Map.Entry) it2.next();
                                        JsonObject jsonObject4 = this.LIZIZ;
                                        if (jsonObject4 != null) {
                                            jsonObject4.add((String) entry2.getKey(), (JsonElement) entry2.getValue());
                                        }
                                    }
                                    return;
                                }
                                this.LIZIZ = asJsonObject7;
                            }
                        }
                    };
                }
                this.LJIIIIZZ = c723402lJ;
            }
            InterfaceC724702lW interfaceC724702lW = this.LJIIIIZZ;
            if (interfaceC724702lW != null) {
                interfaceC724702lW.LIZJ(jsonObject, str);
            }
            JsonObject asJsonObject6 = jsonObject.getAsJsonObject("strategy_map");
            if (asJsonObject6 != null && (jsonElement3 = asJsonObject6.get("keys")) != null && (jsonElement3 instanceof JsonArray)) {
                this.LIZIZ = (List) StrategyStore.LJI.fromJson(jsonElement3, new TypeToken<List<? extends String>>() { // from class: X.01mC
                }.getType());
            }
            JsonObject asJsonObject7 = jsonObject.getAsJsonObject("is_hit_condition");
            this.LJIIIZ = asJsonObject7;
            if (asJsonObject7 != null) {
                try {
                    LIZIZ(asJsonObject7);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.rul3.str.sto.StrategySceneStore", "u", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (this.LJIILIIL.LIZ && C721202kx.LJIILL && (list = this.LIZ) != null) {
                int i = 0;
                for (RuleModel ruleModel : list) {
                    List<? extends InterfaceC719102kc> list2 = ruleModel.e;
                    if (list2 != null) {
                        this.LJIIJJI = true;
                        C724902lY c724902lYLIZ = C723702lM.LIZ(list2);
                        C725002lZ c725002lZ = this.LJIIJ;
                        int i2 = UserPublishActiveness.INVALID_VALUE - i;
                        JsonElement jsonElementLIZIZ = ruleModel.LIZIZ();
                        if (jsonElementLIZIZ != null) {
                            asJsonObject3 = jsonElementLIZIZ.getAsJsonObject();
                        } else {
                            asJsonObject3 = null;
                        }
                        C725102la c725102la = this.LJIIJ.LIZ;
                        c725002lZ.getClass();
                        C725002lZ.LIZ(c724902lYLIZ, i2, asJsonObject3, ruleModel, c725102la);
                    }
                    if (ruleModel.e == null) {
                        this.LJIIJJI = false;
                    } else {
                        i++;
                    }
                }
            }
            if (this.LJIILIIL.LIZJ && C721202kx.LJIILL && strategyParseModel == StrategyParseModel.PARSE_AT_STORE) {
                InterfaceC724702lW interfaceC724702lW2 = this.LJIIIIZZ;
                if (interfaceC724702lW2 != null && (map = ((C723402lJ) interfaceC724702lW2).LIZIZ) != null) {
                    for (Map.Entry<String, C723602lL> entry : map.entrySet()) {
                        String key = entry.getKey();
                        C723602lL value = entry.getValue();
                        C725102la c725102laLIZJ = this.LJIIJ.LIZJ(key);
                        List<RuleModel> listLIZIZ = value.LIZIZ();
                        if (listLIZIZ != null) {
                            for (RuleModel ruleModel2 : listLIZIZ) {
                                C724902lY c724902lYLIZ2 = C723702lM.LIZ(ruleModel2.e);
                                JsonElement jsonElementLIZIZ2 = ruleModel2.LIZIZ();
                                if (jsonElementLIZIZ2 != null && (asJsonObject2 = jsonElementLIZIZ2.getAsJsonObject()) != null) {
                                    jsonElement2 = asJsonObject2.get("value");
                                } else {
                                    jsonElement2 = null;
                                }
                                JsonElement jsonElementLIZIZ3 = ruleModel2.LIZIZ();
                                if (jsonElementLIZIZ3 != null) {
                                    asJsonObject = jsonElementLIZIZ3.getAsJsonObject();
                                } else {
                                    asJsonObject = null;
                                }
                                C725002lZ c725002lZ2 = this.LJIIJ;
                                if (jsonElement2 != null) {
                                    numValueOf = Integer.valueOf(jsonElement2.getAsInt());
                                    if (numValueOf == null) {
                                    }
                                    int iIntValue = numValueOf.intValue();
                                    c725002lZ2.getClass();
                                    C725002lZ.LIZ(c724902lYLIZ2, iIntValue, asJsonObject, ruleModel2, c725102laLIZJ);
                                } else {
                                    numValueOf = null;
                                }
                                Intrinsics.throwNpe();
                                int iIntValue2 = numValueOf.intValue();
                                c725002lZ2.getClass();
                                C725002lZ.LIZ(c724902lYLIZ2, iIntValue2, asJsonObject, ruleModel2, c725102laLIZJ);
                            }
                        }
                    }
                }
                this.LJIIL = true;
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.rul3.str.sto.StrategySceneStore", "u", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C723202lH.LIZ(this, thM1869exceptionOrNullimpl, 302, thM1869exceptionOrNullimpl.getLocalizedMessage());
        }
    }
}
