package Y;

import X.AbstractC828670WVy;
import X.C0WVO;
import X.C0WVT;
import X.C1EWE;
import X.C20038213Lt;
import X.C809920Vj9;
import X.InterfaceC1304604wr;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.power.ui.ThemeGuideForPowerDialogFragment;
import com.ss.android.ugc.aweme.setting.theme.guide.LightThemeGuideDialogFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public class ACListenerS253S0200000_20 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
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
        }
    }

    public ACListenerS253S0200000_20(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$10(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        AbstractC828670WVy abstractC828670WVy = (AbstractC828670WVy) aCListenerS253S0200000_20.l0;
        InterfaceC1304604wr interfaceC1304604wr = (InterfaceC1304604wr) aCListenerS253S0200000_20.l1;
        abstractC828670WVy.getClass();
        interfaceC1304604wr.execute();
    }

    public static final void onClick$11(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        C0WVO c0wvo = (C0WVO) aCListenerS253S0200000_20.l0;
        C0WVT c0wvt = (C0WVT) aCListenerS253S0200000_20.l1;
        c0wvo.getClass();
        c0wvt.execute();
    }

    public static final void onClick$8(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        ((LightThemeGuideDialogFragment) aCListenerS253S0200000_20.l0).trySaveSetting(1);
        C809920Vj9.LIZ((Context) aCListenerS253S0200000_20.l1);
    }

    public static final void onClick$9(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        ((LightThemeGuideDialogFragment) aCListenerS253S0200000_20.l0).trySaveSetting(0);
        C809920Vj9.LIZ((Context) aCListenerS253S0200000_20.l1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$1(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        C0WVT c0wvt = (C0WVT) aCListenerS253S0200000_20.l0;
        if (c0wvt != null) {
            c0wvt.execute();
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS253S0200000_20.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        C1EWE.LIZIZ(4, "PermissionDialog", "jump permission page");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$12(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        C0WVT c0wvt = (C0WVT) aCListenerS253S0200000_20.l0;
        if (c0wvt != null) {
            c0wvt.execute();
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS253S0200000_20.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$13(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        C0WVT c0wvt = (C0WVT) aCListenerS253S0200000_20.l0;
        if (c0wvt != null) {
            c0wvt.cancel();
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS253S0200000_20.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$2(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        C0WVT c0wvt = (C0WVT) aCListenerS253S0200000_20.l0;
        if (c0wvt != null) {
            c0wvt.cancel();
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS253S0200000_20.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        C1EWE.LIZIZ(4, "PermissionDialog", "click cancel btn");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$3(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        C0WVT c0wvt = (C0WVT) aCListenerS253S0200000_20.l0;
        if (c0wvt != null) {
            c0wvt.execute();
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS253S0200000_20.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        C1EWE.LIZIZ(4, "AudioRecordPermissionDialog", "jump permission page");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$4(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        C0WVT c0wvt = (C0WVT) aCListenerS253S0200000_20.l0;
        if (c0wvt != null) {
            c0wvt.cancel();
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS253S0200000_20.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        C1EWE.LIZIZ(4, "AudioRecordPermissionDialog", "click cancel btn");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$5(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        C0WVT c0wvt = (C0WVT) aCListenerS253S0200000_20.l0;
        if (c0wvt != null) {
            c0wvt.execute();
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS253S0200000_20.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        C1EWE.LIZIZ(4, "CloudGamePermissionDialog", "jump permission page");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$6(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        C0WVT c0wvt = (C0WVT) aCListenerS253S0200000_20.l0;
        if (c0wvt != null) {
            c0wvt.cancel();
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS253S0200000_20.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        C1EWE.LIZIZ(4, "CloudGamePermissionDialog", "click cancel btn");
    }

    public static final void onClick$7(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        ((ThemeGuideForPowerDialogFragment) aCListenerS253S0200000_20.l0).trySaveSetting(0);
        C20038213Lt.LIZ().LIZIZ(0L, new Runnable() { // from class: X.0X4x
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Keva keva = C0X56.b;
                C0X55.LIZ();
            }
        });
        C809920Vj9.LIZ((Context) aCListenerS253S0200000_20.l1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$0(ACListenerS253S0200000_20 aCListenerS253S0200000_20, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS253S0200000_20.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        HostProxy.getHostService().getActionHandleService().handle((Activity) aCListenerS253S0200000_20.l1, new SettingKey<String>() { // from class: X.0WS1
        }.getValue());
    }
}
