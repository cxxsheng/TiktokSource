package Y;

import X.C0XNL;
import X.C1DRD;
import X.C1FIL;
import X.InterfaceC717640Ryh;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACListenerS2S0300100_17 implements View.OnClickListener {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onClick$0(ACListenerS2S0300100_17 aCListenerS2S0300100_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S0300100_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0300100_17.class.getName());
            LIZ$0(aCListenerS2S0300100_17, view);
        }
    }

    public static final void onClick$1(ACListenerS2S0300100_17 aCListenerS2S0300100_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S0300100_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0300100_17.class.getName());
            LIZ$1(aCListenerS2S0300100_17, view);
        }
    }

    public static void LIZ$0(ACListenerS2S0300100_17 aCListenerS2S0300100_17, View view) {
        ((EditSubtitleScene) aCListenerS2S0300100_17.l0).LLLLIILLL((ArrayList) aCListenerS2S0300100_17.l1);
        EditSubtitleScene editSubtitleScene = (EditSubtitleScene) aCListenerS2S0300100_17.l0;
        String simpleName = null;
        if (editSubtitleScene.P) {
            FragmentActivity fragmentActivity = editSubtitleScene.v;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            C1DRD c1drd = new C1DRD();
            EditSubtitleScene editSubtitleScene2 = (EditSubtitleScene) aCListenerS2S0300100_17.l0;
            C1FIL c1fil = (C1FIL) aCListenerS2S0300100_17.l2;
            long j = aCListenerS2S0300100_17.j3;
            FragmentActivity fragmentActivity2 = editSubtitleScene2.v;
            if (fragmentActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity2 = null;
            }
            c1drd.LIZ.LIZ = fragmentActivity2.getString(R.string.__res_0x7f11073d);
            FragmentActivity fragmentActivity3 = editSubtitleScene2.v;
            if (fragmentActivity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity3 = null;
            }
            c1drd.LIZ(fragmentActivity3.getString(R.string.__res_0x7f110cca), null);
            FragmentActivity fragmentActivity4 = editSubtitleScene2.v;
            if (fragmentActivity4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity4 = null;
            }
            c1drd.LIZIZ(fragmentActivity4.getString(R.string.__res_0x7f111e60), new ACListenerS20S0200100_17(editSubtitleScene2, c1fil, j, 0));
            CreativeStyleDialogFactory.LIZ(fragmentActivity, 1209, c1drd).show();
        } else {
            ((EditSubtitleScene) aCListenerS2S0300100_17.l0).LLJJL((C1FIL) aCListenerS2S0300100_17.l2, (int) aCListenerS2S0300100_17.j3);
        }
        ((EditSubtitleScene) aCListenerS2S0300100_17.l0).LLLLLZ(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0300100_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sub9.EditSubtitleScene$enterEditView$1", "com_ss_android_ugc_aweme_shortvideo_subtitle_EditSubtitleScene$enterEditView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS2S0300100_17 aCListenerS2S0300100_17, View view) {
        ((InfiniSubtitleScene) aCListenerS2S0300100_17.l0).LLLILZJ((ArrayList) aCListenerS2S0300100_17.l1);
        InfiniSubtitleScene infiniSubtitleScene = (InfiniSubtitleScene) aCListenerS2S0300100_17.l0;
        String simpleName = null;
        if (infiniSubtitleScene.H) {
            FragmentActivity fragmentActivity = infiniSubtitleScene.r;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            C1DRD c1drd = new C1DRD();
            InfiniSubtitleScene infiniSubtitleScene2 = (InfiniSubtitleScene) aCListenerS2S0300100_17.l0;
            C1FIL c1fil = (C1FIL) aCListenerS2S0300100_17.l2;
            long j = aCListenerS2S0300100_17.j3;
            FragmentActivity fragmentActivity2 = infiniSubtitleScene2.r;
            if (fragmentActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity2 = null;
            }
            c1drd.LIZ.LIZ = fragmentActivity2.getString(R.string.__res_0x7f11073d);
            FragmentActivity fragmentActivity3 = infiniSubtitleScene2.r;
            if (fragmentActivity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity3 = null;
            }
            c1drd.LIZ(fragmentActivity3.getString(R.string.__res_0x7f110cca), null);
            FragmentActivity fragmentActivity4 = infiniSubtitleScene2.r;
            if (fragmentActivity4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity4 = null;
            }
            c1drd.LIZIZ(fragmentActivity4.getString(R.string.__res_0x7f111e60), new ACListenerS20S0200100_17(infiniSubtitleScene2, c1fil, j, 1));
            CreativeStyleDialogFactory.LIZ(fragmentActivity, 1209, c1drd).show();
        } else {
            InterfaceC717640Ryh interfaceC717640Ryh = infiniSubtitleScene.a;
            if (interfaceC717640Ryh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                interfaceC717640Ryh = null;
            }
            interfaceC717640Ryh.LJIIL(true);
            ((InfiniSubtitleScene) aCListenerS2S0300100_17.l0).LLJLIL((C1FIL) aCListenerS2S0300100_17.l2, (int) aCListenerS2S0300100_17.j3);
        }
        ((InfiniSubtitleScene) aCListenerS2S0300100_17.l0).LLLLIL(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0300100_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.InfiniSubtitleScene$enterEditView$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_InfiniSubtitleScene$enterEditView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r1 I:Y.ACListenerS2S0300100_17) (LINE:84017152) Y.ACListenerS2S0300100_17.$t int, block:B:2:0x0000 */
    public ACListenerS2S0300100_17(Object obj, EditSubtitleScene editSubtitleScene, ArrayList<String> arrayList, C1FIL c1fil, long j) {
        int i;
        this.$t = i;
        this.l0 = obj;
        this.l1 = editSubtitleScene;
        this.l2 = arrayList;
        this.j3 = c1fil;
    }
}
