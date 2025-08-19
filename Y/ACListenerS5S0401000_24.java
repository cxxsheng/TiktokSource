package Y;

import X.C0XNL;
import X.C1070780drV;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ACListenerS5S0401000_24 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onClick$0(ACListenerS5S0401000_24 aCListenerS5S0401000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS5S0401000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0401000_24.class.getName());
            LIZ$0(aCListenerS5S0401000_24, view);
        }
    }

    public static final void onClick$1(ACListenerS5S0401000_24 aCListenerS5S0401000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS5S0401000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0401000_24.class.getName());
            LIZ$1(aCListenerS5S0401000_24, view);
        }
    }

    public static final void onClick$2(ACListenerS5S0401000_24 aCListenerS5S0401000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS5S0401000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0401000_24.class.getName());
            LIZ$2(aCListenerS5S0401000_24, view);
        }
    }

    public static void LIZ$1(ACListenerS5S0401000_24 aCListenerS5S0401000_24, View view) {
        String simpleName;
        aCListenerS5S0401000_24.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("service_name", ((CardEntry) aCListenerS5S0401000_24.l0).title);
        StringBuilder sb = new StringBuilder();
        sb.append(((ArrayList) ((CardEntryManager) aCListenerS5S0401000_24.l1).d).size());
        sb.append('-');
        sb.append(aCListenerS5S0401000_24.i4 + 1);
        eventMapBuilderNewBuilder.appendParam("service_index", sb.toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_homepage_expand_area_order", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager", "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager$showLongClickToast$1", "com_ss_android_ugc_aweme_profile_cardentry_CardEntryManager$showLongClickToast$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Activity) aCListenerS5S0401000_24.l2, "//profile_edit_card_entry_v2");
        smartRouteBuildRoute.withParam("edit_mode", true);
        smartRouteBuildRoute.open();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((DuxPopover) aCListenerS5S0401000_24.l3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS5S0401000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.CardEntryManager$showLongClickToast$1", "com_ss_android_ugc_aweme_profile_cardentry_CardEntryManager$showLongClickToast$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS5S0401000_24 aCListenerS5S0401000_24, View view) {
        String simpleName;
        Object originCover;
        String aid;
        Video video;
        MutableLiveData<String> mutableLiveData;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS5S0401000_24.l0)) {
            C1070780drV c1070780drV = (C1070780drV) aCListenerS5S0401000_24.l1;
            LongPressPanelIMShareView longPressPanelIMShareView = (LongPressPanelIMShareView) aCListenerS5S0401000_24.l2;
            IMContact iMContact = (IMContact) aCListenerS5S0401000_24.l3;
            int i = aCListenerS5S0401000_24.i4;
            c1070780drV.getClass();
            int shareState = longPressPanelIMShareView.getShareState();
            if (shareState != 0) {
                if (shareState == 3) {
                    c1070780drV.LIZ.y.getExtras().putBoolean("notify_share_after_reply_dismiss", true);
                    c1070780drV.LIZ.y.getExtras().putBoolean("mob_extra_params", true);
                    LongPressPanelViewModel longPressPanelViewModelLIZLLL = c1070780drV.LIZIZ.LIZIZ.LIZLLL();
                    if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.a) != null) {
                        mutableLiveData.postValue("button");
                    }
                    TakeMessageServiceFactory.LIZ().LJIIJ(c1070780drV.LIZIZ.LIZIZ.LIZIZ(), iMContact, c1070780drV.LIZ.y, null, null);
                }
            } else {
                ALambdaS247S0300000_24 aLambdaS247S0300000_24 = new ALambdaS247S0300000_24(c1070780drV, longPressPanelIMShareView, iMContact, 35);
                Bundle extras = c1070780drV.LIZ.y.getExtras();
                Aweme aweme = c1070780drV.LIZ.getAweme();
                String str = "";
                if (aweme == null || (video = aweme.getVideo()) == null || (originCover = video.getOriginCover()) == null) {
                    originCover = "";
                }
                FragmentBundleDataDelegateKt.put(extras, "video_cover", originCover);
                Aweme aweme2 = c1070780drV.LIZ.getAweme();
                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                    str = aid;
                }
                extras.putString("aweme_id", str);
                extras.putBoolean("hideBottomTips", true);
                extras.putBoolean("isLongPressPanel", true);
                extras.putBoolean("dismissDialogAfterShare", false);
                extras.putString("click_position", String.valueOf(i + 1));
                TakeMessageServiceImpl takeMessageServiceImplLIZ = TakeMessageServiceFactory.LIZ();
                LongPressPanelParams longPressPanelParams = c1070780drV.LIZ;
                takeMessageServiceImplLIZ.LJIIIZ(iMContact, longPressPanelParams, c1070780drV.LIZIZ.LIZIZ, longPressPanelParams.y, longPressPanelIMShareView, aLambdaS247S0300000_24);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0401000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelFlowIMShareViewManager$onBindFlowViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelFlowIMShareViewManager$onBindFlowViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS5S0401000_24 aCListenerS5S0401000_24, View view) {
        String simpleName;
        aCListenerS5S0401000_24.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("service_name", ((CardEntry) aCListenerS5S0401000_24.l0).title);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ArrayList) ((CardEntryManager) aCListenerS5S0401000_24.l1).d).size());
        sb.append('-');
        sb.append(aCListenerS5S0401000_24.i4 + 1);
        eventMapBuilderNewBuilder.appendParam("service_index", StringBuilderCache.release(sb));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_homepage_expand_area_remove", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager", "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager$showLongClickToast$2", "com_ss_android_ugc_aweme_profile_cardentry_CardEntryManager$showLongClickToast$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder((Activity) aCListenerS5S0401000_24.l2);
        Activity activity = (Activity) aCListenerS5S0401000_24.l2;
        Object[] objArr = new Object[1];
        String str = ((CardEntry) aCListenerS5S0401000_24.l0).title;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        duxAlertDialogBuilder.title(activity.getString(R.string.__res_0x7f11704b, objArr));
        duxAlertDialogBuilder.message(R.string.__res_0x7f117049);
        String string = ((Activity) aCListenerS5S0401000_24.l2).getString(R.string.__res_0x7f117047);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxAlertDialogBuilder.positiveButton(string, new ACListenerS54S0201000_24(aCListenerS5S0401000_24.i4, (CardEntryManager) aCListenerS5S0401000_24.l1, (CardEntry) aCListenerS5S0401000_24.l0, 0), ButtonStyleController.TextColorType.Negative);
        String string2 = ((Activity) aCListenerS5S0401000_24.l2).getString(R.string.__res_0x7f117048);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CardEntry cardEntry = (CardEntry) aCListenerS5S0401000_24.l0;
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string2, new ACListenerS54S0201000_24(aCListenerS5S0401000_24.i4, (CardEntryManager) aCListenerS5S0401000_24.l1, cardEntry, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.show();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((DuxPopover) aCListenerS5S0401000_24.l3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS5S0401000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.CardEntryManager$showLongClickToast$2", "com_ss_android_ugc_aweme_profile_cardentry_CardEntryManager$showLongClickToast$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS5S0401000_24(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.i4 = i;
    }
}
