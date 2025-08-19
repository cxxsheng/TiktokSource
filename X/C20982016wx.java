package X;

import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20982016wx {
    public static final InterfaceC20941316qO LIZ() {
        C20902216k5 c20902216k5LJJIIZ = C20901916k2.LJJIIZ();
        if (c20902216k5LJJIIZ != null) {
            return c20902216k5LJJIIZ.LIZ();
        }
        return null;
    }

    public static final boolean LIZIZ() {
        if (!LIZJ() && !LIZLLL()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ() {
        C20902216k5 c20902216k5LJJIIZ = C20901916k2.LJJIIZ();
        if (c20902216k5LJJIIZ != null) {
            return c20902216k5LJJIIZ.LJ();
        }
        return false;
    }

    public static final boolean LIZLLL() {
        C20902216k5 c20902216k5LJJIIZ = C20901916k2.LJJIIZ();
        if (c20902216k5LJJIIZ != null) {
            return c20902216k5LJJIIZ.LJFF();
        }
        return false;
    }

    public static boolean LJ() {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20907116ks interfaceC20907116ksQ0;
        String strLIZJ = C20986716xi.LIZJ();
        C20902216k5 c20902216k5LJJIIZ = C20901916k2.LJJIIZ();
        if (c20902216k5LJJIIZ == null || (interfaceC20901816k1 = c20902216k5LJJIIZ.LIZIZ) == null || (interfaceC20907116ksQ0 = interfaceC20901816k1.q0()) == null) {
            return false;
        }
        return interfaceC20907116ksQ0.LLILLJJLI(strLIZJ);
    }

    public static final C21031317Bs LJFF(C21031317Bs c21031317Bs) {
        int iLJIIJ;
        if (!C21000816zz.LIZ.LIZIZ()) {
            InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
            ClientABTestKey<Boolean> LIVE_REV_LINK_MULTI_ENTER_OPT = InterfaceC1456830nuA.LIZJ;
            Intrinsics.checkNotNullExpressionValue(LIVE_REV_LINK_MULTI_ENTER_OPT, "LIVE_REV_LINK_MULTI_ENTER_OPT");
            if (!((Boolean) interfaceC20992016yZ.getClientABValue(LIVE_REV_LINK_MULTI_ENTER_OPT)).booleanValue()) {
                return c21031317Bs;
            }
        }
        if (C21034117Cu.LIZIZ()) {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(16);
        } else {
            iLJIIJ = 0;
        }
        return new C21031317Bs(true, iLJIIJ);
    }
}
