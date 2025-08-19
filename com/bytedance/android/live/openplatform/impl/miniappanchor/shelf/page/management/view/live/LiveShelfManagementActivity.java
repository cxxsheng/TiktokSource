package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.live;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1469280oEF;
import X.C1473370oKq;
import X.C1621630sBy;
import X.InterfaceC1469380oEP;
import X.InterfaceC1472120oIp;
import Y.ACListenerS541S0100000_13;
import Y.AObjectS151S0100000_13;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformTitleBar;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapter;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.ShelfManagementViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel.live.LiveShelfManagementViewModel;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveShelfManagementActivity extends ShelfManagementActivity<LiveShelfManagementViewModel> implements Observer<KVData> {
    public static final /* synthetic */ int g = 0;
    public Map<Integer, View> f = new LinkedHashMap();

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity
    public final ShelfManagementViewModel a4() {
        return (ShelfManagementViewModel) ViewModelProviders.of(this).get(LiveShelfManagementViewModel.class);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public LiveShelfManagementActivity() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.e = interfaceC1469380oEP;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.she.pag.management.v.l.LiveShelfManagementActivity", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_live_LiveShelfManagementActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.o.im.min6.she.pag.management.v.l.LiveShelfManagementActivity", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_live_LiveShelfManagementActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        if (Intrinsics.areEqual(Y3().l.getValue(), Boolean.TRUE)) {
            LiveDialog.Builder builder = new LiveDialog.Builder(this, 7);
            builder.LJI(R.string.__res_0x7f11a90c);
            builder.LIZJ(0, C1621630sBy.LJJIII(R.string.__res_0x7f11a909), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.live.LiveShelfManagementActivity.finish.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    LiveShelfManagementActivity.this.Y3().fl1(LiveShelfManagementActivity.this.W3().h, new ALambdaS844S0100000_13(LiveShelfManagementActivity.this, 13));
                    dialogInterface.dismiss();
                }
            });
            builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11a8b6), new ACListenerS541S0100000_13((Object) this, 0));
            builder.LJ(16.0f);
            builder.LIZLLL(0, true);
            builder.LJII();
            return;
        }
        super.finish();
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity
    public final void initView() {
        super.initView();
        ((OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar)).setLeftIconDrawable(R.drawable.__res_0x7f086fa6);
        _$_findCachedViewById(R.id.tg3).setVisibility(4);
        _$_findCachedViewById(R.id.yyq).setVisibility(8);
        ShelfManagementCardListAdapter shelfManagementCardListAdapterW3 = W3();
        InterfaceC1472120oIp interfaceC1472120oIp = new InterfaceC1472120oIp() { // from class: X.0oJ3
            @Override // X.InterfaceC1472120oIp
            public final void LIZJ() {
                LiveShelfManagementViewModel liveShelfManagementViewModelY3 = this.LIZ.Y3();
                Boolean value = liveShelfManagementViewModelY3.l.getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(value, bool)) {
                    liveShelfManagementViewModelY3.l.setValue(bool);
                }
            }

            @Override // X.InterfaceC1472120oIp
            public final void LJ() {
                ShelfManagementCardListAdapter shelfManagementCardListAdapterW32 = this.LIZ.W3();
                shelfManagementCardListAdapterW32.g = Intrinsics.areEqual(this.LIZ.Y3().l.getValue(), Boolean.TRUE);
                shelfManagementCardListAdapterW32.notifyDataSetChanged();
            }

            @Override // X.InterfaceC1472120oIp
            public final void LIZ() {
                String str;
                int iIntValue;
                OpenPlatformContext openPlatformContextLIZ = this.LIZ.X3().LIZ();
                if (openPlatformContextLIZ != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo shelfMicroAppInfo = this.LIZ.Y3().e;
                    if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                        str = "";
                    }
                    Integer value = this.LIZ.Y3().f.getValue();
                    if (value != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    anchorMiniAppAppLogContextService.reportShelfSettingPageOperate(str, "long_press_card", iIntValue, -1);
                }
            }
        };
        shelfManagementCardListAdapterW3.getClass();
        shelfManagementCardListAdapterW3.d = interfaceC1472120oIp;
        Y3().l.observe(this, new AObjectS151S0100000_13(this, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wtx), new View.OnClickListener() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.live.LiveShelfManagementActivity.initView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                LiveShelfManagementActivity.this.Y3().fl1(LiveShelfManagementActivity.this.W3().h, new ALambdaS844S0100000_13(LiveShelfManagementActivity.this, 14));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.l.LiveShelfManagementActivity$initView$3", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_live_LiveShelfManagementActivity$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.b5v), new Runnable() { // from class: X.0oJ9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OpenPlatformContext openPlatformContextLIZ = this.a.X3().LIZ();
                if (openPlatformContextLIZ != null) {
                    ((C1470070oFW) openPlatformContextLIZ.LIZIZ(C1470070oFW.class)).LJIIJ();
                }
            }
        });
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_MANAGEMENT_PAGE).LJIIL(null, "view_created");
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity
    public final void Z3(Intent intent) {
        Y3().cl1(null);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1447808317 && key.equals("shelf_management_dismiss")) {
            super.finish();
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity
    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewFindViewById = this.f.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.f.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        DataCenter dataCenter;
        String name = LiveShelfManagementActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        OpenPlatformContext openPlatformContextLIZ = X3().LIZ();
        if (openPlatformContextLIZ != null && (dataCenter = openPlatformContextLIZ.c) != null) {
            dataCenter.observe("shelf_management_dismiss", this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LiveShelfManagementActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
