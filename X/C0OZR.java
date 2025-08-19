package X;

import com.livecore.base.tinyjson.annotations.Serialized;

/* renamed from: X.0OZR, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZR {

    @Serialized("checkSeiKey")
    public boolean checkSeiKey;

    @Serialized("destructorThreadSwitch")
    public boolean destructorThreadSwitch;

    @Serialized("fixSigslotCrash")
    public boolean fixSigslotCrash;

    @Serialized("fixTextureDrawerCrash")
    public boolean fixTextureDrawerCrash;

    @Serialized("fixTransportSetParamCrash")
    public boolean fixTransportSetParamCrash;

    @Serialized("mixerUsingNewLiveCore")
    public boolean mixerUsingNewLiveCore;

    @Serialized("mixerUsingThreadPoolMode")
    public boolean mixerUsingThreadPoolMode;

    @Serialized("newLiveCoreJsonType")
    public final int newLiveCoreJsonType;

    @Serialized("optNewLiveCoreTLS")
    public final boolean optNewLiveCoreTLS;

    @Serialized("perfAwareSwitch")
    public boolean perfAwareSwitch;

    @Serialized("renderViewUsingNewLiveCore")
    public boolean renderViewUsingNewLiveCore;

    @Serialized("rtmEnableHttps")
    public boolean rtmEnableHttps;

    @Serialized("rtmNetReport")
    public boolean rtmNetReport;

    @Serialized("rtmSendPacketProtect")
    public int rtmSendPacketProtect;

    @Serialized("rtsEnableDtls")
    public boolean rtsEnableDtls;

    @Serialized("syncBooleanOptimize")
    public boolean syncBooleanOptimize;

    @Serialized("rtmNetPoorLos")
    public double rtmNetPoorLos = 0.1d;

    @Serialized("rtmNetBadLos")
    public double rtmNetBadLos = 0.3d;

    @Serialized("rtmNetPoorRtt")
    public int rtmNetPoorRtt = 400;

    @Serialized("rtmNetBadRtt")
    public int rtmNetBadRtt = 700;

    @Serialized("rtmNetPoorInterval")
    public int rtmNetPoorInterval = 2;

    @Serialized("rtmNetBadInterval")
    public int rtmNetBadInterval = 5;

    @Serialized("rtmStatInterval")
    public int rtmStatInterval = 1000;

    @Serialized("disableRedundancyLog")
    public boolean disableRedundancyLog = true;

    @Serialized("disableByteAudioAPILog")
    public boolean disableByteAudioAPILog = true;

    @Serialized("logLevel")
    public int logLevel = 5;

    @Serialized("StatisticsType")
    public int statisticsType = 2;

    @Serialized("EstRateStatisticsType")
    public int estRateStatisticsType = 2;

    @Serialized("newLiveCoreTlsType")
    public final int newLiveCoreTlsType = -1;

    public final boolean LIZ() {
        return this.checkSeiKey;
    }

    public final boolean LIZIZ() {
        return this.disableByteAudioAPILog;
    }

    public final boolean LIZJ() {
        return this.disableRedundancyLog;
    }

    public final int LIZLLL() {
        return this.estRateStatisticsType;
    }

    public final boolean LJ() {
        return this.fixSigslotCrash;
    }

    public final boolean LJFF() {
        return this.fixTextureDrawerCrash;
    }

    public final boolean LJI() {
        return this.fixTransportSetParamCrash;
    }

    public final int LJII() {
        return this.logLevel;
    }

    public final boolean LJIIIIZZ() {
        return this.mixerUsingNewLiveCore;
    }

    public final boolean LJIIIZ() {
        return this.mixerUsingThreadPoolMode;
    }

    public final int LJIIJ() {
        return this.newLiveCoreJsonType;
    }

    public final int LJIIJJI() {
        return this.newLiveCoreTlsType;
    }

    public final boolean LJIIL() {
        return this.optNewLiveCoreTLS;
    }

    public final boolean LJIILIIL() {
        return this.perfAwareSwitch;
    }

    public final boolean LJIILJJIL() {
        return this.renderViewUsingNewLiveCore;
    }

    public final boolean LJIILL() {
        return this.rtmEnableHttps;
    }

    public final int LJIILLIIL() {
        return this.rtmNetBadInterval;
    }

    public final double LJIIZILJ() {
        return this.rtmNetBadLos;
    }

    public final int LJIJ() {
        return this.rtmNetBadRtt;
    }

    public final int LJIJI() {
        return this.rtmNetPoorInterval;
    }

    public final double LJIJJ() {
        return this.rtmNetPoorLos;
    }

    public final int LJIJJLI() {
        return this.rtmNetPoorRtt;
    }

    public final boolean LJIL() {
        return this.rtmNetReport;
    }

    public final int LJJ() {
        return this.rtmSendPacketProtect;
    }

    public final int LJJI() {
        return this.rtmStatInterval;
    }

    public final boolean LJJIFFI() {
        return this.rtsEnableDtls;
    }

    public final int LJJII() {
        return this.statisticsType;
    }

    public final boolean LJJIII() {
        return this.syncBooleanOptimize;
    }

    public final void LJJIIJ(boolean z) {
        this.mixerUsingNewLiveCore = z;
    }
}
