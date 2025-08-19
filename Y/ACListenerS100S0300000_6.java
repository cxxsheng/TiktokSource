package Y;

import X.C0BVM;
import X.C289910BHu;
import X.C304730BqG;
import X.C304780BqL;
import android.content.DialogInterface;
import com.bytedance.android.live.broadcast.dialog.PrivilegeSettingDialog;
import com.bytedance.android.live.broadcast.model.SwitchStatus;
import com.bytedance.android.live.broadcast.model.SwitchType;
import com.bytedance.android.live.broadcast.panel.SwitchCameraViewDialog;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public class ACListenerS100S0300000_6 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
        }
    }

    public static final void onClick$3(ACListenerS100S0300000_6 aCListenerS100S0300000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS100S0300000_6.l0;
        AtomicReference atomicReference = (AtomicReference) aCListenerS100S0300000_6.l1;
        HashMap<String, String> map = (HashMap) aCListenerS100S0300000_6.l2;
        c304780BqL.getClass();
        atomicReference.set("cancel");
        c304780BqL.c.pp(map);
        dialogInterface.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$1(ACListenerS100S0300000_6 aCListenerS100S0300000_6, DialogInterface dialogInterface, int i) {
        String string;
        Long l;
        SwitchCameraViewDialog switchCameraViewDialog = (SwitchCameraViewDialog) aCListenerS100S0300000_6.l0;
        String str = (String) ((Ref.ObjectRef) aCListenerS100S0300000_6.l1).element;
        C0BVM c0bvm = (C0BVM) ((Ref.ObjectRef) aCListenerS100S0300000_6.l2).element;
        if (c0bvm != null && (l = c0bvm.LIZLLL) != null) {
            string = l.toString();
        } else {
            string = null;
        }
        switchCameraViewDialog.mobDisconnectPopClick("cancel", str, string);
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS100S0300000_6 aCListenerS100S0300000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        PluginProperty<Long> pluginProperty = LivePluginProperties.LJIILL;
        int iLIZLLL = ((PrivilegeSettingDialog) aCListenerS100S0300000_6.l0).getRevenueSwitchConfig().LIZLLL();
        Calendar calendar = Calendar.getInstance();
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
        calendar.add(5, iLIZLLL);
        Long lValueOf = Long.valueOf(calendar.getTimeInMillis());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        ((PrivilegeSettingDialog) aCListenerS100S0300000_6.l0).logRevenueSettingModuleEventClick("confirm_popup", (SwitchType) aCListenerS100S0300000_6.l1, (SwitchStatus) aCListenerS100S0300000_6.l2, "i_know");
    }

    public static final void onClick$2(ACListenerS100S0300000_6 aCListenerS100S0300000_6, DialogInterface dialogInterface, int i) {
        C304780BqL c304780BqL = (C304780BqL) aCListenerS100S0300000_6.l0;
        AtomicReference atomicReference = (AtomicReference) aCListenerS100S0300000_6.l1;
        HashMap<String, String> map = (HashMap) aCListenerS100S0300000_6.l2;
        DataCenter dataCenter = c304780BqL.b;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_voice_chat_room_close_page", "close");
        }
        atomicReference.set("confirm");
        try {
            if (C304730BqG.LIZ.getValue().LIZIZ()) {
                RoomContext roomContextXo1 = RoomContext.xo1(c304780BqL.b);
                Objects.requireNonNull(roomContextXo1);
                if (roomContextXo1.Fn1().getValue().booleanValue()) {
                    dialogInterface.dismiss();
                    return;
                }
            }
            NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_NORMAL_CLOSE_ROOM_DIALOG_CONFIRM, "LiveBroadcastFragment");
            c304780BqL.c.I8(map);
            dialogInterface.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.end1", "lam26fetend1blostr17", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS100S0300000_6(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
