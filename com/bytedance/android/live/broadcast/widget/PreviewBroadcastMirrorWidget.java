package com.bytedance.android.live.broadcast.widget;

import X.C0B9S;
import X.C1441540nVV;
import X.C2359291HGy;
import X.C289910BHu;
import X.C301430Bkw;
import X.C301680BlL;
import X.InterfaceC1162204Zt;
import X.InterfaceC301340Bkn;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.LiveBroadcastMirrorSelectDialog;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.broadcast.widget.PreviewBroadcastMirrorWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import t.TimonTransmit;

@ToolAreaItem(key = "BROADCAST_MIRROR")
/* loaded from: classes52.dex */
public final class PreviewBroadcastMirrorWidget extends AbsPreviewWidget implements InterfaceC301340Bkn {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, C0B9S.class);

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewBroadcastMirrorWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3899;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewBroadcastMirrorWidget.class, "previewBubbleContext", "getPreviewBubbleContext()Lcom/bytedance/android/live/broadcast/viewmodel/PreviewBubbleContext;", 0);
        Reflection.property1(propertyReference1Impl);
        q = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC301340Bkn
    public final void v8() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.context, new Intent(this.context, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(36)));
    }

    @Override // X.InterfaceC301340Bkn
    public final void Cg() throws JSONException {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtPl1;
        C301430Bkw.LIZ();
        Intent intent = new Intent(this.context, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(23));
        PreviewWidgetContext previewWidgetContextJg = Jg();
        if (previewWidgetContextJg != null && (interfaceC1162204ZtPl1 = previewWidgetContextJg.pl1()) != null && interfaceC1162204ZtPl1.getValue().booleanValue()) {
            intent.putExtra("is_all_in_one_mode", ProfileManager.VERSION);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.context, intent);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        if (!C1441540nVV.LIZIZ()) {
            xh();
        }
        wh(new ALambdaS890S0100000_6(this, 43));
        vh(new ALambdaS837S0100000_6(this, 56));
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS837S0100000_6(this, 57));
    }

    @Override // X.InterfaceC301340Bkn
    public final void s9() {
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(this.context, C301680BlL.LIZ.getValue().LIZJ());
        }
        Ah("wired", "broadcast_mirror_guide_show_wired", "");
    }

    public final void zh() {
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LJJIJIIJI;
        C289910BHu.LJ(pluginProperty, Integer.valueOf(pluginProperty.LIZ().intValue() + 1));
        Integer numLIZ = pluginProperty.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(this.context, C301680BlL.LIZ.getValue().LIZ());
            }
            Ah("browse", "broadcast_mirror_guide_show", "");
        } else {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveBroadcastMirrorSelectDialog(context, this));
        }
        if (C1441540nVV.LIZ().booleanValue()) {
            C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen_icon_click");
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        if (liveMode == LiveMode.SCREEN_RECORD) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_START_BROADCAST_MIRROR_TIPS_SHOW;
            if (pluginProperty.LIZ().booleanValue()) {
                ViewGroup viewGroup = this.containerView;
                if (viewGroup != null) {
                    TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0BlQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1616790s4A<C1443250nYG> interfaceC1616790s4ANl1 = this.a.Jg().nl1();
                            this.a.getClass();
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1191a9);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            interfaceC1616790s4ANl1.LIZ(new C1443250nYG("BROADCAST_MIRROR", true, strLJJIII));
                            final PreviewBroadcastMirrorWidget previewBroadcastMirrorWidget = this.a;
                            ViewGroup viewGroup2 = previewBroadcastMirrorWidget.containerView;
                            if (viewGroup2 != null) {
                                TimonTransmit.android_view_View_postDelayed(viewGroup2, new Runnable() { // from class: X.0BlR
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        InterfaceC1616790s4A<C1443250nYG> interfaceC1616790s4ANl12 = previewBroadcastMirrorWidget.Jg().nl1();
                                        previewBroadcastMirrorWidget.getClass();
                                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1191a9);
                                        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                                        interfaceC1616790s4ANl12.LIZ(new C1443250nYG("BROADCAST_MIRROR", false, strLJJIII2));
                                    }
                                }, 5000L);
                            }
                        }
                    }, 100L);
                }
                Boolean bool = Boolean.FALSE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen_icon_show");
        }
    }

    public final void Ah(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", str);
        linkedHashMap.put("action_name", str2);
        linkedHashMap.put("result", "");
        linkedHashMap.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen", linkedHashMap, new Object[0]);
    }
}
