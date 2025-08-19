package Y;

import X.C057W;
import X.C0XNL;
import X.C1002310c54;
import X.C1223050hp6;
import X.C1373505Ja;
import X.C1402205Ub;
import X.C1419705aK;
import X.C16JU;
import X.C1726060uuP;
import X.C1745020vOz;
import X.C817760Vvn;
import X.InterfaceC1272304re;
import X.InterfaceC20796116Jg;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.fragment.AdCommentViewHolder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.TaskListItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pinch.ui.PinchPlayPauseView;
import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.services.PoiSearchService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.shortvideo.scheduledpublish.ScheduledPublishHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public class ACListenerS0S0210000_2 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws UnsupportedEncodingException {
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
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$0(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$1(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$10(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$10(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$11(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$12(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$12(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$13(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$13(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$14(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$14(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$15(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) throws UnsupportedEncodingException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$15(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$16(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$16(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$17(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$17(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$18(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$18(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$19(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$19(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$2(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$20(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$20(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$21(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$21(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$22(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$22(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$23(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$23(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$24(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$24(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$25(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$25(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$26(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$26(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$3(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$4(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$5(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$6(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$7(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$8(aCListenerS0S0210000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS0S0210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0210000_2.class.getName());
            LIZ$9(aCListenerS0S0210000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        ((InterfaceC1272304re) aCListenerS0S0210000_2.l0).LIZ(!aCListenerS0S0210000_2.z2, (UserStruct) aCListenerS0S0210000_2.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ada.ProfileNaviMultipleRolesListAdapter$ViewHolder$initViewHolder$1", "com_bytedance_ies_ui_for_d_view_adapter_ProfileNaviMultipleRolesListAdapter$ViewHolder$initViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        ((AdCommentViewHolder) aCListenerS0S0210000_2.l0).k2(2, (List) aCListenerS0S0210000_2.l1, aCListenerS0S0210000_2.z2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.fra.AdCommentViewHolder$initClickListener$1$2", "com_ss_android_ugc_aweme_ad_comment_fragment_AdCommentViewHolder$initClickListener$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showPoiDialog$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showPoiDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showPoiGoodsDialog$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showPoiGoodsDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showProfilePageDialog$dialog$1$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showProfilePageDialog$dialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showProfilePageDialog$dialog$2$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showProfilePageDialog$dialog$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showSearchAiDialog$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showSearchAiDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        if (aCListenerS0S0210000_2.z2) {
            ((PinchPlayPauseView) aCListenerS0S0210000_2.l0).performHapticFeedback(0, 1);
        }
        ((WeakHandler) aCListenerS0S0210000_2.l1).sendEmptyMessage(1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.PinchPlayPauseView$init$1", "com_ss_android_ugc_aweme_pinch_ui_PinchPlayPauseView$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        C057W c057w;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S0210000_2.l0) && (c057w = ((C1402205Ub) aCListenerS0S0210000_2.l1).d) != null) {
            c057w.LIZIZ(aCListenerS0S0210000_2.z2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.cre20.CoCreatorAddItemViewHolder$onBind$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_shortvideo_cocreate_creatoredit_CoCreatorAddItemViewHolder$onBind$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        aCListenerS0S0210000_2.getClass();
        ScheduledPublishHelper.LIZJ("cancel_schedule", aCListenerS0S0210000_2.z2);
        ((Function1) aCListenerS0S0210000_2.l0).invoke(0L);
        ((DuxBasicPanel) aCListenerS0S0210000_2.l1).dismissAllowingStateLoss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.ut.PublishTimePickerPanelHelper$initPanelView$3$1", "com_ss_android_ugc_aweme_shortvideo_ui_common_utils_PublishTimePickerPanelHelper$initPanelView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2 = (View.OnClickListener) aCListenerS0S0210000_2.l0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
        if (aCListenerS0S0210000_2.z2 && (onClickListener = (View.OnClickListener) ((Function1) aCListenerS0S0210000_2.l1).invoke("notice")) != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.nor3.NormalizedExtensionKt$toBubbleExtendData$1", "com_ss_android_ugc_pendant_normalize_NormalizedExtensionKt$toBubbleExtendData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$processAnnouncePreLiveBack$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$processAnnouncePreLiveBack$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2 = (View.OnClickListener) aCListenerS0S0210000_2.l0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
        if (aCListenerS0S0210000_2.z2 && (onClickListener = (View.OnClickListener) ((Function1) aCListenerS0S0210000_2.l1).invoke("icon")) != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.nor3.NormalizedExtensionKt$toBubbleExtendData$2", "com_ss_android_ugc_pendant_normalize_NormalizedExtensionKt$toBubbleExtendData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2 = (View.OnClickListener) aCListenerS0S0210000_2.l0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
        if (aCListenerS0S0210000_2.z2 && (onClickListener = (View.OnClickListener) aCListenerS0S0210000_2.l1) != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.nor3.NormalizedExtensionKt$toNormalizedCapsuleData$targetClickListener$1", "com_ss_android_ugc_pendant_normalize_NormalizedExtensionKt$toNormalizedCapsuleData$targetClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2 = (View.OnClickListener) aCListenerS0S0210000_2.l0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
        if (aCListenerS0S0210000_2.z2 && (onClickListener = (View.OnClickListener) ((Function1) aCListenerS0S0210000_2.l1).invoke("notice")) != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.nor3.NormalizedExtensionKt$toNormalizedExtendData$1", "com_ss_android_ugc_pendant_normalize_NormalizedExtensionKt$toNormalizedExtendData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2 = (View.OnClickListener) aCListenerS0S0210000_2.l0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
        if (aCListenerS0S0210000_2.z2 && (onClickListener = (View.OnClickListener) ((Function1) aCListenerS0S0210000_2.l1).invoke("icon")) != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.nor3.NormalizedExtensionKt$toNormalizedExtendData$2", "com_ss_android_ugc_pendant_normalize_NormalizedExtensionKt$toNormalizedExtendData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2 = (View.OnClickListener) aCListenerS0S0210000_2.l0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
        if (aCListenerS0S0210000_2.z2 && (onClickListener = (View.OnClickListener) ((Function1) aCListenerS0S0210000_2.l1).invoke("notice")) != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.nor3.NormalizedExtensionKt$toNormalizedExtendData$3", "com_ss_android_ugc_pendant_normalize_NormalizedExtensionKt$toNormalizedExtendData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2 = (View.OnClickListener) aCListenerS0S0210000_2.l0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
        if (aCListenerS0S0210000_2.z2 && (onClickListener = (View.OnClickListener) ((Function1) aCListenerS0S0210000_2.l1).invoke("icon")) != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.nor3.NormalizedExtensionKt$toNormalizedExtendData$4", "com_ss_android_ugc_pendant_normalize_NormalizedExtensionKt$toNormalizedExtendData$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showVideoDialog$dialog$1$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showVideoDialog$dialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showSearchLongArticleDialog$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showSearchLongArticleDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showShopWindowDialog$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showShopWindowDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showVsDialog$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showVsDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showWebviewDialog$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showWebviewDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showLiveDialog$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showLiveDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aCListenerS0S0210000_2.l0;
        boolean z = aCListenerS0S0210000_2.z2;
        Context context = (Context) aCListenerS0S0210000_2.l1;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showLiveMatchChannelInviteDialog$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showLiveMatchChannelInviteDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) throws UnsupportedEncodingException {
        String strSubstring;
        aCListenerS0S0210000_2.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            if (aCListenerS0S0210000_2.z2) {
                C1745020vOz.LJIIIIZZ(((C1223050hp6) aCListenerS0S0210000_2.l0).itemView.getContext(), C817760Vvn.LJFF(R.string.__res_0x7f114721), 0, 12);
            } else {
                String jumpLink = ((TaskListItem) aCListenerS0S0210000_2.l1).getJumpLink();
                String queryParameter = Uri.parse(jumpLink).getQueryParameter("url");
                if (queryParameter == null) {
                    C1726060uuP.LIZJ(jumpLink, "group_upgrade_info", "smart_router");
                } else {
                    try {
                        String strEncode = URLEncoder.encode(queryParameter, "UTF-8");
                        if (jumpLink != null) {
                            strSubstring = jumpLink.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) jumpLink, "url=", 0, false, 6, (Object) null));
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        } else {
                            strSubstring = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strSubstring);
                        sb.append("url=");
                        sb.append(strEncode);
                        C1726060uuP.LIZJ(StringBuilderCache.release(sb), "group_upgrade_info", "smart_router");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha4.ui.GroupUpgradeInfoViewHolder$handleVerified$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chatprofile_ui_GroupUpgradeInfoViewHolder$handleVerified$$inlined$setNoDoubleClickListener$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        C1726060uuP.LIZJ(jumpLink, "group_upgrade_info", "smart_router");
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS0S0210000_2.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha4.ui.GroupUpgradeInfoViewHolder$handleVerified$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chatprofile_ui_GroupUpgradeInfoViewHolder$handleVerified$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.05aJ] */
    public static void LIZ$26(ACListenerS0S0210000_2 aCListenerS0S0210000_2, View view) {
        String simpleName;
        if (aCListenerS0S0210000_2.z2 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1419705aK) aCListenerS0S0210000_2.l0).itemView, R.id.mbg).getVisibility() == 8) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("anchor_id", (String) ((Map) aCListenerS0S0210000_2.l1).get("anchor_id"));
            eventMapBuilderNewBuilder.appendParam("room_id", (String) ((Map) aCListenerS0S0210000_2.l1).get("room_id"));
            eventMapBuilderNewBuilder.appendParam("live_status", (String) ((Map) aCListenerS0S0210000_2.l1).get("live_status"));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("livesdk_anchor_location_pop_show", mapBuilder);
            IPoiSearchService iPoiSearchServiceLJII = PoiSearchService.LJII();
            Context context = ((C1419705aK) aCListenerS0S0210000_2.l0).itemView.getContext();
            final Map map = (Map) aCListenerS0S0210000_2.l1;
            iPoiSearchServiceLJII.LIZIZ(context, new InterfaceC20796116Jg() { // from class: X.05aJ
                @Override // X.InterfaceC20796116Jg
                public final void onCancel() {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("anchor_id", map.get("anchor_id"));
                    eventMapBuilderNewBuilder2.appendParam("room_id", map.get("room_id"));
                    eventMapBuilderNewBuilder2.appendParam("live_status", map.get("live_status"));
                    eventMapBuilderNewBuilder2.appendParam("click_op", "cancel");
                    Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                    C1002310c54.LIZJ("livesdk_anchor_location_pop_click", mapBuilder2);
                }

                @Override // X.InterfaceC20796116Jg
                public final void onClose() {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("anchor_id", map.get("anchor_id"));
                    eventMapBuilderNewBuilder2.appendParam("room_id", map.get("room_id"));
                    eventMapBuilderNewBuilder2.appendParam("live_status", map.get("live_status"));
                    eventMapBuilderNewBuilder2.appendParam("click_op", "close");
                    Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                    C1002310c54.LIZJ("livesdk_anchor_location_pop_click", mapBuilder2);
                    EventBusWrapper.post(new C16JU(8));
                }
            });
        } else {
            EventBusWrapper.post(new C16JU(8));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.loc2.PoiSearchHidePoiViewHolder$bind$1", "com_ss_android_ugc_aweme_poi_search_location_PoiSearchHidePoiViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S0210000_2(View.OnClickListener onClickListener, Function1 function1, int i) {
        this.$t = i;
        this.l0 = onClickListener;
        this.z2 = true;
        this.l1 = function1;
    }

    public ACListenerS0S0210000_2(Object obj, boolean z, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z2 = z;
        this.l1 = obj2;
    }
}
