package androidx.core.content;

import X.C1289490jYG;
import X.C14LM;
import X.C20166213of;
import X.C20710915uK;
import X.C2215471Bgc;
import X.C2219811Bnc;
import X.C2219821Bnd;
import X.C2219841Bnf;
import X.C443250HJo;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lancet.ActivityLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes43.dex */
public class ContextCompat {
    public static final Object sLock = new Object();
    public static final Object sSync = new Object();
    public static TypedValue sTempValue;

    public static int androidx_core_content_ContextCompat_867199579_android_content_Context_checkPermission(Context context, String str, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(867199579));
        extraInfo.setHashTokenValue(867199579);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    public static int checkSelfPermission(Context context, String str) {
        return androidx_core_content_ContextCompat_com_ss_android_ugc_aweme_lancet_ActivityLancet_checkSelfPermission(context, str);
    }

    public static File getCodeCacheDir(Context context) {
        return C2219821Bnd.LIZ(context);
    }

    public static File[] getExternalCacheDirs(Context context) {
        return C1289490jYG.LIZ(context);
    }

    public static File getNoBackupFilesDir(Context context) {
        return C2219821Bnd.LIZJ(context);
    }

    public static File[] getObbDirs(Context context) {
        return C1289490jYG.LIZJ(context);
    }

    public static Context createDeviceProtectedStorageContext(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C2219841Bnf.LIZ(context);
        }
        return null;
    }

    public static String getAttributionTag(Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C20166213of.LIZ(context);
        }
        return null;
    }

    public static boolean isDeviceProtectedStorage(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C2219841Bnf.LIZJ(context);
        }
        return false;
    }

    public static File createFilesDir(File file) {
        synchronized (sSync) {
            if (!file.exists() && file.mkdirs()) {
                return file;
            }
            return file;
        }
    }

    public static File getDataDir(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C2219841Bnf.LIZIZ(context);
        }
        String str = context.getApplicationInfo().dataDir;
        if (str != null) {
            return new File(str);
        }
        return null;
    }

    public static Display getDisplayOrDefault(Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C20166213of.LIZIZ(context);
        }
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    public static Executor getMainExecutor(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return C14LM.LIZ(context);
        }
        TransmitHandler transmitHandler = new TransmitHandler(context.getMainLooper());
        QmiHandler.setName2(transmitHandler, "ContextCompat_getMainExecutor");
        final TransmitHandler transmitHandler2 = transmitHandler;
        return new Executor(transmitHandler2) { // from class: X.0LWS
            public final Handler a;

            {
                transmitHandler2.getClass();
                this.a = transmitHandler2;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Handler handler = this.a;
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append(" is shutting down");
                throw new RejectedExecutionException(StringBuilderCache.release(sb));
            }
        };
    }

    public static String obtainAndCheckReceiverPermission(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION");
        String strRelease = StringBuilderCache.release(sb);
        if (PermissionChecker.LIZIZ(context, strRelease) == 0) {
            return strRelease;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Permission ");
        sb2.append(strRelease);
        sb2.append(" is required by your application to receive broadcasts, please add it to your manifest");
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
    
        r2 = r7.getAttributeValue(null, "application_locales");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Context getContextForLanguage(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.ContextCompat.getContextForLanguage(android.content.Context):android.content.Context");
    }

    public static int getColor(Context context, int i) {
        return C20710915uK.LIZ(context, i);
    }

    public static Drawable getDrawable(Context context, int i) {
        return C2219821Bnd.LIZIZ(context, i);
    }

    public static File[] getExternalFilesDirs(Context context, String str) {
        return C1289490jYG.LIZIZ(context, str);
    }

    public static <T> T getSystemService(Context context, Class<T> cls) {
        return (T) C20710915uK.LIZIZ(context, cls);
    }

    public static String getSystemServiceName(Context context, Class<?> cls) {
        return C20710915uK.LIZJ(context, cls);
    }

    public static boolean startActivities(Context context, Intent[] intentArr) {
        return startActivities(context, intentArr, null);
    }

    public static ColorStateList getColorStateList(Context context, int i) {
        return ResourcesCompat.getColorStateList(context.getResources(), i, context.getTheme());
    }

    public static String getString(Context context, int i) {
        return getContextForLanguage(context).getString(i);
    }

    public static void startForegroundService(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2215471Bgc.LIZIZ(context, intent);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
        }
    }

    public static int androidx_core_content_ContextCompat__checkSelfPermission$___twin___(Context context, String str) {
        if (str != null) {
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                    return 0;
                }
                return -1;
            }
            return androidx_core_content_ContextCompat_867199579_android_content_Context_checkPermission(context, str, Process.myPid(), Process.myUid());
        }
        throw new NullPointerException("permission must be non-null");
    }

    public static int androidx_core_content_ContextCompat_com_ss_android_ugc_aweme_lancet_ActivityLancet_checkSelfPermission(Context context, String str) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return androidx_core_content_ContextCompat__checkSelfPermission$___twin___(context, str);
        }
        int permission = ActivityLancet.getPermission(str);
        if (permission == Integer.MAX_VALUE) {
            int iAndroidx_core_content_ContextCompat__checkSelfPermission$___twin___ = androidx_core_content_ContextCompat__checkSelfPermission$___twin___(context, str);
            ActivityLancet.updatePermission(str, iAndroidx_core_content_ContextCompat__checkSelfPermission$___twin___);
            return iAndroidx_core_content_ContextCompat__checkSelfPermission$___twin___;
        }
        return permission;
    }

    public static void startActivity(Context context, Intent intent, Bundle bundle) {
        C2219811Bnc.LIZIZ(context, intent, bundle);
    }

    public static boolean startActivities(Context context, Intent[] intentArr, Bundle bundle) {
        C2219811Bnc.LIZ(context, intentArr, bundle);
        return true;
    }

    public static Intent registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        return registerReceiver(context, broadcastReceiver, intentFilter, null, null, i);
    }

    public static Intent registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
        if ((i & 1) != 0) {
            if ((i & 4) == 0) {
                i |= 2;
            } else {
                throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
            }
        }
        if ((i & 2) == 0) {
            if ((i & 4) == 0) {
                throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
            }
        } else if ((i & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            return C443250HJo.LIZ(context, broadcastReceiver, intentFilter, str, handler, i);
        }
        if (i2 >= 26) {
            return C2215471Bgc.LIZ(context, broadcastReceiver, intentFilter, str, handler, i);
        }
        if ((i & 4) != 0 && str == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, obtainAndCheckReceiverPermission(context), handler);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, str, handler);
    }
}
