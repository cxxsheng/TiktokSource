package X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j3C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270230j3C {
    public static List<String> LIZ;
    public static Random LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;
    public static final Map<String, InterfaceC1288720jX1> LJ = new HashMap();
    public static final ConcurrentHashMap<String, String> LJFF = new ConcurrentHashMap<>();

    public static InterfaceC1288720jX1 LIZ() {
        if (!TextUtils.isEmpty(LIZJ)) {
            return (InterfaceC1288720jX1) ((HashMap) LJ).get(LIZJ);
        }
        return new InterfaceC1288720jX1() { // from class: X.0j3D
            @Override // X.InterfaceC1288720jX1
            public final String LIZ(String str) {
                return "";
            }

            @Override // X.InterfaceC1288720jX1
            public final void start(String str) {
            }

            @Override // X.InterfaceC1288720jX1
            public final void stop(String str) {
            }
        };
    }

    public static void LIZIZ(C1288630jWs c1288630jWs) {
        ConcurrentHashMap<String, String> concurrentHashMap = LJFF;
        if (concurrentHashMap != null && concurrentHashMap.size() != 0) {
            Iterator<String> it = concurrentHashMap.keySet().iterator();
            while (it.hasNext()) {
                String value = LJFF.get(it.next());
                Intrinsics.checkNotNullParameter(value, "value");
                c1288630jWs.LJIIIZ.put("frame_metrics", value);
            }
            LJFF.clear();
        }
    }
}
