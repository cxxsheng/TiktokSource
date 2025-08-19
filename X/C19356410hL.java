package X;

import Y.ACListenerS110S0300000_38;
import Y.ADListenerS719S0100000_38;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.contact.experiment.ContactPermissionDenyTextExp;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10hL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19356410hL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DmtToast.makeNeutralToast(context, R.string.__res_0x7f111ea2).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Integer] */
    public static void LIZ(Context context, C1146020for mobParams, InterfaceC19356210hJ interfaceC19356210hJ) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (C0HAM.LIZLLL()) {
            C19356610hN c19356610hN = (C19356610hN) ContactPermissionDenyTextExp.LIZ.getValue();
            if (c19356610hN == null) {
                c19356610hN = ContactPermissionDenyTextExp.LIZIZ;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f111ea4);
            }
            int iIntValue = ((Number) callScope.getCallResult().value).intValue();
            C1124250fFk.LIZ("contact_retry_notify_show", mobParams);
            AlertDialog.Builder message = new AlertDialog.Builder(context, R.style.Theme_AppCompat_Light_Dialog_Alert).setTitle(R.string.__res_0x7f111ea6).setMessage(iIntValue);
            if (c19356610hN == null || (string = c19356610hN.LIZ()) == null) {
                string = context.getString(R.string.__res_0x7f111ec3);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            AlertDialog.Builder negativeButton = message.setNegativeButton(string, new DialogInterface.OnClickListener() { // from class: X.10hM
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            if (c19356610hN == null || (string2 = c19356610hN.LIZIZ()) == null) {
                string2 = context.getString(R.string.__res_0x7f111ea3);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            AlertDialog alertDialogCreate = negativeButton.setPositiveButton(string2, new ACListenerS110S0300000_38(context, mobParams, interfaceC19356210hJ, 0)).create();
            if (alertDialogCreate != null) {
                if (interfaceC19356210hJ != null) {
                    interfaceC19356210hJ.onShow();
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(alertDialogCreate, new ADListenerS719S0100000_38(interfaceC19356210hJ, 1));
                C0X1W.LIZJ(alertDialogCreate);
                return;
            }
            LIZIZ(context);
            return;
        }
        LIZIZ(context);
    }
}
