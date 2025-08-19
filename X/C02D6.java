package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02D6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02D6 implements C0FAC {
    public final Function1<Object, Boolean> LIZ;
    public final Map<String, List<Object>> LIZIZ;
    public final Map<String, List<Function0<Object>>> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0FAC
    public final Map<String, List<Object>> LJFF() {
        Map<String, List<Object>> mutableMap = MapsKt__MapsKt.toMutableMap(this.LIZIZ);
        for (Map.Entry entry : ((LinkedHashMap) this.LIZJ).entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objInvoke = ((Function0) list.get(0)).invoke();
                if (objInvoke == null) {
                    continue;
                } else if (LIZ(objInvoke)) {
                    mutableMap.put(key, CollectionsKt__CollectionsKt.arrayListOf(objInvoke));
                } else {
                    "item can't be saved".toString();
                    throw new IllegalStateException("item can't be saved");
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Object objInvoke2 = ((Function0) list.get(i)).invoke();
                    if (objInvoke2 != null && !LIZ(objInvoke2)) {
                        "item can't be saved".toString();
                        throw new IllegalStateException("item can't be saved");
                    }
                    arrayList.add(objInvoke2);
                }
                mutableMap.put(key, arrayList);
            }
        }
        return mutableMap;
    }

    @Override // X.C0FAC
    public final boolean LIZ(Object obj) {
        return this.LIZ.invoke(obj).booleanValue();
    }

    @Override // X.C0FAC
    public final Object LIZLLL(String str) {
        List<Object> listRemove = this.LIZIZ.remove(str);
        if (listRemove != null && (!listRemove.isEmpty())) {
            if (listRemove.size() > 1) {
                this.LIZIZ.put(str, listRemove.subList(1, listRemove.size()));
            }
            return listRemove.get(0);
        }
        return null;
    }

    public C02D6(Map<String, ? extends List<? extends Object>> map, Function1<Object, Boolean> function1) {
        Map<String, List<Object>> mutableMap;
        this.LIZ = function1;
        this.LIZIZ = (map == null || (mutableMap = MapsKt__MapsKt.toMutableMap(map)) == null) ? new LinkedHashMap<>() : mutableMap;
        this.LIZJ = new LinkedHashMap();
    }

    @Override // X.C0FAC
    public final C0FAJ LIZJ(final String str, final Function0<? extends Object> function0) {
        if (!StringsKt__StringsKt.isBlank(str)) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZJ;
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(function0);
            return new C0FAJ() { // from class: X.02D7
                @Override // X.C0FAJ
                public final void unregister() {
                    List<Function0<Object>> listRemove = this.LIZ.LIZJ.remove(str);
                    if (listRemove != null) {
                        listRemove.remove(function0);
                        if (!listRemove.isEmpty()) {
                            this.LIZ.LIZJ.put(str, listRemove);
                        }
                    }
                }
            };
        }
        "Registered key is empty or blank".toString();
        throw new IllegalArgumentException("Registered key is empty or blank");
    }
}
