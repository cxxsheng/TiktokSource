package Y;

import X.C1443440nYZ;
import X.C1463530o4y;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.jsb.UpdateReplaySettingMethod;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACListenerS7S0310000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS7S0310000_30 aCListenerS7S0310000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (C1443440nYZ.LIZ.getValue().booleanValue()) {
            ((UpdateReplaySettingMethod) aCListenerS7S0310000_30.l0).LJIIIZ((FragmentActivity) aCListenerS7S0310000_30.l1, (Room) aCListenerS7S0310000_30.l2, false, aCListenerS7S0310000_30.z3);
            dialog.dismiss();
        } else {
            ((UpdateReplaySettingMethod) aCListenerS7S0310000_30.l0).LJIIIIZZ((FragmentActivity) aCListenerS7S0310000_30.l1, (Room) aCListenerS7S0310000_30.l2, false, aCListenerS7S0310000_30.z3);
            dialog.dismiss();
        }
    }

    public static final void onClick$1(ACListenerS7S0310000_30 aCListenerS7S0310000_30, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game exit by error: ");
        sb.append((Throwable) aCListenerS7S0310000_30.l0);
        sb.append(' ');
        sb.append((C1463530o4y) aCListenerS7S0310000_30.l1);
        ALogger.i("AAM.InteractGameService", StringBuilderCache.release(sb));
        if (aCListenerS7S0310000_30.z3) {
            ((DataCenter) aCListenerS7S0310000_30.l2).lambda$put$1("cmd_broadcast_game_finish", 1000);
            ((DataCenter) aCListenerS7S0310000_30.l2).lambda$put$1("cmd_interact_game_exception_exit", (C1463530o4y) aCListenerS7S0310000_30.l1);
        }
        dialogInterface.dismiss();
    }

    public ACListenerS7S0310000_30(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.z3 = z;
    }
}
