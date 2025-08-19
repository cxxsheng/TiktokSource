package Y;

import X.C07MI;
import X.C1053070dOw;
import X.C1063180dfF;
import X.C1063190dfG;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20861016dR;
import X.InterfaceC559030LpS;
import android.content.DialogInterface;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class ADListenerS431S0200000_24 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final void onDismiss$1(ADListenerS431S0200000_24 aDListenerS431S0200000_24, DialogInterface dialogInterface) {
        ((Ref.ObjectRef) aDListenerS431S0200000_24.l0).element = null;
        ((Ref.ObjectRef) aDListenerS431S0200000_24.l1).element = null;
    }

    public static final void onDismiss$2(ADListenerS431S0200000_24 aDListenerS431S0200000_24, DialogInterface dialogInterface) {
        ((Ref.ObjectRef) aDListenerS431S0200000_24.l0).element = null;
        ((Ref.ObjectRef) aDListenerS431S0200000_24.l1).element = null;
    }

    public static final void onDismiss$3(ADListenerS431S0200000_24 aDListenerS431S0200000_24, DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) aDListenerS431S0200000_24.l0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        DialogInterface.OnDismissListener onDismissListener2 = ((C07MI) aDListenerS431S0200000_24.l1).LIZLLL;
        if (onDismissListener2 != null) {
            onDismissListener2.onDismiss(dialogInterface);
        }
    }

    public static final void onDismiss$0(ADListenerS431S0200000_24 aDListenerS431S0200000_24, DialogInterface dialogInterface) {
        String str;
        if (((Ref.BooleanRef) aDListenerS431S0200000_24.l0).element) {
            str = "click_agree";
        } else {
            str = "click_cancel";
        }
        C1063180dfF.LIZ("mention_to_group_check", ((C1063190dfG) aDListenerS431S0200000_24.l1).LIZIZ, str, "create_group_to_share");
        C1053070dOw.LIZIZ("zyh comment Mention2GroupModule openCreateGroupDialog dismiss").LIZLLL();
    }

    public static final void onDismiss$4(ADListenerS431S0200000_24 aDListenerS431S0200000_24, DialogInterface dialogInterface) {
        String str;
        String str2;
        AtomicBoolean atomicBoolean = (AtomicBoolean) aDListenerS431S0200000_24.l0;
        Map map = (Map) aDListenerS431S0200000_24.l1;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (atomicBoolean.get()) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("event_type", str);
        c1849320y7D.LJJIFFI("delete_type", "message");
        if (map != null) {
            String str3 = C20861016dR.LIZ;
            if (map.containsKey(str3) && (str2 = (String) map.get(str3)) != null && !str2.isEmpty()) {
                c1849320y7D.LJJIFFI("moment_enter_from", (String) map.get(str3));
            }
        }
        C1866710yZG.LJFF("delete_message_confirm", c1849320y7D.builder());
    }

    public ADListenerS431S0200000_24(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
