package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.utils.LiveSceneDisableProfilePagingUtil;
import com.bytedance.android.livesdk.chatroom.utils.uhdLogin.UhdLoginManager;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0AeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271880AeN extends C04Q7<LiveContext> {
    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk c1161304Zk, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        ArrayList arrayList = new ArrayList();
        if (containerLifecycle == ContainerLifecycle.ON_ACTIVITY_CREATED) {
            ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).registerPushPermissionGuideTrigger(c1161304Zk.LJIIL);
            arrayList.add(new C0BC0<C1161304Zk, LiveContext>() { // from class: X.0AeS
                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "DisableScrollHostProfilePageTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                public final List<String> LIZLLL() {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("RoomSessionTaskConst_SessionContainerIntentInitTask");
                    return arrayList2;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() {
                    IHostBusiness iHostBusiness;
                    C1161304Zk c1161304ZkLJI = LJI();
                    if (c1161304ZkLJI != null) {
                        if ((("general_search".equals(c1161304ZkLJI.LJ) && "live_cover".equals(c1161304ZkLJI.LJFF)) || LiveSceneDisableProfilePagingUtil.LIZ(c1161304ZkLJI.LJ, c1161304ZkLJI.LJFF)) && (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) != null) {
                            iHostBusiness.setSearchScrollPagingEnabled(c1161304ZkLJI.LJIIJJI, false);
                        }
                    }
                }
            });
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class);
            if (iPublicScreenService != null) {
                iPublicScreenService.destroyAll();
            }
            AnonymousClass0798.LIZIZ = null;
            AnonymousClass0798.LIZJ = null;
            UhdLoginManager.LIZ();
            ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).unregisterPushPermissionGuideTrigger();
            C279220AqD.LIZ().LIZIZ(null);
        }
        return arrayList;
    }
}
