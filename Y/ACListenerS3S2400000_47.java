package Y;

import X.C0XNL;
import X.C2218281Bl9;
import X.C2218641Blj;
import X.InterfaceC2218901Bm9;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes43.dex */
public class ACListenerS3S2400000_47 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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

    public static final void onClick$0(ACListenerS3S2400000_47 aCListenerS3S2400000_47, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S2400000_47, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S2400000_47.class.getName());
            LIZ$0(aCListenerS3S2400000_47, view);
        }
    }

    public static final void onClick$1(ACListenerS3S2400000_47 aCListenerS3S2400000_47, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S2400000_47, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S2400000_47.class.getName());
            LIZ$1(aCListenerS3S2400000_47, view);
        }
    }

    public static void LIZ$0(ACListenerS3S2400000_47 aCListenerS3S2400000_47, View view) {
        Boolean boolValueOf;
        aCListenerS3S2400000_47.getClass();
        ALog.d("search_bullet", "TranscodeDialog showTranscodeNotification: close click");
        String simpleName = null;
        if (!((SearchSynthesisBulletActivity) aCListenerS3S2400000_47.l2).isFinishing() && !((SearchSynthesisBulletActivity) aCListenerS3S2400000_47.l2).isDestroyed()) {
            PopupWindow popupWindow = TranscodeDialog.LIZIZ;
            boolean z = false;
            if (popupWindow != null && popupWindow.isShowing()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TranscodeDialog showTranscodeNotification: close click isShowing ");
                DuxCheckBox duxCheckBox = (DuxCheckBox) aCListenerS3S2400000_47.l3;
                if (duxCheckBox != null) {
                    boolValueOf = Boolean.valueOf(duxCheckBox.isChecked());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                ALog.d("search_bullet", StringBuilderCache.release(sb));
                PopupWindow popupWindow2 = TranscodeDialog.LIZIZ;
                if (popupWindow2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                }
                C2218281Bl9 c2218281Bl9 = (C2218281Bl9) aCListenerS3S2400000_47.l4;
                C2218641Blj.LJIILIIL(c2218281Bl9.LJ, "click_close", aCListenerS3S2400000_47.s0, aCListenerS3S2400000_47.s1, c2218281Bl9.LJIIIZ);
            }
            InterfaceC2218901Bm9 interfaceC2218901Bm9 = (InterfaceC2218901Bm9) aCListenerS3S2400000_47.l5;
            DuxCheckBox duxCheckBox2 = (DuxCheckBox) aCListenerS3S2400000_47.l3;
            if (duxCheckBox2 != null && duxCheckBox2.isChecked()) {
                z = true;
            }
            interfaceC2218901Bm9.LIZIZ(!z);
        } else {
            ALog.d("search_bullet", "TranscodeDialog showTranscodeNotification: close click isFinishing");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS3S2400000_47.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.TranscodeDialog$showTranscodeNotification$4", "com_ss_android_ugc_aweme_bullet_transcode_TranscodeDialog$showTranscodeNotification$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS3S2400000_47 aCListenerS3S2400000_47, View view) {
        Boolean boolValueOf;
        aCListenerS3S2400000_47.getClass();
        ALog.d("search_bullet", "TranscodeDialog showTranscodeNotification: closeExt click");
        String simpleName = null;
        if (!((SearchSynthesisBulletActivity) aCListenerS3S2400000_47.l2).isFinishing() && !((SearchSynthesisBulletActivity) aCListenerS3S2400000_47.l2).isDestroyed()) {
            PopupWindow popupWindow = TranscodeDialog.LIZIZ;
            boolean z = false;
            if (popupWindow != null && popupWindow.isShowing()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TranscodeDialog showTranscodeNotification: closeExt click isShowing ");
                DuxCheckBox duxCheckBox = (DuxCheckBox) aCListenerS3S2400000_47.l3;
                if (duxCheckBox != null) {
                    boolValueOf = Boolean.valueOf(duxCheckBox.isChecked());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                ALog.d("search_bullet", StringBuilderCache.release(sb));
                PopupWindow popupWindow2 = TranscodeDialog.LIZIZ;
                if (popupWindow2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                }
                C2218281Bl9 c2218281Bl9 = (C2218281Bl9) aCListenerS3S2400000_47.l4;
                C2218641Blj.LJIILIIL(c2218281Bl9.LJ, "click_close", aCListenerS3S2400000_47.s0, aCListenerS3S2400000_47.s1, c2218281Bl9.LJIIIZ);
            }
            InterfaceC2218901Bm9 interfaceC2218901Bm9 = (InterfaceC2218901Bm9) aCListenerS3S2400000_47.l5;
            DuxCheckBox duxCheckBox2 = (DuxCheckBox) aCListenerS3S2400000_47.l3;
            if (duxCheckBox2 != null && duxCheckBox2.isChecked()) {
                z = true;
            }
            interfaceC2218901Bm9.LIZIZ(!z);
        } else {
            ALog.d("search_bullet", "TranscodeDialog showTranscodeNotification: closeExt click isFinishing");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS3S2400000_47.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.TranscodeDialog$showTranscodeNotification$5", "com_ss_android_ugc_aweme_bullet_transcode_TranscodeDialog$showTranscodeNotification$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS3S2400000_47(SearchSynthesisBulletActivity searchSynthesisBulletActivity, DuxCheckBox duxCheckBox, C2218281Bl9 c2218281Bl9, String str, String str2, InterfaceC2218901Bm9 interfaceC2218901Bm9, int i) {
        this.$t = i;
        this.l2 = searchSynthesisBulletActivity;
        this.l3 = duxCheckBox;
        this.l4 = c2218281Bl9;
        this.s0 = str;
        this.s1 = str2;
        this.l5 = interfaceC2218901Bm9;
    }
}
