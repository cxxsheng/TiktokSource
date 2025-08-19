package Y;

import X.C0XNL;
import X.C1036110cxa;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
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
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.CardEntriesInfoV3;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ACListenerS1S0402000_24 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public int i5;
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
        }
    }

    public static final void onClick$0(ACListenerS1S0402000_24 aCListenerS1S0402000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S0402000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0402000_24.class.getName());
            LIZ$0(aCListenerS1S0402000_24, view);
        }
    }

    public static final void onClick$1(ACListenerS1S0402000_24 aCListenerS1S0402000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S0402000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0402000_24.class.getName());
            LIZ$1(aCListenerS1S0402000_24, view);
        }
    }

    public static void LIZ$0(ACListenerS1S0402000_24 aCListenerS1S0402000_24, View view) {
        String simpleName;
        C1036110cxa c1036110cxa = (C1036110cxa) aCListenerS1S0402000_24.l0;
        CardEntry cardEntry = (CardEntry) aCListenerS1S0402000_24.l1;
        int i = aCListenerS1S0402000_24.i4;
        int i2 = aCListenerS1S0402000_24.i5;
        View view2 = (View) aCListenerS1S0402000_24.l2;
        DuxPopover duxPopover = (DuxPopover) aCListenerS1S0402000_24.l3;
        c1036110cxa.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("service_name", cardEntry.title);
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append('-');
        sb.append(i2 + 1);
        eventMapBuilderNewBuilder.appendParam("service_index", sb.toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_homepage_expand_area_order", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryLongPressEditAbility", "com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryLongPressEditAbility", "clickSort", "(Lcom/ss/android/ugc/aweme/profile/model/CardEntry;IILandroid/view/View;Lcom/bytedance/dux/popover/DuxPopover;)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view2.getContext(), "//profile_extension_area");
        smartRouteBuildRoute.withParam("is_editing", 1);
        smartRouteBuildRoute.withParam("enter_method", "long_click");
        smartRouteBuildRoute.withParam("entrance_type", "homepage");
        smartRouteBuildRoute.withParam("entrance_sub_type", "long_click");
        smartRouteBuildRoute.open();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS1S0402000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.com3.CardEntryLongPressEditAbility$showLongClickToast$1", "com_ss_android_ugc_aweme_profile_cardentry_component_CardEntryLongPressEditAbility$showLongClickToast$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S0402000_24 aCListenerS1S0402000_24, View view) {
        String simpleName;
        final C1036110cxa c1036110cxa = (C1036110cxa) aCListenerS1S0402000_24.l0;
        final CardEntry cardEntry = (CardEntry) aCListenerS1S0402000_24.l1;
        final int i = aCListenerS1S0402000_24.i4;
        final int i2 = aCListenerS1S0402000_24.i5;
        Activity activity = (Activity) aCListenerS1S0402000_24.l2;
        DuxPopover duxPopover = (DuxPopover) aCListenerS1S0402000_24.l3;
        c1036110cxa.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("service_name", cardEntry.title);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('-');
        sb.append(i2 + 1);
        eventMapBuilderNewBuilder.appendParam("service_index", StringBuilderCache.release(sb));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_homepage_expand_area_remove", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryLongPressEditAbility", "com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryLongPressEditAbility", "clickRemove", "(Lcom/ss/android/ugc/aweme/profile/model/CardEntry;IILandroid/app/Activity;Lcom/bytedance/dux/popover/DuxPopover;)V", "0");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        Object[] objArr = new Object[1];
        String str = cardEntry.title;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        duxAlertDialogBuilder.title(activity.getString(R.string.__res_0x7f11704b, objArr));
        duxAlertDialogBuilder.message(R.string.__res_0x7f117049);
        String string = activity.getString(R.string.__res_0x7f117047);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxAlertDialogBuilder.positiveButton(string, new DialogInterface.OnClickListener() { // from class: X.0cuR
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                CardEntriesInfoV3 functionInfo;
                List<Integer> displayCardIdList;
                List<Integer> mutableList;
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("service_name", cardEntry.title);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i);
                sb2.append('-');
                sb2.append(i2 + 1);
                eventMapBuilderNewBuilder2.appendParam("service_index", sb2.toString());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_remove_homepage_expand_service", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryLongPressEditAbility", "com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryLongPressEditAbility$clickRemove$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
                C1036110cxa c1036110cxa2 = c1036110cxa;
                CardEntry cardEntry2 = cardEntry;
                c1036110cxa2.getClass();
                int i4 = cardEntry2.type;
                ExpandCardInfo expandCardInfo = AccountProxyService.userService().getCurUser().cardEntriesInfoV3;
                if (expandCardInfo != null && (functionInfo = expandCardInfo.getFunctionInfo()) != null && (displayCardIdList = functionInfo.getDisplayCardIdList()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) displayCardIdList)) != null) {
                    mutableList.remove(Integer.valueOf(i4));
                    c1036110cxa2.c = mutableList;
                    StringBuilder sb3 = new StringBuilder();
                    Iterator<Integer> it = mutableList.iterator();
                    while (it.hasNext()) {
                        sb3.append(it.next().intValue());
                        sb3.append('-');
                    }
                    if (sb3.length() > 0) {
                        sb3.deleteCharAt(sb3.length() - 1);
                    }
                    c1036110cxa2.b.updateSelfDisplayCardEntries(sb3.toString());
                }
            }
        }, ButtonStyleController.TextColorType.Negative);
        String string2 = activity.getString(R.string.__res_0x7f117048);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string2, new DialogInterface.OnClickListener() { // from class: X.0cuQ
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("service_name", cardEntry.title);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i);
                sb2.append('-');
                sb2.append(i2 + 1);
                eventMapBuilderNewBuilder2.appendParam("service_index", sb2.toString());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_remove_homepage_expand_service", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryLongPressEditAbility", "com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryLongPressEditAbility$clickRemove$2", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.show();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS1S0402000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.com3.CardEntryLongPressEditAbility$showLongClickToast$2", "com_ss_android_ugc_aweme_profile_cardentry_component_CardEntryLongPressEditAbility$showLongClickToast$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S0402000_24(Object obj, Object obj2, int i, int i2, Object obj3, Object obj4, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.l1 = obj2;
        this.i4 = i;
        this.i5 = i2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
