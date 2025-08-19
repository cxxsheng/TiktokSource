package Y;

import X.C0XNL;
import X.C1364790lVi;
import X.C1364830lVm;
import X.C1364960lVz;
import X.InterfaceC1364780lVh;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes24.dex */
public class ACListenerS10S0301000_29 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS10S0301000_29 aCListenerS10S0301000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS10S0301000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0301000_29.class.getName());
            LIZ$0(aCListenerS10S0301000_29, view);
        }
    }

    public static final void onClick$1(ACListenerS10S0301000_29 aCListenerS10S0301000_29, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS10S0301000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0301000_29.class.getName());
            LIZ$1(aCListenerS10S0301000_29, view);
        }
    }

    public static void LIZ$1(ACListenerS10S0301000_29 aCListenerS10S0301000_29, View view) throws Resources.NotFoundException {
        String simpleName;
        ViewPager viewPager;
        DuxImageView duxImageView;
        InterfaceC1364780lVh actionListener = ((C1364790lVi) aCListenerS10S0301000_29.l0).getActionListener();
        if (actionListener != null) {
            actionListener.LIZIZ((C1364960lVz) aCListenerS10S0301000_29.l1, ((C1364830lVm) aCListenerS10S0301000_29.l2).h);
        }
        C1364830lVm c1364830lVm = (C1364830lVm) aCListenerS10S0301000_29.l2;
        if (c1364830lVm.h && ((C1364960lVz) aCListenerS10S0301000_29.l1).LIZLLL && (duxImageView = c1364830lVm.f) != null && c1364830lVm.getVisibility() == 0 && !c1364830lVm.k) {
            c1364830lVm.k = true;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxImageView, "rotation", 0.0f, 180.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
        }
        if (!((C1364830lVm) aCListenerS10S0301000_29.l2).h && (viewPager = ((C1364790lVi) aCListenerS10S0301000_29.l0).c) != null) {
            viewPager.setCurrentItem(aCListenerS10S0301000_29.i3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0301000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.InteractiveCompositePageViewIndicatorV2$renderTab$1$1", "com_ss_android_ugc_aweme_socialnotice_view_diyview_InteractiveCompositePageViewIndicatorV2$renderTab$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS10S0301000_29 r20, android.view.View r21) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS10S0301000_29.LIZ$0(Y.ACListenerS10S0301000_29, android.view.View):void");
    }

    public ACListenerS10S0301000_29(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
