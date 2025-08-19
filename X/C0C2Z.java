package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0C2Z, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C2Z {
    public static final /* synthetic */ C0C2Z LIZ = new C0C2Z();

    @JvmStatic
    public static InterfaceC311380C2j LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("quick_interact_service");
        if (!(c1627510sLSLJFF instanceof C0C2Y)) {
            c1627510sLSLJFF = null;
        }
        C0C2Y c0c2y = (C0C2Y) c1627510sLSLJFF;
        if (c0c2y == null || (interfaceC1702506eq = (InterfaceC1702506eq) c0c2y.b.LIZ(c0c2y, C0C2Y.c[0])) == null) {
            return null;
        }
        return (InterfaceC311380C2j) interfaceC1702506eq.getValue();
    }

    @JvmStatic
    public static boolean LIZIZ() {
        boolean zAreEqual;
        InterfaceC1591810rPs interfaceC1591810rPsLJIILJJIL = C309360Bxj.LJIILJJIL(0L, null);
        if (interfaceC1591810rPsLJIILJJIL != null) {
            zAreEqual = Intrinsics.areEqual(interfaceC1591810rPsLJIILJJIL.isAnchor(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            return ((Boolean) C0Q6W.W.getValue(null, C0Q6W.LIZ[280])).booleanValue();
        }
        ReadOnlyProperty readOnlyProperty = C0Q6W.W;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[280])).booleanValue() || !((Boolean) C0Q6W.o2.getValue(null, kPropertyArr[402])).booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LIZJ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String idString;
        IBaseUser user;
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI()) && LIZIZ()) {
            return true;
        }
        return false;
    }
}
