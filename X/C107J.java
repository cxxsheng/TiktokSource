package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.api.EnterpriseModuleDetailApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.107J, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C107J extends C107W {
    public boolean f;

    @Override // X.C107W
    public final void LJIIIIZZ() {
        LIZIZ().getViewLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.107I
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                C107J c107j = this.a;
                if (c107j.f) {
                    c107j.f = false;
                    EnterpriseModuleDetailApi.LIZ().continueWith(new C107H(c107j), Task.UI_THREAD_EXECUTOR);
                }
            }
        });
    }

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!C192374107t.LIZLLL(user)) {
            return false;
        }
        EnterpriseServiceImpl.LJJJJLL();
        if (!C192374107t.LIZ(user, "HeadImage")) {
            return false;
        }
        LJII("edit_profile_head_image_show");
        return true;
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, C107J.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LIZJ().setLeftText(LJ(R.string.__res_0x7f113918));
        LIZJ().setHintText(LJ(R.string.__res_0x7f117083));
        EnterpriseModuleDetailApi.LIZ().continueWith(new C107H(this), Task.UI_THREAD_EXECUTOR);
    }

    public static void LJIIJJI(C107J c107j, View view) {
        String simpleName;
        c107j.LJII("edit_profile_head_image_click");
        C192369107o.LIZIZ("edit");
        c107j.f = true;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c107j.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.EnterpriseHeadImageItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_EnterpriseHeadImageItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
