package X;

import com.lynx.tasm.LynxView;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.0zdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907750zdS {
    public static final Map<LynxView, C2338071GXi> LIZ = new WeakHashMap();

    public static void LIZ(LynxView lynxView, C1907740zdR c1907740zdR) {
        C2338071GXi c2338071GXi = (C2338071GXi) ((WeakHashMap) LIZ).get(lynxView);
        if (c2338071GXi != null) {
            if (c2338071GXi.LJFF == null) {
                c2338071GXi.LJFF = new ArrayList();
            }
            ((ArrayList) c2338071GXi.LJFF).add(c1907740zdR);
        }
    }
}
