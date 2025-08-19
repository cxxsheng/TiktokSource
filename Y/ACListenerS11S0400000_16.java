package Y;

import X.C0XNL;
import X.C1919580zwX;
import X.C2324591FsE;
import X.C2324601FsF;
import X.InterfaceC1094210eTI;
import X.InterfaceC830620WbR;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuActionBubble;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class ACListenerS11S0400000_16 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onClick$0(ACListenerS11S0400000_16 aCListenerS11S0400000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS11S0400000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0400000_16.class.getName());
            LIZ$0(aCListenerS11S0400000_16, view);
        }
    }

    public static final void onClick$1(ACListenerS11S0400000_16 aCListenerS11S0400000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS11S0400000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0400000_16.class.getName());
            LIZ$1(aCListenerS11S0400000_16, view);
        }
    }

    public static final void onClick$2(ACListenerS11S0400000_16 aCListenerS11S0400000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS11S0400000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0400000_16.class.getName());
            LIZ$2(aCListenerS11S0400000_16, view);
        }
    }

    public static final void onClick$3(ACListenerS11S0400000_16 aCListenerS11S0400000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS11S0400000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0400000_16.class.getName());
            LIZ$3(aCListenerS11S0400000_16, view);
        }
    }

    public static final void onClick$4(ACListenerS11S0400000_16 aCListenerS11S0400000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS11S0400000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0400000_16.class.getName());
            LIZ$4(aCListenerS11S0400000_16, view);
        }
    }

    public static void LIZ$0(ACListenerS11S0400000_16 aCListenerS11S0400000_16, final View view) {
        aCListenerS11S0400000_16.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0QPM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        ((C2324601FsF) aCListenerS11S0400000_16.l1).LIZIZ.LIZ((View) aCListenerS11S0400000_16.l0, (C1919580zwX) aCListenerS11S0400000_16.l2, (C2324591FsE) aCListenerS11S0400000_16.l3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS11S0400000_16.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lis.hol.ReceiveSugListViewBinder$ViewHolder$onBind$lambda$8$lambda$7$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_assistant_list_holder_ReceiveSugListViewBinder$ViewHolder$onBind$lambda$8$lambda$7$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS11S0400000_16 aCListenerS11S0400000_16, View view) {
        String simpleName;
        InterfaceC1094210eTI interfaceC1094210eTI = (InterfaceC1094210eTI) aCListenerS11S0400000_16.l0;
        if (interfaceC1094210eTI.LJI((Activity) aCListenerS11S0400000_16.l2, ((SharePackage) aCListenerS11S0400000_16.l1).selectContent(interfaceC1094210eTI))) {
            ((Function0) aCListenerS11S0400000_16.l3).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0400000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pu.OutSidePublishShareViewHolder$bindData$1", "com_ss_android_ugc_aweme_im_sdk_share_publish_OutSidePublishShareViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS11S0400000_16 aCListenerS11S0400000_16, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS11S0400000_16.l0)) {
            ((DanmakuActionBubble) aCListenerS11S0400000_16.l1).LIZJ();
            DanmakuActionBubble danmakuActionBubble = (DanmakuActionBubble) aCListenerS11S0400000_16.l1;
            IDanmakuController iDanmakuController = (IDanmakuController) aCListenerS11S0400000_16.l2;
            InterfaceC830620WbR interfaceC830620WbR = (InterfaceC830620WbR) aCListenerS11S0400000_16.l3;
            DanmakuActionBubble.LIZIZ(danmakuActionBubble, iDanmakuController, interfaceC830620WbR, !interfaceC830620WbR.isDigg() ? 1 : 0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0400000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuActionBubble$initDiggActionNew$lambda$16$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuActionBubble$initDiggActionNew$lambda$16$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS11S0400000_16 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS11S0400000_16.LIZ$3(Y.ACListenerS11S0400000_16, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$4(Y.ACListenerS11S0400000_16 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS11S0400000_16.LIZ$4(Y.ACListenerS11S0400000_16, android.view.View):void");
    }

    public ACListenerS11S0400000_16(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
