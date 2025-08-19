package Y;

import X.C0XNL;
import X.C1262404q3;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.header.AdCardHeaderView;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardState;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class ACListenerS3S1101000_2 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l1;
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
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS3S1101000_2 aCListenerS3S1101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S1101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1101000_2.class.getName());
            LIZ$0(aCListenerS3S1101000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS3S1101000_2 aCListenerS3S1101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S1101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1101000_2.class.getName());
            LIZ$1(aCListenerS3S1101000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS3S1101000_2 aCListenerS3S1101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS3S1101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1101000_2.class.getName());
            LIZ$2(aCListenerS3S1101000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS3S1101000_2 aCListenerS3S1101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS3S1101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1101000_2.class.getName());
            LIZ$3(aCListenerS3S1101000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS3S1101000_2 aCListenerS3S1101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS3S1101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1101000_2.class.getName());
            LIZ$4(aCListenerS3S1101000_2, view);
        }
    }

    public static void LIZ$1(ACListenerS3S1101000_2 aCListenerS3S1101000_2, View view) {
        String simpleName;
        ((AdCardHeaderView) aCListenerS3S1101000_2.l1).LJJ(Integer.valueOf(aCListenerS3S1101000_2.i2), "sow", aCListenerS3S1101000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.he.AdCardHeaderView$displayView$3", "com_ss_android_ugc_aweme_header_AdCardHeaderView$displayView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS3S1101000_2 aCListenerS3S1101000_2, View view) {
        String simpleName;
        ((AdCardHeaderView) aCListenerS3S1101000_2.l1).LJJ(Integer.valueOf(aCListenerS3S1101000_2.i2), "tag", aCListenerS3S1101000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.he.AdCardHeaderView$displayView$sellingTagTextView$1$1", "com_ss_android_ugc_aweme_header_AdCardHeaderView$displayView$sellingTagTextView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS3S1101000_2 aCListenerS3S1101000_2, View view) {
        String simpleName;
        Function2<String, Integer, Unit> onClickListener = ((FormatPersonalCardState) aCListenerS3S1101000_2.l1).getOnClickListener();
        if (onClickListener != null) {
            String str = aCListenerS3S1101000_2.s0;
            if (str == null) {
                str = "";
            }
            onClickListener.invoke(str, Integer.valueOf(aCListenerS3S1101000_2.i2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.personalcard.FormatPersonalCardCellUI$bindTag$3", "com_ss_android_ugc_aweme_im_format_rips_personalcard_FormatPersonalCardCellUI$bindTag$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS3S1101000_2 aCListenerS3S1101000_2, View view) {
        String simpleName;
        ((C1262404q3) aCListenerS3S1101000_2.l1).b.invoke(Integer.valueOf(aCListenerS3S1101000_2.i2), aCListenerS3S1101000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.inp.pa.PictureCheckPageHighFrequencyWordAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_input_panel_PictureCheckPageHighFrequencyWordAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS3S1101000_2 r4, android.view.View r5) {
        /*
            java.lang.Object r1 = r4.l1
            X.0L5e r1 = (X.C541430L5e) r1
            boolean r0 = r1.f
            if (r0 != 0) goto L34
            int r0 = r4.i2
            if (r0 >= 0) goto L22
            java.util.List<java.lang.Integer> r0 = r1.c
            if (r0 != 0) goto L13
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L13:
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            java.lang.Object r0 = r4.l1
            X.0L5e r0 = (X.C541430L5e) r0
            int r0 = r0.j
            if (r1 < r0) goto L22
            goto L34
        L22:
            java.lang.Object r0 = r4.l1
            X.0L5e r0 = (X.C541430L5e) r0
            kotlin.jvm.functions.Function2<? super android.view.View, ? super java.lang.String, kotlin.Unit> r1 = r0.g
            if (r1 == 0) goto L34
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r0)
            java.lang.String r0 = r4.s0
            r1.invoke(r5, r0)
        L34:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L83
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L83
            if (r0 == 0) goto L8f
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L83
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L83
            if (r0 == 0) goto L8f
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L83
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L83
            r2.<init>()     // Catch: java.lang.Exception -> L83
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L83
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L83
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L83
            if (r5 == 0) goto L66
            goto L68
        L66:
            r0 = 0
            goto L70
        L68:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L83
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L83
        L70:
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            r2.append(r1)     // Catch: java.lang.Exception -> L83
            r2.append(r3)     // Catch: java.lang.Exception -> L83
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L83
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L83
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L83
            return
        L83:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.a.rif.xb.ut.up.ImageChooseAdapter$onBindViewHolder$1"
            java.lang.String r2 = "com_bytedance_ies_android_rifle_xbridge_utils_upload_ImageChooseAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS3S1101000_2.LIZ$0(Y.ACListenerS3S1101000_2, android.view.View):void");
    }

    public ACListenerS3S1101000_2(Object obj, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.i2 = i;
        this.s0 = str;
    }
}
