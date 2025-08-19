package X;

import android.os.BaseBundle;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.12ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19948512ue {
    public static final C470830IRq LIZJ = new C470830IRq();
    public Map<String, Object> LIZ;
    public Object LIZIZ;

    public final Set<String> LIZ() {
        final HashSet hashSet = new HashSet();
        C20012013Br.LIZ(new Runnable() { // from class: X.12t7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Set<String> setKeySet;
                Set<String> setKeySet2;
                Set<String> setKeySet3;
                Set setKeySet4;
                Map<String, Object> map = this.a.LIZ;
                if (map != null) {
                    hashSet.addAll(((ConcurrentHashMap) map).keySet());
                }
                Object obj = this.a.LIZIZ;
                if (obj instanceof JSONObject) {
                    JSONArray jSONArrayNames = ((JSONObject) obj).names();
                    if (jSONArrayNames != null) {
                        int length = jSONArrayNames.length();
                        for (int i = 0; i < length; i++) {
                            hashSet.add(jSONArrayNames.optString(i));
                        }
                        return;
                    }
                    return;
                }
                if (obj instanceof Bundle) {
                    hashSet.addAll(((BaseBundle) obj).keySet());
                    return;
                }
                if (obj instanceof Map) {
                    for (Object obj2 : ((Map) obj).keySet()) {
                        if (obj2 != null) {
                            hashSet.add(obj2.toString());
                        }
                    }
                    return;
                }
                if (obj instanceof SmartInputData) {
                    SmartInputData smartInputData = (SmartInputData) obj;
                    Map<String, Object> map2 = smartInputData.LJ;
                    if (map2 != null && (setKeySet4 = ((HashMap) map2).keySet()) != null) {
                        Iterator it = setKeySet4.iterator();
                        while (it.hasNext()) {
                            hashSet.add(it.next());
                        }
                    }
                    Map<String, Object> map3 = smartInputData.LIZLLL;
                    if (map3 == null || (setKeySet3 = map3.keySet()) == null) {
                        return;
                    }
                    Iterator<T> it2 = setKeySet3.iterator();
                    while (it2.hasNext()) {
                        hashSet.add(it2.next());
                    }
                    return;
                }
                if (obj instanceof SmartOutputData) {
                    SmartOutputData smartOutputData = (SmartOutputData) obj;
                    Map<String, Object> map4 = smartOutputData.LIZLLL;
                    if (map4 != null && (setKeySet2 = map4.keySet()) != null) {
                        Iterator<T> it3 = setKeySet2.iterator();
                        while (it3.hasNext()) {
                            hashSet.add(it3.next());
                        }
                    }
                    Map<String, Float> map5 = smartOutputData.LIZIZ;
                    if (map5 == null || (setKeySet = map5.keySet()) == null) {
                        return;
                    }
                    Iterator<T> it4 = setKeySet.iterator();
                    while (it4.hasNext()) {
                        hashSet.add(it4.next());
                    }
                    return;
                }
                if (!(obj instanceof C19948512ue)) {
                    return;
                }
                hashSet.addAll(((C19948512ue) obj).LIZ());
            }
        }, "SmartMethodParams allKeys");
        return hashSet;
    }

    public final JSONObject LJI() {
        Object objLIZIZ = LIZIZ("real_track");
        if (!(objLIZIZ instanceof JSONObject)) {
            objLIZIZ = null;
        }
        return (JSONObject) objLIZIZ;
    }

    public final String toString() {
        int size;
        Set setKeySet;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("size:");
        Map<String, Object> map = this.LIZ;
        if (map != null) {
            size = ((ConcurrentHashMap) map).size();
        } else {
            size = 0;
        }
        sb.append(size);
        sb.append(" params:");
        Map<String, Object> map2 = this.LIZ;
        String simpleName = null;
        if (map2 != null) {
            setKeySet = ((ConcurrentHashMap) map2).keySet();
        } else {
            setKeySet = null;
        }
        sb.append(setKeySet);
        sb.append(" extObj:");
        Object obj = this.LIZIZ;
        if (obj != null) {
            simpleName = obj.getClass().getSimpleName();
        }
        sb.append(simpleName);
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (LIZIZ(key) != null) {
            return true;
        }
        return false;
    }

    public final Boolean LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C620002Nf.LIZ(LIZIZ(key));
    }

    public final Number LJIIIIZZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C620002Nf.LIZJ(LIZIZ(key));
    }

    public final float LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Number numberLJIIIIZZ = LJIIIIZZ(key);
        if (numberLJIIIIZZ != null) {
            return numberLJIIIIZZ.floatValue();
        }
        return 0.0f;
    }

    public final int LJFF(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Number numberLJIIIIZZ = LJIIIIZZ(key);
        if (numberLJIIIIZZ != null) {
            return numberLJIIIIZZ.intValue();
        }
        return 0;
    }

    public final long LJII(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Number numberLJIIIIZZ = LJIIIIZZ(key);
        if (numberLJIIIIZZ != null) {
            return numberLJIIIIZZ.longValue();
        }
        return 0L;
    }

    public final String LJIIIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objLIZIZ = LIZIZ(key);
        if (objLIZIZ != null) {
            return objLIZIZ.toString();
        }
        return null;
    }

    public final String LJIIJ(String key) {
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        Object objLIZIZ = LIZIZ(key);
        if (objLIZIZ == null || (string = objLIZIZ.toString()) == null) {
            return "";
        }
        return string;
    }

    public final Object LIZIZ(String key) {
        Object objLIZIZ;
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> map = this.LIZ;
        if (map != null && (obj = ((ConcurrentHashMap) map).get(key)) != null) {
            return obj;
        }
        Object obj2 = this.LIZIZ;
        if (obj2 instanceof JSONObject) {
            Object objOpt = ((JSONObject) obj2).opt(key);
            if (objOpt != null) {
                return objOpt;
            }
            return null;
        }
        if (obj2 instanceof Bundle) {
            Object obj3 = ((BaseBundle) obj2).get(key);
            if (obj3 != null) {
                return obj3;
            }
            return null;
        }
        if (obj2 instanceof Map) {
            Object obj4 = ((Map) obj2).get(key);
            if (obj4 != null) {
                return obj4;
            }
            return null;
        }
        if (obj2 instanceof SmartInputData) {
            Object objLIZ = ((SmartInputData) obj2).LIZ(key);
            if (objLIZ != null) {
                return objLIZ;
            }
            return null;
        }
        if (obj2 instanceof SmartOutputData) {
            Object extData = ((SmartOutputData) obj2).getExtData(key);
            if (extData != null) {
                return extData;
            }
            return null;
        }
        if ((obj2 instanceof C19948512ue) && (objLIZIZ = ((C19948512ue) obj2).LIZIZ(key)) != null) {
            return objLIZIZ;
        }
        return null;
    }

    public final void LJIIJJI(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            Map concurrentHashMap = this.LIZ;
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
                this.LIZ = concurrentHashMap;
            }
            concurrentHashMap.put(key, obj);
            return;
        }
        Map<String, Object> map = this.LIZ;
        if (map == null) {
            return;
        }
        ((ConcurrentHashMap) map).remove(key);
    }
}
