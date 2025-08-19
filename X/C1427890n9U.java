package X;

import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;

/* renamed from: X.0n9U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427890n9U extends BaseStatelessMethod<C1427900n9V, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C1427900n9V c1427900n9V, final CallContext callContext) {
        Room currentRoom;
        final C1427900n9V c1427900n9V2 = c1427900n9V;
        final ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
        if (iLiveDouPlusService != null && (currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom()) != null) {
            ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).showDouPlusLiveEntry(currentRoom.author().getSecUid(), currentRoom.getId(), c1427900n9V2.LIZIZ, new InterfaceC1698806eF() { // from class: X.0n9W
                @Override // X.InterfaceC1698806eF
                public final void onChanged(Object obj) {
                    C1427890n9U c1427890n9U = this.a;
                    CallContext callContext2 = callContext;
                    C1427900n9V c1427900n9V3 = c1427900n9V2;
                    ILiveDouPlusService iLiveDouPlusService2 = iLiveDouPlusService;
                    DouPlusEntry douPlusEntry = (DouPlusEntry) obj;
                    c1427890n9U.getClass();
                    if (douPlusEntry != null && douPlusEntry.hasDouPlusEntry) {
                        InterfaceC20721915w6 interfaceC20721915w6 = new InterfaceC20721915w6() { // from class: X.0n9X
                            @Override // X.InterfaceC20721915w6
                            public final void LIZ() {
                            }

                            @Override // X.InterfaceC20721915w6
                            public final void LIZIZ() {
                            }
                        };
                        HashMap map = new HashMap();
                        map.put("is_live", ProfileManager.VERSION);
                        map.put(Scene.SCENE_SERVICE, "dou_plus");
                        map.put("sec_anchor_id", String.valueOf(c1427900n9V3.LIZ));
                        iLiveDouPlusService2.showDouPlusDialog(callContext2.getContext(), map, douPlusEntry.douPlusEntry, interfaceC20721915w6);
                        return;
                    }
                    if (NetworkUtils.isNetworkAvailable(callContext2.getContext())) {
                        ToastUtil.centerToast(R.string.__res_0x7f119a12);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f11b169);
                    }
                }
            });
            return null;
        }
        return null;
    }
}
