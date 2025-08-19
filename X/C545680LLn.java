package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LLn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545680LLn {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.excean.multiaid", "com.miui.securitycenter", "com.coloros.safecenter", "com.miui.contentcatcher"});

    public static String LIZIZ(Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = Activity.class.getDeclaredField("mReferrer");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(activity);
            if (!(obj instanceof String)) {
                return null;
            }
            return (String) obj;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.pac3", "getReferrerByReflect", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.ut.pac3", "getReferrerByReflect", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static String LIZ(Activity activity) {
        String stringExtra;
        String host;
        boolean z;
        List<C545710LLq> listLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C545690LLo c545690LLo = C545700LLp.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C545690LLo c545690LLo2 = C545700LLp.LIZ;
        C545690LLo c545690LLo3 = (C545690LLo) settingsManager.getValueSafely("openplatform_package_config", C545690LLo.class, c545690LLo2);
        if (c545690LLo3 != null) {
            c545690LLo2 = c545690LLo3;
        }
        String nameForUid = null;
        if (c545690LLo2.LIZIZ() == 1 && (listLIZ = c545690LLo2.LIZ()) != null) {
            for (C545710LLq c545710LLq : listLIZ) {
                if (c545710LLq.LIZIZ() != null && c545710LLq.LIZ() != null) {
                    Intent intent = activity.getIntent();
                    if (intent != null) {
                        stringExtra = intent.getStringExtra(c545710LLq.LIZIZ());
                    } else {
                        stringExtra = null;
                    }
                    if (stringExtra != null) {
                        String callingPackage = activity.getCallingPackage();
                        if (callingPackage == null) {
                            callingPackage = LIZIZ(activity);
                        }
                        if (Intrinsics.areEqual(callingPackage, c545710LLq.LIZ())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getDoubleAppPackage originPackage=");
                            sb.append(stringExtra);
                            sb.append(" callPackage=");
                            sb.append(callingPackage);
                            sb.append(' ');
                            C535900KtF.LJ("PackageUtils", StringBuilderCache.release(sb));
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            stringExtra = null;
        } else {
            stringExtra = null;
        }
        boolean z2 = false;
        if (stringExtra != null) {
            if (stringExtra.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                return stringExtra;
            }
        }
        String callingPackage2 = activity.getCallingPackage();
        if (callingPackage2 == null || callingPackage2.length() == 0) {
            z2 = true;
        }
        if (!(!z2)) {
            callingPackage2 = null;
        }
        if (callingPackage2 != null) {
            return callingPackage2;
        }
        String strLIZIZ = LIZIZ(activity);
        if (!LIZJ(activity, strLIZIZ)) {
            strLIZIZ = null;
        }
        if (strLIZIZ != null) {
            return strLIZIZ;
        }
        Uri referrer = activity.getReferrer();
        if (referrer != null) {
            host = referrer.getHost();
        } else {
            host = null;
        }
        if (!LIZJ(activity, host)) {
            host = null;
        }
        if (host != null) {
            return host;
        }
        try {
            nameForUid = activity.getPackageManager().getNameForUid(Binder.getCallingUid());
            return nameForUid;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.pac3", "getReferPackage", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return nameForUid;
        }
    }

    public static boolean LIZJ(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str != null && str.length() != 0 && !TextUtils.equals(str, activity.getPackageName()) && !LIZ.contains(str)) {
            return true;
        }
        return false;
    }
}
