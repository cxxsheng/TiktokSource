package Y;

import X.C1481430oXq;
import X.C15976067f;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.functions.Action;

/* loaded from: classes34.dex */
public class AActionS50S0201000_3 implements Action {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$1(AActionS50S0201000_3 aActionS50S0201000_3) {
        ((IMessageManager) aActionS50S0201000_3.l0).removeMessageListener(aActionS50S0201000_3.i2, (OnMessageListener) aActionS50S0201000_3.l1);
    }

    public static final void run$0(AActionS50S0201000_3 aActionS50S0201000_3) {
        if (13 == aActionS50S0201000_3.i2) {
            ((C15976067f) aActionS50S0201000_3.l0).getClass();
            C15976067f.Jg("livesdk_anchor_elderly_midnight2_popup_status", null);
        }
        RoomCenterDialog roomCenterDialog = ((C15976067f) aActionS50S0201000_3.l0).c;
        if (roomCenterDialog != null) {
            roomCenterDialog.dismiss();
        }
        C15976067f c15976067f = (C15976067f) aActionS50S0201000_3.l0;
        C1481430oXq c1481430oXq = (C1481430oXq) aActionS50S0201000_3.l1;
        c15976067f.getClass();
        C15976067f.Kg(c1481430oXq);
    }

    public AActionS50S0201000_3(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
