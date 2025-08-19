package X;

import android.content.Context;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.wifidirect.IWiFiP2PListener;
import com.byted.cast.wifidirect.WiFiP2PHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1BbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2212221BbN {
    public boolean LIZIZ;
    public final ContextManager.CastContext LIZJ;
    public final CastLogger LIZLLL;
    public final IWiFiP2PListener LJ = new IWiFiP2PListener() { // from class: X.1Bbn
    };
    public final WiFiP2PHelper LIZ = WiFiP2PHelper.getInstance();

    public final void LIZ() {
        WiFiP2PHelper wiFiP2PHelper = this.LIZ;
        if (wiFiP2PHelper != null) {
            wiFiP2PHelper.deInit();
            this.LIZLLL.i("WifiP2PManager", "wifi-p2p manager deInit");
        }
    }

    public final boolean LIZJ() {
        if (!this.LIZIZ) {
            return false;
        }
        this.LIZ.discoverPeers();
        this.LIZLLL.i("WifiP2PManager", "start wifi-p2p browse");
        return true;
    }

    public final boolean LIZLLL() {
        if (!this.LIZIZ) {
            return false;
        }
        this.LIZ.stopDiscover();
        this.LIZLLL.i("WifiP2PManager", "stop wifi-p2p browse");
        return true;
    }

    public C2212221BbN(ContextManager.CastContext castContext) {
        this.LIZJ = castContext;
        this.LIZLLL = ContextManager.getLogger(castContext);
    }

    public final void LIZIZ(Context context, C2212121BbD c2212121BbD) {
        List<C2212251BbQ> list;
        if (this.LIZ != null && ContextManager.getConfigManager(this.LIZJ).getInitConfig().isEnableWifiP2PSearch()) {
            this.LIZ.init(context, this.LJ);
            CastLogger castLogger = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wifi-p2p isWifiDirectSupported:");
            sb.append(this.LIZ.isWifiDirectSupported());
            sb.append(",isWifiDirectEnabled:");
            sb.append(this.LIZ.isWifiDirectEnabled());
            castLogger.d("WifiP2PManager", StringBuilderCache.release(sb));
            if (this.LIZ.isWifiDirectSupported()) {
                this.LIZIZ = true;
                this.LIZLLL.d("WifiP2PManager", "allow wifi-p2p browse");
                return;
            }
            return;
        }
        this.LIZIZ = false;
        if (c2212121BbD == null || (list = c2212121BbD.LIZLLL) == null) {
            return;
        }
        ((CopyOnWriteArrayList) list).clear();
    }
}
