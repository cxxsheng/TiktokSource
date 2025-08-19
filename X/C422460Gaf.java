package X;

import X.C422410Gaa;
import Y.ACListenerS16S0200000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0Gaf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422460Gaf extends UIScene<C422410Gaa, C422450Gae> {
    public SmartImageView a;
    public ViewGroup b;
    public boolean c = true;

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        if (!this.c) {
            SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0GW6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImmersionBar immersionBarWith = ImmersionBar.with(this.a.requireActivity());
                    immersionBarWith.navigationBarColor("#121212");
                    immersionBarWith.init();
                }
            }, 20L);
            SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0Gag
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImmersionBar immersionBarWith = ImmersionBar.with(this.a.requireActivity());
                    immersionBarWith.statusBarColor("#121212");
                    immersionBarWith.statusBarDarkFont(false);
                    immersionBarWith.init();
                }
            }, 200L);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        if (!this.c) {
            ImmersionBar immersionBarWith = ImmersionBar.with(requireActivity());
            immersionBarWith.statusBarColor("#F3F3F4");
            immersionBarWith.navigationBarColor("#FFFFFF");
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.init();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.ad2);
        Intrinsics.checkNotNull(viewGroup);
        this.b = viewGroup;
        if ((viewGroup instanceof ScaleGestureLayout) && viewGroup != null) {
            ScaleGestureLayout scaleGestureLayout = (ScaleGestureLayout) viewGroup;
            scaleGestureLayout.I.LIZIZ = false;
            scaleGestureLayout.setZoomListener(new InterfaceC2312111FVm() { // from class: X.0Gad
                @Override // X.InterfaceC2312111FVm
                public final void LJJJLZIJ() {
                }

                @Override // X.InterfaceC2312111FVm
                public final void onLongPress() {
                }

                @Override // X.InterfaceC2312111FVm
                public final void LIZIZ() {
                    C417920GKd.LJI("FusionToolsPage", "toolsPreviewGestureLayout onScaleBegin");
                }

                @Override // X.InterfaceC2312111FVm
                public final void onExit() {
                    C417920GKd.LJI("FusionToolsPage", "toolsPreviewGestureLayout onExit");
                }

                @Override // X.InterfaceC2312111FVm
                public final void onClick() {
                    this.LIZ.getUiActions().LIZ.invoke();
                    this.LIZ.requireActivity().findViewById(R.id.aew);
                    C417920GKd.LJI("FusionToolsPage", "toolsPreviewGestureLayout onClick");
                }

                @Override // X.InterfaceC2312111FVm
                public final void LIZ(float f) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toolsPreviewGestureLayout onAlphaPercent ");
                    sb.append(f);
                    C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC2312111FVm
                public final void onScaleEnd(float f) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toolsPreviewGestureLayout onScaleEnd ");
                    sb.append(f);
                    C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
                }
            });
        }
        View viewRequireViewById = requireViewById(R.id.ad3);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.a = (SmartImageView) viewRequireViewById;
        View viewFindViewById = findViewById(R.id.iv_back);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 949));
        }
        View viewFindViewById2 = findViewById(R.id._16a_res_0x7f0ab6d5);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(viewFindViewById2, this, 950));
        }
        View viewFindViewById3 = findViewById(R.id.cel);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS16S0200000_2(viewFindViewById3, this, 951));
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsImagePreviewUIScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C422410Gaa) obj).LIZIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 334), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsImagePreviewUIScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C422410Gaa) obj).LIZJ);
            }
        }, null, new ALambdaS893S0100000_9(this, 335), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d022a, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = C706770RhA.LJIILIIL(container.getContext());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: X.04hs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1211704hs.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1211704hs viewOnClickListenerC1211704hs, View view) {
                String simpleName;
                viewOnClickListenerC1211704hs.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1211704hs.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsImagePreviewUIScene$onCreateView$1$2", "com_ss_android_ugc_aweme_servicimpl_aicreation_fusion_AIGCUgcFusionToolsImagePreviewUIScene$onCreateView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return viewGroup;
    }
}
