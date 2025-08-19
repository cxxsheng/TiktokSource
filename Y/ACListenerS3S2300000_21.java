package Y;

import android.app.Activity;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.view.MicroAppDialog;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Map;

/* loaded from: classes15.dex */
public class ACListenerS3S2300000_21 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS3S2300000_21 aCListenerS3S2300000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S2300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S2300000_21.class.getName());
            LIZ$0(aCListenerS3S2300000_21, view);
        }
    }

    public static final void onClick$1(ACListenerS3S2300000_21 aCListenerS3S2300000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S2300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S2300000_21.class.getName());
            LIZ$1(aCListenerS3S2300000_21, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS3S2300000_21 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS3S2300000_21.LIZ$0(Y.ACListenerS3S2300000_21, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS3S2300000_21 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS3S2300000_21.LIZ$1(Y.ACListenerS3S2300000_21, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS3S2300000_21(String str, String str2, Map<String, String> map, String str3, Activity activity, MicroAppDialog microAppDialog) {
        this.$t = microAppDialog;
        this.s0 = str;
        this.l2 = str2;
        this.s1 = map;
        this.l3 = str3;
        this.l4 = activity;
    }
}
