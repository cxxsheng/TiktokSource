package Y;

import X.C0XNL;
import X.C1025120cfr;
import X.C1366790lYw;
import X.C1400670mRa;
import X.C1401140mSL;
import X.C1D5L;
import X.InterfaceC1400690mRc;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.tutorial.MomentTutorialButtonPresenter;
import com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.NewMomentTutorialCardBeat;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDDatePickerDialog;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.live.utils.LiveNoticeEconomyMobUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ACListenerS37S1100000_29 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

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
        }
    }

    public static final void onClick$0(ACListenerS37S1100000_29 aCListenerS37S1100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS37S1100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS37S1100000_29.class.getName());
            LIZ$0(aCListenerS37S1100000_29, view);
        }
    }

    public static final void onClick$1(ACListenerS37S1100000_29 aCListenerS37S1100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS37S1100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS37S1100000_29.class.getName());
            LIZ$1(aCListenerS37S1100000_29, view);
        }
    }

    public static final void onClick$2(ACListenerS37S1100000_29 aCListenerS37S1100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS37S1100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS37S1100000_29.class.getName());
            LIZ$2(aCListenerS37S1100000_29, view);
        }
    }

    public static void LIZ$1(ACListenerS37S1100000_29 aCListenerS37S1100000_29, View view) {
        String simpleName;
        Context context = ((LiveCDDatePickerDialog) aCListenerS37S1100000_29.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1366790lYw.LIZ(context, ((LiveCDDatePickerDialog) aCListenerS37S1100000_29.l1).currentDatePickerDialogData.LIZIZ);
        LiveNoticeEconomyMobUtil.LJIIL(((LiveCDDatePickerDialog) aCListenerS37S1100000_29.l1).editModel, aCListenerS37S1100000_29.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS37S1100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.livenoticesticker.w.dat58.LiveCDDatePickerDialog$setEconomyUI$5", "com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog$setEconomyUI$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS37S1100000_29 aCListenerS37S1100000_29, View view) {
        Context context;
        Intent intent;
        C1400670mRa c1400670mRa;
        String str;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_guide_btn_click", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", ((MomentTutorialButtonPresenter) aCListenerS37S1100000_29.l1).d.LJJ().getEnterFrom())), "com.ss.android.ugc.aweme.closefriends.moment3.item.quick.tutorial.MomentTutorialButtonPresenter", "com.ss.android.ugc.aweme.closefriends.moment3.item.quick.tutorial.MomentTutorialButtonPresenter$setClick$1", "com_ss_android_ugc_aweme_closefriends_moment3_item_quick_tutorial_MomentTutorialButtonPresenter$setClick$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        View view2 = ((MomentTutorialButtonPresenter) aCListenerS37S1100000_29.l1).n;
        String simpleName = null;
        if (view2 != null) {
            context = view2.getContext();
        } else {
            context = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, aCListenerS37S1100000_29.s0);
        VideoItemParams videoItemParams = ((MomentTutorialButtonPresenter) aCListenerS37S1100000_29.l1).d;
        if (videoItemParams == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || (activity = c1025120cfr.getActivity()) == null || (intent = activity.getIntent()) == null) {
            intent = new Intent();
        }
        smartRouteBuildRoute.withParam(intent);
        smartRouteBuildRoute.withParam("SelectedFloorReason", IMomentPageFloorViewModel.SelectedFloorReason.TUTOR_VIDEO_BUTTON);
        smartRouteBuildRoute.open();
        MomentTutorialButtonPresenter momentTutorialButtonPresenter = (MomentTutorialButtonPresenter) aCListenerS37S1100000_29.l1;
        InterfaceC1400690mRc interfaceC1400690mRc = momentTutorialButtonPresenter.a.LJI;
        if ((interfaceC1400690mRc instanceof C1400670mRa) && (c1400670mRa = (C1400670mRa) interfaceC1400690mRc) != null && (str = c1400670mRa.LJ) != null) {
            momentTutorialButtonPresenter.p.put(str, Boolean.TRUE);
            NewMomentTutorialCardBeat newMomentTutorialCardBeatLIZJ = C1401140mSL.LIZJ(str);
            if (newMomentTutorialCardBeatLIZJ != null) {
                ((C1D5L) newMomentTutorialCardBeatLIZJ.LJFF.getValue()).trigger();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS37S1100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.it.q.tut.MomentTutorialButtonPresenter$setClick$1", "com_ss_android_ugc_aweme_closefriends_moment3_item_quick_tutorial_MomentTutorialButtonPresenter$setClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS37S1100000_29 aCListenerS37S1100000_29, View view) {
        String simpleName;
        Context context = ((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aCListenerS37S1100000_29.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1366790lYw.LIZ(context, ((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aCListenerS37S1100000_29.l1).currentDatePickerDialogData.LIZIZ);
        LiveNoticeEconomyMobUtil.LJIILIIL(((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aCListenerS37S1100000_29.l1).getStickerID(), ((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aCListenerS37S1100000_29.l1).getCreationID(), aCListenerS37S1100000_29.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS37S1100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.liv570.dat58.LiveCDDatePickerDialog$setEconomyUI$5", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_datepicker_LiveCDDatePickerDialog$setEconomyUI$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS37S1100000_29(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
