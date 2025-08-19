package X;

import android.app.Activity;
import java.util.HashSet;
import java.util.WeakHashMap;

/* renamed from: X.13KM, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13KM {
    public static final WeakHashMap<Activity, HashSet<String>> LIZ = new WeakHashMap<>();

    public static C2273661DsH LIZIZ(Activity activity, Class<? extends AbstractC2274651Dts> cls) {
        return new C2273661DsH(activity, cls);
    }

    public static void LIZ(Activity activity, String str) {
        WeakHashMap<Activity, HashSet<String>> weakHashMap = LIZ;
        if (weakHashMap.get(activity) != null && weakHashMap.get(activity).contains(str)) {
            throw new IllegalArgumentException("tag duplicate, use another tag when invoke setupWithActivity for the second time in same Activity");
        }
        HashSet<String> hashSet = weakHashMap.get(activity);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            weakHashMap.put(activity, hashSet);
        }
        hashSet.add(str);
    }
}
