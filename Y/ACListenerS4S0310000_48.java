package Y;

import X.C0XNL;
import X.C1848800y6N;
import X.C579980Mi9;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend.ApplyCloseFriendCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend.ApplyCloseFriendViewHolder;
import com.ss.android.ugc.aweme.im.utils.CloseFriendRelationUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS879S0100000_48;

/* loaded from: classes44.dex */
public class ACListenerS4S0310000_48 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static final void onClick$0(ACListenerS4S0310000_48 aCListenerS4S0310000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S0310000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0310000_48.class.getName());
            LIZ$0(aCListenerS4S0310000_48, view);
        }
    }

    public static final void onClick$1(ACListenerS4S0310000_48 aCListenerS4S0310000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S0310000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0310000_48.class.getName());
            LIZ$1(aCListenerS4S0310000_48, view);
        }
    }

    public static void LIZ$0(ACListenerS4S0310000_48 aCListenerS4S0310000_48, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0310000_48.l0)) {
            if (aCListenerS4S0310000_48.z3) {
                ((ApplyCloseFriendCellUI) aCListenerS4S0310000_48.l1).enterMomentPage("close_friends_accepttance");
            } else {
                ApplyCloseFriendCellUI applyCloseFriendCellUI = (ApplyCloseFriendCellUI) aCListenerS4S0310000_48.l1;
                if (!applyCloseFriendCellUI.isSelfMessage && !C579980Mi9.LIZ(applyCloseFriendCellUI.getCurrentMessage())) {
                    CloseFriendRelationUtils.LIZ(((ApplyCloseFriendCellUI) aCListenerS4S0310000_48.l1).getToUserId(), new ALambdaS879S0100000_48((Context) aCListenerS4S0310000_48.l2, BuildConfig.VERSION_CODE));
                    String str = C1848800y6N.LIZ;
                    C1848800y6N.LJJIIJZLJL("receive", "accept", ((ApplyCloseFriendCellUI) aCListenerS4S0310000_48.l1).getUid(), ((ApplyCloseFriendCellUI) aCListenerS4S0310000_48.l1).getReceiverUserId());
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0310000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.clo36.ApplyCloseFriendCellUI$onBindState$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_closeFriend_ApplyCloseFriendCellUI$onBindState$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS4S0310000_48 aCListenerS4S0310000_48, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0310000_48.l0)) {
            if (aCListenerS4S0310000_48.z3) {
                ((ApplyCloseFriendViewHolder) aCListenerS4S0310000_48.l1).p4("close_friends_accepttance");
            } else {
                ApplyCloseFriendViewHolder applyCloseFriendViewHolder = (ApplyCloseFriendViewHolder) aCListenerS4S0310000_48.l1;
                if (!applyCloseFriendViewHolder.g2 && !C579980Mi9.LIZ(applyCloseFriendViewHolder.Z2())) {
                    CloseFriendRelationUtils.LIZ(((ApplyCloseFriendViewHolder) aCListenerS4S0310000_48.l1).m3(), new ALambdaS879S0100000_48((Context) aCListenerS4S0310000_48.l2, 191));
                    String str = C1848800y6N.LIZ;
                    ApplyCloseFriendViewHolder applyCloseFriendViewHolder2 = (ApplyCloseFriendViewHolder) aCListenerS4S0310000_48.l1;
                    C1848800y6N.LJJIIJZLJL("receive", "accept", applyCloseFriendViewHolder2.Z, applyCloseFriendViewHolder2.q4());
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0310000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.clo36.ApplyCloseFriendViewHolder$bindCommon$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_closeFriend_ApplyCloseFriendViewHolder$bindCommon$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS4S0310000_48(Object obj, boolean z, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z3 = z;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
