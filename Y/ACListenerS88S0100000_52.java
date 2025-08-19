package Y;

import X.AbstractViewOnTouchListenerC2384681IGp;
import X.C0XNL;
import X.C1473905j4;
import X.C1795780wir;
import X.C1DSH;
import X.C2381221I3h;
import X.ViewOnTouchListenerC2384601IGh;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.live.performance.views.charts.LineChartView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.CukaieManifest;
import defpackage.v2;

/* loaded from: classes49.dex */
public class ACListenerS88S0100000_52 implements View.OnClickListener {
    public final int $t;
    public Object l0;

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
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public static final void onClick$2(ACListenerS88S0100000_52 aCListenerS88S0100000_52, View view) {
        ((C2381221I3h) aCListenerS88S0100000_52.l0).LIZIZ();
    }

    public ACListenerS88S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$3(ACListenerS88S0100000_52 aCListenerS88S0100000_52, View view) {
        C2381221I3h c2381221I3h = (C2381221I3h) aCListenerS88S0100000_52.l0;
        c2381221I3h.LIZ();
        c2381221I3h.LIZJ();
    }

    public static final void onClick$0(ACListenerS88S0100000_52 aCListenerS88S0100000_52, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS88S0100000_52, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS88S0100000_52.class.getName());
            LIZ$0(aCListenerS88S0100000_52, view);
        }
    }

    public static final void onClick$1(ACListenerS88S0100000_52 aCListenerS88S0100000_52, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS88S0100000_52, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS88S0100000_52.class.getName());
            LIZ$1(aCListenerS88S0100000_52, view);
        }
    }

    public static final void onClick$4(ACListenerS88S0100000_52 aCListenerS88S0100000_52, View view) {
        C2381221I3h c2381221I3h = (C2381221I3h) aCListenerS88S0100000_52.l0;
        LineChartView lineChartView = c2381221I3h.LJIIL;
        if (lineChartView != null && c2381221I3h.LJJIII != null) {
            lineChartView.LJ(true);
            c2381221I3h.LJJIII.setClickable(c2381221I3h.LJIIL.LIZ(true));
        }
    }

    public static final void onClick$5(ACListenerS88S0100000_52 aCListenerS88S0100000_52, View view) {
        C2381221I3h c2381221I3h = (C2381221I3h) aCListenerS88S0100000_52.l0;
        LineChartView lineChartView = c2381221I3h.LJIIL;
        if (lineChartView != null && c2381221I3h.LJJIIJ != null) {
            lineChartView.LJ(false);
            c2381221I3h.LJJIIJ.setClickable(c2381221I3h.LJIIL.LIZ(false));
        }
    }

    public static void LIZ$0(final ACListenerS88S0100000_52 aCListenerS88S0100000_52, View view) {
        String simpleName;
        ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).getClass();
        AbstractViewOnTouchListenerC2384681IGp abstractViewOnTouchListenerC2384681IGp = (AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0;
        int i = abstractViewOnTouchListenerC2384681IGp.f5035t;
        if (i != 1 && i != 10 && i != 14) {
            if ((i == 3 || i == 2 || i == 11) && abstractViewOnTouchListenerC2384681IGp.C1) {
                abstractViewOnTouchListenerC2384681IGp.LJJIIZI();
                CameraShootSource cameraShootSource = ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).t4;
                if (cameraShootSource == null || !cameraShootSource.LJI()) {
                    ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).s4.LJ();
                }
                Activity activity = ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).x1;
                if (activity != null) {
                    C1473905j4.LIZ(view, activity.getString(R.string.__res_0x7f11011d));
                }
            }
        } else if (!abstractViewOnTouchListenerC2384681IGp.s4.LJII(0)) {
            AbstractViewOnTouchListenerC2384681IGp abstractViewOnTouchListenerC2384681IGp2 = (AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0;
            if (abstractViewOnTouchListenerC2384681IGp2.u1) {
                if (!CreativePermissionManager.LJ(31, abstractViewOnTouchListenerC2384681IGp2.getContext())) {
                    C1DSH.LIZ(((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).x1, new AObjectS53S0000000_52(30), new AObjectS53S0000000_52(31));
                } else {
                    CameraShootSource cameraShootSource2 = ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).t4;
                    if (cameraShootSource2 == null || !cameraShootSource2.LJI()) {
                        ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).s4.shotScreen();
                    }
                    AbstractViewOnTouchListenerC2384681IGp abstractViewOnTouchListenerC2384681IGp3 = (AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0;
                    abstractViewOnTouchListenerC2384681IGp3.u2 = true;
                    if (!abstractViewOnTouchListenerC2384681IGp3.P0) {
                        if (!abstractViewOnTouchListenerC2384681IGp3.LJJJJI()) {
                            ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L).withEndAction(new Runnable() { // from class: X.1H0m
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ((AbstractViewOnTouchListenerC2384681IGp) this.a.l0).animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                                }
                            }).start();
                        } else {
                            ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).LJJJLIIL();
                        }
                    }
                }
            } else if (!CreativePermissionManager.LJIILIIL(31, abstractViewOnTouchListenerC2384681IGp2.getContext())) {
                C1DSH.LIZ(((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).x1, new AObjectS53S0000000_52(32), new AObjectS53S0000000_52(33));
            } else {
                CameraShootSource cameraShootSource3 = ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).t4;
                if (cameraShootSource3 == null || !cameraShootSource3.LJI()) {
                    ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).s4.onRecordStart();
                }
                AbstractViewOnTouchListenerC2384681IGp abstractViewOnTouchListenerC2384681IGp4 = (AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0;
                if (!abstractViewOnTouchListenerC2384681IGp4.P0) {
                    int i2 = abstractViewOnTouchListenerC2384681IGp4.f5035t;
                    if (i2 == 1) {
                        abstractViewOnTouchListenerC2384681IGp4.L0 = true;
                        abstractViewOnTouchListenerC2384681IGp4.LJJIIZ(2);
                    } else if (i2 == 10) {
                        abstractViewOnTouchListenerC2384681IGp4.L0 = true;
                        abstractViewOnTouchListenerC2384681IGp4.LJJIIZ(11);
                    }
                    ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).invalidate();
                }
                Activity activity2 = ((AbstractViewOnTouchListenerC2384681IGp) aCListenerS88S0100000_52.l0).x1;
                if (activity2 != null) {
                    C1473905j4.LIZ(view, activity2.getString(R.string.__res_0x7f11012e));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS88S0100000_52.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.StoryBaseRecordLayout$2", "com_ss_android_ugc_aweme_shortvideo_widget_StoryBaseRecordLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(final ACListenerS88S0100000_52 aCListenerS88S0100000_52, View view) {
        String simpleName;
        ViewOnTouchListenerC2384601IGh viewOnTouchListenerC2384601IGh = (ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0;
        int i = viewOnTouchListenerC2384601IGh.f;
        if (i != 1 && i != 10) {
            if ((i == 3 || i == 2 || i == 11) && viewOnTouchListenerC2384601IGh.f5029J) {
                viewOnTouchListenerC2384601IGh.LJIIIZ();
                ((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).T1.LJ();
                C1473905j4.LIZ(view, CukaieManifest.LIZ().getString(R.string.__res_0x7f11011d));
            }
        } else if (!viewOnTouchListenerC2384601IGh.T1.LJIIIIZZ()) {
            ViewOnTouchListenerC2384601IGh viewOnTouchListenerC2384601IGh2 = (ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0;
            if (viewOnTouchListenerC2384601IGh2.H) {
                if (!C1795780wir.LIZ().LJII().LJIJJ(((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).I)) {
                    C1795780wir.LIZ().LJII().LJIILL(((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).I, new AObjectS53S0000000_52(46), new AObjectS53S0000000_52(47));
                } else {
                    ((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).T1.shotScreen();
                    ViewOnTouchListenerC2384601IGh viewOnTouchListenerC2384601IGh3 = (ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0;
                    if (!viewOnTouchListenerC2384601IGh3.C) {
                        viewOnTouchListenerC2384601IGh3.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L).withEndAction(new Runnable() { // from class: X.07xs
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((ViewOnTouchListenerC2384601IGh) this.a.l0).animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                            }
                        }).start();
                    }
                }
            } else if (viewOnTouchListenerC2384601IGh2.g == 4) {
                if (!C1795780wir.LIZ().LJII().LJIJJ(((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).I)) {
                    C1795780wir.LIZ().LJII().LJIILL(((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).I, new AObjectS53S0000000_52(48), new AObjectS53S0000000_52(49));
                } else {
                    ((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).T1.LJI();
                    ViewOnTouchListenerC2384601IGh viewOnTouchListenerC2384601IGh4 = (ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0;
                    if (!viewOnTouchListenerC2384601IGh4.C) {
                        viewOnTouchListenerC2384601IGh4.LJIIIIZZ(2);
                        ((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).invalidate();
                    }
                }
            } else if (!C1795780wir.LIZ().LJII().LJIILJJIL(((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).I)) {
                C1795780wir.LIZ().LJII().LJIILL(((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).I, new AObjectS53S0000000_52(50), new AObjectS53S0000000_52(51));
            } else {
                ((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).T1.onRecordStart();
                ViewOnTouchListenerC2384601IGh viewOnTouchListenerC2384601IGh5 = (ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0;
                if (!viewOnTouchListenerC2384601IGh5.C) {
                    int i2 = viewOnTouchListenerC2384601IGh5.f;
                    if (i2 == 1) {
                        viewOnTouchListenerC2384601IGh5.B = true;
                        viewOnTouchListenerC2384601IGh5.LJIIIIZZ(2);
                    } else if (i2 == 10) {
                        viewOnTouchListenerC2384601IGh5.B = true;
                        viewOnTouchListenerC2384601IGh5.LJIIIIZZ(11);
                    }
                    ((ViewOnTouchListenerC2384601IGh) aCListenerS88S0100000_52.l0).invalidate();
                }
                C1473905j4.LIZ(view, CukaieManifest.LIZ().getString(R.string.__res_0x7f11012e));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS88S0100000_52.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.ui.progress.MomentStoryBaseRecordLayout$2", "com_ss_android_ugc_closefriends_camera_ui_progress_MomentStoryBaseRecordLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
