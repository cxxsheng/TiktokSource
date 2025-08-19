package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.FixSizeThreadSafeLinkedHashMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.03T0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03T0 implements InterfaceC888303Sk<Object> {
    public final CopyOnWriteArrayList<C809502zC> LIZ;
    public final ConcurrentHashMap<String, InterfaceC888203Sj<Object>> LIZIZ;

    @Override // X.InterfaceC888303Sk
    public final List<C809502zC> LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC888303Sk
    public final Collection<InterfaceC888203Sj<Object>> LIZIZ() {
        Collection<InterfaceC888203Sj<Object>> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    @Override // X.InterfaceC888303Sk
    public final InterfaceC888203Sj<Object> LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZIZ.get(name);
    }

    public C03T0(C03TA[] config) {
        Intrinsics.checkNotNullParameter(config, "config");
        CopyOnWriteArrayList<C809502zC> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (final C03TA c03ta : config) {
            copyOnWriteArrayList.add(new C809502zC(c03ta.LIZJ(), new C036U() { // from class: X.03T5
                @Override // X.C036U
                public final Object LIZ(Object obj, Object obj2) {
                    return obj2 != null ? obj2 : obj;
                }

                @Override // X.C036U
                public final Object LIZIZ(Aweme aweme, String tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    InterfaceC888203Sj<Object> interfaceC888203Sj = this.LIZ.LIZIZ.get(c03ta.LIZJ());
                    if (interfaceC888203Sj != null) {
                        return interfaceC888203Sj.LIZIZ(aweme.getAid());
                    }
                    return null;
                }
            }));
        }
        this.LIZ = copyOnWriteArrayList;
        ConcurrentHashMap<String, InterfaceC888203Sj<Object>> concurrentHashMap = new ConcurrentHashMap<>();
        for (final C03TA c03ta2 : config) {
            concurrentHashMap.put(c03ta2.LIZJ(), new InterfaceC888203Sj<Object>(c03ta2) { // from class: X.03TC
                public final FixSizeThreadSafeLinkedHashMap<String, Object> LIZ;
                public final ConcurrentHashMap<String, C03TD> LIZIZ;

                @Override // X.InterfaceC888203Sj
                public final void LIZ() {
                }

                @Override // X.InterfaceC888203Sj
                public final FixSizeThreadSafeLinkedHashMap getData() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC888203Sj
                public final Object LIZIZ(String str) {
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        return this.LIZ.get(str);
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(c03ta2, "config");
                    this.LIZ = new FixSizeThreadSafeLinkedHashMap<>(30, 0.75f, false);
                    ConcurrentHashMap<String, C03TD> concurrentHashMap2 = new ConcurrentHashMap<>();
                    for (C03TD c03td : c03ta2.LIZ()) {
                        concurrentHashMap2.put(c03td.LIZ(), c03td);
                    }
                    this.LIZIZ = concurrentHashMap2;
                }

                @Override // X.InterfaceC888203Sj
                public final boolean LIZLLL(String event, JSONObject jSONObject) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (jSONObject != null && this.LIZIZ.get(event) != null) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC888203Sj
                public final void LIZJ(String event, JSONObject jSONObject) {
                    C03TD c03td;
                    String strOptString;
                    Object objOpt;
                    String string;
                    String string2;
                    String string3;
                    String string4;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (jSONObject == null || (c03td = this.LIZIZ.get(event)) == null || (strOptString = jSONObject.optString(c03td.LIZJ())) == null || StringsKt__StringsKt.isBlank(strOptString)) {
                        return;
                    }
                    Map<String, String[]> mapLIZIZ = c03td.LIZIZ();
                    if (!mapLIZIZ.isEmpty()) {
                        for (Map.Entry<String, String[]> entry : mapLIZIZ.entrySet()) {
                            if (!ArraysKt___ArraysKt.contains(entry.getValue(), jSONObject.optString(entry.getKey()))) {
                                return;
                            }
                        }
                    }
                    String strLIZLLL = c03td.LJ().LIZLLL();
                    if (Intrinsics.areEqual(strLIZLLL, "instant")) {
                        objOpt = c03td.LJ().LIZJ();
                    } else {
                        objOpt = null;
                        String str = null;
                        if (Intrinsics.areEqual(strLIZLLL, "params")) {
                            Object objLIZJ = c03td.LJ().LIZJ();
                            if (objLIZJ instanceof String) {
                                str = (String) objLIZJ;
                            }
                            objOpt = jSONObject.opt(str);
                        }
                    }
                    Object obj = this.LIZ.get(strOptString);
                    String strLIZIZ = c03td.LJ().LIZIZ();
                    int iHashCode = strLIZIZ.hashCode();
                    String str2 = "0";
                    if (iHashCode != 3555) {
                        if (iHashCode != 96417) {
                            if (iHashCode == 113762 && strLIZIZ.equals("set")) {
                                if (objOpt == null) {
                                    this.LIZ.remove(strOptString);
                                    return;
                                } else {
                                    this.LIZ.put(strOptString, objOpt);
                                    return;
                                }
                            }
                            return;
                        }
                        if (!strLIZIZ.equals("add")) {
                            return;
                        }
                        if (obj == null || (string3 = obj.toString()) == null) {
                            string3 = "0";
                        }
                        int iLIZJ = C03TO.LIZJ(string3);
                        if (objOpt != null && (string4 = objOpt.toString()) != null) {
                            str2 = string4;
                        }
                        this.LIZ.put(strOptString, Integer.valueOf(iLIZJ + C03TO.LIZJ(str2)));
                        return;
                    }
                    if (!strLIZIZ.equals("or")) {
                        return;
                    }
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "0";
                    }
                    int iLIZJ2 = C03TO.LIZJ(string);
                    if (objOpt != null && (string2 = objOpt.toString()) != null) {
                        str2 = string2;
                    }
                    this.LIZ.put(strOptString, Integer.valueOf(iLIZJ2 | C03TO.LIZJ(str2)));
                }
            });
        }
        this.LIZIZ = concurrentHashMap;
    }
}
