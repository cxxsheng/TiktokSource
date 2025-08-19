package com.bytedance.android.live.broadcast.widget;

import X.C0XNL;
import X.C1621630sBy;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.PreviewSelectPlayModeDialog;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public final class PreviewSelectPlayModeWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] u;
    public PreviewSelectPlayModeDialog q;
    public TextView r;
    public TextView s;
    public final String p = "PreviewSelectPlayModeWidget";

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5693t = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d389a;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    public final StartLiveViewModel zh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.f5693t, this, u[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewSelectPlayModeWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        u = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LiveMode value;
        int i;
        super.onCreate();
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZ(zh().Sl1(), new ALambdaS890S0100000_6(this, 49)));
        ViewGroup viewGroup = this.containerView;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = zh().vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.VIDEO) {
            i = 0;
        } else {
            i = 8;
        }
        viewGroup.setVisibility(i);
        View view = this.contentView;
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tiq);
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_x_res_0x7f0a7870);
        View view2 = this.contentView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.bytedance.android.live.broadcast.widget.PreviewSelectPlayModeWidget.onCreate.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, AnonymousClass3.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view3) {
                    String currentUserIdStr;
                    PreviewSelectPlayModeWidget previewSelectPlayModeWidget = PreviewSelectPlayModeWidget.this;
                    String simpleName = null;
                    if (previewSelectPlayModeWidget.context instanceof FragmentActivity) {
                        Context context = PreviewSelectPlayModeWidget.this.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        previewSelectPlayModeWidget.q = new PreviewSelectPlayModeDialog(context, PreviewSelectPlayModeWidget.this.zh().Sl1().getValue(), new ALambdaS890S0100000_6(PreviewSelectPlayModeWidget.this, 50));
                        PreviewSelectPlayModeDialog previewSelectPlayModeDialog = PreviewSelectPlayModeWidget.this.q;
                        if (previewSelectPlayModeDialog == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPreviewSelectPlayModeDialog");
                            previewSelectPlayModeDialog = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(previewSelectPlayModeDialog);
                        PreviewSelectPlayModeWidget previewSelectPlayModeWidget2 = PreviewSelectPlayModeWidget.this;
                        previewSelectPlayModeWidget2.getClass();
                        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                        if (interfaceC1485280oe3User != null) {
                            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
                        } else {
                            currentUserIdStr = null;
                        }
                        C2359291HGy.LIZLLL().sendLog("livesdk_takepage_function_type_entrance_click", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", String.valueOf(currentUserIdStr)), TuplesKt.to("live_type", "video_live"), TuplesKt.to("button_name", C1621630sBy.LJJIII(previewSelectPlayModeWidget2.zh().Sl1().getValue().getLabelID()))), null);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
                            sb.append(',');
                            if (view3 != null) {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.PreviewSelectPlayModeWidget$onCreate$3", "com_bytedance_android_live_broadcast_widget_PreviewSelectPlayModeWidget$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        boolean z;
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        if (liveMode == LiveMode.VIDEO) {
            z = true;
        } else {
            z = false;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(containerView, z);
    }

    public static void Ah(TextView textView, boolean z, boolean z2) {
        AlphaAnimation alphaAnimation;
        float f;
        int i;
        float f2 = 1.0f;
        if (z2) {
            alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        } else {
            alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        }
        alphaAnimation.setDuration(300L);
        if (z2) {
            if (z) {
                f2 = -1.0f;
            }
            f = 0.0f;
        } else {
            if (!z) {
                f2 = -1.0f;
            }
            f = f2;
            f2 = 0.0f;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, f, 1, f2);
        translateAnimation.setDuration(300L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        textView.startAnimation(animationSet);
        if (z2) {
            i = 4;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
    }
}
