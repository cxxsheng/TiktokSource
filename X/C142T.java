package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("feed_statics_config")
/* renamed from: X.142T, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142T {
    public static final C142T LIZ = new C142T();
    public static final C142U[] LIZIZ;
    public static final double LIZJ;

    static {
        C142U[] c142uArr = (C142U[]) SettingsManager.getInstance().getValueSafely("feed_statics_config", C142U[].class, null);
        if (c142uArr == null) {
            C142U c142u = new C142U();
            c142u.LIZLLL("homepage_hot");
            C142V c142v = new C142V();
            c142v.LIZJ(SetsKt__SetsKt.setOf((Object[]) new String[]{"feed_refresh", "feed_load_more"}));
            c142v.LIZLLL(Double.valueOf(0.002d));
            C142V c142v2 = new C142V();
            c142v2.LIZJ(SetsKt__SetsKt.setOf((Object[]) new String[]{"onFirstFrame", "onAttach", "onCreate", "onCreateView", "onViewCreated"}));
            c142v2.LIZLLL(Double.valueOf(0.1d));
            c142u.LIZJ(CollectionsKt__CollectionsKt.listOf((Object[]) new C142V[]{c142v, c142v2}));
            C142U c142u2 = new C142U();
            c142u2.LIZLLL("homepage_follow");
            C142V c142v3 = new C142V();
            c142v3.LIZJ(SetsKt__SetsKt.setOf((Object[]) new String[]{"feed_refresh", "feed_load_more"}));
            Double dValueOf = Double.valueOf(0.01d);
            c142v3.LIZLLL(dValueOf);
            C142V c142v4 = new C142V();
            c142v4.LIZJ(SetsKt__SetsKt.setOf((Object[]) new String[]{"onFirstFrame", "onAttach", "onCreate", "onCreateView", "onViewCreated"}));
            Double dValueOf2 = Double.valueOf(0.15d);
            c142v4.LIZLLL(dValueOf2);
            c142u2.LIZJ(CollectionsKt__CollectionsKt.listOf((Object[]) new C142V[]{c142v3, c142v4}));
            C142U c142u3 = new C142U();
            c142u3.LIZLLL("homepage_familiar_container");
            C142V c142v5 = new C142V();
            c142v5.LIZJ(SetsKt__SetsKt.setOf((Object[]) new String[]{"onAttach", "onCreate", "onCreateView", "onViewCreated"}));
            c142v5.LIZLLL(dValueOf2);
            c142u3.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(c142v5));
            C142U c142u4 = new C142U();
            c142u4.LIZLLL("homepage_familiar");
            C142V c142v6 = new C142V();
            c142v6.LIZJ(SetsKt__SetsKt.setOf((Object[]) new String[]{"feed_refresh", "feed_load_more"}));
            c142v6.LIZLLL(dValueOf);
            C142V c142v7 = new C142V();
            c142v7.LIZJ(SetsKt__SetsKt.setOf((Object[]) new String[]{"onFirstFrame", "onAttach", "onCreate", "onCreateView", "onViewCreated"}));
            c142v7.LIZLLL(dValueOf2);
            c142u4.LIZJ(CollectionsKt__CollectionsKt.listOf((Object[]) new C142V[]{c142v6, c142v7}));
            C142U c142u5 = new C142U();
            c142u5.LIZLLL("friends_list");
            C142V c142v8 = new C142V();
            c142v8.LIZJ(SetsKt__SetsKt.setOf((Object[]) new String[]{"onAttach", "onCreate", "onCreateView", "onViewCreated"}));
            c142v8.LIZLLL(dValueOf2);
            c142u5.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(c142v8));
            c142uArr = new C142U[]{c142u, c142u2, c142u3, c142u4, c142u5};
        }
        LIZIZ = c142uArr;
        LIZJ = Math.random();
    }

    public static boolean LIZ(String str, String str2) {
        double dDoubleValue;
        List<C142V> listLIZ;
        Double dLIZIZ;
        C142U[] c142uArr = LIZIZ;
        int length = c142uArr.length;
        int i = 0;
        while (true) {
            Object obj = null;
            if (i >= length) {
                break;
            }
            C142U c142u = c142uArr[i];
            if (Intrinsics.areEqual(c142u.LIZIZ(), str)) {
                if (c142u == null || (listLIZ = c142u.LIZ()) == null) {
                    break;
                }
                Iterator<T> it = listLIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Set<String> setLIZ = ((C142V) next).LIZ();
                    if (setLIZ != null && CollectionsKt___CollectionsKt.contains(setLIZ, str2)) {
                        obj = next;
                        break;
                    }
                }
                C142V c142v = (C142V) obj;
                if (c142v == null || (dLIZIZ = c142v.LIZIZ()) == null) {
                    break;
                }
                dDoubleValue = dLIZIZ.doubleValue();
            } else {
                i++;
            }
        }
        dDoubleValue = 0.0d;
        if (LIZJ >= dDoubleValue) {
            return false;
        }
        return true;
    }
}
