package X;

import Y.ACListenerS546S0100000_19;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0W5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821840W5r {
    public static void LIZ(InterfaceC821830W5q interfaceC821830W5q, Context context) {
        TrackerAttributionWrapper.LIZLLL("shake_24h_popup_show", "com.ss.android.ugc.aweme.face2face.ui.Face2FaceSaveLocationDialog", "com.ss.android.ugc.aweme.face2face.ui.Face2FaceSaveLocationDialog", "createDialog", "(Lcom/ss/android/ugc/aweme/face2face/ui/Face2FaceSaveLocationDialog$ISaveLocationDialog;Landroid/content/Context;)V", ProfileManager.VERSION);
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setTitle(C356601Jx.LIZ().LJFF());
        builder.setMessage(C356601Jx.LIZ().LIZJ());
        builder.setNegativeButton(C356601Jx.LIZ().LIZ(), new ACListenerS546S0100000_19(interfaceC821830W5q, 36));
        builder.setPositiveButton(C356601Jx.LIZ().LIZIZ(), new ACListenerS546S0100000_19(interfaceC821830W5q, 35));
        builder.setCancelable(false);
        builder.create().showDmtDialog();
    }
}
