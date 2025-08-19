package X;

import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.player.LivePlayerMonitor;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;

/* renamed from: X.0AfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272580AfV implements InterfaceC273690AhI {
    public final LivePlayerMonitor a = new LivePlayerMonitor();

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC273690AhI
    public final void jW0(int i, String str) {
        if (this.a != null) {
            if (((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom() != null) {
                this.a.LJ = 0;
            }
            this.a.LJIL(new C919870Zw6(i, str, -1L));
        }
    }
}
