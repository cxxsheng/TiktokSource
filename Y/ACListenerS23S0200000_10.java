package Y;

import X.C463070Hz4;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.user.engagement.widget.view.MiuiSysPermissionDialog;
import com.bytedance.user.engagement.widget.view.OriginOsSysPermissionDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* loaded from: classes3.dex */
public class ACListenerS23S0200000_10 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onClick$2(ACListenerS23S0200000_10 aCListenerS23S0200000_10, View view) {
        MiuiSysPermissionDialog.m659onCreate$lambda4$lambda3((MiuiSysPermissionDialog) aCListenerS23S0200000_10.l0, (C463070Hz4) aCListenerS23S0200000_10.l1, view);
    }

    public static final void onClick$3(ACListenerS23S0200000_10 aCListenerS23S0200000_10, View view) {
        OriginOsSysPermissionDialog.m661onCreate$lambda1$lambda0((OriginOsSysPermissionDialog) aCListenerS23S0200000_10.l0, (C463070Hz4) aCListenerS23S0200000_10.l1, view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS23S0200000_10 aCListenerS23S0200000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS23S0200000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0200000_10.class.getName());
            LIZ$0(aCListenerS23S0200000_10, view);
        }
    }

    public static final void onClick$1(ACListenerS23S0200000_10 aCListenerS23S0200000_10, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS23S0200000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0200000_10.class.getName());
            LIZ$1(aCListenerS23S0200000_10, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS23S0200000_10 r16, android.view.View r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS23S0200000_10.LIZ$1(Y.ACListenerS23S0200000_10, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS23S0200000_10 r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS23S0200000_10.LIZ$0(Y.ACListenerS23S0200000_10, android.view.View):void");
    }

    public ACListenerS23S0200000_10(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
