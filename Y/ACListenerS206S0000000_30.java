package Y;

import X.C1450730nkK;
import X.C1456640ntr;
import X.C21063217Nz;
import X.InterfaceC1456630ntq;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACListenerS206S0000000_30 implements DialogInterface.OnClickListener {
    public final int $t;

    public static final void onClick$1(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialogInterface, int i) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                dialogInterface.dismiss();
                break;
            case 7:
                dialogInterface.dismiss();
                break;
            case 8:
                dialogInterface.dismiss();
                break;
            case 9:
                dialogInterface.dismiss();
                break;
            case 10:
                dialogInterface.dismiss();
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                dialogInterface.dismiss();
                break;
        }
    }

    public ACListenerS206S0000000_30(int i) {
        this.$t = i;
    }

    public static final void onClick$3(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialogInterface, int i) {
        int i2 = C1450730nkK.x1;
        dialogInterface.dismiss();
    }

    public static final void onClick$5(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialogInterface, int i) {
        int i2 = C1450730nkK.x1;
        dialogInterface.dismiss();
    }

    public static final void onClick$11(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void onClick$12(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void onClick$13(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void onClick$14(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void onClick$15(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void onClick$16(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void onClick$17(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void onClick$18(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void onClick$19(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void onClick$0(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        HashMap map = new HashMap();
        map.put("button_type", ProfileManager.VERSION);
        C21063217Nz.LIZ("livesdk_real_name_unfinished_remind_toast_click", map);
    }

    public static final void onClick$2(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialogInterface, int i) {
        int i2 = C1450730nkK.x1;
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            C1456640ntr.LIZ().LLFF(14, null, "closeRoom", false);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$4(ACListenerS206S0000000_30 aCListenerS206S0000000_30, DialogInterface dialogInterface, int i) {
        int i2 = C1450730nkK.x1;
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJIIIIZZ();
        dialogInterface.dismiss();
    }
}
