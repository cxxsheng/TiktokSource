package Y;

import X.C0XNL;
import X.C1438100nPx;
import X.C1449630niY;
import X.InterfaceC1442760nXT;
import android.text.Editable;
import android.view.View;
import com.bytedance.android.livesdk.widget.TextCorrectionEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACListenerS8S1300000_30 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static final void onClick$0(ACListenerS8S1300000_30 aCListenerS8S1300000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS8S1300000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S1300000_30.class.getName());
            LIZ$0(aCListenerS8S1300000_30, view);
        }
    }

    public static final void onClick$1(ACListenerS8S1300000_30 aCListenerS8S1300000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS8S1300000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S1300000_30.class.getName());
            LIZ$1(aCListenerS8S1300000_30, view);
        }
    }

    public static void LIZ$0(ACListenerS8S1300000_30 aCListenerS8S1300000_30, View view) {
        String simpleName;
        ((TextCorrectionEditText) aCListenerS8S1300000_30.l1).setAutomaticChanged(true);
        int spanStart = ((Editable) aCListenerS8S1300000_30.l2).getSpanStart((C1449630niY) aCListenerS8S1300000_30.l3);
        ((Editable) aCListenerS8S1300000_30.l2).removeSpan((C1449630niY) aCListenerS8S1300000_30.l3);
        Editable editable = (Editable) aCListenerS8S1300000_30.l2;
        int length = aCListenerS8S1300000_30.s0.length() + spanStart;
        List<String> list = ((C1449630niY) aCListenerS8S1300000_30.l3).a.c;
        Intrinsics.checkNotNull(list);
        editable.replace(spanStart, length, list.get(0));
        C1438100nPx c1438100nPx = ((TextCorrectionEditText) aCListenerS8S1300000_30.l1).a;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        TextCorrectionEditText textCorrectionEditText = (TextCorrectionEditText) aCListenerS8S1300000_30.l1;
        String str = aCListenerS8S1300000_30.s0;
        List<String> list2 = ((C1449630niY) aCListenerS8S1300000_30.l3).a.c;
        Intrinsics.checkNotNull(list2);
        textCorrectionEditText.LIZIZ("replace", str, list2.get(0));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S1300000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.TextCorrectionEditText$CustomClickSpan$onClick$1$1", "com_bytedance_android_livesdk_widget_TextCorrectionEditText$CustomClickSpan$onClick$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS8S1300000_30 aCListenerS8S1300000_30, View view) {
        String simpleName;
        ((Editable) aCListenerS8S1300000_30.l1).removeSpan((C1449630niY) aCListenerS8S1300000_30.l2);
        InterfaceC1442760nXT listener = ((TextCorrectionEditText) aCListenerS8S1300000_30.l3).getListener();
        if (listener != null) {
            listener.ignoreCorrection(aCListenerS8S1300000_30.s0);
        }
        C1438100nPx c1438100nPx = ((TextCorrectionEditText) aCListenerS8S1300000_30.l3).a;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        TextCorrectionEditText textCorrectionEditText = (TextCorrectionEditText) aCListenerS8S1300000_30.l3;
        String str = aCListenerS8S1300000_30.s0;
        List<String> list = ((C1449630niY) aCListenerS8S1300000_30.l2).a.c;
        Intrinsics.checkNotNull(list);
        textCorrectionEditText.LIZIZ("ignore", str, list.get(0));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S1300000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.TextCorrectionEditText$CustomClickSpan$onClick$1$2", "com_bytedance_android_livesdk_widget_TextCorrectionEditText$CustomClickSpan$onClick$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS8S1300000_30(android.text.Editable r2, X.C1449630niY r3, com.bytedance.android.livesdk.widget.TextCorrectionEditText r4, java.lang.String r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            if (r6 == 0) goto L11
            r0 = r1
            r0.l1 = r2
            r0.l2 = r3
            r0.l3 = r4
            r0.s0 = r5
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.l1 = r4
            r0.l2 = r2
            r0.l3 = r3
            r0.s0 = r5
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS8S1300000_30.<init>(android.text.Editable, X.0niY, com.bytedance.android.livesdk.widget.TextCorrectionEditText, java.lang.String, int):void");
    }
}
