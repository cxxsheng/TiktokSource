package X;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.window.base.shop.screenAdapt.WindowDisplayMetricsInfo;
import com.bytedance.android.ec.window.base.shop.screenAdapt.unit.WindowSubunits;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1E78, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E78 {
    public static final C1E78 LJIJ = new C1E78();
    public static final boolean LJIJI;
    public static final C1E78 LJIJJ;
    public Application LIZ;
    public int LJ;
    public float LJFF;
    public float LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public C2272611Dqa LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public Field LJIILLIIL;
    public InterfaceC2272631Dqc LJIIZILJ;
    public final C1E7L LIZIZ = new Object() { // from class: X.1E7L
    };
    public final C1E7H LIZJ = new C1E7H();
    public float LIZLLL = -1.0f;
    public boolean LJIIL = true;

    public final int LIZ() {
        if (this.LJIIL) {
            return this.LJIIJ;
        }
        return this.LJIIJ - this.LJIIJJI;
    }

    static {
        boolean z;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.fragment.app.FragmentActivity");
            z = true;
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sho1.scr4.WindowAutoSizeConfig$Companion", "finclabclana", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            z = false;
        }
        LJIJI = z;
        LJIJJ = LJIJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.1Dqb] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.1Dqa, android.app.Application$ActivityLifecycleCallbacks] */
    public final void LIZIZ(Application application) throws NoSuchFieldException, Resources.NotFoundException, SecurityException {
        Display defaultDisplay;
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(application, "application");
        int dimensionPixelSize = 0;
        if (this.LIZLLL == -1.0f) {
            this.LIZ = application;
            DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration(), "getConfiguration(...)");
            if (LJIJJ.LIZJ.LIZ == WindowSubunits.NONE) {
                this.LJII = 360;
                this.LJIIIIZZ = 640;
            } else {
                this.LJII = 1080;
                this.LJIIIIZZ = 1920;
            }
            PluginResourcesKt.pluginResources(application).getConfiguration();
            final int[] iArr = new int[2];
            Object systemService = application.getSystemService("window");
            if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
                defaultDisplay = windowManager.getDefaultDisplay();
            } else {
                defaultDisplay = null;
            }
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics2);
            }
            int i = displayMetrics2.widthPixels;
            iArr[0] = i;
            int i2 = displayMetrics2.heightPixels;
            iArr[1] = i2;
            this.LJIIIZ = i;
            this.LJIIJ = i2;
            try {
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "status_bar_height", "dimen", "android");
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                    dimensionPixelSize = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                }
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sho1.scr4.uti.WindowScreenUtils", "gstabarhe", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LJIIJJI = dimensionPixelSize;
            this.LIZLLL = displayMetrics.density;
            this.LJ = displayMetrics.densityDpi;
            this.LJFF = displayMetrics.scaledDensity;
            this.LJI = displayMetrics.xdpi;
            application.registerComponentCallbacks(new ComponentCallbacks() { // from class: X.1E7D
                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                }

                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration newConfig) {
                    Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                    if (newConfig.fontScale > 0.0f) {
                        this.a.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity;
                    }
                    this.a.getClass();
                    C1E78 c1e78 = this.a;
                    int[] iArr2 = iArr;
                    c1e78.LJIIIZ = iArr2[0];
                    c1e78.LJIIJ = iArr2[1];
                }
            });
            final InterfaceC2272601DqZ interfaceC2272601DqZ = new InterfaceC2272601DqZ() { // from class: X.1E77
                @Override // X.InterfaceC2272601DqZ
                public final void LIZ(Activity activity, Object target) {
                    float f;
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cancelAdapt：");
                    sb.append(target.getClass().getSimpleName());
                    sb.append(";;");
                    boolean z = target instanceof C1E7J;
                    sb.append(z);
                    C614830NxG.LIZ(StringBuilderCache.release(sb));
                    if (z) {
                        C614830NxG.LIZ("cancelAdapt::true");
                        C1E78 c1e78 = C1E78.LJIJJ;
                        float f2 = c1e78.LJI;
                        int i3 = C1E7F.LIZ[c1e78.LIZJ.LIZ.ordinal()];
                        if (i3 != 1) {
                            if (i3 == 2) {
                                f = 25.4f;
                            }
                            C1E7C.LIZIZ(activity, c1e78.LIZLLL, c1e78.LJ, c1e78.LJFF, f2);
                            c1e78.LIZJ.getClass();
                            c1e78.LIZJ.getClass();
                        }
                        f = 72.0f;
                        f2 /= f;
                        C1E7C.LIZIZ(activity, c1e78.LIZLLL, c1e78.LJ, c1e78.LJFF, f2);
                        c1e78.LIZJ.getClass();
                        c1e78.LIZJ.getClass();
                    }
                }

                @Override // X.InterfaceC2272601DqZ
                public final void LIZIZ(Activity activity, Object target) {
                    int iLIZ;
                    int i3;
                    int i4;
                    float f;
                    int i5;
                    float f2;
                    float f3;
                    int i6;
                    int iLIZ2;
                    String str;
                    String str2;
                    int iLIZ3;
                    int iLIZ4;
                    int i7;
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C1E78 c1e78 = C1E78.LJIJJ;
                    c1e78.LIZIZ.getClass();
                    if (target instanceof C1E7J) {
                        C1E7J c1e7j = (C1E7J) target;
                        if (c1e7j.getSizeInDp() > 0.0f) {
                            float sizeInDp = c1e7j.getSizeInDp();
                            if (sizeInDp <= 0.0f) {
                                if (c1e7j.isBaseOnWidth()) {
                                    i7 = c1e78.LJII;
                                } else {
                                    i7 = c1e78.LJIIIIZZ;
                                }
                                sizeInDp = i7;
                            }
                            boolean zIsBaseOnWidth = c1e7j.isBaseOnWidth();
                            c1e78.LIZJ.getClass();
                            if (zIsBaseOnWidth) {
                                iLIZ = c1e78.LJIIIZ;
                            } else {
                                iLIZ = c1e78.LIZ();
                            }
                            int iRoundToInt = MathKt__MathJVMKt.roundToInt((sizeInDp + sizeInDp + iLIZ) * c1e78.LJFF) & 1073741823;
                            if (zIsBaseOnWidth) {
                                i3 = iRoundToInt | 1073741824;
                            } else {
                                i3 = iRoundToInt & (-1073741825);
                            }
                            if (c1e78.LJIIL) {
                                i4 = i3 | Integer.MIN_VALUE;
                            } else {
                                i4 = i3 & UserPublishActiveness.INVALID_VALUE;
                            }
                            SparseArray<WindowDisplayMetricsInfo> sparseArray = C1E7C.LIZ;
                            WindowDisplayMetricsInfo windowDisplayMetricsInfo = sparseArray.get(i4);
                            if (windowDisplayMetricsInfo == null) {
                                if (zIsBaseOnWidth) {
                                    iLIZ3 = c1e78.LJIIIZ;
                                } else {
                                    iLIZ3 = c1e78.LIZ();
                                }
                                f = (iLIZ3 * 1.0f) / sizeInDp;
                                f2 = f * ((c1e78.LJFF * 1.0f) / c1e78.LIZLLL);
                                int i8 = (int) (BalanceExecutionNormalLow.ID * f);
                                i6 = (int) (c1e78.LJIIIZ / f);
                                iLIZ2 = (int) (c1e78.LIZ() / f);
                                if (zIsBaseOnWidth) {
                                    iLIZ4 = c1e78.LJIIIZ;
                                } else {
                                    iLIZ4 = c1e78.LIZ();
                                }
                                f3 = (iLIZ4 * 1.0f) / sizeInDp;
                                i5 = i8;
                                sparseArray.put(i4, new WindowDisplayMetricsInfo(f, f2, f3, i8, i6, iLIZ2));
                            } else {
                                f = windowDisplayMetricsInfo.a;
                                i5 = windowDisplayMetricsInfo.b;
                                f2 = windowDisplayMetricsInfo.c;
                                f3 = windowDisplayMetricsInfo.d;
                                i6 = windowDisplayMetricsInfo.e;
                                iLIZ2 = windowDisplayMetricsInfo.f;
                            }
                            C1E7C.LIZIZ(activity, f, i5, f2, f3);
                            c1e78.LIZJ.getClass();
                            c1e78.LIZJ.getClass();
                            try {
                                Locale locale = Locale.ENGLISH;
                                Object[] objArr = new Object[13];
                                objArr[0] = activity.getClass().getName();
                                objArr[1] = activity.getClass().getSimpleName();
                                objArr[2] = Boolean.valueOf(zIsBaseOnWidth);
                                if (!zIsBaseOnWidth) {
                                    str = "designHeightInDp";
                                } else {
                                    str = "designWidthInDp";
                                }
                                objArr[3] = str;
                                objArr[4] = Float.valueOf(sizeInDp);
                                if (!zIsBaseOnWidth) {
                                    str2 = "designHeightInSubunits";
                                } else {
                                    str2 = "designWidthInSubunits";
                                }
                                objArr[5] = str2;
                                objArr[6] = Float.valueOf(sizeInDp);
                                objArr[7] = Float.valueOf(f);
                                objArr[8] = Float.valueOf(f2);
                                objArr[9] = Integer.valueOf(i5);
                                objArr[10] = Float.valueOf(f3);
                                objArr[11] = Integer.valueOf(i6);
                                objArr[12] = Integer.valueOf(iLIZ2);
                                String str3 = String.format(locale, "The %s has been adapted! \n%s Info: isBaseOnWidth = %s, %s = %f, %s = %f, targetDensity = %f, targetScaledDensity = %f, targetDensityDpi = %d, targetXdpi = %f, targetScreenWidthDp = %d, targetScreenHeightDp = %d", Arrays.copyOf(objArr, 13));
                                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                                C614830NxG.LIZ(str3);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.sho1.scr4.WindowAutoSize", "autoConvertDensity", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            };
            final ?? r1 = new InterfaceC2272601DqZ(interfaceC2272601DqZ) { // from class: X.1Dqb
                public final InterfaceC2272601DqZ LIZ;

                {
                    this.LIZ = interfaceC2272601DqZ;
                }

                @Override // X.InterfaceC2272601DqZ
                public final void LIZ(Activity activity, Object target) {
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    InterfaceC2272601DqZ interfaceC2272601DqZ2 = this.LIZ;
                    if (interfaceC2272601DqZ2 != null) {
                        interfaceC2272601DqZ2.LIZ(activity, target);
                    }
                }

                @Override // X.InterfaceC2272601DqZ
                public final void LIZIZ(Activity activity, Object target) {
                    InterfaceC2272631Dqc interfaceC2272631Dqc;
                    InterfaceC2272631Dqc interfaceC2272631Dqc2;
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C1E78 c1e78 = C1E78.LJIJ;
                    InterfaceC2272631Dqc interfaceC2272631Dqc3 = C1E78.LJIJJ.LJIIZILJ;
                    if (interfaceC2272631Dqc3 != null) {
                        interfaceC2272631Dqc3.LIZIZ(activity, target);
                    }
                    boolean z = target instanceof InterfaceC2272631Dqc;
                    if (z && (interfaceC2272631Dqc2 = (InterfaceC2272631Dqc) target) != null) {
                        interfaceC2272631Dqc2.LIZIZ(activity, target);
                    }
                    InterfaceC2272601DqZ interfaceC2272601DqZ2 = this.LIZ;
                    if (interfaceC2272601DqZ2 != null) {
                        interfaceC2272601DqZ2.LIZIZ(activity, target);
                    }
                    if (z && (interfaceC2272631Dqc = (InterfaceC2272631Dqc) target) != null) {
                        interfaceC2272631Dqc.LIZ(activity, target);
                    }
                    if (interfaceC2272631Dqc3 != null) {
                        interfaceC2272631Dqc3.LIZ(activity, target);
                    }
                }
            };
            ?? r3 = new Application.ActivityLifecycleCallbacks(r1) { // from class: X.1Dqa
                public final InterfaceC2272601DqZ a;
                public final C2272591DqY b;

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    InterfaceC2272601DqZ interfaceC2272601DqZ2 = this.a;
                    if (interfaceC2272601DqZ2 != null) {
                        interfaceC2272601DqZ2.LIZ(activity, activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    InterfaceC2272601DqZ interfaceC2272601DqZ2 = this.a;
                    if (interfaceC2272601DqZ2 != null) {
                        interfaceC2272601DqZ2.LIZIZ(activity, activity);
                    }
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [X.1DqY] */
                {
                    this.a = r1;
                    if (C1E78.LJIJI) {
                        this.b = new FragmentManager.FragmentLifecycleCallbacks(r1) { // from class: X.1DqY
                            public final InterfaceC2272601DqZ a;

                            {
                                this.a = r1;
                            }

                            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                            public final void onFragmentPaused(FragmentManager fm, Fragment f) {
                                InterfaceC2272601DqZ interfaceC2272601DqZ2;
                                Intrinsics.checkNotNullParameter(fm, "fm");
                                Intrinsics.checkNotNullParameter(f, "f");
                                super.onFragmentPaused(fm, f);
                                if (this.a != null) {
                                    FragmentActivity activity = f.getActivity();
                                    if ((activity instanceof Activity) && activity != null && (interfaceC2272601DqZ2 = this.a) != null) {
                                        interfaceC2272601DqZ2.LIZ(activity, f);
                                    }
                                }
                            }

                            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                            public final void onFragmentResumed(FragmentManager fm, Fragment f) {
                                InterfaceC2272601DqZ interfaceC2272601DqZ2;
                                Intrinsics.checkNotNullParameter(fm, "fm");
                                Intrinsics.checkNotNullParameter(f, "f");
                                super.onFragmentResumed(fm, f);
                                if (this.a != null) {
                                    FragmentActivity activity = f.getActivity();
                                    if ((activity instanceof Activity) && activity != null && (interfaceC2272601DqZ2 = this.a) != null) {
                                        interfaceC2272601DqZ2.LIZIZ(activity, f);
                                    }
                                }
                            }

                            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                            public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                                InterfaceC2272601DqZ interfaceC2272601DqZ2;
                                Intrinsics.checkNotNullParameter(fm, "fm");
                                Intrinsics.checkNotNullParameter(f, "f");
                                super.onFragmentCreated(fm, f, bundle);
                                if (this.a != null) {
                                    FragmentActivity activity = f.getActivity();
                                    if ((activity instanceof Activity) && activity != null && (interfaceC2272601DqZ2 = this.a) != null) {
                                        interfaceC2272601DqZ2.LIZIZ(activity, f);
                                    }
                                }
                            }
                        };
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    C2272591DqY c2272591DqY;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C1E78 c1e78 = C1E78.LJIJ;
                    if (C1E78.LJIJJ.LJIILJJIL && (c2272591DqY = this.b) != null && (activity instanceof FragmentActivity)) {
                        ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(c2272591DqY, true);
                    }
                    InterfaceC2272601DqZ interfaceC2272601DqZ2 = this.a;
                    if (interfaceC2272601DqZ2 != null) {
                        interfaceC2272601DqZ2.LIZIZ(activity, activity);
                    }
                }
            };
            this.LJIILIIL = r3;
            application.registerActivityLifecycleCallbacks(r3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initDensity = ");
            sb.append(this.LIZLLL);
            sb.append(", initScaledDensity = ");
            sb.append(this.LJFF);
            sb.append(",callback:");
            sb.append(this.LJIILIIL);
            C614830NxG.LIZ(StringBuilderCache.release(sb));
            if (Intrinsics.areEqual("MiuiResources", PluginResourcesKt.pluginResources(application).getClass().getSimpleName()) || Intrinsics.areEqual("XResources", PluginResourcesKt.pluginResources(application).getClass().getSimpleName())) {
                this.LJIILL = true;
                try {
                    Field declaredField = Resources.class.getDeclaredField("mTmpMetrics");
                    this.LJIILLIIL = declaredField;
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.sho1.scr4.WindowAutoSizeConfig", "in", "java/lang/Exception", ProfileManager.VERSION);
                    this.LJIILLIIL = null;
                }
            }
        }
    }
}
