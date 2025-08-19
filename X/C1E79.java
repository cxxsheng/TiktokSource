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
import com.bytedance.android.shopping.store.utils.screenAdapt.DisplayMetricsInfo;
import com.bytedance.android.shopping.store.utils.screenAdapt.unit.Subunits;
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

/* renamed from: X.1E79, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E79 {
    public static final C1E79 LJIJ = new C1E79();
    public static final boolean LJIJI;
    public static final C1E79 LJIJJ;
    public Application LIZ;
    public int LJ;
    public float LJFF;
    public float LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public C2272671Dqg LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public Field LJIILLIIL;
    public InterfaceC2272691Dqi LJIIZILJ;
    public final C1E7M LIZIZ = new Object() { // from class: X.1E7M
    };
    public final C1E7I LIZJ = new C1E7I();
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.ut.scr4.aut39", "finclabclana", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            z = false;
        }
        LJIJI = z;
        LJIJJ = LJIJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.1Dqh] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.1Dqg, android.app.Application$ActivityLifecycleCallbacks] */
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
            if (LJIJJ.LIZJ.LIZ == Subunits.NONE) {
                this.LJII = 360;
                this.LJIIIIZZ = 640;
            } else {
                this.LJII = 1080;
                this.LJIIIIZZ = 1920;
            }
            application.getResources().getConfiguration();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.ut.scr4.uti.scr55", "gstabarhe", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LJIIJJI = dimensionPixelSize;
            this.LIZLLL = displayMetrics.density;
            this.LJ = displayMetrics.densityDpi;
            this.LJFF = displayMetrics.scaledDensity;
            this.LJI = displayMetrics.xdpi;
            application.registerComponentCallbacks(new ComponentCallbacks() { // from class: X.1E7E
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
                    C1E79 c1e79 = this.a;
                    int[] iArr2 = iArr;
                    c1e79.LJIIIZ = iArr2[0];
                    c1e79.LJIIJ = iArr2[1];
                }
            });
            final InterfaceC2272661Dqf interfaceC2272661Dqf = new InterfaceC2272661Dqf() { // from class: X.1E7A
                @Override // X.InterfaceC2272661Dqf
                public final void LIZ(Activity activity, Object target) {
                    float f;
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cancelAdapt：");
                    sb.append(target.getClass().getSimpleName());
                    sb.append(";;");
                    boolean z = target instanceof C1E7K;
                    sb.append(z);
                    C614840NxH.LIZ(StringBuilderCache.release(sb));
                    if (z) {
                        C614840NxH.LIZ("cancelAdapt::true");
                        C1E79 c1e79 = C1E79.LJIJJ;
                        float f2 = c1e79.LJI;
                        int i3 = C1E7G.LIZ[c1e79.LIZJ.LIZ.ordinal()];
                        if (i3 != 1) {
                            if (i3 == 2) {
                                f = 25.4f;
                            }
                            C1E7B.LIZIZ(activity, c1e79.LIZLLL, c1e79.LJ, c1e79.LJFF, f2);
                            c1e79.LIZJ.getClass();
                            c1e79.LIZJ.getClass();
                        }
                        f = 72.0f;
                        f2 /= f;
                        C1E7B.LIZIZ(activity, c1e79.LIZLLL, c1e79.LJ, c1e79.LJFF, f2);
                        c1e79.LIZJ.getClass();
                        c1e79.LIZJ.getClass();
                    }
                }

                @Override // X.InterfaceC2272661Dqf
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
                    C1E79 c1e79 = C1E79.LJIJJ;
                    c1e79.LIZIZ.getClass();
                    if (target instanceof C1E7K) {
                        C1E7K c1e7k = (C1E7K) target;
                        if (c1e7k.getSizeInDp() > 0.0f) {
                            float sizeInDp = c1e7k.getSizeInDp();
                            if (sizeInDp <= 0.0f) {
                                if (c1e7k.isBaseOnWidth()) {
                                    i7 = c1e79.LJII;
                                } else {
                                    i7 = c1e79.LJIIIIZZ;
                                }
                                sizeInDp = i7;
                            }
                            boolean zIsBaseOnWidth = c1e7k.isBaseOnWidth();
                            c1e79.LIZJ.getClass();
                            if (zIsBaseOnWidth) {
                                iLIZ = c1e79.LJIIIZ;
                            } else {
                                iLIZ = c1e79.LIZ();
                            }
                            int iRoundToInt = MathKt__MathJVMKt.roundToInt((sizeInDp + sizeInDp + iLIZ) * c1e79.LJFF) & 1073741823;
                            if (zIsBaseOnWidth) {
                                i3 = iRoundToInt | 1073741824;
                            } else {
                                i3 = iRoundToInt & (-1073741825);
                            }
                            if (c1e79.LJIIL) {
                                i4 = i3 | Integer.MIN_VALUE;
                            } else {
                                i4 = i3 & UserPublishActiveness.INVALID_VALUE;
                            }
                            SparseArray<DisplayMetricsInfo> sparseArray = C1E7B.LIZ;
                            DisplayMetricsInfo displayMetricsInfo = sparseArray.get(i4);
                            if (displayMetricsInfo == null) {
                                if (zIsBaseOnWidth) {
                                    iLIZ3 = c1e79.LJIIIZ;
                                } else {
                                    iLIZ3 = c1e79.LIZ();
                                }
                                f = (iLIZ3 * 1.0f) / sizeInDp;
                                f2 = f * ((c1e79.LJFF * 1.0f) / c1e79.LIZLLL);
                                int i8 = (int) (BalanceExecutionNormalLow.ID * f);
                                i6 = (int) (c1e79.LJIIIZ / f);
                                iLIZ2 = (int) (c1e79.LIZ() / f);
                                if (zIsBaseOnWidth) {
                                    iLIZ4 = c1e79.LJIIIZ;
                                } else {
                                    iLIZ4 = c1e79.LIZ();
                                }
                                f3 = (iLIZ4 * 1.0f) / sizeInDp;
                                i5 = i8;
                                sparseArray.put(i4, new DisplayMetricsInfo(f, f2, f3, i8, i6, iLIZ2));
                            } else {
                                f = displayMetricsInfo.a;
                                i5 = displayMetricsInfo.b;
                                f2 = displayMetricsInfo.c;
                                f3 = displayMetricsInfo.d;
                                i6 = displayMetricsInfo.e;
                                iLIZ2 = displayMetricsInfo.f;
                            }
                            C1E7B.LIZIZ(activity, f, i5, f2, f3);
                            c1e79.LIZJ.getClass();
                            c1e79.LIZJ.getClass();
                            Locale locale = Locale.ENGLISH;
                            Object[] objArr = new Object[13];
                            objArr[0] = activity.getClass().getName();
                            objArr[1] = activity.getClass().getSimpleName();
                            objArr[2] = Boolean.valueOf(zIsBaseOnWidth);
                            if (zIsBaseOnWidth) {
                                str = "designWidthInDp";
                            } else {
                                str = "designHeightInDp";
                            }
                            objArr[3] = str;
                            objArr[4] = Float.valueOf(sizeInDp);
                            if (zIsBaseOnWidth) {
                                str2 = "designWidthInSubunits";
                            } else {
                                str2 = "designHeightInSubunits";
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
                            C614840NxH.LIZ(str3);
                        }
                    }
                }
            };
            final ?? r1 = new InterfaceC2272661Dqf(interfaceC2272661Dqf) { // from class: X.1Dqh
                public final InterfaceC2272661Dqf LIZ;

                {
                    this.LIZ = interfaceC2272661Dqf;
                }

                @Override // X.InterfaceC2272661Dqf
                public final void LIZ(Activity activity, Object target) {
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    InterfaceC2272661Dqf interfaceC2272661Dqf2 = this.LIZ;
                    if (interfaceC2272661Dqf2 != null) {
                        interfaceC2272661Dqf2.LIZ(activity, target);
                    }
                }

                @Override // X.InterfaceC2272661Dqf
                public final void LIZIZ(Activity activity, Object target) {
                    InterfaceC2272691Dqi interfaceC2272691Dqi;
                    InterfaceC2272691Dqi interfaceC2272691Dqi2;
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C1E79 c1e79 = C1E79.LJIJ;
                    InterfaceC2272691Dqi interfaceC2272691Dqi3 = C1E79.LJIJJ.LJIIZILJ;
                    if (interfaceC2272691Dqi3 != null) {
                        interfaceC2272691Dqi3.LIZIZ(activity, target);
                    }
                    boolean z = target instanceof InterfaceC2272691Dqi;
                    if (z && (interfaceC2272691Dqi2 = (InterfaceC2272691Dqi) target) != null) {
                        interfaceC2272691Dqi2.LIZIZ(activity, target);
                    }
                    InterfaceC2272661Dqf interfaceC2272661Dqf2 = this.LIZ;
                    if (interfaceC2272661Dqf2 != null) {
                        interfaceC2272661Dqf2.LIZIZ(activity, target);
                    }
                    if (z && (interfaceC2272691Dqi = (InterfaceC2272691Dqi) target) != null) {
                        interfaceC2272691Dqi.LIZ(activity, target);
                    }
                    if (interfaceC2272691Dqi3 != null) {
                        interfaceC2272691Dqi3.LIZ(activity, target);
                    }
                }
            };
            ?? r3 = new Application.ActivityLifecycleCallbacks(r1) { // from class: X.1Dqg
                public final InterfaceC2272661Dqf a;
                public final C2272651Dqe b;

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
                    InterfaceC2272661Dqf interfaceC2272661Dqf2 = this.a;
                    if (interfaceC2272661Dqf2 != null) {
                        interfaceC2272661Dqf2.LIZ(activity, activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    InterfaceC2272661Dqf interfaceC2272661Dqf2 = this.a;
                    if (interfaceC2272661Dqf2 != null) {
                        interfaceC2272661Dqf2.LIZIZ(activity, activity);
                    }
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [X.1Dqe] */
                {
                    this.a = r1;
                    if (C1E79.LJIJI) {
                        this.b = new FragmentManager.FragmentLifecycleCallbacks(r1) { // from class: X.1Dqe
                            public final InterfaceC2272661Dqf a;

                            {
                                this.a = r1;
                            }

                            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                            public final void onFragmentPaused(FragmentManager fm, Fragment f) {
                                InterfaceC2272661Dqf interfaceC2272661Dqf2;
                                Intrinsics.checkNotNullParameter(fm, "fm");
                                Intrinsics.checkNotNullParameter(f, "f");
                                super.onFragmentPaused(fm, f);
                                if (this.a != null) {
                                    FragmentActivity activity = f.getActivity();
                                    if ((activity instanceof Activity) && activity != null && (interfaceC2272661Dqf2 = this.a) != null) {
                                        interfaceC2272661Dqf2.LIZ(activity, f);
                                    }
                                }
                            }

                            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                            public final void onFragmentResumed(FragmentManager fm, Fragment f) {
                                InterfaceC2272661Dqf interfaceC2272661Dqf2;
                                Intrinsics.checkNotNullParameter(fm, "fm");
                                Intrinsics.checkNotNullParameter(f, "f");
                                super.onFragmentResumed(fm, f);
                                if (this.a != null) {
                                    FragmentActivity activity = f.getActivity();
                                    if ((activity instanceof Activity) && activity != null && (interfaceC2272661Dqf2 = this.a) != null) {
                                        interfaceC2272661Dqf2.LIZIZ(activity, f);
                                    }
                                }
                            }

                            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                            public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                                InterfaceC2272661Dqf interfaceC2272661Dqf2;
                                Intrinsics.checkNotNullParameter(fm, "fm");
                                Intrinsics.checkNotNullParameter(f, "f");
                                super.onFragmentCreated(fm, f, bundle);
                                if (this.a != null) {
                                    FragmentActivity activity = f.getActivity();
                                    if ((activity instanceof Activity) && activity != null && (interfaceC2272661Dqf2 = this.a) != null) {
                                        interfaceC2272661Dqf2.LIZIZ(activity, f);
                                    }
                                }
                            }
                        };
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    C2272651Dqe c2272651Dqe;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C1E79 c1e79 = C1E79.LJIJ;
                    if (C1E79.LJIJJ.LJIILJJIL && (c2272651Dqe = this.b) != null && (activity instanceof FragmentActivity)) {
                        ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(c2272651Dqe, true);
                    }
                    InterfaceC2272661Dqf interfaceC2272661Dqf2 = this.a;
                    if (interfaceC2272661Dqf2 != null) {
                        interfaceC2272661Dqf2.LIZIZ(activity, activity);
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
            C614840NxH.LIZ(StringBuilderCache.release(sb));
            if (Intrinsics.areEqual("MiuiResources", application.getResources().getClass().getSimpleName()) || Intrinsics.areEqual("XResources", application.getResources().getClass().getSimpleName())) {
                this.LJIILL = true;
                try {
                    Field declaredField = Resources.class.getDeclaredField("mTmpMetrics");
                    this.LJIILLIIL = declaredField;
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.ut.scr4.aut50", "in", "java/lang/Exception", ProfileManager.VERSION);
                    this.LJIILLIIL = null;
                }
            }
        }
    }
}
