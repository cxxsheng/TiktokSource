package X;

import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;

/* renamed from: X.0Afa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272630Afa extends C0BC0<C1161304Zk, LiveContext> {
    public final C0H23 LJI;

    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "VideoResolutionTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        C0H23 c0h23 = this.LJI;
        if (c0h23 != null) {
            c0h23.LIZIZ(new C0H24() { // from class: X.0AsH
                @Override // X.C0H24
                public final void onScreenOn() {
                }

                @Override // X.C0H24
                public final void LIZ() throws NumberFormatException {
                    AudienceVideoResolutionManager.LJIILJJIL(false, false, null);
                }

                @Override // X.C0H24
                public final void onScreenOff() throws NumberFormatException {
                    AudienceVideoResolutionManager.LJIILJJIL(true, false, null);
                }
            });
        }
    }

    public C272630Afa(C0H23 c0h23) {
        this.LJI = c0h23;
    }
}
