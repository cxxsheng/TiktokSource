package Y;

import X.C0XNL;
import X.C1425070n4w;
import X.C1425110n50;
import X.C1462100o2f;
import X.C1462500o3J;
import X.C1462620o3V;
import X.C1462630o3W;
import X.C1462660o3Z;
import X.C1462810o3o;
import X.InterfaceC1462830o3q;
import android.view.View;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackFrom;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACListenerS11S0301000_30 implements View.OnClickListener {
    public final int $t;
    public int i3;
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
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS11S0301000_30 aCListenerS11S0301000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS11S0301000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0301000_30.class.getName());
            LIZ$0(aCListenerS11S0301000_30, view);
        }
    }

    public static final void onClick$1(ACListenerS11S0301000_30 aCListenerS11S0301000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS11S0301000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0301000_30.class.getName());
            LIZ$1(aCListenerS11S0301000_30, view);
        }
    }

    public static final void onClick$2(ACListenerS11S0301000_30 aCListenerS11S0301000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS11S0301000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0301000_30.class.getName());
            LIZ$2(aCListenerS11S0301000_30, view);
        }
    }

    public static final void onClick$3(ACListenerS11S0301000_30 aCListenerS11S0301000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS11S0301000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0301000_30.class.getName());
            LIZ$3(aCListenerS11S0301000_30, view);
        }
    }

    public static final void onClick$4(ACListenerS11S0301000_30 aCListenerS11S0301000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS11S0301000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0301000_30.class.getName());
            LIZ$4(aCListenerS11S0301000_30, view);
        }
    }

    public static void LIZ$2(ACListenerS11S0301000_30 aCListenerS11S0301000_30, View view) {
        String simpleName;
        InterfaceC1462830o3q interfaceC1462830o3q = (InterfaceC1462830o3q) aCListenerS11S0301000_30.l0;
        if (interfaceC1462830o3q != null) {
            Intrinsics.checkNotNull(view);
            interfaceC1462830o3q.LIZ(view, (C1462500o3J) aCListenerS11S0301000_30.l1, aCListenerS11S0301000_30.i3, new C1462100o2f(((C1462660o3Z) aCListenerS11S0301000_30.l2).b, OpenFeatureIconCallbackType.DEBUG_BUTTON));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0301000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.del.v3.OpenFeatureTabListItemDebugModeViewHolder$bindIconViewHolder$1", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_viewholder_delegate_v3_OpenFeatureTabListItemDebugModeViewHolder$bindIconViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS11S0301000_30 aCListenerS11S0301000_30, View view) {
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null) {
            C1462500o3J c1462500o3J = (C1462500o3J) aCListenerS11S0301000_30.l1;
            iBroadcastService.putInteractToolsMobInfo(c1462500o3J.l, new C1425110n50(c1462500o3J.LJFF(), ((C1462500o3J) aCListenerS11S0301000_30.l1).getInteractId(), "interactive_extension_homepage", ((C1462500o3J) aCListenerS11S0301000_30.l1).u.LJII().g));
        }
        InterfaceC1462830o3q interfaceC1462830o3q = (InterfaceC1462830o3q) aCListenerS11S0301000_30.l0;
        String simpleName = null;
        if (interfaceC1462830o3q != null) {
            interfaceC1462830o3q.LIZ(((C1462620o3V) aCListenerS11S0301000_30.l2).k, (C1462500o3J) aCListenerS11S0301000_30.l1, aCListenerS11S0301000_30.i3, null);
        }
        C1462500o3J c1462500o3J2 = (C1462500o3J) aCListenerS11S0301000_30.l1;
        C1425070n4w.LIZ(c1462500o3J2.l, c1462500o3J2.y);
        ((C1462620o3V) aCListenerS11S0301000_30.l2).i2();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0301000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.OpenFeatureInteractTabItemViewHolder$bindInteractItemViewHolder$10", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_viewholder_OpenFeatureInteractTabItemViewHolder$bindInteractItemViewHolder$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS11S0301000_30 aCListenerS11S0301000_30, View view) {
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null) {
            C1462500o3J c1462500o3J = (C1462500o3J) aCListenerS11S0301000_30.l1;
            iBroadcastService.putInteractToolsMobInfo(c1462500o3J.l, new C1425110n50(c1462500o3J.LJFF(), ((C1462500o3J) aCListenerS11S0301000_30.l1).getInteractId(), "interactive_extension_detailpage", ((C1462500o3J) aCListenerS11S0301000_30.l1).u.LJII().g));
        }
        InterfaceC1462830o3q interfaceC1462830o3q = (InterfaceC1462830o3q) aCListenerS11S0301000_30.l0;
        String simpleName = null;
        if (interfaceC1462830o3q != null) {
            View itemView = ((C1462620o3V) aCListenerS11S0301000_30.l2).itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            interfaceC1462830o3q.LIZ(itemView, (C1462500o3J) aCListenerS11S0301000_30.l1, aCListenerS11S0301000_30.i3, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0301000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.OpenFeatureInteractTabItemViewHolder$bindInteractItemViewHolder$9", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_viewholder_OpenFeatureInteractTabItemViewHolder$bindInteractItemViewHolder$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS11S0301000_30 aCListenerS11S0301000_30, View view) {
        String simpleName;
        IBroadcastService iBroadcastService;
        C1462630o3W c1462630o3W = (C1462630o3W) aCListenerS11S0301000_30.l1;
        C1462500o3J c1462500o3J = (C1462500o3J) aCListenerS11S0301000_30.l2;
        c1462630o3W.getClass();
        if (C1462630o3W.j2(c1462500o3J) && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
            C1462500o3J c1462500o3J2 = (C1462500o3J) aCListenerS11S0301000_30.l2;
            iBroadcastService.putInteractToolsMobInfo(c1462500o3J2.l, new C1425110n50(c1462500o3J2.LJFF(), ((C1462500o3J) aCListenerS11S0301000_30.l2).getInteractId(), "interactive_extension_homepage", ((C1462500o3J) aCListenerS11S0301000_30.l2).u.LJII().g));
        }
        InterfaceC1462830o3q interfaceC1462830o3q = (InterfaceC1462830o3q) aCListenerS11S0301000_30.l0;
        if (interfaceC1462830o3q != null) {
            C1462630o3W c1462630o3W2 = (C1462630o3W) aCListenerS11S0301000_30.l1;
            interfaceC1462830o3q.LIZ(c1462630o3W2.i, (C1462500o3J) aCListenerS11S0301000_30.l2, aCListenerS11S0301000_30.i3, new C1462100o2f(c1462630o3W2.b, OpenFeatureIconCallbackType.START_BUTTON));
        }
        C1462630o3W c1462630o3W3 = (C1462630o3W) aCListenerS11S0301000_30.l1;
        C1462500o3J c1462500o3J3 = (C1462500o3J) aCListenerS11S0301000_30.l2;
        c1462630o3W3.getClass();
        if (C1462630o3W.j2(c1462500o3J3)) {
            C1462500o3J c1462500o3J4 = (C1462500o3J) aCListenerS11S0301000_30.l2;
            C1425070n4w.LIZ(c1462500o3J4.l, c1462500o3J4.y);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0301000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.del.v3.OpenFeatureTabListItemViewHolderV3$bindIconViewHolder$6", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_viewholder_delegate_v3_OpenFeatureTabListItemViewHolderV3$bindIconViewHolder$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS11S0301000_30 aCListenerS11S0301000_30, View view) {
        String simpleName;
        IBroadcastService iBroadcastService;
        if (C1462810o3o.LIZ(((C1462500o3J) aCListenerS11S0301000_30.l1).getInteractId()) && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
            C1462500o3J c1462500o3J = (C1462500o3J) aCListenerS11S0301000_30.l1;
            iBroadcastService.putInteractToolsMobInfo(c1462500o3J.l, new C1425110n50(c1462500o3J.LJFF(), ((C1462500o3J) aCListenerS11S0301000_30.l1).getInteractId(), "interactive_extension_detailpage", ((C1462500o3J) aCListenerS11S0301000_30.l1).u.LJII().g));
        }
        InterfaceC1462830o3q interfaceC1462830o3q = (InterfaceC1462830o3q) aCListenerS11S0301000_30.l0;
        if (interfaceC1462830o3q != null) {
            interfaceC1462830o3q.LIZ((View) aCListenerS11S0301000_30.l2, (C1462500o3J) aCListenerS11S0301000_30.l1, aCListenerS11S0301000_30.i3, new C1462100o2f(OpenFeatureIconCallbackFrom.RECENT_USE, OpenFeatureIconCallbackType.ITEM_CONTENT));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0301000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.ada.v3.OpenFeatureRecentUseItemViewHolderV3$bindIconViewHolder$1", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_adapter_v3_OpenFeatureRecentUseItemViewHolderV3$bindIconViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS11S0301000_30(int i, Object obj, Object obj2, Object obj3, int i2) {
        this.$t = i2;
        this.l0 = obj3;
        this.l1 = obj2;
        this.l2 = obj;
        this.i3 = i;
    }
}
