package X;

import android.app.AlertDialog;
import android.content.Context;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DSb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260261DSb implements InterfaceC1388040m7D {
    @Override // X.InterfaceC1388040m7D
    public final InterfaceC428000Gjb LIZ(Context context, C1DRD dialogBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        AlertDialog.Builder message = builder.setTitle(dialogBuilder.LIZ.LIZIZ).setMessage(dialogBuilder.LIZ.LIZ);
        C2260271DSc c2260271DSc = dialogBuilder.LIZ;
        AlertDialog.Builder positiveButton = message.setPositiveButton(c2260271DSc.LIZLLL, c2260271DSc.LJ);
        C2260271DSc c2260271DSc2 = dialogBuilder.LIZ;
        positiveButton.setNegativeButton(c2260271DSc2.LJI, c2260271DSc2.LJII);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(dialogBuilder.LIZ.LJIILL);
        alertDialogCreate.setCanceledOnTouchOutside(dialogBuilder.LIZ.LJIILLIIL);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(alertDialogCreate, dialogBuilder.LIZ.LJIJJLI);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(alertDialogCreate, dialogBuilder.LIZ.LJIJJ);
        return new C687670QrS(dialogBuilder, alertDialogCreate, context);
    }
}
