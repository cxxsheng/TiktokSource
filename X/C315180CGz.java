package X;

import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.PermissionGrantStatus;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0CGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C315180CGz implements InterfaceC1459390nyI {
    @Override // X.InterfaceC1459390nyI
    public final void LIZ() {
        ((IRoomService) ServiceManager.getService(IRoomService.class)).savePermissionGrantStatus(PermissionGrantStatus.GRANT_SUCCESS);
    }
}
