package X;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Smo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC735750Smo extends PopupWindow implements C0SYX, InterfaceC726950SWs, C0SYV {
    public final Activity a;
    public final C735800Smt b;
    public final C735780Smr c;
    public final C0SYW d;
    public final C0SYS e;

    @Override // X.C0SYV
    public final C0SYX LIZ() {
        return this.c;
    }

    @Override // X.C0SYV
    public final InterfaceC726950SWs LIZIZ() {
        return this.d;
    }

    @Override // X.C0SYV
    public final Activity getActivity() {
        return this.a;
    }

    @Override // X.InterfaceC726950SWs
    public final FixBubbleLayout LIZJ() {
        return this.d.b;
    }

    @Override // X.C0SYX
    public final boolean LIZLLL() {
        return this.c.c;
    }

    @Override // X.C0SYX
    public final boolean LJ() {
        return this.c.b;
    }

    public final int LJIIIIZZ() {
        return this.c.h;
    }

    @Override // X.C0SYX
    public final int getBgColor() {
        return this.c.d;
    }

    @Override // X.C0SYX
    public final int getGravity() {
        return this.c.g;
    }

    public final int LJIIIZ() {
        return getContentView().getMeasuredHeight();
    }

    public final int LJIIJ() {
        return getContentView().getMeasuredWidth();
    }

    @Override // android.widget.PopupWindow, X.C0SYV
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

    public final void LJI() {
        C0SYS c0sys = this.e;
        if (!c0sys.LIZJ) {
            c0sys.LIZ(c0sys.LIZ.LIZ().getGravity(), false);
            TimonTransmit.android_view_View_removeCallbacks(c0sys.LIZ.getContentView(), c0sys.LJII);
            c0sys.LIZ.LIZ().setXOffset(0);
            c0sys.LIZ.LIZ().setYOffset(0);
        }
    }

    public final void LJIIJJI() {
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(getContentView().getContext()), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenHeight(getContentView().getContext()), Integer.MIN_VALUE));
    }

    public final void LJII() {
        C0SYS c0sys = this.e;
        if (!c0sys.LIZJ) {
            FixBubbleLayout fixBubbleLayoutLIZJ = c0sys.LIZ.LIZIZ().LIZJ();
            if (fixBubbleLayoutLIZJ != null) {
                fixBubbleLayoutLIZJ.setVisibility(8);
            }
            C0SYR c0syr = c0sys.LIZIZ;
            if (c0syr != null) {
                c0syr.onDestroy();
            }
            TimonTransmit.android_view_View_removeCallbacks(c0sys.LIZ.getContentView(), c0sys.LJII);
            c0sys.LIZ.LIZ().setXOffset(0);
            c0sys.LIZ.LIZ().setYOffset(0);
            c0sys.LIZ.dismiss();
        }
    }

    public final void LJIIL(int i) {
        this.c.h = i;
    }

    @Override // X.C0SYX
    public final void setXOffset(int i) {
        this.c.e = i;
    }

    @Override // X.C0SYX
    public final void setYOffset(int i) {
        this.c.f = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(int r5) {
        /*
            r4 = this;
            X.0Smr r1 = r4.c
            r1.g = r5
            X.0SYV r0 = r1.a
            X.0SWs r0 = r0.LIZIZ()
            com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout r3 = r0.LIZJ()
            if (r3 == 0) goto L24
            int r2 = r1.g
            r1 = 3
            if (r2 == r1) goto L27
            r0 = 5
            if (r2 == r0) goto L25
            r0 = 48
            if (r2 == r0) goto L21
            r0 = 80
            if (r2 != r0) goto L25
            r1 = 0
        L21:
            r3.setBubbleOrientation(r1)
        L24:
            return
        L25:
            r1 = 1
            goto L21
        L27:
            r1 = 2
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC735750Smo.LJIILIIL(int):void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Smt] */
    public AbstractC735750Smo(Activity activity) {
        super(activity);
        this.b = new Object(this) { // from class: X.0Smt
            public final AbstractC735750Smo LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "popupWindow");
                this.LIZ = this;
            }
        };
        this.c = new C735780Smr(this);
        this.d = new C0SYW(this);
        this.e = new C0SYS(this);
        this.a = activity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getResources().getDisplayMetrics();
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.bub.co.bub4", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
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
