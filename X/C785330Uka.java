package X;

import com.bytedance.sdk.xbridge.cn.auth.bean.RequestCheckAction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Uka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785330Uka {
    public static final /* synthetic */ int LIZLLL = 0;
    public final RequestCheckAction LIZ;
    public final HashMap<String, ArrayList<String>> LIZIZ;
    public final HashMap<String, ArrayList<String>> LIZJ;

    public C785330Uka() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C785330Uka(Map map) {
        double dDoubleValue;
        Map map2;
        Double d;
        this.LIZ = RequestCheckAction.DISABLE;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new HashMap<>();
        Object obj = map.get("action");
        if ((obj instanceof Double) && (d = (Double) obj) != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        RequestCheckAction[] requestCheckActionArrValues = RequestCheckAction.values();
        int length = requestCheckActionArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            RequestCheckAction requestCheckAction = requestCheckActionArrValues[i];
            if (requestCheckAction.getValue() == ((int) dDoubleValue)) {
                this.LIZ = requestCheckAction;
                break;
            }
            i++;
        }
        Map map3 = C1522520pc7.LJ;
        map3 = map3 == null ? new HashMap() : map3;
        Object obj2 = map.get("settings");
        if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
            for (Map.Entry entry : map2.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key instanceof String) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    if (value instanceof String) {
                        String str = (String) value;
                        arrayList.addAll(LIZ(str, map3, true));
                        arrayList2.addAll(LIZ(str, map3, false));
                    } else if (value instanceof List) {
                        for (Object obj3 : (List) value) {
                            if (obj3 instanceof String) {
                                String str2 = (String) obj3;
                                arrayList.addAll(LIZ(str2, map3, true));
                                arrayList2.addAll(LIZ(str2, map3, false));
                            }
                        }
                    }
                    this.LIZIZ.put(key, arrayList);
                    this.LIZJ.put(key, arrayList2);
                }
            }
        }
    }

    public static List LIZ(String str, Map map, boolean z) {
        Map map2;
        String str2;
        List list;
        String str3;
        if (!map.isEmpty() && str.length() != 0) {
            Object obj = map.get(str);
            if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
                if (z) {
                    str2 = "match_reg";
                } else {
                    str2 = "exclude_reg";
                }
                Object obj2 = map2.get(str2);
                if ((obj2 instanceof String) && (str3 = (String) obj2) != null) {
                    if (str3.length() > 0) {
                        return CollectionsKt__CollectionsJVMKt.listOf(str3);
                    }
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                Object obj3 = map2.get(str2);
                if ((obj3 instanceof List) && (list = (List) obj3) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list) {
                        if (obj4 instanceof String) {
                            arrayList.add(obj4);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((String) next).length() > 0) {
                            arrayList2.add(next);
                        }
                    }
                    return arrayList2;
                }
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
