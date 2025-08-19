package X;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.google.ar.core.ArCoreApk;
import com.google.ar.core.InstallActivity;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

/* renamed from: X.19vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21739419vp extends ArCoreApk {
    public static final C21739419vp LJIIJJI = new C21739419vp();
    public Exception LIZ;
    public boolean LIZIZ;
    public boolean LIZJ = true;
    public int LIZLLL;
    public long LJ;
    public ArCoreApk.Availability LJFF;
    public boolean LJI;
    public C21738919vk LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;

    public final synchronized void LIZIZ() {
        if (this.LIZ == null) {
            this.LIZLLL = 0;
        }
        this.LIZIZ = false;
        C21738919vk c21738919vk = this.LJII;
        if (c21738919vk != null) {
            c21738919vk.LIZIZ();
            this.LJII = null;
        }
    }

    public static int LIZLLL(Context context) {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.google.ar.core", 4);
            int i = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
            if (i == 0) {
                ServiceInfo[] serviceInfoArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.services;
                if (serviceInfoArr != null) {
                    if (serviceInfoArr.length != 0) {
                        return 0;
                    }
                }
                return -1;
            }
            return i;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    public final synchronized C21738919vk LIZ(Context context) {
        if (this.LJII == null) {
            C21738919vk c21738919vk = new C21738919vk();
            c21738919vk.LIZ(context.getApplicationContext());
            this.LJII = c21738919vk;
        }
        return this.LJII;
    }

    public final boolean LIZJ(Context context) {
        LJ(context);
        if (LIZLLL(context) != 0 && LIZLLL(context) < this.LJIIJ) {
            return false;
        }
        return true;
    }

    public final synchronized void LJ(Context context) {
        String str;
        if (this.LJIIIIZZ) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        try {
            Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, packageName, 128).metaData;
            if (bundle.containsKey("com.google.ar.core")) {
                String string = bundle.getString("com.google.ar.core");
                string.getClass();
                this.LJIIIZ = string.equals("required");
                if (bundle.containsKey("com.google.ar.core.min_apk_version")) {
                    this.LJIIJ = bundle.getInt("com.google.ar.core.min_apk_version");
                    try {
                        ActivityInfo[] activityInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, packageName, 1).activities;
                        String canonicalName = InstallActivity.class.getCanonicalName();
                        for (ActivityInfo activityInfo : activityInfoArr) {
                            if (canonicalName.equals(activityInfo.name)) {
                                this.LJIIIIZZ = true;
                                return;
                            }
                        }
                        String strValueOf = String.valueOf(canonicalName);
                        if (strValueOf.length() != 0) {
                            str = "Application manifest must contain activity ".concat(strValueOf);
                        } else {
                            str = new String("Application manifest must contain activity ");
                        }
                        throw new FatalException(str);
                    } catch (PackageManager.NameNotFoundException e) {
                        throw new FatalException("Could not load application package info", e);
                    }
                }
                throw new FatalException("Application manifest must contain meta-data com.google.ar.core.min_apk_version");
            }
            throw new FatalException("Application manifest must contain meta-data com.google.ar.core");
        } catch (PackageManager.NameNotFoundException e2) {
            throw new FatalException("Could not load application package metadata", e2);
        }
    }

    @Override // com.google.ar.core.ArCoreApk
    public final ArCoreApk.Availability checkAvailability(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                if (LIZJ(context)) {
                    LIZIZ();
                    try {
                        if (C21739819vt.LIZ(context) != null) {
                            return ArCoreApk.Availability.SUPPORTED_APK_TOO_OLD;
                        }
                        return ArCoreApk.Availability.SUPPORTED_INSTALLED;
                    } catch (UnavailableDeviceNotCompatibleException unused) {
                        return ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE;
                    } catch (UnavailableUserDeclinedInstallationException | RuntimeException unused2) {
                        return ArCoreApk.Availability.UNKNOWN_ERROR;
                    }
                }
                synchronized (this) {
                    ArCoreApk.Availability availability = this.LJFF;
                    if ((availability == null || availability.isUnknown()) && !this.LJI) {
                        this.LJI = true;
                        InterfaceC21738419vf interfaceC21738419vf = new InterfaceC21738419vf() { // from class: X.19vq
                            @Override // X.InterfaceC21738419vf
                            public final void LIZ(ArCoreApk.Availability availability2) {
                                synchronized (this.LIZ) {
                                    C21739419vp c21739419vp = this.LIZ;
                                    c21739419vp.LJFF = availability2;
                                    c21739419vp.LJI = false;
                                }
                            }
                        };
                        if (LIZJ(context)) {
                            interfaceC21738419vf.LIZ(ArCoreApk.Availability.SUPPORTED_INSTALLED);
                        } else if (LIZLLL(context) != -1) {
                            interfaceC21738419vf.LIZ(ArCoreApk.Availability.SUPPORTED_APK_TOO_OLD);
                        } else {
                            LJ(context);
                            if (this.LJIIIZ) {
                                interfaceC21738419vf.LIZ(ArCoreApk.Availability.SUPPORTED_NOT_INSTALLED);
                            } else {
                                LIZ(context).LIZJ(context, interfaceC21738419vf);
                            }
                        }
                    }
                    ArCoreApk.Availability availability2 = this.LJFF;
                    if (availability2 != null) {
                        return availability2;
                    }
                    if (this.LJI) {
                        return ArCoreApk.Availability.UNKNOWN_CHECKING;
                    }
                    return ArCoreApk.Availability.UNKNOWN_ERROR;
                }
            } catch (FatalException unused3) {
                return ArCoreApk.Availability.UNKNOWN_ERROR;
            }
        }
        return ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE;
    }

    @Override // com.google.ar.core.ArCoreApk
    public final ArCoreApk.InstallStatus requestInstall(Activity activity, boolean z) {
        ArCoreApk.InstallBehavior installBehavior;
        ArCoreApk.UserMessageType userMessageType;
        LJ(activity);
        if (this.LJIIIZ) {
            installBehavior = ArCoreApk.InstallBehavior.REQUIRED;
        } else {
            installBehavior = ArCoreApk.InstallBehavior.OPTIONAL;
        }
        LJ(activity);
        if (this.LJIIIZ) {
            userMessageType = ArCoreApk.UserMessageType.APPLICATION;
        } else {
            userMessageType = ArCoreApk.UserMessageType.USER_ALREADY_INFORMED;
        }
        return requestInstall(activity, z, installBehavior, userMessageType);
    }

    @Override // com.google.ar.core.ArCoreApk
    public final ArCoreApk.InstallStatus requestInstall(Activity activity, boolean z, ArCoreApk.InstallBehavior installBehavior, ArCoreApk.UserMessageType userMessageType) throws Exception {
        if (Build.VERSION.SDK_INT >= 24) {
            if (LIZJ(activity)) {
                LIZIZ();
                PendingIntent pendingIntentLIZ = C21739819vt.LIZ(activity);
                if (pendingIntentLIZ != null) {
                    try {
                        activity.startIntentSender(pendingIntentLIZ.getIntentSender(), null, 0, 0, 0);
                        return ArCoreApk.InstallStatus.INSTALL_REQUESTED;
                    } catch (IntentSender.SendIntentException | RuntimeException unused) {
                    }
                }
                return ArCoreApk.InstallStatus.INSTALLED;
            }
            if (this.LIZIZ) {
                return ArCoreApk.InstallStatus.INSTALL_REQUESTED;
            }
            Exception exc = this.LIZ;
            if (exc != null) {
                if (z) {
                    this.LIZ = null;
                } else {
                    if ((exc instanceof UnavailableDeviceNotCompatibleException) || (exc instanceof UnavailableUserDeclinedInstallationException) || (exc instanceof RuntimeException)) {
                        throw exc;
                    }
                    throw new RuntimeException("Unexpected exception type", exc);
                }
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - this.LJ > 5000) {
                this.LIZLLL = 0;
            }
            int i = this.LIZLLL + 1;
            this.LIZLLL = i;
            this.LJ = jUptimeMillis;
            if (i <= 2) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) InstallActivity.class).putExtra("message", userMessageType).putExtra("behavior", installBehavior));
                    this.LIZIZ = true;
                    return ArCoreApk.InstallStatus.INSTALL_REQUESTED;
                } catch (ActivityNotFoundException e) {
                    throw new FatalException("Failed to launch InstallActivity", e);
                }
            }
            throw new FatalException("Requesting ARCore installation too rapidly.");
        }
        throw new UnavailableDeviceNotCompatibleException();
    }
}
