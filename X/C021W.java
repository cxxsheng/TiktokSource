package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.interfaces.Func;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.021W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021W {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Func[]{new Func() { // from class: X.021Y
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                if (list != null && list.size() >= 2) {
                    Object obj = list.get(0);
                    if (!(obj instanceof Map)) {
                        obj = null;
                    }
                    Map map = (Map) obj;
                    if (map == null) {
                        return null;
                    }
                    return map.values();
                }
                return "";
            }
        }, new Func() { // from class: X.021Z
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                boolean z;
                if (list != null && !list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return "";
                }
                Object obj = list.get(0);
                if (!(obj instanceof String)) {
                    obj = null;
                }
                String str = (String) obj;
                if (str != null) {
                    if (str.length() == 0) {
                        return "";
                    }
                    Object obj2 = list.get(1);
                    if ((obj2 instanceof String) && obj2 != null && !Intrinsics.areEqual(obj2, "url") && Intrinsics.areEqual(obj2, "router")) {
                        return C026V.LIZJ(str);
                    }
                }
                return null;
            }
        }, new Func() { // from class: X.021V
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                Map<String, Object> mapLIZJ;
                if (list != null && list.size() >= 2) {
                    Object obj = list.get(0);
                    Object obj2 = list.get(1);
                    if (!(obj2 instanceof String)) {
                        obj2 = null;
                    }
                    String str = (String) obj2;
                    if (str == null) {
                        return null;
                    }
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
                    if (obj instanceof Map) {
                        Map<String, ?> mapLIZ = C021R.LIZ((Map) obj);
                        if (mapLIZ == null) {
                            return null;
                        }
                        return C021W.LIZ(listSplit$default, mapLIZ);
                    }
                    if (!(obj instanceof String)) {
                        return null;
                    }
                    String str2 = (String) obj;
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.n.NetworkUniversalRulerFunctions", "parseJsonToMap", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (StringsKt__StringsKt.startsWith$default((CharSequence) str2, '{', false, 2, (Object) null)) {
                        mapLIZJ = C021R.LIZJ(new JSONObject(str2));
                    } else {
                        mapLIZJ = null;
                    }
                    if (mapLIZJ == null) {
                        return null;
                    }
                    return C021W.LIZ(listSplit$default, mapLIZJ);
                }
                return "";
            }
        }, new Func() { // from class: X.021U
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                boolean z;
                if (list != null && !list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return null;
                }
                Object obj = list.get(0);
                if (!(obj instanceof String)) {
                    obj = null;
                }
                String str = (String) obj;
                if (str != null) {
                    try {
                        if (StringsKt__StringsKt.startsWith$default((CharSequence) str, '[', false, 2, (Object) null)) {
                            return C021R.LIZIZ(new JSONArray(str));
                        }
                        if (StringsKt__StringsKt.startsWith$default((CharSequence) str, '{', false, 2, (Object) null)) {
                            return C021R.LIZJ(new JSONObject(str));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.n.NetworkUniversalRulerFunctions", "parseJsonToMapOrList", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return null;
            }
        }, new Func() { // from class: X.021X
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                boolean z;
                int i = 0;
                if (list != null && !list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                Object obj = null;
                if (z) {
                    return null;
                }
                if (list.size() == 1) {
                    Object obj2 = list.get(0);
                    if (obj2 instanceof List) {
                        obj = obj2;
                    }
                    List list2 = (List) obj;
                    if (list2 != null) {
                        StringBuilder sb = new StringBuilder();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            sb.append(it.next());
                        }
                        return sb.toString();
                    }
                } else if (list.size() == 2) {
                    Object obj3 = list.get(0);
                    if (!(obj3 instanceof List)) {
                        obj3 = null;
                    }
                    List list3 = (List) obj3;
                    if (list3 != null) {
                        Object obj4 = list.get(1);
                        if (obj4 instanceof String) {
                            obj = obj4;
                        }
                        String str = (String) obj;
                        if (str != null) {
                            StringBuilder sb2 = new StringBuilder();
                            for (Object obj5 : list3) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                sb2.append(obj5);
                                if (i != list3.size() - 1) {
                                    sb2.append(str);
                                }
                                i = i2;
                            }
                            return sb2.toString();
                        }
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    sb3.append(it2.next());
                }
                return sb3.toString();
            }
        }});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static Object LIZ(List list, Map map) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (map == 0) {
                return null;
            }
            if (map instanceof Map) {
                map = ((Map) map).get(str);
            } else if (map instanceof List) {
                map = CollectionsKt___CollectionsKt.getOrNull((List) map, Integer.parseInt(str));
            } else {
                map = 0;
            }
        }
        return map;
    }
}
