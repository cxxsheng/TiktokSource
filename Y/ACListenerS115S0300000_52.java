package Y;

import X.C1IE6;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.schema.OfficialChannelRoomActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* loaded from: classes49.dex */
public class ACListenerS115S0300000_52 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void onClick$0(ACListenerS115S0300000_52 aCListenerS115S0300000_52, DialogInterface dialogInterface, int i) {
        ((OfficialChannelRoomActionHandler) aCListenerS115S0300000_52.l0).lambda$handleEnterRoom$4((Room) aCListenerS115S0300000_52.l1, (C1IE6) aCListenerS115S0300000_52.l2, dialogInterface, i);
    }

    public static final void onClick$1(ACListenerS115S0300000_52 aCListenerS115S0300000_52, DialogInterface dialogInterface, int i) {
        ((OfficialChannelRoomActionHandler) aCListenerS115S0300000_52.l0).lambda$handleEnterRoom$6((Room) aCListenerS115S0300000_52.l1, (C1IE6) aCListenerS115S0300000_52.l2, dialogInterface, i);
    }

    public static final void onClick$2(ACListenerS115S0300000_52 aCListenerS115S0300000_52, DialogInterface dialogInterface, int i) {
        ((OfficialChannelRoomActionHandler) aCListenerS115S0300000_52.l0).lambda$handleEnterRoom$7((Room) aCListenerS115S0300000_52.l1, (C1IE6) aCListenerS115S0300000_52.l2, dialogInterface, i);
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
        }
    }

    public ACListenerS115S0300000_52(OfficialChannelRoomActionHandler officialChannelRoomActionHandler, Room room, C1IE6 c1ie6, int i) {
        this.$t = i;
        this.l0 = officialChannelRoomActionHandler;
        this.l1 = room;
        this.l2 = c1ie6;
    }
}
