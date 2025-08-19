package X;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454730Hlc {
    public static final TokenCert LIZ;
    public static final TokenCert LIZIZ;

    static {
        TokenCert.Companion companion = TokenCert.Companion;
        LIZ = companion.with("bpea-live_player_get_network_type");
        LIZIZ = companion.with("bpea-live_player_get_network_operator");
    }

    @JvmStatic
    public static final String LIZ() {
        Object systemService;
        Context context;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService != null && (context = iLivePlayerHostServiceHostService.context()) != null) {
            systemService = context.getSystemService("phone");
        } else {
            systemService = null;
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        if (((PlayerConfig) livePlayerService.getConfig(PlayerConfig.class)).getBpeaEnable()) {
            return TelephonyManagerEntry.Companion.getNetworkOperator(telephonyManager, LIZIZ);
        }
        return "";
    }

    @JvmStatic
    public static final Integer LIZIZ() {
        Object systemService;
        Context context;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
        TelephonyManager telephonyManager = null;
        if (iLivePlayerHostServiceHostService != null && (context = iLivePlayerHostServiceHostService.context()) != null) {
            systemService = context.getSystemService("phone");
        } else {
            systemService = null;
        }
        if (systemService instanceof TelephonyManager) {
            telephonyManager = (TelephonyManager) systemService;
        }
        if (telephonyManager != null && ((PlayerConfig) livePlayerService.getConfig(PlayerConfig.class)).getBpeaEnable()) {
            return TelephonyManagerEntry.Companion.getNetworkType(telephonyManager, LIZ);
        }
        return 0;
    }
}
