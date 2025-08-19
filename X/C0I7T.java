package X;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0I7T, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I7T {
    public static String LIZ;
    public static final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZJ = new ConcurrentHashMap<>();

    public static boolean LIZIZ(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        String str = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) filename, new String[]{"/"}, false, 0, 6, (Object) null));
        String strSubstring = str.substring(3, str.length() - 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return LIZ(strSubstring);
    }

    public static boolean LIZ(String soName) {
        ApplicationInfo applicationInfo;
        String strLIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(soName, "soName");
        if (LIZIZ.contains(soName)) {
            return true;
        }
        if (!LIZJ.containsKey(soName)) {
            return false;
        }
        Application application = ApplicationHolder.getApplication();
        String strRelease = LIZ;
        if (strRelease == null) {
            if (application != null) {
                applicationInfo = application.getApplicationInfo();
            } else {
                applicationInfo = null;
            }
            strRelease = "";
            if (applicationInfo != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("assets/");
                Context applicationContext = application.getApplicationContext();
                if (applicationContext != null) {
                    try {
                        strLIZ = C467990IGs.LIZJ(applicationContext).LIZ("BUILD_ABI", "");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.AssetsSoLoader", "ghosbuabi", "java/lang/Exception", ProfileManager.VERSION);
                        strLIZ = "";
                    }
                    if (strLIZ != null) {
                        strRelease = strLIZ;
                    }
                }
                if (strRelease.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                String str = "arm64-v8a";
                if (!z) {
                    Set set = CollectionsKt___CollectionsKt.toSet(StringsKt__StringsKt.split$default((CharSequence) strRelease, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                    if (!set.contains("arm64-v8a")) {
                        str = "armeabi-v7a";
                        if (!set.contains("armeabi-v7a")) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("UnSupport host build abi: ");
                            sb2.append(strRelease);
                            throw new RuntimeException(StringBuilderCache.release(sb2));
                        }
                    }
                }
                sb.append(str);
                String strRelease2 = StringBuilderCache.release(sb);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(applicationInfo.sourceDir);
                sb3.append("!/");
                sb3.append(strRelease2);
                strRelease = StringBuilderCache.release(sb3);
                LIZ = strRelease;
            }
        } else {
            Intrinsics.checkNotNull(strRelease);
        }
        if (strRelease.length() <= 0) {
            return false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("/lib");
        sb4.append(soName);
        sb4.append(".so");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(StringBuilderCache.release(sb4));
        LIZIZ.put(soName, Boolean.TRUE);
        return true;
    }
}
