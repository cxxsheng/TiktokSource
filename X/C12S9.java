package X;

import com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProvider;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;

/* renamed from: X.12S9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12S9 {
    public static DownloadIpcProvider LIZ() {
        return (DownloadIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(DownloadIpcProvider.class);
    }
}
