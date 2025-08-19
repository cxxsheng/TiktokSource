package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.room.api.IRoomInteractionLifecycleObserver;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05uW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1544905uW extends C1556405wN {
    public C04R9 LJIIZILJ;
    public C1116204Ib LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public final List<IRoomInteractionLifecycleObserver> LJIJJLI;
    public Runnable LJIL;
    public long LJJ;
    public final PropertyOwner<Boolean> LJJI;

    public final void LJ() {
        String str;
        Map<String, String> map;
        DataCenter dataCenterLIZIZ = LIZIZ();
        dataCenterLIZIZ.lambda$put$1("data_room", LIZJ());
        dataCenterLIZIZ.lambda$put$1("data_room_id", Long.valueOf(LIZJ().getId()));
        dataCenterLIZIZ.lambda$put$1("data_is_portrait", Boolean.valueOf(this.LIZJ));
        dataCenterLIZIZ.lambda$put$1("data_live_mode", this.LJIIJ);
        dataCenterLIZIZ.lambda$put$1("data_user_center", ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ());
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274770Aj2.class);
        if (filter == null || (map = filter.getMap()) == null || (str = map.get("source")) == null) {
            str = "";
        }
        dataCenterLIZIZ.lambda$put$1("data_enter_source", str);
        Boolean bool = Boolean.FALSE;
        dataCenterLIZIZ.lambda$put$1("data_is_anchor", bool);
        LIZLLL().getRoom().setValue(LIZJ());
        RoomContext roomContextLIZLLL = LIZLLL();
        ((InterfaceC1162304Zu) roomContextLIZLLL.c.LIZ(roomContextLIZLLL, CommonRoomContext.h[1])).setValue(Boolean.valueOf(this.LJIJJ));
        LIZLLL().isAnchor().LIZLLL(bool);
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.updateLiveMode(this.LJIIJ);
        }
        ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal2 != null) {
            iLinkServiceExternal2.updatePortrait(this.LIZJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1544905uW(Fragment fragment) {
        super(fragment, true);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LJIJJ = true;
        this.LJIJJLI = new ArrayList();
        this.LJJI = new PropertyOwner<>(Boolean.FALSE);
    }
}
