package X;

import Y.ACListenerS247S0200000_12;
import Y.ACListenerS256S0200000_29;
import Y.ACListenerS554S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DSH, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DSH {
    public static InterfaceC428000Gjb LIZ;

    @JvmStatic
    public static final void LIZ(Context context, Function0<Unit> onCancel, Function0<Unit> onConfirm) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        if (LIZ == null) {
            C1DRD c1drd = new C1DRD();
            if (C682710QjS.LIZ) {
                string = context.getApplicationContext().getString(R.string.__res_0x7f1166b2);
            } else {
                string = context.getApplicationContext().getString(R.string.__res_0x7f110660);
            }
            c1drd.LIZ.LIZ = string;
            c1drd.LIZ(context.getApplicationContext().getString(R.string.__res_0x7f110cca), new ACListenerS554S0100000_30(onCancel, 83));
            c1drd.LIZIZ(context.getApplicationContext().getString(R.string.__res_0x7f111e64), new ACListenerS247S0200000_12(context, onConfirm, 8));
            c1drd.LIZ.LJIJJ = new DialogInterface.OnDismissListener() { // from class: X.1DSI
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    C1DSH.LIZ = null;
                }
            };
            LIZ = CreativeStyleDialogFactory.LIZ(context, 1601, c1drd);
        }
        InterfaceC428000Gjb interfaceC428000Gjb = LIZ;
        if (interfaceC428000Gjb != null && (context instanceof Activity) && !((Activity) context).isFinishing() && !interfaceC428000Gjb.isShowing()) {
            try {
                interfaceC428000Gjb.show();
                C702360Ra3.LIZ(interfaceC428000Gjb.LIZIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.rec32", "schpegudi", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C1339120kqJ.LIZIZ, e.toString());
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(Context context, Function0<Unit> onCancel, Function0<Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        if (LIZ == null) {
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = context.getApplicationContext().getString(R.string.__res_0x7f1166b1);
            c1drd.LIZ(context.getApplicationContext().getString(R.string.__res_0x7f110cca), new ACListenerS554S0100000_30(onCancel, 84));
            c1drd.LIZIZ(context.getApplicationContext().getString(R.string.__res_0x7f111e64), new ACListenerS256S0200000_29((Object) context, (Context) onConfirm, (Function0<Unit>) 1));
            c1drd.LIZ.LJIJJ = new DialogInterface.OnDismissListener() { // from class: X.1DSJ
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    C1DSH.LIZ = null;
                }
            };
            LIZ = CreativeStyleDialogFactory.LIZ(context, 1601, c1drd);
        }
        InterfaceC428000Gjb interfaceC428000Gjb = LIZ;
        if (interfaceC428000Gjb != null && (context instanceof Activity) && !((Activity) context).isFinishing() && !interfaceC428000Gjb.isShowing()) {
            try {
                interfaceC428000Gjb.show();
                C702360Ra3.LIZ(interfaceC428000Gjb.LIZIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.rec32", "schpeimmic2", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C1339120kqJ.LIZIZ, e.toString());
            }
        }
    }

    @JvmStatic
    public static final void LJ(Context context, Function0<Unit> onCancel, Function0<Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        if (LIZ == null) {
            C1DRD c1drd = new C1DRD();
            String string = context.getApplicationContext().getString(R.string.__res_0x7f1166b9);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getApplicationContext().getString(R.string.__res_0x7f110cca);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = context.getApplicationContext().getString(R.string.__res_0x7f111e64);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            c1drd.LIZ.LIZ = string;
            c1drd.LIZ(string2, new ACListenerS554S0100000_30(onCancel, 85));
            c1drd.LIZIZ(string3, new ACListenerS256S0200000_29((Object) context, (Context) onConfirm, (Function0<Unit>) 2));
            c1drd.LIZ.LJIJJ = new DialogInterface.OnDismissListener() { // from class: X.1DSK
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    C1DSH.LIZ = null;
                }
            };
            LIZ = CreativeStyleDialogFactory.LIZ(context, 1601, c1drd);
        }
        InterfaceC428000Gjb interfaceC428000Gjb = LIZ;
        if (interfaceC428000Gjb != null && (context instanceof Activity) && !((Activity) context).isFinishing() && !interfaceC428000Gjb.isShowing()) {
            try {
                interfaceC428000Gjb.show();
                C702360Ra3.LIZ(interfaceC428000Gjb.LIZIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.rec32", "schpemic2", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C1339120kqJ.LIZIZ, e.toString());
            }
        }
    }
}
