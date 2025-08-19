package X;

import com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;

/* renamed from: X.0Af1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272280Af1 extends C0BC0<C1161304Zk, LiveContext> {
    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "SessionEffectPrepareTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        IPlayerEffectHelper iPlayerEffectHelperEffectHelper;
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null && (iPlayerEffectHelperEffectHelper = iLivePlatformPlayerService.effectHelper()) != null) {
            iPlayerEffectHelperEffectHelper.prepare();
        }
    }
}
