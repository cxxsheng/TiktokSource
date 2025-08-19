package Y;

import X.C054Y;
import X.C0XNL;
import X.C1373505Ja;
import X.C1838980xqX;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1838970xqW;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.im.sdk.service.ImF2fServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IIMF2fService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterCommonDialogPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public class ACListenerS5S2200000_2 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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
        }
    }

    public static final void onClick$0(ACListenerS5S2200000_2 aCListenerS5S2200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS5S2200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S2200000_2.class.getName());
            LIZ$0(aCListenerS5S2200000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS5S2200000_2 aCListenerS5S2200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS5S2200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S2200000_2.class.getName());
            LIZ$1(aCListenerS5S2200000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS5S2200000_2 aCListenerS5S2200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS5S2200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S2200000_2.class.getName());
            LIZ$2(aCListenerS5S2200000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS5S2200000_2 aCListenerS5S2200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS5S2200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S2200000_2.class.getName());
            LIZ$3(aCListenerS5S2200000_2, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS5S2200000_2 aCListenerS5S2200000_2, View view) {
        String simpleName;
        TheaterCommonDialogPresenter theaterCommonDialogPresenter = (TheaterCommonDialogPresenter) aCListenerS5S2200000_2.l2;
        String str = aCListenerS5S2200000_2.s0;
        String str2 = aCListenerS5S2200000_2.s1;
        theaterCommonDialogPresenter.getClass();
        TheaterCommonDialogPresenter.LLJLILLLLZIIL(str, str2, "blank");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS5S2200000_2.l3).element;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S2200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.dy.pre.TheaterCommonDialogPresenter$showCommonDialog$2", "com_ss_android_ugc_aweme_lvideo_theater_dynamic_presenter_TheaterCommonDialogPresenter$showCommonDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$2(ACListenerS5S2200000_2 aCListenerS5S2200000_2, View view) {
        String simpleName;
        TheaterCommonDialogPresenter theaterCommonDialogPresenter = (TheaterCommonDialogPresenter) aCListenerS5S2200000_2.l2;
        String str = aCListenerS5S2200000_2.s0;
        String str2 = aCListenerS5S2200000_2.s1;
        theaterCommonDialogPresenter.getClass();
        TheaterCommonDialogPresenter.LLJLILLLLZIIL(str, str2, "close");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS5S2200000_2.l3).element;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S2200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.dy.pre.TheaterCommonDialogPresenter$showCommonDialog$3$1", "com_ss_android_ugc_aweme_lvideo_theater_dynamic_presenter_TheaterCommonDialogPresenter$showCommonDialog$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS5S2200000_2 aCListenerS5S2200000_2, View view) {
        String simpleName;
        String str = aCListenerS5S2200000_2.s0;
        if (str != null) {
            C054Y c054y = (C054Y) aCListenerS5S2200000_2.l2;
            Context context = (Context) aCListenerS5S2200000_2.l3;
            String str2 = aCListenerS5S2200000_2.s1;
            Function0<Unit> function0 = c054y.c;
            if (function0 != null) {
                function0.invoke();
            }
            ILiveActionHandleService actionHandleService = HostProxy.getHostService().getActionHandleService();
            if (str2 == null) {
                str2 = "";
            }
            actionHandleService.openExternalBrowser(context, str, str2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S2200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.promotelist.PrivacyView$3", "com_bytedance_android_gamecp_business_promotelist_PrivacyView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS5S2200000_2 aCListenerS5S2200000_2, View view) {
        String simpleName;
        String str;
        C1838980xqX pageInfo;
        aCListenerS5S2200000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_method", aCListenerS5S2200000_2.s0);
            c1849320y7D.LJJIFFI("enter_from", aCListenerS5S2200000_2.s1);
            C1866710yZG.LJFF("group_face_to_face_click", c1849320y7D.builder());
            IIMF2fService iIMF2fServiceLIZJ = ImF2fServiceImpl.LIZJ();
            Context context = (Context) aCListenerS5S2200000_2.l2;
            String str2 = aCListenerS5S2200000_2.s1;
            String str3 = aCListenerS5S2200000_2.s0;
            Pair[] pairArr = new Pair[1];
            InterfaceC1838970xqW interfaceC1838970xqW = (InterfaceC1838970xqW) aCListenerS5S2200000_2.l3;
            if (interfaceC1838970xqW == null || (pageInfo = interfaceC1838970xqW.getPageInfo()) == null || (str = pageInfo.LIZ.W) == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to(UserBox.TYPE, str);
            iIMF2fServiceLIZJ.LIZ(context, "im_create_group", str2, str3, MapsKt__MapsKt.hashMapOf(pairArr));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S2200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.topEntrance.TopEntrance$getContentView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_create_topEntrance_TopEntrance$getContentView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS5S2200000_2(Object obj, TheaterCommonDialogPresenter theaterCommonDialogPresenter, String str, String str2, Ref.ObjectRef<DuxBasicPanel> objectRef) {
        this.$t = objectRef;
        this.l2 = obj;
        this.s0 = theaterCommonDialogPresenter;
        this.s1 = str;
        this.l3 = str2;
    }
}
