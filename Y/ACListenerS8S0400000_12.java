package Y;

import X.C0XNL;
import X.C1338210koq;
import X.C418520GMl;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.flashmob.interest.FlashMobInterestViewHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes5.dex */
public class ACListenerS8S0400000_12 implements View.OnClickListener {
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
        }
    }

    public static final void onClick$0(ACListenerS8S0400000_12 aCListenerS8S0400000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS8S0400000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0400000_12.class.getName());
            LIZ$0(aCListenerS8S0400000_12, view);
        }
    }

    public static final void onClick$1(ACListenerS8S0400000_12 aCListenerS8S0400000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS8S0400000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0400000_12.class.getName());
            LIZ$1(aCListenerS8S0400000_12, view);
        }
    }

    public static void LIZ$0(ACListenerS8S0400000_12 aCListenerS8S0400000_12, View view) {
        String strLJII;
        String strLJ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS8S0400000_12.l0)) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[FlashMobInterestViewHolder.kt onClick] flash interest, 点击了玩法布局 text=");
            C1338210koq c1338210koq = (C1338210koq) aCListenerS8S0400000_12.l1;
            if (c1338210koq != null) {
                strLJII = c1338210koq.LJII();
            } else {
                strLJII = null;
            }
            sb.append(strLJII);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
            FlashMobInterestViewHolder flashMobInterestViewHolder = (FlashMobInterestViewHolder) aCListenerS8S0400000_12.l2;
            C1338210koq c1338210koq2 = (C1338210koq) aCListenerS8S0400000_12.l1;
            if (c1338210koq2 != null) {
                strLJ = c1338210koq2.LJ();
            } else {
                strLJ = null;
            }
            SmartRouter.buildRoute(flashMobInterestViewHolder.a.getContext(), strLJ).open();
            FlashMobInterestViewHolder flashMobInterestViewHolder2 = (FlashMobInterestViewHolder) aCListenerS8S0400000_12.l2;
            FlashMobDetailCommonData flashMobDetailCommonData = (FlashMobDetailCommonData) aCListenerS8S0400000_12.l3;
            C1338210koq c1338210koq3 = (C1338210koq) aCListenerS8S0400000_12.l1;
            flashMobInterestViewHolder2.getClass();
            FlashMobInterestViewHolder.h2(flashMobDetailCommonData, c1338210koq3, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS8S0400000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.int27.FlashMobInterestViewHolder$bindItemsData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_flashmob_interest_FlashMobInterestViewHolder$bindItemsData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS8S0400000_12 aCListenerS8S0400000_12, View view) {
        String strLJII;
        String strLIZIZ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS8S0400000_12.l0)) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[FlashMobInterestViewHolder.kt onClick] flash interest, 点击了玩法按钮 text=");
            C1338210koq c1338210koq = (C1338210koq) aCListenerS8S0400000_12.l1;
            if (c1338210koq != null) {
                strLJII = c1338210koq.LJII();
            } else {
                strLJII = null;
            }
            sb.append(strLJII);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
            FlashMobInterestViewHolder flashMobInterestViewHolder = (FlashMobInterestViewHolder) aCListenerS8S0400000_12.l2;
            C1338210koq c1338210koq2 = (C1338210koq) aCListenerS8S0400000_12.l1;
            if (c1338210koq2 != null) {
                strLIZIZ = c1338210koq2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            SmartRouter.buildRoute(flashMobInterestViewHolder.a.getContext(), strLIZIZ).open();
            FlashMobInterestViewHolder flashMobInterestViewHolder2 = (FlashMobInterestViewHolder) aCListenerS8S0400000_12.l2;
            FlashMobDetailCommonData flashMobDetailCommonData = (FlashMobDetailCommonData) aCListenerS8S0400000_12.l3;
            C1338210koq c1338210koq3 = (C1338210koq) aCListenerS8S0400000_12.l1;
            flashMobInterestViewHolder2.getClass();
            FlashMobInterestViewHolder.h2(flashMobDetailCommonData, c1338210koq3, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS8S0400000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.int27.FlashMobInterestViewHolder$bindItemsData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_flashmob_interest_FlashMobInterestViewHolder$bindItemsData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS8S0400000_12(View view, C1338210koq c1338210koq, FlashMobInterestViewHolder flashMobInterestViewHolder, FlashMobDetailCommonData flashMobDetailCommonData, int i) {
        this.$t = i;
        this.l0 = view;
        this.l1 = c1338210koq;
        this.l2 = flashMobInterestViewHolder;
        this.l3 = flashMobDetailCommonData;
    }
}
