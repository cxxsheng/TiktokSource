package X;

import android.app.Activity;
import android.content.res.Resources;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.13Cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20014513Cq {
    public float LIZIZ;
    public float LIZJ;
    public float LIZ = -1.0f;
    public long LIZLLL = -1;

    public C20014513Cq() {
        StringBuilder sb;
        this.LIZIZ = 255.0f;
        this.LIZJ = 1.0f;
        int integer = 255;
        try {
            try {
                Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "config_screenBrightnessSettingMaximum", "integer", "android");
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                    integer = resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                    ALog.d("POWER_SleepMode", "getMaxBrightness success, maxBrightness = " + integer);
                } else {
                    ALog.d("POWER_SleepMode", "getMaxBrightness resId not exist, use default value = " + this.LIZIZ);
                }
                float f = integer;
                this.LIZJ = f / this.LIZIZ;
                this.LIZIZ = f;
                sb = new StringBuilder("maxBrightness = ");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.sle2.scr48", "gmaxbri", "java/lang/Exception", ProfileManager.VERSION);
                ALog.w("POWER_SleepMode", "getMaxBrightness error, use default value = " + this.LIZIZ);
                float f2 = 255;
                this.LIZJ = f2 / this.LIZIZ;
                this.LIZIZ = f2;
                sb = new StringBuilder("maxBrightness = ");
            }
            sb.append(this.LIZIZ);
            sb.append(", brightScale = ");
            sb.append(this.LIZJ);
            ALog.d("POWER_SleepMode", sb.toString());
        } catch (Throwable th) {
            float f3 = 255;
            this.LIZJ = f3 / this.LIZIZ;
            this.LIZIZ = f3;
            ALog.d("POWER_SleepMode", "maxBrightness = " + this.LIZIZ + ", brightScale = " + this.LIZJ);
            throw th;
        }
    }

    public static void LIZ(View view) {
        view.setKeepScreenOn(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
            }
        }
    }

    public final void LIZIZ(final float f, final Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBrightPercent, percent:");
        sb.append(f);
        sb.append(", activity:");
        sb.append(activity);
        sb.append(",lastPercent:");
        sb.append(f);
        ALog.d("POWER_SleepMode", StringBuilderCache.release(sb));
        if (this.LIZ != f && activity != null) {
            C20038213Lt.LIZ().LIZJ(new Runnable() { // from class: X.13Cp
                @Override // java.lang.Runnable
                public final void run() {
                    float f2;
                    C20014513Cq c20014513Cq = this.a;
                    Activity activity2 = activity;
                    float f3 = f;
                    c20014513Cq.getClass();
                    Window window = activity2.getWindow();
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    float f4 = attributes.screenBrightness;
                    if (f4 == f3) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setBrightPercent,same no need adjust percent:");
                        sb2.append(f3);
                        ALog.d("POWER_SleepMode", StringBuilderCache.release(sb2));
                        return;
                    }
                    int iLIZIZ = -1;
                    if (f3 != -1.0f) {
                        if (f4 != -1.0f) {
                            f2 = f3 * f4;
                        } else {
                            iLIZIZ = C13MF.LIZIZ();
                            f2 = (iLIZIZ / c20014513Cq.LIZIZ) * f3;
                        }
                    } else {
                        f2 = f3;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("real setBrightPercent, param:");
                    sb3.append(f3);
                    sb3.append(",current_param:");
                    sb3.append(f4);
                    sb3.append(",target_param:");
                    sb3.append(f2);
                    sb3.append(",currentBright:");
                    sb3.append(iLIZIZ);
                    sb3.append(", currentBrightPercent:");
                    sb3.append(iLIZIZ / c20014513Cq.LIZIZ);
                    ALog.d("POWER_SleepMode", StringBuilderCache.release(sb3));
                    attributes.screenBrightness = f2;
                    c20014513Cq.LIZ = f2;
                    window.setAttributes(attributes);
                }
            });
        }
    }

    public final void LIZJ(final Activity activity, final boolean z) {
        this.LIZLLL = Settings.System.getInt(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "screen_off_timeout", UserPublishActiveness.INVALID_VALUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setKeepScreenOn:");
        sb.append(z);
        sb.append(", activity:");
        sb.append(activity);
        ALog.d("POWER_SleepMode", StringBuilderCache.release(sb));
        if (activity != null) {
            C20038213Lt.LIZ().LIZJ(new Runnable() { // from class: X.0joC
                @Override // java.lang.Runnable
                public final void run() {
                    C20014513Cq c20014513Cq = this.a;
                    Activity activity2 = activity;
                    boolean z2 = z;
                    c20014513Cq.getClass();
                    Window window = activity2.getWindow();
                    if (window != null) {
                        System.currentTimeMillis();
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                        if (z2) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 128);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 128);
                            C20014513Cq.LIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("real setKeepScreenOn:");
                        sb2.append(z2);
                        sb2.append(", screen auto off time:");
                        sb2.append(c20014513Cq.LIZLLL);
                        ALog.d("POWER_SleepMode", StringBuilderCache.release(sb2));
                    }
                }
            });
        }
    }
}
