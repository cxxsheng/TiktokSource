package Y;

import X.C210074172n;
import android.content.DialogInterface;
import com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorPkLaunchDialogNew;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorPersonalPkLaunchDialogV2;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkLaunchDialogV2;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkAlertDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ADListenerS438S0200000_43 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onDismiss$0(ADListenerS438S0200000_43 aDListenerS438S0200000_43, DialogInterface dialogInterface) {
        MultiAnchorPkLaunchDialogNew.showSwitchPlayModeDialog$lambda$16((MultiAnchorPkLaunchDialogNew) aDListenerS438S0200000_43.l0, (LinkAlertDialog) aDListenerS438S0200000_43.l1, dialogInterface);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$1(ADListenerS438S0200000_43 aDListenerS438S0200000_43, DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) aDListenerS438S0200000_43.l0;
        LinkRevControlWidget linkRevControlWidget = (LinkRevControlWidget) aDListenerS438S0200000_43.l1;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        linkRevControlWidget.v = null;
    }

    public static final void onDismiss$2(ADListenerS438S0200000_43 aDListenerS438S0200000_43, DialogInterface dialogInterface) {
        C210074172n c210074172n = (C210074172n) aDListenerS438S0200000_43.l0;
        if (Intrinsics.areEqual(c210074172n.e, (MultiAnchorPkLaunchDialogNew) aDListenerS438S0200000_43.l1)) {
            c210074172n.e = null;
        }
    }

    public static final void onDismiss$3(ADListenerS438S0200000_43 aDListenerS438S0200000_43, DialogInterface dialogInterface) {
        C210074172n c210074172n = (C210074172n) aDListenerS438S0200000_43.l0;
        if (Intrinsics.areEqual(c210074172n.e, (MultiAnchorPersonalPkLaunchDialogV2) aDListenerS438S0200000_43.l1)) {
            c210074172n.e = null;
        }
    }

    public static final void onDismiss$4(ADListenerS438S0200000_43 aDListenerS438S0200000_43, DialogInterface dialogInterface) {
        C210074172n c210074172n = (C210074172n) aDListenerS438S0200000_43.l0;
        if (Intrinsics.areEqual(c210074172n.e, (MultiAnchorTeamPkLaunchDialogV2) aDListenerS438S0200000_43.l1)) {
            c210074172n.e = null;
        }
    }

    public ADListenerS438S0200000_43(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
