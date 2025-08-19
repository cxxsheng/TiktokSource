package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C685320Qnf {
    public static final C685380Qnl LIZ = new C685380Qnl();
    public static InterfaceC687550QrG LIZIZ;
    public static InterfaceC692890Qzs LIZJ;
    public static FragmentActivity LIZLLL;
    public static boolean LJ;

    public static C0RDB LIZ(ObjectContainer objectContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        InterfaceC687550QrG interfaceC687550QrG = null;
        Object objLJII = objectContainer.LJII(null, InterfaceC687550QrG.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        LIZIZ = (InterfaceC687550QrG) objLJII;
        Object objLJII2 = objectContainer.LJII(null, InterfaceC692890Qzs.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
        LIZJ = (InterfaceC692890Qzs) objLJII2;
        Object objLJII3 = objectContainer.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "get(...)");
        FragmentActivity fragmentActivity = (FragmentActivity) objLJII3;
        LIZLLL = fragmentActivity;
        boolean zLIZ = C677630QbG.LIZ(8, fragmentActivity);
        LJ = zLIZ;
        C685260QnZ c685260QnZ = new C685260QnZ(objectContainer, zLIZ);
        C685380Qnl c685380Qnl = LIZ;
        boolean z = true;
        if (((C0R1H) objectContainer.LJII(null, InterfaceC687550QrG.class)).getCameraFacing() != 1) {
            z = false;
        }
        c685380Qnl.LIZ = z;
        C685350Qni c685350Qni = new C685350Qni();
        c685350Qni.LIZ((C685330Qng) c685260QnZ.LIZLLL.getValue(), AFLambdaS314S0000000_16.get$arr$(754));
        c685350Qni.LIZ((C685330Qng) c685260QnZ.LJIIL.getValue(), AFLambdaS314S0000000_16.get$arr$(172));
        InterfaceC687550QrG interfaceC687550QrG2 = LIZIZ;
        if (interfaceC687550QrG2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraApiComponent");
            interfaceC687550QrG2 = null;
        }
        if (interfaceC687550QrG2.Rc()) {
            InterfaceC687550QrG interfaceC687550QrG3 = LIZIZ;
            if (interfaceC687550QrG3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraApiComponent");
            } else {
                interfaceC687550QrG = interfaceC687550QrG3;
            }
            interfaceC687550QrG.Xi1(5);
        }
        return new C0RDB(parentScene, objectContainer, c685350Qni.LIZ, (C685330Qng) c685260QnZ.LJIIJJI.getValue(), new ALambdaS290S0300000_16(parentScene, objectContainer, c685260QnZ, 11));
    }
}
