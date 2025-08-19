package Y;

import X.C0XNL;
import X.C10V1;
import X.C1203200hJ5;
import X.C1203220hJ7;
import X.C1478810oTc;
import X.C162L;
import X.C2283401EJb;
import X.InterfaceC1652306Sg;
import android.view.View;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.roommanage.LiveRoomManageListView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ACListenerS8S0101000_3 implements View.OnClickListener {
    public final int $t;
    public int i1;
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

    public ACListenerS8S0101000_3(LiveRoomManageListView liveRoomManageListView, int i) {
        this.$t = i;
        this.i1 = 1;
        this.l0 = liveRoomManageListView;
    }

    public static final void onClick$0(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS8S0101000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0101000_3.class.getName());
            LIZ$0(aCListenerS8S0101000_3, view);
        }
    }

    public static final void onClick$1(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS8S0101000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0101000_3.class.getName());
            LIZ$1(aCListenerS8S0101000_3, view);
        }
    }

    public static final void onClick$2(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS8S0101000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0101000_3.class.getName());
            LIZ$2(aCListenerS8S0101000_3, view);
        }
    }

    public static final void onClick$3(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS8S0101000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0101000_3.class.getName());
            LIZ$3(aCListenerS8S0101000_3, view);
        }
    }

    public static final void onClick$4(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS8S0101000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0101000_3.class.getName());
            LIZ$4(aCListenerS8S0101000_3, view);
        }
    }

    public static final void onClick$5(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS8S0101000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0101000_3.class.getName());
            LIZ$5(aCListenerS8S0101000_3, view);
        }
    }

    public static void LIZ$2(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        String simpleName;
        ((C162L) aCListenerS8S0101000_3.l0).b.d.setValue(Integer.valueOf(aCListenerS8S0101000_3.i1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0101000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.loc2.p.PoiListAdapter$PoiViewHolder$bind$1", "com_ss_android_ugc_aweme_im_sdk_chat_location_poi_PoiListAdapter$PoiViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        String simpleName;
        InterfaceC1652306Sg interfaceC1652306Sg;
        aCListenerS8S0101000_3.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (interfaceC1652306Sg = ((C10V1) aCListenerS8S0101000_3.l0).LIZLLL) != null) {
            Intrinsics.checkNotNull(view);
            interfaceC1652306Sg.LJIJJLI(aCListenerS8S0101000_3.i1, view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0101000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ada.ProfileBannerAdapter$PhoneBannerViewHolder$bind$1", "com_ss_android_ugc_aweme_profile_adapter_ProfileBannerAdapter$PhoneBannerViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        String simpleName;
        InterfaceC1652306Sg interfaceC1652306Sg;
        aCListenerS8S0101000_3.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (interfaceC1652306Sg = ((C10V1) aCListenerS8S0101000_3.l0).LIZLLL) != null) {
            Intrinsics.checkNotNull(view);
            interfaceC1652306Sg.LJIJJLI(aCListenerS8S0101000_3.i1, view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0101000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pad1.PadBannerViewHolder$bind$3", "com_ss_android_ugc_aweme_profile_pad_PadBannerViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS8S0101000_3 r4, android.view.View r5) {
        /*
            java.lang.Object r1 = r4.l0
            com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout r1 = (com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout) r1
            com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout$OnCategoryTabListener r0 = r1.f6328t
            if (r0 == 0) goto L1c
            androidx.viewpager.widget.ViewPager r0 = r1.b
            int r0 = r0.getCurrentItem()
            int r1 = r4.i1
            if (r0 != r1) goto L1c
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout r0 = (com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout) r0
            com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout$OnCategoryTabListener r0 = r0.f6328t
            r0.onCurrentTabClick(r1)
            goto L2c
        L1c:
            java.lang.Object r1 = r4.l0
            com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout r1 = (com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout) r1
            r0 = 1
            r1.e = r0
            com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout$OnCategoryTabListener r1 = r1.f6328t
            if (r1 == 0) goto L2c
            int r0 = r4.i1
            r1.onOtherTabClick(r0)
        L2c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L7b
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7b
            if (r0 == 0) goto L87
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L7b
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L7b
            if (r0 == 0) goto L87
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L7b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7b
            r2.<init>()     // Catch: java.lang.Exception -> L7b
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L7b
            r2.append(r0)     // Catch: java.lang.Exception -> L7b
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L7b
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L7b
            r2.append(r0)     // Catch: java.lang.Exception -> L7b
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L7b
            if (r5 == 0) goto L5e
            goto L60
        L5e:
            r0 = 0
            goto L68
        L60:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L7b
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L7b
        L68:
            r2.append(r0)     // Catch: java.lang.Exception -> L7b
            r2.append(r1)     // Catch: java.lang.Exception -> L7b
            r2.append(r3)     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L7b
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L7b
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L7b
            return
        L7b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.roommanage.com.LiveRoomTabLayout$2"
            java.lang.String r2 = "com_bytedance_android_livesdk_chatroom_roommanage_common_LiveRoomTabLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS8S0101000_3.LIZ$0(Y.ACListenerS8S0101000_3, android.view.View):void");
    }

    public static void LIZ$1(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        String simpleName = null;
        if (1 == aCListenerS8S0101000_3.i1) {
            ((LiveRoomManageListView) aCListenerS8S0101000_3.l0).LIZIZ();
        } else {
            LiveRoomManageListView liveRoomManageListView = (LiveRoomManageListView) aCListenerS8S0101000_3.l0;
            if (!NetworkUtils.isNetworkAvailable(liveRoomManageListView.getContext())) {
                C1478810oTc.LIZ(liveRoomManageListView.getContext(), R.string.__res_0x7f11947c);
                ((LoadingStatusView) liveRoomManageListView.LIZ(R.id.wge)).LIZJ();
            } else {
                C2283401EJb c2283401EJb = liveRoomManageListView.f6906m;
                if (c2283401EJb != null) {
                    Intrinsics.checkNotNull(c2283401EJb);
                    liveRoomManageListView.getClass();
                    c2283401EJb.LIZ(0, 0L, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0101000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.roommanage.LiveRoomManageListView$initStatusView$1", "com_bytedance_android_livesdk_roommanage_LiveRoomManageListView$initStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$5(ACListenerS8S0101000_3 aCListenerS8S0101000_3, View view) {
        String simpleName;
        aCListenerS8S0101000_3.getClass();
        try {
            Function3<Integer, View, C1203220hJ7, Unit> function3 = ((C1203200hJ5) aCListenerS8S0101000_3.l0).a;
            if (function3 != 0) {
                Integer numValueOf = Integer.valueOf(aCListenerS8S0101000_3.i1);
                Intrinsics.checkNotNull(view);
                function3.invoke(numValueOf, view, ((ArrayList) ((C1203200hJ5) aCListenerS8S0101000_3.l0).b).get(aCListenerS8S0101000_3.i1));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.creationassistant.RequirementsAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_bottomagent_creationassistant_RequirementsAdapter$onBindViewHolder$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0101000_3.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.creationassistant.RequirementsAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_bottomagent_creationassistant_RequirementsAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS8S0101000_3(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }

    public ACListenerS8S0101000_3(C10V1 c10v1, int i, boolean z, int i2) {
        this.$t = i2;
        this.l0 = c10v1;
        this.i1 = i;
    }
}
