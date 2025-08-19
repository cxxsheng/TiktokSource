package Y;

import X.C0XNL;
import X.C1FIL;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleEditTypeLayout;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ACListenerS0S1203000_2 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public int i4;
    public int i5;
    public Object l1;
    public Object l2;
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

    public static final void onClick$0(ACListenerS0S1203000_2 aCListenerS0S1203000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S1203000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1203000_2.class.getName());
            LIZ$0(aCListenerS0S1203000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS0S1203000_2 aCListenerS0S1203000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S1203000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1203000_2.class.getName());
            LIZ$1(aCListenerS0S1203000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS0S1203000_2 aCListenerS0S1203000_2, View view) {
        SubtitleEditTypeLayout subtitleEditTypeLayout = ((EditSubtitleScene) aCListenerS0S1203000_2.l1).i;
        String simpleName = null;
        if (subtitleEditTypeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextStickerInputLayout");
            subtitleEditTypeLayout = null;
        }
        subtitleEditTypeLayout.LJIIZILJ(aCListenerS0S1203000_2.i3, aCListenerS0S1203000_2.i4, aCListenerS0S1203000_2.i5, false, aCListenerS0S1203000_2.s0);
        ((EditSubtitleScene) aCListenerS0S1203000_2.l1).LLLLJ((C1FIL) aCListenerS0S1203000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1203000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sub9.EditSubtitleScene$showTypeLayout$5$1", "com_ss_android_ugc_aweme_shortvideo_subtitle_EditSubtitleScene$showTypeLayout$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S1203000_2 aCListenerS0S1203000_2, View view) {
        SubtitleEditTypeLayout subtitleEditTypeLayout = ((InfiniSubtitleScene) aCListenerS0S1203000_2.l1).g;
        String simpleName = null;
        if (subtitleEditTypeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextStickerInputLayout");
            subtitleEditTypeLayout = null;
        }
        subtitleEditTypeLayout.LJIIZILJ(aCListenerS0S1203000_2.i3, aCListenerS0S1203000_2.i4, aCListenerS0S1203000_2.i5, false, aCListenerS0S1203000_2.s0);
        ((InfiniSubtitleScene) aCListenerS0S1203000_2.l1).LLLIZZ((C1FIL) aCListenerS0S1203000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1203000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.InfiniSubtitleScene$showTypeLayout$5$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_InfiniSubtitleScene$showTypeLayout$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S1203000_2(Object obj, int i, int i2, int i3, String str, Object obj2, int i4) {
        this.$t = i4;
        this.l1 = obj;
        this.i3 = i;
        this.i4 = i2;
        this.i5 = i3;
        this.s0 = str;
        this.l2 = obj2;
    }
}
