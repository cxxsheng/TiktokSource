package com.bytedance.android.format.live.preview.interaction;

import X.C0XNL;
import X.C1263204qB;
import X.C1708080uRP;
import X.C2277581Dyb;
import X.C2277591Dyc;
import X.C2277701Dyn;
import X.C2277931DzA;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.ui.FormatListPopupWindow;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS985S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveSettingsUI extends RipsUI<NothingLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2277591Dyc Companion;
    public Disposable disposable;
    public final ReadOnlyProperty formatLiveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1233;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Disposable getDisposable() {
        return this.disposable;
    }

    public final FormatLiveServiceLogic getFormatLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.formatLiveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Dyc] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveSettingsUI.class, "formatLiveServiceLogic", "getFormatLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveSettingsUI.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.1Dyc
        };
    }

    public final void setDisposable(Disposable disposable) {
        this.disposable = disposable;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(final View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new View.OnClickListener(this) { // from class: com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI.onViewCreated.1
            public final /* synthetic */ FormatLiveSettingsUI b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                anonymousClass1.getClass();
                if (!DoubleClickUtil.isDoubleClick(view.getId())) {
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1263204qB(FormatLivePopupItemId.DELETE.getId()));
                    Context context = myView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    View view2 = myView;
                    FormatListPopupWindow formatListPopupWindow = new FormatListPopupWindow(context, view2, listListOf, new ALambdaS521S0200000_49(anonymousClass1.b, view2, 4));
                    formatListPopupWindow.LIZLLL.getContentView().measure(0, 0);
                    int measuredWidth = formatListPopupWindow.LIZLLL.getContentView().getMeasuredWidth();
                    formatListPopupWindow.LIZLLL.getContentView().getMeasuredHeight();
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(formatListPopupWindow.LIZ, iArr);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(formatListPopupWindow.LIZLLL, formatListPopupWindow.LIZ, 0, (iArr[0] + formatListPopupWindow.LIZ.getWidth()) - measuredWidth, iArr[1] + formatListPopupWindow.LIZ.getHeight());
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + anonymousClass1.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.for.l.pre2.int1.FormatLiveSettingsUI$onViewCreated$1", "com_bytedance_android_format_live_preview_interaction_FormatLiveSettingsUI$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveSettingsUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.formatLiveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveLogServiceLogic.class, null);
    }

    public final void sendEventToWebview(String str) {
        EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_DELETE_PLAY_SUCCESS));
        Event event = new Event("format_live_preview_publish", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("status", str), TuplesKt.to("publish_type", "delete")));
        EventCenter.enqueueEvent(event);
    }

    public final void mobClickEvent(String str) {
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        FormatLivePlayInfo value;
        FormatLiveLogServiceLogic logServiceLogic;
        C2277701Dyn c2277701DynLIZIZ;
        C2277931DzA c2277931DzA = getFormatLiveServiceLogic().c;
        if (c2277931DzA != null && (interfaceC1162704ZyOl1 = c2277931DzA.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (logServiceLogic = getLogServiceLogic()) != null) {
            HashMap map = new HashMap();
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            map.put("production_type", FormatUtil.LJII(value.getTaskType()));
            map.put("production_name", FormatUtil.LJIIIZ(value));
            map.put("click_type", str);
            C2277581Dyb interactPlayData = value.getInteractPlayData();
            if (interactPlayData != null && (c2277701DynLIZIZ = interactPlayData.LIZIZ()) != null) {
                map.put("play_script_id", String.valueOf(c2277701DynLIZIZ.LJFF()));
            }
            logServiceLogic.LJIIZILJ("format_production_detail_page_click", map);
        }
    }

    public final void showDeleteConfirmDialog(Context context, final Function0<Unit> function0) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title("确认删除AI互动作品");
        duxAlertDialogBuilder.message("作品删除后，用户将无法和该作品进行互动，是否删除");
        duxAlertDialogBuilder.negativeButton("取消", new ALambdaS985S0100000_49(this, 2));
        duxAlertDialogBuilder.positiveButton("确认删除", new DialogInterface.OnClickListener() { // from class: X.1Dyd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.mobClickEvent("confirm_delete");
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        }, ButtonStyleController.TextColorType.Negative);
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        duxAlertDialogLIZ.setCancelable(true);
        duxAlertDialogLIZ.setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
    }
}
