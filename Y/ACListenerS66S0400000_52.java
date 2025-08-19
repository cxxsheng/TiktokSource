package Y;

import X.C1IE6;
import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.android.livesdk.schema.RoomActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* loaded from: classes49.dex */
public class ACListenerS66S0400000_52 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    public static final void onClick$0(ACListenerS66S0400000_52 aCListenerS66S0400000_52, DialogInterface dialogInterface, int i) {
        ((RoomActionHandler) aCListenerS66S0400000_52.l0).lambda$handleEnterRoom$4((Room) aCListenerS66S0400000_52.l1, (C1IE6) aCListenerS66S0400000_52.l2, (Bundle) aCListenerS66S0400000_52.l3, dialogInterface, i);
    }

    public static final void onClick$1(ACListenerS66S0400000_52 aCListenerS66S0400000_52, DialogInterface dialogInterface, int i) {
        ((RoomActionHandler) aCListenerS66S0400000_52.l0).lambda$handleEnterRoom$6((Room) aCListenerS66S0400000_52.l1, (C1IE6) aCListenerS66S0400000_52.l2, (Bundle) aCListenerS66S0400000_52.l3, dialogInterface, i);
    }

    public static final void onClick$2(ACListenerS66S0400000_52 aCListenerS66S0400000_52, DialogInterface dialogInterface, int i) {
        ((RoomActionHandler) aCListenerS66S0400000_52.l0).lambda$handleEnterRoom$7((Room) aCListenerS66S0400000_52.l1, (C1IE6) aCListenerS66S0400000_52.l2, (Bundle) aCListenerS66S0400000_52.l3, dialogInterface, i);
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

    public ACListenerS66S0400000_52(RoomActionHandler roomActionHandler, Room room, C1IE6 c1ie6, Bundle bundle, int i) {
        this.$t = i;
        this.l0 = roomActionHandler;
        this.l1 = room;
        this.l2 = c1ie6;
        this.l3 = bundle;
    }
}
