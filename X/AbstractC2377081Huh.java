package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1Huh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2377081Huh {
    static {
        new C2377041Hud();
    }

    public static InterfaceC2377061Huf LIZJ(InterfaceC2377071Hug interfaceC2377071Hug) {
        for (InterfaceC2377051Hue interfaceC2377051Hue : interfaceC2377071Hug.LIZ()) {
            if (interfaceC2377051Hue.LIZLLL() != null) {
                return interfaceC2377051Hue.LIZLLL();
            }
        }
        return null;
    }

    public static InterfaceC2377071Hug LIZLLL(InterfaceC2377061Huf interfaceC2377061Huf, String str) {
        return LJ(interfaceC2377061Huf, str.split("/"), 0);
    }

    public static InterfaceC2377061Huf LJII(C2377101Huj c2377101Huj, String str) {
        InterfaceC2377061Huf interfaceC2377061HufLIZIZ = c2377101Huj.LIZIZ(str);
        if (interfaceC2377061HufLIZIZ != null) {
            return interfaceC2377061HufLIZIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected state, requested language is not found: ");
        sb.append(str);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static void LJFF(InterfaceC2377061Huf interfaceC2377061Huf, String str, InterfaceC2377071Hug... interfaceC2377071HugArr) {
        if (interfaceC2377071HugArr.length != 0) {
            LJI(interfaceC2377061Huf, str.split("/"), 0, interfaceC2377071HugArr);
        }
    }

    public static InterfaceC2377071Hug LJ(InterfaceC2377061Huf interfaceC2377061Huf, String[] strArr, int i) {
        boolean z;
        String str = strArr[i];
        if (i == strArr.length - 1) {
            z = true;
        } else {
            z = false;
        }
        for (InterfaceC2377071Hug interfaceC2377071Hug : interfaceC2377061Huf.LIZ()) {
            if (str.equals(interfaceC2377071Hug.name())) {
                if (z) {
                    return interfaceC2377071Hug;
                }
                InterfaceC2377061Huf interfaceC2377061HufLIZJ = LIZJ(interfaceC2377071Hug);
                if (interfaceC2377061HufLIZJ != null) {
                    return LJ(interfaceC2377061HufLIZJ, strArr, i + 1);
                }
                return null;
            }
        }
        return null;
    }

    public static C2377031Huc LIZIZ(InterfaceC2377061Huf interfaceC2377061Huf, String str, InterfaceC2377071Hug... interfaceC2377071HugArr) {
        int length = interfaceC2377071HugArr.length;
        if (length == 0) {
            return new C2377031Huc(str, C2377041Hud.LIZ(new C1GLE(), interfaceC2377061Huf).LIZ());
        }
        HashMap map = new HashMap(length);
        for (InterfaceC2377071Hug interfaceC2377071Hug : interfaceC2377071HugArr) {
            map.put(interfaceC2377071Hug.name(), interfaceC2377071Hug);
        }
        List<InterfaceC2377071Hug> listLIZ = interfaceC2377061Huf.LIZ();
        ArrayList arrayList = new ArrayList(listLIZ.size());
        for (InterfaceC2377071Hug interfaceC2377071Hug2 : listLIZ) {
            Object obj = map.get(interfaceC2377071Hug2.name());
            if (obj != null) {
                arrayList.add(obj);
            } else {
                arrayList.add(C2377041Hud.LIZIZ(new C1GLE(), interfaceC2377071Hug2));
            }
        }
        return new C2377031Huc(str, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
    public static C2377031Huc LIZ(InterfaceC2377061Huf interfaceC2377061Huf, String str, InterfaceC2377091Hui interfaceC2377091Hui, InterfaceC2377071Hug... interfaceC2377071HugArr) {
        ?? map;
        int length = interfaceC2377071HugArr.length;
        if (length == 0) {
            map = Collections.emptyMap();
        } else {
            map = new HashMap(length);
            for (InterfaceC2377071Hug interfaceC2377071Hug : interfaceC2377071HugArr) {
                map.put(interfaceC2377071Hug.name(), interfaceC2377071Hug);
            }
        }
        List<InterfaceC2377071Hug> listLIZ = interfaceC2377061Huf.LIZ();
        ArrayList arrayList = new ArrayList(listLIZ.size());
        for (InterfaceC2377071Hug interfaceC2377071Hug2 : listLIZ) {
            if (interfaceC2377091Hui.LIZ(interfaceC2377071Hug2)) {
                Object obj = map.get(interfaceC2377071Hug2.name());
                if (obj != null) {
                    arrayList.add(obj);
                } else {
                    arrayList.add(C2377041Hud.LIZIZ(new C1GLE(), interfaceC2377071Hug2));
                }
            }
        }
        return new C2377031Huc(str, arrayList);
    }

    public static void LJI(InterfaceC2377061Huf interfaceC2377061Huf, String[] strArr, int i, InterfaceC2377071Hug[] interfaceC2377071HugArr) {
        boolean z;
        String str = strArr[i];
        if (i == strArr.length - 1) {
            z = true;
        } else {
            z = false;
        }
        List<InterfaceC2377071Hug> listLIZ = interfaceC2377061Huf.LIZ();
        int size = listLIZ.size();
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC2377071Hug interfaceC2377071Hug = listLIZ.get(i2);
            if (str.equals(interfaceC2377071Hug.name())) {
                if (z) {
                    int length = interfaceC2377071HugArr.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        listLIZ.add(i2 + i3, interfaceC2377071HugArr[i3]);
                    }
                    return;
                }
                InterfaceC2377061Huf interfaceC2377061HufLIZJ = LIZJ(interfaceC2377071Hug);
                if (interfaceC2377061HufLIZJ != null) {
                    LJI(interfaceC2377061HufLIZJ, strArr, i + 1, interfaceC2377071HugArr);
                    return;
                }
                return;
            }
        }
    }
}
