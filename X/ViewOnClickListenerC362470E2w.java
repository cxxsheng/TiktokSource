package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.yata.biz.popup.behavior.SheetBaseBehavior;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ViewOnClickListenerC362470E2w extends C0E31 implements InterfaceC212666184f, View.OnClickListener {
    public View e;
    public View f;
    public SheetBaseBehavior<?> g;
    public ObjectAnimator h;
    public boolean i;
    public boolean j;

    @Override // X.InterfaceC212666184f
    public final void LIZ(View sheet) {
        Intrinsics.checkNotNullParameter(sheet, "sheet");
    }

    public final void LIZLLL() {
        LJ(false);
        SheetBaseBehavior<?> sheetBaseBehavior = this.g;
        if (sheetBaseBehavior != null) {
            sheetBaseBehavior.setState(5);
        }
        C362460E2v c362460E2v = this.c;
        if (c362460E2v != null) {
            InterfaceC362440E2t interfaceC362440E2t = c362460E2v.LJ;
            if (interfaceC362440E2t != null) {
                interfaceC362440E2t.LJ(c362460E2v);
            }
            Iterator<C0E32> it = c362460E2v.LJFF.iterator();
            while (it.hasNext()) {
                it.next().LJ(c362460E2v);
            }
            C0E39 c0e39 = c362460E2v.LIZLLL;
            if (c0e39 != null) {
                c0e39.LIZ(c362460E2v);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC362470E2w.class.getName());
            LIZJ(this, view);
        }
    }

    public final void LJ(boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        if (!this.i) {
            return;
        }
        ObjectAnimator objectAnimator = this.h;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        }
        this.h = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(200L);
        }
        ObjectAnimator objectAnimator2 = this.h;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC362470E2w(Context context, C361570Dzk config) {
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC212666184f
    public final void onStateChanged(View sheet, int i) {
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        if (i == 5) {
            C0E34 c0e34 = this.d;
            if (c0e34 != null) {
                c0e34.release();
            }
            C362460E2v c362460E2v = this.c;
            if (c362460E2v != null) {
                InterfaceC362440E2t interfaceC362440E2t = c362460E2v.LJ;
                if (interfaceC362440E2t != null) {
                    interfaceC362440E2t.LIZ(c362460E2v);
                }
                Iterator<C0E32> it = c362460E2v.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c362460E2v);
                }
            }
        }
    }

    public static void LIZJ(ViewOnClickListenerC362470E2w viewOnClickListenerC362470E2w, View view) {
        String simpleName;
        if (Intrinsics.areEqual(view, viewOnClickListenerC362470E2w.f)) {
            C362460E2v c362460E2v = viewOnClickListenerC362470E2w.c;
            if (c362460E2v != null) {
                InterfaceC362440E2t interfaceC362440E2t = c362460E2v.LJ;
                if (interfaceC362440E2t != null) {
                    interfaceC362440E2t.LIZIZ(c362460E2v);
                }
                Iterator<C0E32> it = c362460E2v.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(c362460E2v);
                }
            }
            if (viewOnClickListenerC362470E2w.j) {
                viewOnClickListenerC362470E2w.LIZLLL();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC362470E2w.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.y.biz.po.com3.pop28", "com_bytedance_android_shopping_yata_biz_popup_component_PopupComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
