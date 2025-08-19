package X;

import Y.ADListenerS723S0100000_43;
import Y.AObjectS123S0000000_30;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.RechargeDialogFragmentV2;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17jD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21151617jD {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.17jE] */
    public static DialogFragment LIZ(Context context, C21155217jn entranceParams, final InterfaceC21151817jF interfaceC21151817jF) {
        DialogFragment dialogFragmentJ60;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
            RxUtilKt.LJIIJJI(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).i1(context, new AObjectS123S0000000_30(6)), "RechargeDialogFactoryImpl", AFLambdaS402S0000000_43.get$arr$(17));
            return null;
        }
        InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
        Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
        C17MJ c17mjLJJI = ((InterfaceC21154117jc) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(InterfaceC21154117jc.class))).LJJI(context, entranceParams, new InterfaceC21151917jG(interfaceC21151817jF) { // from class: X.17jE
            public final InterfaceC21151817jF LIZ;

            @Override // X.InterfaceC21151917jG
            public final void LIZ() {
                InterfaceC21151817jF interfaceC21151817jF2 = this.LIZ;
                if (interfaceC21151817jF2 != null) {
                    interfaceC21151817jF2.LIZ();
                }
            }

            {
                this.LIZ = interfaceC21151817jF;
            }

            @Override // X.InterfaceC21151917jG
            public final void LIZIZ(int i, int i2, long j) {
                InterfaceC21151817jF interfaceC21151817jF2 = this.LIZ;
                if (interfaceC21151817jF2 != null) {
                    interfaceC21151817jF2.LIZIZ(i, i2, j);
                }
            }
        });
        if (c17mjLJJI != null && (dialogFragmentJ60 = c17mjLJJI.j60()) != null) {
            return dialogFragmentJ60;
        }
        C21143417ht c21143417ht = new C21143417ht();
        c21143417ht.LIZLLL.put("panel_type", "native");
        RechargeDialogFragmentV2.Companion.getClass();
        RechargeDialogFragmentV2 rechargeDialogFragmentV2 = new RechargeDialogFragmentV2();
        rechargeDialogFragmentV2.mContext = context;
        rechargeDialogFragmentV2.mRechargeListener = interfaceC21151817jF;
        rechargeDialogFragmentV2.entranceParams = entranceParams;
        rechargeDialogFragmentV2.session = c21143417ht;
        rechargeDialogFragmentV2.setOnDismissListener(new ADListenerS723S0100000_43(interfaceC21151817jF, 10));
        c21143417ht.LIZJ(C21143817hx.LIZ);
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (fragmentActivity.getSupportFragmentManager().findFragmentByTag("RechargeDialogFragment") != null) {
            return null;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        rechargeDialogFragmentV2.show(supportFragmentManager, "RechargeDialogFragment");
        return rechargeDialogFragmentV2;
    }
}
