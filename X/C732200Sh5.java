package X;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732200Sh5 extends UIScene<C01H1, C732150Sh0> {
    public ViewGroup a;
    public C732210Sh6 b;

    public final void LLJJIJIIJIL() {
        C732210Sh6 c732210Sh6 = this.b;
        C732210Sh6 c732210Sh62 = null;
        if (c732210Sh6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh6 = null;
        }
        float f = 100;
        c732210Sh6.LJI = (int) (getUiActions().LJ.invoke().floatValue() * f);
        C732210Sh6 c732210Sh63 = this.b;
        if (c732210Sh63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh63 = null;
        }
        c732210Sh63.LJII = ((int) (getUiActions().LJFF.invoke().floatValue() * f)) * 100;
        C732210Sh6 c732210Sh64 = this.b;
        if (c732210Sh64 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh64 = null;
        }
        float fFloatValue = getUiActions().LJFF.invoke().floatValue();
        c732210Sh64.getClass();
        int iLIZIZ = C729370ScW.LIZIZ(fFloatValue);
        if (c732210Sh64.LJIIIZ) {
            c732210Sh64.LIZIZ.setProgress(iLIZIZ);
        }
        C732210Sh6 c732210Sh65 = this.b;
        if (c732210Sh65 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh65 = null;
        }
        float fFloatValue2 = getUiActions().LJ.invoke().floatValue();
        c732210Sh65.getClass();
        int iLIZIZ2 = C729370ScW.LIZIZ(fFloatValue2);
        c732210Sh65.LJIIIIZZ = iLIZIZ2;
        if (c732210Sh65.LJIIIZ) {
            c732210Sh65.LIZJ.setProgress(iLIZIZ2);
        }
        C732160Sh1 c732160Sh1Invoke = getUiActions().LJI.invoke();
        C732210Sh6 c732210Sh66 = this.b;
        if (c732210Sh66 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh66 = null;
        }
        c732210Sh66.LIZ(c732160Sh1Invoke.LIZ);
        c732210Sh66.LIZIZ(c732160Sh1Invoke.LIZIZ);
        C732210Sh6 c732210Sh67 = this.b;
        if (c732210Sh67 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
        } else {
            c732210Sh62 = c732210Sh67;
        }
        c732210Sh62.LIZLLL(true);
    }

    @Override // com.bytedance.scene.Scene
    public final void onVisibleChanged(boolean z) {
        super.onVisibleChanged(z);
        if (z) {
            LLJJIJIIJIL();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        int i;
        super.onActivityCreated(bundle);
        this.b = new C732210Sh6();
        C732210Sh6 c732210Sh6 = null;
        if (getActivity() instanceof C0GX3) {
            ComponentCallbacks2 activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            c0gx3 = (C0GX3) activity;
        } else {
            c0gx3 = null;
        }
        C732210Sh6 c732210Sh62 = this.b;
        if (c732210Sh62 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh62 = null;
        }
        Intrinsics.checkNotNull(getActivity(), "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c732210Sh62.LJIIL = c0gx3;
        C732210Sh6 c732210Sh63 = this.b;
        if (c732210Sh63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh63 = null;
        }
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeLayout");
            viewGroup = null;
        }
        c732210Sh63.LIZ = viewGroup;
        C732210Sh6 c732210Sh64 = this.b;
        if (c732210Sh64 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh64 = null;
        }
        boolean zBooleanValue = getUiActions().LIZ.invoke().booleanValue();
        c732210Sh64.getClass();
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 100;
        }
        c732210Sh64.LJII = i;
        C732210Sh6 c732210Sh65 = this.b;
        if (c732210Sh65 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh65 = null;
        }
        c732210Sh65.LIZJ();
        C732210Sh6 c732210Sh66 = this.b;
        if (c732210Sh66 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh66 = null;
        }
        c732210Sh66.LJIIJ = new InterfaceC732270ShC() { // from class: X.0Sh3
            @Override // X.InterfaceC732270ShC
            public final void LIZ(float f) {
                this.LIZ.getUiActions().LIZJ.invoke(Float.valueOf(f), Boolean.TRUE);
            }

            @Override // X.InterfaceC732270ShC
            public final void LJJIIJZLJL(float f, boolean z) {
                this.LIZ.getUiActions().LIZIZ.invoke(Float.valueOf(f), Boolean.valueOf(z));
            }
        };
        C732210Sh6 c732210Sh67 = this.b;
        if (c732210Sh67 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh67 = null;
        }
        c732210Sh67.LJIIJJI = new InterfaceC674140QPp() { // from class: X.0Sh8
            @Override // X.InterfaceC674140QPp
            public final void LJJJJIZL() {
                C732210Sh6 c732210Sh68 = this.LIZ.b;
                if (c732210Sh68 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
                    c732210Sh68 = null;
                }
                c732210Sh68.LIZLLL(false);
                this.LIZ.getUiActions().LIZLLL.invoke();
            }
        };
        C732210Sh6 c732210Sh68 = this.b;
        if (c732210Sh68 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh68 = null;
        }
        c732210Sh68.LJ.setText(getString(R.string.__res_0x7f11017f));
        C732210Sh6 c732210Sh69 = this.b;
        if (c732210Sh69 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
        } else {
            c732210Sh6 = c732210Sh69;
        }
        c732210Sh6.LIZLLL.setText(getString(R.string.__res_0x7f117352));
        LLJJIJIIJIL();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de7, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pes);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout = new FrameLayout(requireSceneContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.04k2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1225104k2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1225104k2 viewOnClickListenerC1225104k2, View view) {
                String simpleName;
                viewOnClickListenerC1225104k2.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1225104k2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.editvolume.InfiniEditVolumeScene$onCreateView$1", "com_ss_android_ugc_aweme_tools_infini_editvolume_InfiniEditVolumeScene$onCreateView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return frameLayout;
    }
}
