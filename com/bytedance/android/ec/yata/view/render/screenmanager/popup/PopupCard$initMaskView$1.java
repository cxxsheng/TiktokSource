package com.bytedance.android.ec.yata.view.render.screenmanager.popup;

import X.C0XNL;
import X.C2348511Gpi;
import android.view.View;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.event.PopupModifyHandler;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;

/* loaded from: classes42.dex */
public final class PopupCard$initMaskView$1 implements View.OnClickListener {
    public final /* synthetic */ C2348511Gpi a;

    public PopupCard$initMaskView$1(C2348511Gpi c2348511Gpi) {
        this.a = c2348511Gpi;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, PopupCard$initMaskView$1.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(PopupCard$initMaskView$1 popupCard$initMaskView$1, View view) {
        C2348511Gpi c2348511Gpi = popupCard$initMaskView$1.a;
        c2348511Gpi.LJIILIIL.LIZIZ(c2348511Gpi);
        popupCard$initMaskView$1.a.LIZ("allow_close_by_touch_mask", new ALambdaS877S0100000_46(popupCard$initMaskView$1, 6));
        Object objLIZ = popupCard$initMaskView$1.a.LJIIL.LIZ("allow_close_by_touch_mask");
        String simpleName = null;
        if (!(objLIZ instanceof Boolean)) {
            objLIZ = null;
        }
        Boolean bool = (Boolean) objLIZ;
        if (bool != null && bool.booleanValue()) {
            C2348511Gpi c2348511Gpi2 = popupCard$initMaskView$1.a;
            PopupModifyHandler.LIZ(c2348511Gpi2.LJIIIZ, c2348511Gpi2.LJIIL.LIZJ(), popupCard$initMaskView$1.a.LJIIL.LIZLLL(), null, "mask点击关闭", AFLambdaS344S0000000_46.get$arr$(0), AFLambdaS405S0000000_46.get$arr$(0));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(popupCard$initMaskView$1.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.screenmanager.po.PopupCard$initMaskView$1", "com_bytedance_android_ec_yata_view_render_screenmanager_popup_PopupCard$initMaskView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
