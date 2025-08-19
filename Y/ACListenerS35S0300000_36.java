package Y;

import X.AbstractC1754990vf4;
import X.C0XNL;
import X.C1373505Ja;
import X.C1831240xe3;
import X.C1837890xom;
import X.C1837900xon;
import X.C1838980xqX;
import X.C1840170xsS;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1855070yGU;
import X.C1866710yZG;
import X.C559630LqQ;
import X.InterfaceC1838970xqW;
import X.InterfaceC1844340xzB;
import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.expore.mob.UninstallPreventMobUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.coremedia.iso.boxes.UserBox;
import com.example.ug.explore.api.IDiskCacheService;
import com.example.ug.explore.api.keva.UninstallPreventSaveKeva;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveListViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.view.PublicGroupMsgReminderSettingDialog;
import com.ss.android.ugc.aweme.im.sdk.relations.header.F2fCreateGroupEntrance;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoCreateGroupPanelHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.CreateGroupEntrance;
import com.ss.android.ugc.aweme.im.sdk.service.ImF2fServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IIMF2fService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ACListenerS35S0300000_36 implements View.OnClickListener {
    public final int $t;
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
        }
    }

    public static final void onClick$0(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS35S0300000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0300000_36.class.getName());
            LIZ$0(aCListenerS35S0300000_36, view);
        }
    }

    public static final void onClick$1(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS35S0300000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0300000_36.class.getName());
            LIZ$1(aCListenerS35S0300000_36, view);
        }
    }

    public static final void onClick$2(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS35S0300000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0300000_36.class.getName());
            LIZ$2(aCListenerS35S0300000_36, view);
        }
    }

    public static final void onClick$3(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS35S0300000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0300000_36.class.getName());
            LIZ$3(aCListenerS35S0300000_36, view);
        }
    }

    public static final void onClick$4(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS35S0300000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0300000_36.class.getName());
            LIZ$4(aCListenerS35S0300000_36, view);
        }
    }

    public static final void onClick$5(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS35S0300000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0300000_36.class.getName());
            LIZ$5(aCListenerS35S0300000_36, view);
        }
    }

    public static final void onClick$6(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS35S0300000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0300000_36.class.getName());
            LIZ$6(aCListenerS35S0300000_36, view);
        }
    }

    public static final void onClick$7(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS35S0300000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0300000_36.class.getName());
            LIZ$7(aCListenerS35S0300000_36, view);
        }
    }

    public static final void onClick$8(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS35S0300000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS35S0300000_36.class.getName());
            LIZ$8(aCListenerS35S0300000_36, view);
        }
    }

    public static void LIZ$0(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        String str;
        String simpleName;
        Context context = (Context) aCListenerS35S0300000_36.l0;
        if (((IDiskCacheService) aCListenerS35S0300000_36.l1).LJFF()) {
            str = "//setting/diskdeepclean";
        } else {
            str = "//setting/diskManager";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
        smartRouteBuildRoute.withParam("enter_from_popup", "message");
        smartRouteBuildRoute.withParam("enter_from", "message");
        smartRouteBuildRoute.open();
        ((C1831240xe3) aCListenerS35S0300000_36.l2).LIZ(true);
        UninstallPreventSaveKeva.LIZ().storeInt("storage_dialog_show_times_v2", 0);
        UninstallPreventMobUtil.LIZ("message", "clean");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0300000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.cle11.TopUninstallPreventDialog$UninstallPreventTopNotificationWidget$contentView$1$1$1", "com_bytedance_android_ug_expore_cleartips_TopUninstallPreventDialog$UninstallPreventTopNotificationWidget$contentView$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        String simpleName;
        aCListenerS35S0300000_36.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
            if (c1855070yGU.LJFF().LJJIIZI()) {
                IncentiveListViewHolder incentiveListViewHolder = (IncentiveListViewHolder) aCListenerS35S0300000_36.l0;
                IMUser iMUser = (IMUser) aCListenerS35S0300000_36.l1;
                Intrinsics.checkNotNull(iMUser);
                incentiveListViewHolder.o2(iMUser);
            } else {
                Function3<? super Integer, ? super Integer, ? super View, Unit> function3 = ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).a;
                if (function3 != null) {
                    Integer numValueOf = Integer.valueOf(((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).getAdapterPosition());
                    Intrinsics.checkNotNull(view);
                    function3.invoke(6, numValueOf, view);
                }
            }
            InterfaceC1844340xzB interfaceC1844340xzBLJFF = c1855070yGU.LJFF();
            Integer numValueOf2 = Integer.valueOf(((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).getAdapterPosition());
            String str = (String) ((Ref.ObjectRef) aCListenerS35S0300000_36.l2).element;
            String uid = ((IMUser) aCListenerS35S0300000_36.l1).getUid();
            if (uid == null) {
                uid = "";
            }
            interfaceC1844340xzBLJFF.LJIIZILJ("friend_bread", str, uid, true, ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).p2(), ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).q2(), null, numValueOf2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0300000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.IncentiveListViewHolder$bindShareBtn$1", "com_ss_android_ugc_aweme_im_incentive_chat_impl_invitepanel_IncentiveListViewHolder$bindShareBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$2(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        String simpleName;
        aCListenerS35S0300000_36.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
            if (c1855070yGU.LJFF().LJJIIZI()) {
                IncentiveListViewHolder incentiveListViewHolder = (IncentiveListViewHolder) aCListenerS35S0300000_36.l0;
                IMUser iMUser = (IMUser) aCListenerS35S0300000_36.l1;
                Intrinsics.checkNotNull(iMUser);
                incentiveListViewHolder.o2(iMUser);
            } else {
                Function3<? super Integer, ? super Integer, ? super View, Unit> function3 = ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).a;
                if (function3 != null) {
                    Integer numValueOf = Integer.valueOf(((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).getAdapterPosition());
                    Intrinsics.checkNotNull(view);
                    function3.invoke(6, numValueOf, view);
                }
            }
            InterfaceC1844340xzB interfaceC1844340xzBLJFF = c1855070yGU.LJFF();
            Integer numValueOf2 = Integer.valueOf(((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).getAdapterPosition());
            String str = (String) ((Ref.ObjectRef) aCListenerS35S0300000_36.l2).element;
            String uid = ((IMUser) aCListenerS35S0300000_36.l1).getUid();
            if (uid == null) {
                uid = "";
            }
            interfaceC1844340xzBLJFF.LJIIZILJ("friend_bread", str, uid, true, ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).p2(), ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).q2(), null, numValueOf2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0300000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.IncentiveListViewHolder$bindShareBtn$2", "com_ss_android_ugc_aweme_im_incentive_chat_impl_invitepanel_IncentiveListViewHolder$bindShareBtn$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$3(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        String simpleName;
        aCListenerS35S0300000_36.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
            if (c1855070yGU.LJFF().LJJIIZI()) {
                IncentiveListViewHolder incentiveListViewHolder = (IncentiveListViewHolder) aCListenerS35S0300000_36.l0;
                IMUser iMUser = (IMUser) aCListenerS35S0300000_36.l1;
                Intrinsics.checkNotNull(iMUser);
                incentiveListViewHolder.o2(iMUser);
            } else {
                Function3<? super Integer, ? super Integer, ? super View, Unit> function3 = ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).a;
                if (function3 != null) {
                    Integer numValueOf = Integer.valueOf(((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).getAdapterPosition());
                    Intrinsics.checkNotNull(view);
                    function3.invoke(6, numValueOf, view);
                }
            }
            InterfaceC1844340xzB interfaceC1844340xzBLJFF = c1855070yGU.LJFF();
            Integer numValueOf2 = Integer.valueOf(((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).getAdapterPosition());
            String str = (String) ((Ref.ObjectRef) aCListenerS35S0300000_36.l2).element;
            String uid = ((IMUser) aCListenerS35S0300000_36.l1).getUid();
            if (uid == null) {
                uid = "";
            }
            interfaceC1844340xzBLJFF.LJIIZILJ("friend_bread", str, uid, true, ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).p2(), ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).q2(), null, numValueOf2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0300000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.IncentiveListViewHolder$bindShareBtn$3", "com_ss_android_ugc_aweme_im_incentive_chat_impl_invitepanel_IncentiveListViewHolder$bindShareBtn$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$5(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        String simpleName;
        aCListenerS35S0300000_36.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
            if (c1855070yGU.LJFF().LJJIIZI()) {
                IncentiveListViewHolder incentiveListViewHolder = (IncentiveListViewHolder) aCListenerS35S0300000_36.l0;
                IMUser iMUser = (IMUser) aCListenerS35S0300000_36.l1;
                Intrinsics.checkNotNull(iMUser);
                incentiveListViewHolder.o2(iMUser);
            } else {
                Function3<? super Integer, ? super Integer, ? super View, Unit> function3 = ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).a;
                if (function3 != null) {
                    Integer numValueOf = Integer.valueOf(((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).getAdapterPosition());
                    Intrinsics.checkNotNull(view);
                    function3.invoke(6, numValueOf, view);
                }
            }
            InterfaceC1844340xzB interfaceC1844340xzBLJFF = c1855070yGU.LJFF();
            Integer numValueOf2 = Integer.valueOf(((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).getAdapterPosition());
            String str = (String) ((Ref.ObjectRef) aCListenerS35S0300000_36.l2).element;
            String uid = ((IMUser) aCListenerS35S0300000_36.l1).getUid();
            if (uid == null) {
                uid = "";
            }
            interfaceC1844340xzBLJFF.LJIIZILJ("friend_bread", str, uid, true, ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).p2(), ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).q2(), null, numValueOf2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0300000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.IncentiveListViewHolder$bindShareBtn$5", "com_ss_android_ugc_aweme_im_incentive_chat_impl_invitepanel_IncentiveListViewHolder$bindShareBtn$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        String simpleName;
        Map mapEmptyMap;
        C1840170xsS pageData;
        ContactParams contactParams;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS35S0300000_36.l0)) {
            Context context = ((View) aCListenerS35S0300000_36.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CreateGroupEntrance createGroupEntrance = (CreateGroupEntrance) aCListenerS35S0300000_36.l1;
            new MangoCreateGroupPanelHelper(context, false, createGroupEntrance.params, true, false, (InterfaceC1838970xqW) aCListenerS35S0300000_36.l2, createGroupEntrance.createGroupCallback).LIZIZ();
            InterfaceC1838970xqW interfaceC1838970xqW = (InterfaceC1838970xqW) aCListenerS35S0300000_36.l2;
            if (interfaceC1838970xqW == null || (pageData = interfaceC1838970xqW.getPageData()) == null || (contactParams = pageData.LIZ.r) == null || (mapEmptyMap = contactParams.LJIIJJI) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C1866710yZG.LJFF("create_group_cell_click", mapEmptyMap);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0300000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.man3.ent.CreateGroupEntrance$getContentView$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_entrance_CreateGroupEntrance$getContentView$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$4(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        String simpleName;
        aCListenerS35S0300000_36.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            try {
                C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                if (c1855070yGU.LJFF().LJJIIZI()) {
                    IncentiveListViewHolder incentiveListViewHolder = (IncentiveListViewHolder) aCListenerS35S0300000_36.l0;
                    IMUser iMUser = (IMUser) aCListenerS35S0300000_36.l1;
                    Intrinsics.checkNotNull(iMUser);
                    incentiveListViewHolder.o2(iMUser);
                } else {
                    Function3<? super Integer, ? super Integer, ? super View, Unit> function3 = ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).a;
                    if (function3 != null) {
                        Integer numValueOf = Integer.valueOf(((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).getAdapterPosition());
                        Intrinsics.checkNotNull(view);
                        function3.invoke(6, numValueOf, view);
                    }
                }
                InterfaceC1844340xzB interfaceC1844340xzBLJFF = c1855070yGU.LJFF();
                Integer numValueOf2 = Integer.valueOf(((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).getAdapterPosition());
                String str = (String) ((Ref.ObjectRef) aCListenerS35S0300000_36.l2).element;
                String uid = ((IMUser) aCListenerS35S0300000_36.l1).getUid();
                if (uid == null) {
                    uid = "";
                }
                interfaceC1844340xzBLJFF.LJIIZILJ("friend_bread", str, uid, true, ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).p2(), ((IncentiveListViewHolder) aCListenerS35S0300000_36.l0).q2(), null, numValueOf2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.IncentiveListViewHolder$bindShareBtn$4", "com_ss_android_ugc_aweme_im_incentive_chat_impl_invitepanel_IncentiveListViewHolder$bindShareBtn$4__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                int i = IncentiveListViewHolder.f10635t;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("approve onclick error, error=");
                sb.append(e.getMessage());
                IMLog.i("IncentiveListViewHolder", StringBuilderCache.release(sb));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS35S0300000_36.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.incentive_chat.im.invitepanel.IncentiveListViewHolder$bindShareBtn$4", "com_ss_android_ugc_aweme_im_incentive_chat_impl_invitepanel_IncentiveListViewHolder$bindShareBtn$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        String conversationId;
        String conversationId2;
        Conversation conversation;
        Conversation conversation2;
        ((SwitchCompat) aCListenerS35S0300000_36.l0).setChecked(!r1.isChecked());
        String simpleName = null;
        if (((SwitchCompat) aCListenerS35S0300000_36.l0).isChecked()) {
            Context contextRequireContext = ((PublicGroupMsgReminderSettingDialog) aCListenerS35S0300000_36.l1).requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextRequireContext);
            duxAlertDialogBuilder.title("折叠群聊");
            duxAlertDialogBuilder.message("折叠后将关闭全部通知消息，可在折叠的群聊中找到");
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "折叠", new ACListenerS109S0300000_36((PublicGroupMsgReminderSettingDialog) aCListenerS35S0300000_36.l1, (SwitchCompat) aCListenerS35S0300000_36.l0, (AbstractC1754990vf4) aCListenerS35S0300000_36.l2, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS258S0200000_36((SwitchCompat) aCListenerS35S0300000_36.l0, (PublicGroupMsgReminderSettingDialog) aCListenerS35S0300000_36.l1, 3), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
        } else {
            C1837900xon c1837900xonLIZ = C1837890xom.LIZ();
            PublicGroupMsgReminderSettingDialog.PublicGroupMsgPartRemindController publicGroupMsgPartRemindController = ((PublicGroupMsgReminderSettingDialog) aCListenerS35S0300000_36.l1).controller;
            if (publicGroupMsgPartRemindController == null || (conversation2 = publicGroupMsgPartRemindController.LIZLLL) == null || (conversationId = conversation2.getConversationId()) == null) {
                conversationId = "";
            }
            final SwitchCompat switchCompat = (SwitchCompat) aCListenerS35S0300000_36.l0;
            final PublicGroupMsgReminderSettingDialog publicGroupMsgReminderSettingDialog = (PublicGroupMsgReminderSettingDialog) aCListenerS35S0300000_36.l1;
            c1837900xonLIZ.LIZIZ(conversationId, new IRequestListener<Conversation>() { // from class: X.0xkX
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Conversation conversation3;
                    SwitchCompat switchCompat2 = switchCompat;
                    PublicGroupMsgReminderSettingDialog.PublicGroupMsgPartRemindController publicGroupMsgPartRemindController2 = publicGroupMsgReminderSettingDialog.controller;
                    boolean z = false;
                    if (publicGroupMsgPartRemindController2 != null && (conversation3 = publicGroupMsgPartRemindController2.LIZLLL) != null && conversation3.isFolded()) {
                        z = true;
                    }
                    switchCompat2.setChecked(z);
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(com.bytedance.im.core.model.Conversation r4) {
                    /*
                        r3 = this;
                        androidx.appcompat.widget.SwitchCompat r2 = r1
                        com.ss.android.ugc.aweme.im.sdk.group.view.PublicGroupMsgReminderSettingDialog r0 = r2
                        com.ss.android.ugc.aweme.im.sdk.group.view.PublicGroupMsgReminderSettingDialog$PublicGroupMsgPartRemindController r0 = r0.controller
                        if (r0 == 0) goto L17
                        com.bytedance.im.core.model.Conversation r0 = r0.LIZLLL
                        if (r0 == 0) goto L17
                        boolean r1 = r0.isFolded()
                        r0 = 1
                        if (r1 != r0) goto L17
                    L13:
                        r2.setChecked(r0)
                        return
                    L17:
                        r0 = 0
                        goto L13
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1835260xkX.onSuccess(java.lang.Object):void");
                }
            });
            PublicGroupMsgReminderSettingDialog publicGroupMsgReminderSettingDialog2 = (PublicGroupMsgReminderSettingDialog) aCListenerS35S0300000_36.l1;
            String str = publicGroupMsgReminderSettingDialog2.enterFrom;
            PublicGroupMsgReminderSettingDialog.PublicGroupMsgPartRemindController publicGroupMsgPartRemindController2 = publicGroupMsgReminderSettingDialog2.controller;
            if (publicGroupMsgPartRemindController2 != null && (conversation = publicGroupMsgPartRemindController2.LIZLLL) != null) {
                conversationId2 = conversation.getConversationId();
            } else {
                conversationId2 = null;
            }
            C1854550yFe.LJJJJLL(str, conversationId2, "off");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0300000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.PublicGroupMsgReminderSettingDialog$initFoldButton$2", "com_ss_android_ugc_aweme_im_sdk_group_view_PublicGroupMsgReminderSettingDialog$initFoldButton$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS35S0300000_36 aCListenerS35S0300000_36, View view) {
        Boolean boolInvoke;
        Map linkedHashMap;
        String str;
        C1838980xqX pageInfo;
        String str2;
        C1840170xsS pageData;
        ContactParams contactParams;
        HashMap<String, String> map;
        aCListenerS35S0300000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Function3<View, Context, InterfaceC1838970xqW, Boolean> clickInterceptor = ((F2fCreateGroupEntrance) aCListenerS35S0300000_36.l0).getClickInterceptor();
            if (clickInterceptor != null) {
                View view2 = (View) aCListenerS35S0300000_36.l1;
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolInvoke = clickInterceptor.invoke(view2, context, (InterfaceC1838970xqW) aCListenerS35S0300000_36.l2);
            } else {
                boolInvoke = null;
            }
            if (!Intrinsics.areEqual(boolInvoke, Boolean.TRUE)) {
                Map<String, String> mobExt = ((F2fCreateGroupEntrance) aCListenerS35S0300000_36.l0).getMobExt();
                if (mobExt == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mobExt)) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                InterfaceC1838970xqW interfaceC1838970xqW = (InterfaceC1838970xqW) aCListenerS35S0300000_36.l2;
                if (interfaceC1838970xqW != null && (pageData = interfaceC1838970xqW.getPageData()) != null && (contactParams = pageData.LIZ.r) != null && (map = contactParams.LJIIJJI) != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!linkedHashMap.containsKey(entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_method", (String) linkedHashMap.get("enter_method"));
                c1849320y7D.LJJIFFI("enter_from", (String) linkedHashMap.get("enter_from"));
                C1866710yZG.LJFF("group_face_to_face_click", c1849320y7D.builder());
                if (((F2fCreateGroupEntrance) aCListenerS35S0300000_36.l0).getNeedCreateGroupCallBack()) {
                    str = "im_create_group_callback";
                } else {
                    str = "im_create_group";
                }
                F2fCreateGroupEntrance f2fCreateGroupEntrance = (F2fCreateGroupEntrance) aCListenerS35S0300000_36.l0;
                HashMap<String, String> map2 = f2fCreateGroupEntrance.extParams;
                f2fCreateGroupEntrance.fillExtParams(map2);
                IIMF2fService iIMF2fServiceLIZJ = ImF2fServiceImpl.LIZJ();
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                String str3 = (String) linkedHashMap.get("enter_from");
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                String str5 = (String) linkedHashMap.get("enter_method");
                if (str5 == null) {
                    str5 = "";
                }
                Pair[] pairArr = new Pair[1];
                InterfaceC1838970xqW interfaceC1838970xqW2 = (InterfaceC1838970xqW) aCListenerS35S0300000_36.l2;
                if (interfaceC1838970xqW2 != null && (pageInfo = interfaceC1838970xqW2.getPageInfo()) != null && (str2 = pageInfo.LIZ.W) != null) {
                    str4 = str2;
                }
                pairArr[0] = TuplesKt.to(UserBox.TYPE, str4);
                iIMF2fServiceLIZJ.LIZIZ(context2, str, str3, str5, MapsKt__MapsKt.hashMapOf(pairArr), map2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS35S0300000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.he.F2fCreateGroupEntrance$bindContentView$lambda$2$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_relations_header_F2fCreateGroupEntrance$bindContentView$lambda$2$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS35S0300000_36(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
