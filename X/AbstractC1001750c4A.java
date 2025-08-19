package X;

import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.NearbyHalfAnimFullDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0c4A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1001750c4A implements InterfaceC1001900c4P, InterfaceC1016570cS4, InterfaceC1002010c4a {
    public final InterfaceC983780bbB a;
    public final InterfaceC1001950c4U b;
    public final C1001780c4D c;
    public View d;
    public DuxImageView e;
    public View f;
    public NearbyHalfAnimFullDialog g;
    public Bitmap h;
    public final int i;

    public abstract void LIZIZ(View view, View view2, C1001780c4D c1001780c4D);

    @Override // X.InterfaceC1016570cS4
    public final void onDismiss() {
    }

    @Override // X.InterfaceC1016570cS4
    public final void onShow() {
    }

    @Override // X.InterfaceC1001900c4P
    public final int getPriority() {
        return this.i;
    }

    @Override // X.InterfaceC1016570cS4
    public final void onStart() {
        View animContainer;
        DuxImageView animImgView;
        NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog = this.g;
        View maskView = null;
        if (nearbyHalfAnimFullDialog != null) {
            animContainer = nearbyHalfAnimFullDialog.getAnimContainer();
        } else {
            animContainer = null;
        }
        this.d = animContainer;
        NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog2 = this.g;
        if (nearbyHalfAnimFullDialog2 != null) {
            animImgView = nearbyHalfAnimFullDialog2.getAnimImgView();
        } else {
            animImgView = null;
        }
        this.e = animImgView;
        NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog3 = this.g;
        if (nearbyHalfAnimFullDialog3 != null) {
            maskView = nearbyHalfAnimFullDialog3.getMaskView();
        }
        this.f = maskView;
        LIZJ();
    }

    @Override // X.InterfaceC1001900c4P
    public final InterfaceC1001900c4P x0() {
        if (this.c.LIZ.getHalfType() == NearbyHalfType.COMMON_HALF) {
            InterfaceC1001950c4U interfaceC1001950c4U = this.b;
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            return new C1001770c4C(interfaceC1001950c4U, application, this.c);
        }
        return null;
    }

    @Override // X.InterfaceC1001900c4P
    public final void F() {
        View contentView;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            this.b.LIZ(this, false);
            return;
        }
        if (this.c.LIZ.getAnimView() != null) {
            LIZJ();
            return;
        }
        NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog = new NearbyHalfAnimFullDialog(mainActivity, this);
        this.g = nearbyHalfAnimFullDialog;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(nearbyHalfAnimFullDialog);
            if (C547560LSt.LIZLLL(Boolean.valueOf(this.c.LIZ.needPreCapture()), false) && (contentView = this.c.LIZ.getContentView()) != null) {
                this.h = C1001760c4B.LIZ(contentView);
                View container = this.c.LIZ.getContainer();
                if (container != null) {
                    container.setVisibility(8);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.dis17.ani.com129", "doani3", "java/lang/Exception", ProfileManager.VERSION);
            this.b.LIZ(this, false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0119 A[PHI: r4 r6
      0x0119: PHI (r4v5 android.view.View) = (r4v4 android.view.View), (r4v6 android.view.View) binds: [B:56:0x00d7, B:72:0x0117] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r6v4 android.view.View) = (r6v3 android.view.View), (r6v5 android.view.View) binds: [B:56:0x00d7, B:72:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1001750c4A.LIZJ():void");
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC1001900c4P interfaceC1001900c4P) {
        return C1001930c4S.LIZ(this, interfaceC1001900c4P);
    }

    public final void LIZLLL(String errMsg) {
        Object objCreateFailure;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        try {
            NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog = this.g;
            if (nearbyHalfAnimFullDialog != null) {
                nearbyHalfAnimFullDialog.setDialogClickable(false);
            }
            NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog2 = this.g;
            if (nearbyHalfAnimFullDialog2 != null && (window = nearbyHalfAnimFullDialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                objCreateFailure = Boolean.valueOf(TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0c4O
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog3 = this.a.g;
                        if (nearbyHalfAnimFullDialog3 != null) {
                            nearbyHalfAnimFullDialog3.dismiss();
                        }
                    }
                }));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.dis17.ani.com129", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        this.b.LIZ(this, false);
    }

    public AbstractC1001750c4A(InterfaceC983780bbB c2Context, InterfaceC1001950c4U animCallback, C1001780c4D animConfig) {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(animCallback, "animCallback");
        Intrinsics.checkNotNullParameter(animConfig, "animConfig");
        this.a = c2Context;
        this.b = animCallback;
        this.c = animConfig;
        this.i = 1;
    }
}
