package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eTQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1094290eTQ {
    public static volatile boolean LJ;
    public static final Map<String, String> LIZ = new HashMap();
    public static final Map<String, String> LIZIZ = new HashMap();
    public static final Map<String, String> LIZJ = new HashMap();
    public static final Map<String, String> LIZLLL = new HashMap();
    public static final Object LJFF = new Object();

    public static void LIZ() {
        if (!LJ) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.mapping.SharePlatformMappingsManager").newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type java.lang.Object");
                if (objNewInstance instanceof InterfaceC1094300eTR) {
                    synchronized (LJFF) {
                        ((InterfaceC1094300eTR) objNewInstance).initPlatformChannelMappings(LIZ);
                        ((InterfaceC1094300eTR) objNewInstance).initShareCommandParamsMapping(LIZIZ);
                        ((InterfaceC1094300eTR) objNewInstance).initShareLinkParamsMapping(LIZJ);
                        ((InterfaceC1094300eTR) objNewInstance).initShareQrCodeParamsMapping(LIZLLL);
                    }
                }
                LJ = true;
                LIZIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com102.sha124", "inmap2", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "SharePlatformMappings", "init: error while initMappings : " + th);
            }
        }
    }

    public static void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareChannelsMappings: ");
        sb.append(LIZ);
        CrashlyticsWrapper.log(3, "SharePlatformMappings", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("shareCommandParamsMappings: ");
        sb2.append(LIZIZ);
        CrashlyticsWrapper.log(3, "SharePlatformMappings", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("shareLinkParamsMappings: ");
        sb3.append(LIZJ);
        CrashlyticsWrapper.log(3, "SharePlatformMappings", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("shareQrCodeParamsMappings: ");
        sb4.append(LIZLLL);
        CrashlyticsWrapper.log(3, "SharePlatformMappings", StringBuilderCache.release(sb4));
    }
}
