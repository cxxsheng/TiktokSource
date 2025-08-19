package X;

import android.net.wifi.WifiManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.19yC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21754119yC {
    public WifiManager LIZ;
    public C21753919yA LIZIZ;
    public boolean LIZJ;
    public final List<INetworkManagerCn.WifiListScanListener> LIZLLL = new CopyOnWriteArrayList();

    public final WifiManager LIZ() {
        if (this.LIZ == null) {
            this.LIZ = (WifiManager) HostAppInfoUtil.getHostApplication().getApplicationContext().getSystemService("wifi");
        }
        return this.LIZ;
    }
}
