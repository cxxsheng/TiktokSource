package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.frameworks.baselib.network.TTNetInitMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.TTRequestCompressManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ttnet.org.chromium.base.Reflect;
import com.ttnet.org.chromium.net.TTEventListener;
import com.ttnet.org.chromium.net.impl.TTCronetInitTimingInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.chromium.CronetAppProviderManager;
import org.chromium.CronetDependManager;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Hvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377871Hvy extends TTEventListener {
    public static volatile C2377871Hvy LIZIZ;
    public boolean LIZ;

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final String onRequestInterceptorToStart(String str, Map<String, String> map, List<String> list) {
        return null;
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final String onResponseInterceptorToStart(String str, Map<String, List<String>> map, int i) {
        return null;
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onTLBDecompressFail() {
        TTRequestCompressManager.setGlobalForbidenCompress();
    }

    public static C2377871Hvy LIZ() {
        if (LIZIZ == null) {
            synchronized (C2377871Hvy.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2377871Hvy();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onColdStartFinish() {
        if (this.LIZ) {
            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst.getClass();
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetAppProviderManager", "onColdStartFinish ");
            }
            try {
                Object obj = cronetAppProviderManagerInst.LIZ;
                if (obj != null) {
                    Reflect.on(obj).call("onColdStartFinish");
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onCronetBootSucceed() {
        if (this.LIZ) {
            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst.getClass();
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetAppProviderManager", "onCronetBootSucceed ");
            }
            try {
                Object obj = cronetAppProviderManagerInst.LIZ;
                if (obj != null) {
                    Reflect.on(obj).call("onCronetBootSucceed");
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onClientIPChanged(String str) {
        if (this.LIZ) {
            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst.getClass();
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetAppProviderManager", "onClientIPChanged ");
            }
            try {
                Object obj = cronetAppProviderManagerInst.LIZ;
                if (obj != null) {
                    Reflect.on(obj).call("onClientIPChanged", new Class[]{String.class}, str);
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onEffectiveConnectionTypeChanged(int i) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEffectiveConnectionTypeChanged type = ");
            sb.append(i);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect.on(obj).call("onEffectiveConnectionTypeChangedOnIOThread", new Class[]{Integer.TYPE}, Integer.valueOf(i));
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onNetworkQualityLevelChanged(int i) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNetworkQualityLevelChanged, nql: ");
            sb.append(i);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect.on(obj).call("onNetworkQualityLevelChangedOnIOThread", new Class[]{Integer.TYPE}, Integer.valueOf(i)).get();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onNetworkQualityTypeChangedV3(int i) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNetworkQualityTypeChangedV3, network_quality_type = ");
            sb.append(i);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect reflectOn = Reflect.on(obj);
                Class<?> cls = Integer.TYPE;
                reflectOn.call("onEffectiveConnectionTypeChangedOnIOThread", new Class[]{cls}, Integer.valueOf(i));
                Reflect.on("com.bytedance.ttnet.NQEManager").call("notifyNQTChanged", new Class[]{cls}, Integer.valueOf(i));
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onTTNetDetectInfoChanged(String str) {
        if (this.LIZ) {
            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst.getClass();
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTTNetDetectInfoChanged info str = ");
                sb.append(str);
                cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
            }
            try {
                Object obj = cronetAppProviderManagerInst.LIZ;
                if (obj != null) {
                    Reflect.on(obj).call("onTTNetDetectInfoChanged", new Class[]{String.class}, str);
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onUserSpecifiedNetworkEnabled(boolean z) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserSpecifiedNetworkEnabled, enable = ");
            sb.append(z);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect.on(obj).call("onUserSpecifiedNetworkEnabled", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final Map<String, String> onCallToAddSecurityFactor(String str, Map<String, String> map) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCallToAddSecurityFactor info url = ");
            sb.append(str);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                return (Map) Reflect.on(obj).call("onCallToAddSecurityFactor", new Class[]{String.class, Map.class}, str, map).get();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return null;
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onDropReasonChanged(boolean z, List<Integer> list) {
        if (this.LIZ) {
            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst.getClass();
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDropReasonChanged ");
                sb.append(z);
                sb.append(", Drop Reason List ");
                sb.append(list);
                cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
            }
            try {
                Object obj = cronetAppProviderManagerInst.LIZ;
                if (obj != null) {
                    Reflect.on(obj).call("onDropReasonChanged", new Class[]{Boolean.TYPE, List.class}, Boolean.valueOf(z), list);
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onMultiNetStateChanged(int i, int i2) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMultiNetStateChanged, prev state = ");
            sb.append(i);
            sb.append(", curr state = ");
            sb.append(i2);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect reflectOn = Reflect.on(obj);
                Class<?> cls = Integer.TYPE;
                reflectOn.call("onMultiNetStateChanged", new Class[]{cls, cls}, Integer.valueOf(i), Integer.valueOf(i2)).get();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onMultiNetworkStateChanged(int i, int i2) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMultiNetworkStateChanged, prev state = ");
            sb.append(i);
            sb.append(", curr state = ");
            sb.append(i2);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect reflectOn = Reflect.on(obj);
                Class<?> cls = Integer.TYPE;
                reflectOn.call("onWiFiToCellStateChangedOnIOThread", new Class[]{cls, cls}, Integer.valueOf(i), Integer.valueOf(i2)).get();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onPublicIPsChanged(List<String> list, List<String> list2) {
        if (this.LIZ) {
            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst.getClass();
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetAppProviderManager", "onPublicIPsChanged ");
            }
            try {
                Object obj = cronetAppProviderManagerInst.LIZ;
                if (obj != null) {
                    Reflect.on(obj).call("onPublicIPsChanged", new Class[]{List.class, List.class}, list, list2);
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onTNCUpdateFailed(String[] strArr, String str) {
        if (this.LIZ) {
            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst.getClass();
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetAppProviderManager", "onTNCUpdateFailed ");
            }
            try {
                if (cronetAppProviderManagerInst.LIZ != null && strArr != null && strArr.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : strArr) {
                        arrayList.add(str2);
                    }
                    Reflect.on(cronetAppProviderManagerInst.LIZ).call("onTNCUpdateFailed", new Class[]{ArrayList.class, String.class}, arrayList, str);
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onNetworkQualityRttAndThroughputNotified(int i, int i2, int i3) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNetworkQualityRttAndThroughputNotified, effectiveHrttMs: ");
            sb.append(i);
            sb.append(", effectiveTrttMs: ");
            sb.append(i2);
            sb.append(", effectiveRxThroughputKbps: ");
            sb.append(i3);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect reflectOn = Reflect.on(obj);
                Class<?> cls = Integer.TYPE;
                reflectOn.call("onNetworkQualityRttAndThroughputNotifiedOnIOThread", new Class[]{cls, cls, cls}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)).get();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onRTTOrThroughputEstimatesComputed(int i, int i2, int i3) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRTTOrThroughputEstimatesComputed httpRtt = ");
            sb.append(i);
            sb.append(", transportRttMs = ");
            sb.append(i2);
            sb.append(",downstreamThroughputKbps = ");
            sb.append(i3);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect reflectOn = Reflect.on(obj);
                Class<?> cls = Integer.TYPE;
                reflectOn.call("onRTTOrThroughputEstimatesComputedOnIOThread", new Class[]{cls, cls, cls}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onServerConfigUpdated(String str, String str2, String str3) {
        if (this.LIZ) {
            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst.getClass();
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onServerConfigUpdated json = ");
                sb.append(str);
                cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
            }
            try {
                Object obj = cronetAppProviderManagerInst.LIZ;
                if (obj != null) {
                    Reflect.on(obj).call("onServerConfigEtagChanged", new Class[]{String.class}, str2);
                    Reflect.on(cronetAppProviderManagerInst.LIZ).call("onServerConfigABTestChanged", new Class[]{String.class}, str3);
                    Reflect.on(cronetAppProviderManagerInst.LIZ).call("onServerConfigUpdated", new Class[]{String.class}, str);
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onTncRequestSucceeded(boolean z, boolean z2, int i) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect reflectOn = Reflect.on(obj);
                Class<?> cls = Boolean.TYPE;
                reflectOn.call("onTncRequestSucceeded", new Class[]{cls, cls, Integer.TYPE}, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i)).get();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onPacketLossComputed(int i, double d, double d2, double d3, double d4) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPacketLossComputed protocol = ");
            sb.append(i);
            sb.append(", upstreamLossRate = ");
            sb.append(d);
            sb.append(", upstreamLossRateVariance = ");
            sb.append(d2);
            sb.append(", downstreamLossRate = ");
            sb.append(d3);
            sb.append(", downstreamLossRateVariance = ");
            sb.append(d4);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect reflectOn = Reflect.on(obj);
                Class<?> cls = Double.TYPE;
                reflectOn.call("onPacketLossComputedOnIOThread", new Class[]{Integer.TYPE, cls, cls, cls, cls}, Integer.valueOf(i), Double.valueOf(d), Double.valueOf(d2), Double.valueOf(d3), Double.valueOf(d4));
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onStoreIdcChanged(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.LIZ) {
            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst.getClass();
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetAppProviderManager", "onStoreIdcChanged ");
            }
            try {
                Object obj = cronetAppProviderManagerInst.LIZ;
                if (obj != null) {
                    Reflect.on(obj).call("onStoreIdcChanged", new Class[]{String.class, String.class, String.class, String.class, String.class, String.class}, str, str2, str3, str4, str5, str6);
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onTTDnsResolveResult(String str, String str2, int i, int i2, int i3, List<String> list, String str3) {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTTDnsResolveResult info uuid = ");
            sb.append(str);
            sb.append(" host: ");
            sb.append(str2);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                Reflect reflectOn = Reflect.on(obj);
                Class<?> cls = Integer.TYPE;
                reflectOn.call("onTTDnsResolveResult", new Class[]{String.class, String.class, cls, cls, cls, List.class, String.class}, str, str2, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), list, str3);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTEventListener
    public final void onContextInitCompleted(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) throws JSONException {
        final long jLongValue;
        Object obj;
        TTNetInitMetrics tTNetInitMetricsLJ = TTNetInitMetrics.LJ();
        tTNetInitMetricsLJ.LIZJ = Process.getThreadPriority(0);
        tTNetInitMetricsLJ.LJJIIZI = TTCronetInitTimingInfo.sInitThreadStart;
        tTNetInitMetricsLJ.LJJIJ = TTCronetInitTimingInfo.sInitThreadEnd;
        tTNetInitMetricsLJ.LJJIJIIJI = TTCronetInitTimingInfo.sLoadCronetSoStart;
        tTNetInitMetricsLJ.LJJIJIIJIL = TTCronetInitTimingInfo.sLoadCronetSoEnd;
        tTNetInitMetricsLJ.LJJIJIL = TTCronetInitTimingInfo.sNativeInitTimingJson;
        tTNetInitMetricsLJ.LJJIJLIJ = TTCronetInitTimingInfo.sABTest;
        tTNetInitMetricsLJ.LJJIJL = System.nanoTime();
        tTNetInitMetricsLJ.LJJIZ = j;
        tTNetInitMetricsLJ.LJJJ = j2;
        tTNetInitMetricsLJ.LJJJI = j3;
        tTNetInitMetricsLJ.LJJIL = j4;
        tTNetInitMetricsLJ.LJJJIL = j5;
        tTNetInitMetricsLJ.LJJJJ = j6;
        tTNetInitMetricsLJ.LJJJJI = j7;
        tTNetInitMetricsLJ.LJJJJIZL = j8;
        tTNetInitMetricsLJ.LJJJJJ = j9;
        tTNetInitMetricsLJ.LJJJJJL = j10;
        tTNetInitMetricsLJ.LJJJJL = j11;
        tTNetInitMetricsLJ.LJJJJLI = j12;
        tTNetInitMetricsLJ.LJJJJLL = j13;
        tTNetInitMetricsLJ.LJJJJZ = j14;
        tTNetInitMetricsLJ.LJJJJZI = j15;
        tTNetInitMetricsLJ.LJJJLIIL = j16;
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        try {
            obj = cronetAppProviderManagerInst.LIZ;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (obj != null) {
            jLongValue = ((Long) Reflect.on(obj).call("getAppStartTime").get()).longValue();
        } else {
            jLongValue = -1;
        }
        TTNetInitMetrics tTNetInitMetricsLJ2 = TTNetInitMetrics.LJ();
        if (tTNetInitMetricsLJ2.LIZLLL != 0 && tTNetInitMetricsLJ2.LJ != 0 && tTNetInitMetricsLJ2.LJFF != 0 && tTNetInitMetricsLJ2.LJI != 0 && tTNetInitMetricsLJ2.LJII != 0 && tTNetInitMetricsLJ2.LJIIIIZZ != 0 && tTNetInitMetricsLJ2.LJIIIZ != 0 && tTNetInitMetricsLJ2.LJIIJ != 0 && tTNetInitMetricsLJ2.LJIIJJI != 0 && tTNetInitMetricsLJ2.LJIILIIL != 0 && tTNetInitMetricsLJ2.LJIILJJIL != 0 && tTNetInitMetricsLJ2.LJIILL != 0 && tTNetInitMetricsLJ2.LJIILLIIL != 0 && tTNetInitMetricsLJ2.LJIIZILJ != 0 && tTNetInitMetricsLJ2.LJIJ != 0 && tTNetInitMetricsLJ2.LJIJI != 0 && tTNetInitMetricsLJ2.LJIJJ != 0 && tTNetInitMetricsLJ2.LJIJJLI != 0 && tTNetInitMetricsLJ2.LJIL != 0 && tTNetInitMetricsLJ2.LJJ != 0 && tTNetInitMetricsLJ2.LJJI != 0 && tTNetInitMetricsLJ2.LJJIFFI != 0 && tTNetInitMetricsLJ2.LJJII != 0 && tTNetInitMetricsLJ2.LJJIII != 0 && tTNetInitMetricsLJ2.LJJIIJ != 0 && tTNetInitMetricsLJ2.LJJIIJZLJL != 0 && tTNetInitMetricsLJ2.LJJIIZ != 0) {
            JSONObject jSONObjectLIZ = TTNetInitMetrics.LJ().LIZ();
            JSONObject jSONObjectLIZIZ = TTNetInitMetrics.LJ().LIZIZ(jLongValue);
            TTNetInitMetrics.LJJJLZIJ.set(true);
            if (!TTNetInitMetrics.LJJJLL.isEmpty()) {
                new ThreadPlus() { // from class: X.0ftR
                    public CallbackRunnable _d_p;

                    @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                    public final void run() {
                        Iterator<InterfaceC1145280fnf> it = TTNetInitMetrics.LJJJLL.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ();
                        }
                    }
                }.start();
            }
            CronetAppProviderManager.inst().LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ), "ttnet_init");
            CronetAppProviderManager.inst().LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ), "ttnet_init_v2");
            return;
        }
        TTExecutors.getScheduledThreadPool().schedule(new Runnable() { // from class: X.1Hvz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZ2 = TTNetInitMetrics.LJ().LIZ();
                JSONObject jSONObjectLIZIZ2 = TTNetInitMetrics.LJ().LIZIZ(jLongValue);
                CronetAppProviderManager.inst().LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ2), "ttnet_init");
                CronetAppProviderManager.inst().LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ2), "ttnet_init_v2");
            }
        }, 5L, TimeUnit.SECONDS);
        TTNetInitMetrics.LJJJLZIJ.set(true);
        if (!TTNetInitMetrics.LJJJLL.isEmpty()) {
            new ThreadPlus() { // from class: X.0ftR
                public CallbackRunnable _d_p;

                @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                public final void run() {
                    Iterator<InterfaceC1145280fnf> it = TTNetInitMetrics.LJJJLL.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ();
                    }
                }
            }.start();
        }
    }
}
