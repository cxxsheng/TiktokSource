package com.bytedance.android.live.broadcast.widget;

import X.C0XNL;
import X.C1634230sWI;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1445080nbD;
import X.InterfaceC1485280oe3;
import Y.AConsumerS94S0100000_6;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public final class PreviewDailyVisibilityWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] v;
    public TextView q;
    public boolean r;
    public boolean s;
    public final String p = "PreviewDailyVisibilityWidget";

    /* renamed from: t, reason: collision with root package name */
    public int f5680t = 2;
    public final Lazy u = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d387d;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    public final StartLiveViewModel zh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.u, this, v[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewDailyVisibilityWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        v = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        TextView textView;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        super.onCreate();
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        IUser currentUser = null;
        if (interfaceC1445080nbD != null) {
            textView = (TextView) interfaceC1445080nbD.findViewById(R.id._0ey_res_0x7f0aac2a);
        } else {
            textView = null;
        }
        this.q = textView;
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.bytedance.android.live.broadcast.widget.PreviewDailyVisibilityWidget.onCreate.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                    IUser currentUser2;
                    InterfaceC1485280oe3 interfaceC1485280oe3User2;
                    PreviewDailyVisibilityWidget previewDailyVisibilityWidget = PreviewDailyVisibilityWidget.this;
                    ALambdaS837S0100000_6 aLambdaS837S0100000_6 = new ALambdaS837S0100000_6(previewDailyVisibilityWidget, 58);
                    previewDailyVisibilityWidget.getClass();
                    IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                    String simpleName = null;
                    if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null) {
                        currentUser2 = interfaceC1485280oe3User2.getCurrentUser();
                    } else {
                        currentUser2 = null;
                    }
                    if (!previewDailyVisibilityWidget.s) {
                        if (currentUser2 instanceof User) {
                            ((InterfaceC1419010mvA) ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithIdExt(((User) currentUser2).getIdStr()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(previewDailyVisibilityWidget))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(previewDailyVisibilityWidget, (PreviewDailyVisibilityWidget) aLambdaS837S0100000_6, (Function0<Unit>) 11), 18), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(23), 18));
                        }
                    } else {
                        aLambdaS837S0100000_6.invoke();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.PreviewDailyVisibilityWidget$onCreate$1", "com_bytedance_android_live_broadcast_widget_PreviewDailyVisibilityWidget$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        }
        if (currentUser instanceof User) {
            User user = (User) currentUser;
            if (user.getSecret() == 1) {
                this.r = true;
            }
            ((InterfaceC1419010mvA) ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithIdExt(user.getIdStr()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 47), 18), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(24), 18));
        }
        StartLiveViewModel startLiveViewModelZh = zh();
        if (startLiveViewModelZh != null && (interfaceC1162204ZtRl1 = startLiveViewModelZh.Rl1()) != null) {
            interfaceC1162204ZtRl1.setValue(2);
        }
    }
}
