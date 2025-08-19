package X;

import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016310cRe {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("nearby_dialog_gesture", 0);
    public static final String LIZIZ = "nearby_dialog_gesture_record";
    public static final int LIZJ = 3;
    public static WeakReference<FrameLayout> LIZLLL;
    public static WeakReference<DuxGuestureGuideLottieAnimationView> LJ;
    public static Integer LJFF;
    public static int LJI;

    public static void LIZIZ() {
        WeakReference<FrameLayout> weakReference;
        FrameLayout frameLayout;
        int i = LIZJ;
        if (i > 0 && (weakReference = LIZLLL) != null && (frameLayout = weakReference.get()) != null) {
            TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0cRa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout frameLayout2;
                    int iIntValue;
                    WeakReference<FrameLayout> weakReference2;
                    FrameLayout frameLayout3;
                    DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView;
                    FrameLayout frameLayout4;
                    WeakReference<FrameLayout> weakReference3 = C1016310cRe.LIZLLL;
                    if (weakReference3 != null && (frameLayout4 = weakReference3.get()) != null) {
                        frameLayout4.setVisibility(0);
                    }
                    WeakReference<DuxGuestureGuideLottieAnimationView> weakReference4 = C1016310cRe.LJ;
                    if (weakReference4 != null && (duxGuestureGuideLottieAnimationView = weakReference4.get()) != null) {
                        duxGuestureGuideLottieAnimationView.playAnimation();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1016310cRe.LIZIZ);
                    sb.append(C1016310cRe.LJI);
                    String strRelease = StringBuilderCache.release(sb);
                    Keva keva = C1016310cRe.LIZ;
                    Intrinsics.checkNotNullExpressionValue(keva, "keva");
                    C1003610c7A.LIZIZ(keva, strRelease, 365, false);
                    Integer num = C1016310cRe.LJFF;
                    if (num != null && (iIntValue = num.intValue()) > 0 && (weakReference2 = C1016310cRe.LIZLLL) != null && (frameLayout3 = weakReference2.get()) != null) {
                        TimonTransmit.android_view_View_postDelayed(frameLayout3, new Runnable() { // from class: X.0cRt
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Keva keva2 = C1016310cRe.LIZ;
                                C1016310cRe.LIZ();
                            }
                        }, iIntValue * 1000);
                    }
                    WeakReference<FrameLayout> weakReference5 = C1016310cRe.LIZLLL;
                    if (weakReference5 != null && (frameLayout2 = weakReference5.get()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new View.OnClickListener() { // from class: X.04fS
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC1196704fS.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1196704fS viewOnClickListenerC1196704fS, View view) {
                                String simpleName;
                                viewOnClickListenerC1196704fS.getClass();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(System.currentTimeMillis());
                                        sb2.append(",2,");
                                        sb2.append(viewOnClickListenerC1196704fS.toString());
                                        sb2.append(',');
                                        if (view == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb2.append(simpleName);
                                        sb2.append(',');
                                        sb2.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb2.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.DialogGestureHelper$tryShowGesture$2", "com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_DialogGestureHelper$tryShowGesture$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                }
            }, i * 1000);
        }
    }

    public static void LIZ() {
        FrameLayout frameLayout;
        WeakReference<FrameLayout> weakReference = LIZLLL;
        if (weakReference != null && (frameLayout = weakReference.get()) != null && frameLayout.getVisibility() == 0) {
            frameLayout.setVisibility(8);
        }
        LIZLLL = null;
        LJ = null;
        LJFF = null;
        LJI = 0;
    }
}
