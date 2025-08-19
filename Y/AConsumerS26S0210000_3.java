package Y;

import X.C066Z;
import X.C1545505uc;
import X.C1881607Il;
import X.C2359291HGy;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.admin.prompt.PrompterDataContext;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.LiveRoomAdminManageListPresenter;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.functions.Consumer;
import java.util.Map;

/* loaded from: classes34.dex */
public class AConsumerS26S0210000_3 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    public static final void accept$1(AConsumerS26S0210000_3 aConsumerS26S0210000_3, Object obj) {
        ((AbsInteractionFragment) aConsumerS26S0210000_3.l0).lambda$onEvent$88((C1545505uc) aConsumerS26S0210000_3.l1, aConsumerS26S0210000_3.z2, (IBaseUser) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS26S0210000_3 aConsumerS26S0210000_3, Object obj) {
        String str;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C066Z c066z = PrompterDataContext.f;
        User user = ((C1881607Il) aConsumerS26S0210000_3.l0).LIZ;
        c066z.getClass();
        Map<String, String> mapLIZIZ = C066Z.LIZIZ(user);
        boolean z = aConsumerS26S0210000_3.z2;
        mapLIZIZ.put("change_way", "anchor");
        if (z) {
            str = "delete";
        } else {
            str = "add";
        }
        mapLIZIZ.put("action_type", str);
        mapLIZIZ.put("event_page", "live_room");
        iLiveLoggerLIZLLL.sendLogAsync("livesdk_prompter_change", mapLIZIZ, Room.class);
        C1881607Il.LIZIZ(((C1881607Il) aConsumerS26S0210000_3.l0).LJI, !aConsumerS26S0210000_3.z2);
        ((LiveRoomAdminManageListPresenter) aConsumerS26S0210000_3.l1).LJI();
    }

    public AConsumerS26S0210000_3(Object obj, boolean z, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z2 = z;
        this.l1 = obj2;
    }
}
