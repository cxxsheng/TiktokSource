package X;

import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.08Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2158808Rb extends C818150VwQ {
    public static C20234413zf a;

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.iid);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.08Ra
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC2158708Ra.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2158708Ra viewOnClickListenerC2158708Ra, View view) {
                    String simpleName;
                    viewOnClickListenerC2158708Ra.getClass();
                    C20234413zf c20234413zf = C2158808Rb.a;
                    if (c20234413zf != null) {
                        c20234413zf.onOfflineCancelClick();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", OfflineReportEvent.LJJJZ);
                        eventMapBuilderNewBuilder.appendParam("stay_duration", (SystemClock.elapsedRealtime() - OfflineReportEvent.LJJZ) / 1000);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_consumption", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportOfflineNetConsumption", "()V", "0");
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2158708Ra.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.OfflineMode.OfflineSkylightPresenter$onBindSafe$1", "com_ss_android_ugc_aweme_feed_OfflineMode_OfflineSkylightPresenter$onBindSafe$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
