package Y;

import X.C1IE6;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.schema.OfficialChannelRoomActionHandler;
import com.bytedance.android.livesdk.schema.RoomActionHandler;

/* loaded from: classes49.dex */
public class ACListenerS267S0200000_52 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onClick$0(ACListenerS267S0200000_52 aCListenerS267S0200000_52, DialogInterface dialogInterface, int i) {
        ((OfficialChannelRoomActionHandler) aCListenerS267S0200000_52.l0).lambda$handleEnterRoom$5((C1IE6) aCListenerS267S0200000_52.l1, dialogInterface, i);
    }

    public static final void onClick$1(ACListenerS267S0200000_52 aCListenerS267S0200000_52, DialogInterface dialogInterface, int i) {
        ((RoomActionHandler) aCListenerS267S0200000_52.l0).lambda$handleEnterRoom$5((C1IE6) aCListenerS267S0200000_52.l1, dialogInterface, i);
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
        }
    }

    public ACListenerS267S0200000_52(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
