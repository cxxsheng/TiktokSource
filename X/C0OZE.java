package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0OZE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZE {

    @Serialized("EnableHighBwOpt")
    public boolean EnableHighBwOpt;

    @Serialized("EnableHighRttOpt")
    public boolean EnableHighRttOpt;

    @Serialized("EnableShortProbeOpt")
    public boolean EnableShortProbeOpt;

    @Serialized("EwmaEstimate")
    public double EwmaEstimate;

    @Serialized("ReportBbrInfo")
    public int ReportBbrInfo;

    @Serialized("useHardware")
    public boolean useHardwareEncode;

    @Serialized("bWTestTime")
    public int bWTestTime = 10;

    @Serialized("bWTestTimeMS")
    public int bWTestTimeMS = 3900;

    @Serialized("packetSendValidTimeMS")
    public int packetSendValidTimeMS = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @Serialized("packetSendValidTimeHybridThreshMS")
    public int packetSendValidTimeHybridThreshMS = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @Serialized("packetSendValidTimeProberThreshMS")
    public int packetSendValidTimeProberThreshMS = 1500;

    @Serialized("logInterval")
    public int logInterval = 1;

    @Serialized("logIntervalMS")
    public int logIntervalMS = 900;

    @Serialized("BottomLine540p")
    public int bottomLine540p = 1300;

    @Serialized("BottomLine720p")
    public int bottomLine720p = 1600;

    @Serialized("vCodec")
    public String vCodec = "video/bytevc1";

    @Serialized("defaultBitrate")
    public int defaultBitrate = 6000000;

    @Serialized("minBitrate")
    public int minBitrate = 6000000;

    @Serialized("maxBitrate")
    public int maxBitrate = 6000000;

    @Serialized("dropVideoFrameThresholdB")
    public int dropVideoFrameThresholdB = 20000;

    @Serialized("openTimeout")
    public int openTimeOut = 10000;

    @Serialized("prePushStreamThreshold")
    public int prePushStreamThreshold = 10000;

    @Serialized("prePushStreamDropFrameRange")
    public double prePushStreamDropFrameRange = 0.5d;

    @Serialized("BottomLine540pBwe")
    public int BottomLine540pBwe = 8000;

    @Serialized("BottomLine720pBwe")
    public int BottomLine720pBwe = 15000;

    @Serialized("BWProbeBottomLevel")
    public int BWProbeBottomLevel = 1;

    @Serialized("BWProbeAimLevel")
    public int BWProbeAimLevel = 1;

    @Serialized("SuggestProtocol")
    public String SuggestProtocol = "tls";

    @Serialized("ResultStrategy")
    public int ResultStrategy = 11;

    @Serialized("ResultStrategyPassive")
    public int ResultStrategyPassive = 3;

    @Serialized("EwmaHalfLife")
    public int EwmaHalfLife = 20;

    @Serialized("EwmaWeight")
    public double EwmaWeight = 60.0d;

    @Serialized("FirstOrderFilterParam")
    public double FirstOrderFilterParam = 0.9d;

    @Serialized("ConfidenceParam")
    public double ConfidenceParam = 0.5d;

    @Serialized("FilteredMaxParam")
    public double FilteredMaxParam = 3.0d;

    @Serialized("UsefulThreshCount")
    public int UsefulThreshCount = 8;

    @Serialized("RemoveCountTop")
    public int RemoveCountTop = 20;

    @Serialized("RemoveCountDown")
    public int RemoveCountDown = 25;

    @Serialized("HighRttThresholdMS")
    public int HighRttThresholdMS = 1000;

    @Serialized("HighRttRatio")
    public double HighRttRatio = 2.0d;

    @Serialized("HighBwThresholdKbps")
    public int HighBwThresholdKbps = 15000;

    @Serialized("BWProbeRtmpq")
    public C0OYR quicParams = new C0OYR();

    @Serialized("LevelChooseMode")
    public int LevelChooseMode = 1;

    @Serialized("EnableSendLogInfo")
    public boolean enalbeSendLogInfo = false;

    @Serialized("EnableTransportMutex")
    public boolean enableTransportMutex = false;

    @Serialized("FixNativeCrash")
    public boolean fixNativeCrash = false;

    @Serialized("FixAsyncInvoker")
    public boolean fixAsyncInvoker = false;

    @Serialized("FixTransportInvoke")
    public int fixTransportInvoke = 0;

    @Serialized("fixBWProbeNanoTimeAnrType")
    public int fixBWProbeNanoTimeAnrType = 2;

    @Serialized("EnableNeptuneSessionId")
    public boolean enableNeptuneSessionId = true;

    @Serialized("FixDuplicateRegisterError")
    public boolean fixDuplicateRegisterError = true;
}
