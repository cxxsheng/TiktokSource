package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.1Hud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2377041Hud extends C1GLF {
    public static InterfaceC2377061Huf LIZ(C1GLE c1gle, InterfaceC2377061Huf interfaceC2377061Huf) {
        InterfaceC2377061Huf interfaceC2377061Huf2 = (InterfaceC2377061Huf) ((HashMap) c1gle.LIZ).get(Integer.valueOf(System.identityHashCode(interfaceC2377061Huf)));
        if (interfaceC2377061Huf2 != null) {
            return interfaceC2377061Huf2;
        }
        List<InterfaceC2377071Hug> listLIZ = interfaceC2377061Huf.LIZ();
        ArrayList arrayList = new ArrayList(listLIZ.size());
        C2377031Huc c2377031Huc = new C2377031Huc(interfaceC2377061Huf.name(), arrayList);
        ((HashMap) c1gle.LIZ).put(Integer.valueOf(System.identityHashCode(interfaceC2377061Huf)), c2377031Huc);
        Iterator<InterfaceC2377071Hug> it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZIZ(c1gle, it.next()));
        }
        return c2377031Huc;
    }

    public static InterfaceC2377071Hug LIZIZ(C1GLE c1gle, InterfaceC2377071Hug interfaceC2377071Hug) {
        InterfaceC2377061Huf interfaceC2377061HufLIZ;
        InterfaceC2377071Hug interfaceC2377071Hug2 = (InterfaceC2377071Hug) ((HashMap) c1gle.LIZ).get(Integer.valueOf(System.identityHashCode(interfaceC2377071Hug)));
        if (interfaceC2377071Hug2 != null) {
            return interfaceC2377071Hug2;
        }
        List<InterfaceC2377051Hue> listLIZ = interfaceC2377071Hug.LIZ();
        ArrayList arrayList = new ArrayList(listLIZ.size());
        C2377001HuZ c2377001HuZ = new C2377001HuZ(interfaceC2377071Hug.name(), arrayList);
        ((HashMap) c1gle.LIZ).put(Integer.valueOf(System.identityHashCode(interfaceC2377071Hug)), c2377001HuZ);
        for (InterfaceC2377051Hue interfaceC2377051Hue : listLIZ) {
            Object c2377021Hub = ((HashMap) c1gle.LIZ).get(Integer.valueOf(System.identityHashCode(interfaceC2377051Hue)));
            if (c2377021Hub == null) {
                InterfaceC2377061Huf interfaceC2377061HufLIZLLL = interfaceC2377051Hue.LIZLLL();
                Pattern patternLIZIZ = interfaceC2377051Hue.LIZIZ();
                boolean zLIZJ = interfaceC2377051Hue.LIZJ();
                boolean zLIZ = interfaceC2377051Hue.LIZ();
                String strAlias = interfaceC2377051Hue.alias();
                if (interfaceC2377061HufLIZLLL != null) {
                    interfaceC2377061HufLIZ = LIZ(c1gle, interfaceC2377061HufLIZLLL);
                } else {
                    interfaceC2377061HufLIZ = null;
                }
                c2377021Hub = new C2377021Hub(patternLIZIZ, zLIZJ, zLIZ, strAlias, interfaceC2377061HufLIZ);
                ((HashMap) c1gle.LIZ).put(Integer.valueOf(System.identityHashCode(interfaceC2377051Hue)), c2377021Hub);
            }
            arrayList.add(c2377021Hub);
        }
        return c2377001HuZ;
    }
}
