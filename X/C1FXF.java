package X;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.bubble.FixBubbleLayout;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FXF, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FXF extends PopupWindow implements C1FXH, C1FX8, C1FXA {
    public final Activity a;
    public final C1FXI b;
    public final C1FXD c;
    public final C1FXC d;
    public final C1FX7 e;

    @Override // X.C1FXA
    public final C1FXH LIZ() {
        return this.c;
    }

    @Override // X.C1FXA
    public final C1FX8 LIZIZ() {
        return this.d;
    }

    @Override // X.C1FXA
    public final Activity getActivity() {
        return this.a;
    }

    @Override // X.C1FX8
    public final FixBubbleLayout LIZJ() {
        return this.d.b;
    }

    @Override // X.C1FXH
    public final boolean LIZLLL() {
        return this.c.c;
    }

    @Override // X.C1FXH
    public final boolean LJ() {
        return this.c.b;
    }

    @Override // X.C1FXH
    public final int getBgColor() {
        return this.c.d;
    }

    @Override // X.C1FXH
    public final int getGravity() {
        return this.c.g;
    }

    public final int LJI() {
        return getContentView().getMeasuredHeight();
    }

    public final int LJII() {
        return getContentView().getMeasuredWidth();
    }

    @Override // android.widget.PopupWindow, X.C1FXA
    public final void dismiss() {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
    }

    @Override // X.C1FXH
    public final void setXOffset(int i) {
        this.c.e = i;
    }

    @Override // X.C1FXH
    public final void setYOffset(int i) {
        this.c.f = i;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FXI] */
    public C1FXF(Activity activity) {
        super(activity);
        final C1FXG c1fxg = (C1FXG) this;
        this.b = new Object(c1fxg) { // from class: X.1FXI
            public final C1FXF LIZ;

            {
                Intrinsics.checkNotNullParameter(c1fxg, "popupWindow");
                this.LIZ = c1fxg;
            }
        };
        this.c = new C1FXD(c1fxg);
        this.d = new C1FXC(c1fxg);
        this.e = new C1FX7(c1fxg);
        this.a = activity;
        C693020R0f.LIZ(activity, 3.0f);
        setWidth(-2);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(false);
        setClippingEnabled(false);
        setBackgroundDrawable(new ColorDrawable(0));
        setInputMethodMode(1);
        setSoftInputMode(16);
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LJFF(this, view, i, i2, i3);
                return;
            }
            ModalEventMonitor.record(2, getClass().getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LJFF(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.bub.bub4", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
            C728670SbO.LIZIZ().LIZ(e);
        }
    }

    public static void LJFF(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
