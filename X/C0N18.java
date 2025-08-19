package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N18, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N18 implements C0N19 {
    public static final C0N18 LIZ = new C0N18();
    public static final Object LIZIZ = new Object();
    public static final C0NB9 LIZJ = C0NB9.LIZIZ;
    public static final List<String> LIZLLL = new ArrayList();
    public static final SoftReference<Map<String, List<C593850NAu>>> LJ = new SoftReference<>(new LinkedHashMap());
    public static final Map<String, CopyOnWriteArraySet<Integer>> LJFF = new LinkedHashMap();

    public static void LIZIZ() {
        synchronized (LIZIZ) {
            ((ArrayList) LIZLLL).add("xtab_homepage");
            LJ.clear();
        }
    }

    public static void LIZJ() {
        synchronized (LIZIZ) {
            LJ.clear();
            ((ArrayList) LIZLLL).clear();
            ((LinkedHashMap) LJFF).clear();
        }
    }

    public static String LIZ(String str, String str2, String str3, String str4) {
        if (str4 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('-');
            sb.append(str2);
            sb.append('-');
            sb.append(str3);
            sb.append('-');
            sb.append(str4);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append('-');
        sb2.append(str2);
        sb2.append('-');
        sb2.append(str3);
        return StringBuilderCache.release(sb2);
    }

    public static void LIZLLL(String sceneId, String pageName, int i, String str, C593850NAu cache) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(cache, "cache");
        synchronized (LIZIZ) {
            if (((ArrayList) LIZLLL).contains(pageName)) {
                return;
            }
            Map<String, CopyOnWriteArraySet<Integer>> map = LJFF;
            if (map.containsKey(pageName)) {
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((LinkedHashMap) map).get(pageName);
                if (copyOnWriteArraySet != null) {
                    copyOnWriteArraySet.add(Integer.valueOf(i));
                }
            } else {
                CopyOnWriteArraySet<Integer> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
                copyOnWriteArraySet2.add(Integer.valueOf(i));
                map.put(pageName, copyOnWriteArraySet2);
            }
            C0N18 c0n18 = LIZ;
            String str2 = cache.LJIIJJI;
            c0n18.getClass();
            String strLIZ = LIZ(sceneId, pageName, str2, str);
            Map<String, List<C593850NAu>> map2 = LJ.get();
            if (map2 == null) {
                return;
            }
            List<C593850NAu> arrayList = map2.get(strLIZ);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(cache);
            map2.put(strLIZ, arrayList);
        }
    }
}
