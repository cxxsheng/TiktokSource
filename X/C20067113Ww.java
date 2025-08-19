package X;

import android.util.SparseIntArray;
import com.ss.android.ugc.aweme.player.sdk.api.ILogObtainListener;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Map;

/* renamed from: X.13Ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20067113Ww extends C20049813Qf {
    public C13XB c;
    public ILogObtainListener d;

    static {
        if (PlayerSettingCenter.getConfigLogLevel().intValue() > 0) {
            TTVideoEngine.setIntValue(702, PlayerSettingCenter.getConfigLogLevel().intValue());
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        player.setIntOption(206, this.b.getOptions().get(5));
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJLIIIIJ() {
        SparseIntArray options = this.b.getOptions();
        TTVideoEngineLog.turnOn(1, options.get(6));
        int i = options.get(80);
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getDisableEngineInfoLog()) {
            TTVideoEngineLog.setLogNotifyLevel(2, i);
        }
        IRadarTransmitter iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ();
        if (iRadarTransmitterLJIIIIZZ != null && iRadarTransmitterLJIIIIZZ.enabled() && iRadarTransmitterLJIIIIZZ.sdkTransmitEnabled()) {
            if (iRadarTransmitterLJIIIIZZ.ttSDKALogOptEnabled()) {
                TTVideoEngine.setIntValue(1303, iRadarTransmitterLJIIIIZZ.kernelLogLeverPrecise());
            } else {
                TTVideoEngine.setIntValue(702, iRadarTransmitterLJIIIIZZ.kernelLogLever());
            }
            long aLogSimpleWriteFuncAddr = iRadarTransmitterLJIIIIZZ.getALogSimpleWriteFuncAddr();
            int psc_player_option_kernel_alog_level_precise = playerSettingCenter.getPSC_PLAYER_OPTION_KERNEL_ALOG_LEVEL_PRECISE();
            if (psc_player_option_kernel_alog_level_precise >= 0) {
                TTVideoEngine.setIntValue(1304, psc_player_option_kernel_alog_level_precise);
            }
            if (aLogSimpleWriteFuncAddr != -1 && iRadarTransmitterLJIIIIZZ.aLogWriteFuncAddrEnabled()) {
                TTVideoEngine.setLongValue(217, aLogSimpleWriteFuncAddr);
            }
            TTVideoEngineLog.setLogNotifyLevel(iRadarTransmitterLJIIIIZZ.logNotifyLevel(), 1);
        }
    }

    public C20067113Ww(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> map) {
        C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        IRadarTransmitter iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ();
        if (iRadarTransmitterLJIIIIZZ != null && iRadarTransmitterLJIIIIZZ.enabled() && iRadarTransmitterLJIIIIZZ.ttSDKALogOptEnabled()) {
            player.setIntOption(1502, 1);
            return;
        }
        if (map.get("enable_alog") != null && (map.get("enable_alog") instanceof Integer)) {
            player.setIntOption(320, ((Integer) map.get("enable_alog")).intValue());
        }
        if (iRadarTransmitterLJIIIIZZ == null || !iRadarTransmitterLJIIIIZZ.enabled() || !iRadarTransmitterLJIIIIZZ.sdkTransmitEnabled()) {
            return;
        }
        player.setIntOption(320, 1);
    }
}
