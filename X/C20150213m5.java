package X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeAutoRotateGuideExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeAutoRotateStyleExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeAutoRotateSwitchExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.optimize.FoldLandscapeOptExp;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13m5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20150213m5 implements C09BI {
    public C2385809Gj LIZIZ;
    public InterfaceC2385909Gk LIZJ;
    public volatile boolean LJ;
    public volatile Boolean LJFF;
    public volatile Boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final Context LIZ = AppContextManager.INSTANCE.getApplicationContext();
    public int LIZLLL = -1;

    @Override // X.C09BI
    public final boolean LIZIZ() {
        return Intrinsics.areEqual(LJIILJJIL(), Boolean.TRUE);
    }

    @Override // X.C09BI
    public final boolean LIZ() {
        if (!LJIIJ()) {
            return true;
        }
        return Intrinsics.areEqual(LJIIL(), Boolean.TRUE);
    }

    public final void LJII() {
        InterfaceC2385909Gk interfaceC2385909Gk;
        if (C23668099b.LJII && ((Boolean) LandscapeAutoRotateGuideExperiment.LIZ.getValue()).booleanValue() && (!C23668099b.LJIIIIZZ) && (interfaceC2385909Gk = this.LIZJ) != null) {
            interfaceC2385909Gk.LJIIIZ();
        }
    }

    public final String LJIIIIZZ() {
        int i = ConstantsKt.LIZ().getInt("enable_auto_rotate", 0);
        if (i != 1) {
            if (i != 2) {
                return "default";
            }
            return "sys_open";
        }
        return "user_bhv";
    }

    public final Boolean LJIILJJIL() {
        if (this.LJFF == null) {
            this.LJFF = Boolean.valueOf(LJIIIZ());
        }
        return this.LJFF;
    }

    public final boolean LJIILLIIL() {
        Lazy lazy = LandscapeAutoRotateStyleExperiment.LIZ;
        if (((Number) LandscapeAutoRotateStyleExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJIILIIL() {
        if (!((Boolean) FoldLandscapeOptExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if (!iFoldCommonServiceDelegate.isFoldDevice() || iFoldCommonServiceDelegate.getFoldStatus() <= 1) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIZ() {
        try {
            ContentResolver contentResolver = this.LIZ.getContentResolver();
            if (contentResolver != null) {
                if (Settings.System.getInt(contentResolver, "accelerometer_rotation") != 1) {
                    return false;
                }
                return true;
            }
        } catch (Settings.SettingNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.ent.lan17", "gsysena", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
        }
        return false;
    }

    public final boolean LJIIJ() {
        if (!LJIILLIIL()) {
            return false;
        }
        Lazy lazy = LandscapeAutoRotateSwitchExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            return false;
        }
        return true;
    }

    public final void LJIIJJI() {
        boolean z;
        this.LJFF = Boolean.valueOf(LJIIIZ());
        Boolean boolLJIILJJIL = LJIILJJIL();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLJIILJJIL, bool) && Intrinsics.areEqual(LJIIL(), bool)) {
            z = true;
        } else {
            z = false;
        }
        this.LJ = z;
    }

    public final Boolean LJIIL() {
        int i;
        if (this.LJI == null) {
            boolean z = false;
            if (((Number) LandscapeAutoRotateSwitchExperiment.LIZ.getValue()).intValue() == 1) {
                i = 1;
            } else {
                i = 0;
            }
            if (ConstantsKt.LIZ().getInt("enable_auto_rotate", i) >= 1) {
                z = true;
            }
            this.LJI = Boolean.valueOf(z);
        }
        return this.LJI;
    }

    public final void LJI() {
        boolean z;
        Boolean boolLJIILJJIL = LJIILJJIL();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLJIILJJIL, bool) && Intrinsics.areEqual(LJIIL(), bool)) {
            z = true;
        } else {
            z = false;
        }
        this.LJ = z;
        if (this.LJ) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new C2385809Gj(this, this.LIZ);
            }
            InterfaceC2385909Gk interfaceC2385909Gk = this.LIZJ;
            if (interfaceC2385909Gk != null) {
                LIZLLL(interfaceC2385909Gk);
                return;
            }
            return;
        }
        C2385809Gj c2385809Gj = this.LIZIZ;
        if (c2385809Gj == null || c2385809Gj.LJ == null || !c2385809Gj.LIZJ) {
            return;
        }
        c2385809Gj.LIZIZ.unregisterListener(c2385809Gj.LJFF);
        c2385809Gj.LIZJ = false;
    }

    public final void LJIILL(boolean z) {
        if (z) {
            this.LJIIIIZZ = true;
        } else {
            this.LJIIIZ = true;
        }
    }

    @Override // X.C09BI
    public final void LJ(InterfaceC2385909Gk callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Intrinsics.areEqual(this.LIZJ, callback)) {
            return;
        }
        this.LIZJ = null;
        C2385809Gj c2385809Gj = this.LIZIZ;
        if (c2385809Gj != null && c2385809Gj.LJ != null && c2385809Gj.LIZJ) {
            c2385809Gj.LIZIZ.unregisterListener(c2385809Gj.LJFF);
            c2385809Gj.LIZJ = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.13m8] */
    @Override // X.C09BI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.InterfaceC2385909Gk r18) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20150213m5.LIZLLL(X.09Gk):void");
    }

    public static void LJFF(ContentResolver contentResolver, Uri uri, C20150513m8 c20150513m8) {
        CallbackContextCarrier.captureAndSet(c20150513m8);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.FALSE, c20150513m8};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1439084045);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, false, c20150513m8);
    }

    @Override // X.C09BI
    public final void LIZJ(boolean z, boolean z2, boolean z3) {
        if (!LJIIJ()) {
            return;
        }
        this.LJI = Boolean.valueOf(z);
        if (z) {
            if (z2) {
                C23668099b.LJII = false;
                ConstantsKt.LIZ().storeInt("enable_auto_rotate", 1);
            } else {
                C23668099b.LJII = true;
                ConstantsKt.LIZ().storeInt("enable_auto_rotate", 2);
                return;
            }
        } else {
            C23668099b.LJII = false;
            ConstantsKt.LIZ().storeInt("enable_auto_rotate", 0);
            if (!z2) {
                return;
            }
        }
        LJI();
        if (z) {
            if (!Intrinsics.areEqual(LJIILJJIL(), Boolean.TRUE) && ((Boolean) LandscapeAutoRotateGuideExperiment.LIZ.getValue()).booleanValue()) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "手机「自动旋转」解锁后可生效", null, null, 0, true, null, false, 220, null);
                return;
            } else {
                if (!z3) {
                    return;
                }
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "已开启画面自动旋转", null, null, 0, true, null, false, 220, null);
                return;
            }
        }
        if (!z3) {
            return;
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "已关闭画面自动旋转", null, null, 0, true, null, false, 220, null);
    }
}
