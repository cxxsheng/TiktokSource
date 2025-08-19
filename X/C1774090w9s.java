package X;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.TTFfmpegABExperiment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0w9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774090w9s {
    public static final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("bvcparser", "SmartScanJni", "fdtracker", "effect", "monitorcollector-lib", "ttmverify", "kryptonrtc", "vehook", "kryptonaudioeffect", "NLEMediaPublicJni", "byteaudio", "AlbumAggregateJni", "byterts", "nleimagejni", "btch_collection", "audioeffect", "ttmverifylite", "ttvesdk", "volcenginertc", "jato", "ExtractorJni", "vehook_graphics", "lynx_helium", "medecrypter", "sysoptimizer", "krypton", "avframework", "jazz", "kryptoneffect", "ttmplayer", "ttffmpeg");
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static String LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            boolean z = true;
            if (((Number) TTFfmpegABExperiment.LIZ.getValue()).intValue() != 1 || AppContextManager.INSTANCE.isPreinstall()) {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static boolean LIZLLL() {
        ApplicationInfo applicationInfo;
        if (LIZJ) {
            return true;
        }
        Application application = ApplicationHolder.getApplication();
        String strRelease = LIZLLL;
        if (strRelease == null) {
            if (application != null && (applicationInfo = application.getApplicationInfo()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("assets/");
                sb.append(LIZIZ(application.getApplicationContext()));
                String strRelease2 = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(applicationInfo.sourceDir);
                sb2.append("!/");
                sb2.append(strRelease2);
                strRelease = StringBuilderCache.release(sb2);
                LIZLLL = strRelease;
            } else {
                strRelease = "";
            }
        } else {
            Intrinsics.checkNotNull(strRelease);
        }
        if (strRelease.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("/libttffmpeg.so");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(StringBuilderCache.release(sb3));
            LIZJ = true;
        }
        return LIZJ;
    }

    public static boolean LJFF(String libName) {
        Intrinsics.checkNotNullParameter(libName, "libName");
        if (!LIZ() || !LIZ.contains(libName)) {
            return true;
        }
        boolean zLIZLLL = LIZLLL();
        if (!Intrinsics.areEqual(libName, "ttffmpeg") || !zLIZLLL) {
            return true;
        }
        return false;
    }

    public static String LIZIZ(Context context) {
        String strLIZ;
        boolean z;
        String str = "";
        if (context != null) {
            try {
                strLIZ = C467990IGs.LIZJ(context).LIZ("BUILD_ABI", "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soa.ttf", "ghosbuabi", "java/lang/Exception", ProfileManager.VERSION);
                strLIZ = "";
            }
            if (strLIZ != null) {
                str = strLIZ;
            }
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "arm64-v8a";
        }
        Set set = CollectionsKt___CollectionsKt.toSet(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        if (set.contains("arm64-v8a")) {
            return "arm64-v8a";
        }
        if (set.contains("armeabi-v7a")) {
            return "armeabi-v7a";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnSupport host build abi: ");
        sb.append(str);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static void LIZJ(Context context) {
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ() && !LIZIZ) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("assets/");
            sb.append(LIZIZ(context));
            String strRelease2 = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(applicationInfo.sourceDir);
            sb2.append("!/");
            sb2.append(strRelease2);
            String strRelease3 = StringBuilderCache.release(sb2);
            String str = applicationInfo.nativeLibraryDir;
            if (str != null && str.length() != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease3);
                sb3.append(':');
                sb3.append(applicationInfo.nativeLibraryDir);
                strRelease = StringBuilderCache.release(sb3);
            } else {
                strRelease = strRelease3;
            }
            applicationInfo.nativeLibraryDir = strRelease;
            LIZLLL = strRelease3;
            LIZIZ = true;
        }
    }

    public static boolean LJ(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        if (!LIZ()) {
            return true;
        }
        String str = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) filename, new String[]{"/"}, false, 0, 6, (Object) null));
        String strSubstring = str.substring(3, str.length() - 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!LIZ.contains(strSubstring)) {
            return true;
        }
        boolean zLIZLLL = LIZLLL();
        if (!Intrinsics.areEqual(strSubstring, "ttffmpeg") || !zLIZLLL) {
            return true;
        }
        return false;
    }
}
