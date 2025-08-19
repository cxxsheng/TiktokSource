package X;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366531Hdg {
    public static PointF LIZ(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static int LIZJ(float f, float f2) {
        boolean z;
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        if ((i ^ i2) >= 0) {
            z = true;
        } else {
            z = false;
        }
        int i4 = i % i2;
        if (!z && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static float LIZIZ(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static void LIZLLL(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2, InterfaceC2366311HdK interfaceC2366311HdK) {
        if (c2366641Hdr.LIZ(interfaceC2366311HdK.getName(), i)) {
            String name = interfaceC2366311HdK.getName();
            c2366641Hdr2.getClass();
            C2366641Hdr c2366641Hdr3 = new C2366641Hdr(c2366641Hdr2);
            c2366641Hdr3.LIZ.add(name);
            C2366641Hdr c2366641Hdr4 = new C2366641Hdr(c2366641Hdr3);
            c2366641Hdr4.LIZIZ = interfaceC2366311HdK;
            ((ArrayList) list).add(c2366641Hdr4);
        }
    }
}
