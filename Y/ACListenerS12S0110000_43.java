package Y;

import X.AnonymousClass1772;
import X.C0XNL;
import X.C17IL;
import X.C17IO;
import X.C21047817Ib;
import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMultiLinkSelfAnchorMicDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes39.dex */
public class ACListenerS12S0110000_43 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
        }
    }

    public static final void onClick$0(ACListenerS12S0110000_43 aCListenerS12S0110000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS12S0110000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0110000_43.class.getName());
            LIZ$0(aCListenerS12S0110000_43, view);
        }
    }

    public static final void onClick$1(ACListenerS12S0110000_43 aCListenerS12S0110000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS12S0110000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0110000_43.class.getName());
            LIZ$1(aCListenerS12S0110000_43, view);
        }
    }

    public static final void onClick$2(ACListenerS12S0110000_43 aCListenerS12S0110000_43, View view) {
        boolean z = aCListenerS12S0110000_43.z1;
        AnonymousClass1772 anonymousClass1772 = (AnonymousClass1772) aCListenerS12S0110000_43.l0;
        if (z) {
            anonymousClass1772.d = !anonymousClass1772.d;
        }
        anonymousClass1772.a.st(anonymousClass1772.d);
    }

    public static void LIZ$0(ACListenerS12S0110000_43 aCListenerS12S0110000_43, View view) {
        C17IO c17ioLIZ;
        String simpleName;
        aCListenerS12S0110000_43.getClass();
        C17IO.Z3.getClass();
        C17IO c17ioLIZ2 = C17IL.LIZ();
        if (c17ioLIZ2 != null && c17ioLIZ2.LLLLJI("")) {
            ToastUtil.centerToast(R.string.__res_0x7f11a61c);
            ((MediaMultiLinkSelfAnchorMicDialog) aCListenerS12S0110000_43.l0).dismiss();
        } else {
            if (C21047817Ib.LJI() == 4 && (c17ioLIZ = C17IL.LIZ()) != null) {
                c17ioLIZ.LLLLLILLIL(((MediaMultiLinkSelfAnchorMicDialog) aCListenerS12S0110000_43.l0).getUid(), true ^ aCListenerS12S0110000_43.z1);
            }
            ((MediaMultiLinkSelfAnchorMicDialog) aCListenerS12S0110000_43.l0).dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0110000_43.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.di.MediaMultiLinkSelfAnchorMicDialog$onAttachedToWindow$1", "com_bytedance_android_livesdk_interactivity_medialink_dialog_MediaMultiLinkSelfAnchorMicDialog$onAttachedToWindow$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS12S0110000_43 aCListenerS12S0110000_43, View view) {
        String simpleName;
        aCListenerS12S0110000_43.getClass();
        if (C21047817Ib.LJ() && C21047817Ib.LJI() == 4) {
            C17IO.Z3.getClass();
            C17IO c17ioLIZ = C17IL.LIZ();
            if (c17ioLIZ != null) {
                String uid = ((MediaMultiLinkSelfAnchorMicDialog) aCListenerS12S0110000_43.l0).getUid();
                uid.toString();
                c17ioLIZ.LLLLII(uid, true ^ aCListenerS12S0110000_43.z1);
            }
            ((MediaMultiLinkSelfAnchorMicDialog) aCListenerS12S0110000_43.l0).dismiss();
        } else {
            ((MediaMultiLinkSelfAnchorMicDialog) aCListenerS12S0110000_43.l0).dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0110000_43.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.di.MediaMultiLinkSelfAnchorMicDialog$onAttachedToWindow$2", "com_bytedance_android_livesdk_interactivity_medialink_dialog_MediaMultiLinkSelfAnchorMicDialog$onAttachedToWindow$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS12S0110000_43(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
