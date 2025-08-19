package Y;

import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.ui.list.MemoriesListScene;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACListenerS7S2200000_17 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public Object l3;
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

    public static final void onClick$0(ACListenerS7S2200000_17 aCListenerS7S2200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS7S2200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S2200000_17.class.getName());
            LIZ$0(aCListenerS7S2200000_17, view);
        }
    }

    public static final void onClick$1(ACListenerS7S2200000_17 aCListenerS7S2200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS7S2200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S2200000_17.class.getName());
            LIZ$1(aCListenerS7S2200000_17, view);
        }
    }

    public static void LIZ$0(ACListenerS7S2200000_17 aCListenerS7S2200000_17, View view) {
        String simpleName;
        MemoriesPlayerMob.MultiSelectMethod multiSelectMethod;
        if (TextUtils.equals(aCListenerS7S2200000_17.s0, ((TextView) aCListenerS7S2200000_17.l2).getText())) {
            ((MemoriesListScene) aCListenerS7S2200000_17.l3).LLJJJ().LLLLLL();
            ((TextView) aCListenerS7S2200000_17.l2).setText(aCListenerS7S2200000_17.s1);
            LaunchConfig playerConfig = ((MemoriesListScene) aCListenerS7S2200000_17.l3).LLJZIJLIL().getPlayerConfig();
            if (((MemoriesListScene) aCListenerS7S2200000_17.l3).y) {
                multiSelectMethod = MemoriesPlayerMob.MultiSelectMethod.METHOD_FLASHBACK_BUTTON;
            } else {
                multiSelectMethod = MemoriesPlayerMob.MultiSelectMethod.METHOD_GRIDVIEW_BUTTON;
            }
            Context context = ((TextView) aCListenerS7S2200000_17.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MemoriesPlayerMob.LJJIII(playerConfig, multiSelectMethod, context);
        } else if (TextUtils.equals(aCListenerS7S2200000_17.s1, ((TextView) aCListenerS7S2200000_17.l2).getText())) {
            ((MemoriesListScene) aCListenerS7S2200000_17.l3).LLJJJ().LLLLLLJ();
            ((TextView) aCListenerS7S2200000_17.l2).setText(aCListenerS7S2200000_17.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S2200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.lis.MemoriesListScene$initClick$5$1", "com_ss_android_ugc_aweme_memories_ui_list_MemoriesListScene$initClick$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS7S2200000_17 aCListenerS7S2200000_17, View view) {
        String simpleName;
        MemoriesPlayerMob.MultiSelectMethod multiSelectMethod;
        if (TextUtils.equals(aCListenerS7S2200000_17.s0, ((TextView) aCListenerS7S2200000_17.l2).getText())) {
            ((MemoriesListScene) aCListenerS7S2200000_17.l3).LLJJJ().LLLLLL();
            ((TextView) aCListenerS7S2200000_17.l2).setText(aCListenerS7S2200000_17.s1);
            LaunchConfig playerConfig = ((MemoriesListScene) aCListenerS7S2200000_17.l3).LLJZIJLIL().getPlayerConfig();
            if (((MemoriesListScene) aCListenerS7S2200000_17.l3).y) {
                multiSelectMethod = MemoriesPlayerMob.MultiSelectMethod.METHOD_FLASHBACK_BUTTON;
            } else {
                multiSelectMethod = MemoriesPlayerMob.MultiSelectMethod.METHOD_GRIDVIEW_BUTTON;
            }
            Context context = ((TextView) aCListenerS7S2200000_17.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MemoriesPlayerMob.LJJIII(playerConfig, multiSelectMethod, context);
        } else if (TextUtils.equals(aCListenerS7S2200000_17.s1, ((TextView) aCListenerS7S2200000_17.l2).getText())) {
            ((MemoriesListScene) aCListenerS7S2200000_17.l3).LLJJJ().LLLLLLJ();
            ((TextView) aCListenerS7S2200000_17.l2).setText(aCListenerS7S2200000_17.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S2200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.lis.MemoriesListScene$initClick$6$1", "com_ss_android_ugc_aweme_memories_ui_list_MemoriesListScene$initClick$6$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS7S2200000_17(String str, TextView textView, MemoriesListScene memoriesListScene, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l2 = textView;
        this.l3 = memoriesListScene;
        this.s1 = str2;
    }
}
