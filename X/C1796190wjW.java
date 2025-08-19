package X;

import com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.live.BdpLiveService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796190wjW {
    public final InteractGameContext LIZ;
    public final C1796200wjX LIZIZ;
    public final BdpPermissionService LIZJ;

    public C1796190wjW(InteractGameContext appContext, C1796210wjY listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = appContext;
        this.LIZIZ = listener;
        this.LIZJ = (BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class);
    }

    public final void LIZ(int i, int i2) {
        if (i == InteractButton.TYPE.MIC.getValue()) {
            if (!this.LIZJ.hasPermission(this.LIZ.getApplicationContext(), "android.permission.RECORD_AUDIO")) {
                return;
            }
        } else if (i != InteractButton.TYPE.CAMERA.getValue() || !this.LIZJ.hasPermission(this.LIZ.getApplicationContext(), "android.permission.CAMERA")) {
            return;
        }
        ((BdpLiveService) BdpManager.getInst().getService(BdpLiveService.class)).operateMedia(i, i2, this.LIZIZ);
    }
}
