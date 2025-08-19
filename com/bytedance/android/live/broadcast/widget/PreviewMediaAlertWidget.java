package com.bytedance.android.live.broadcast.widget;

import X.C0C7G;
import X.C0Q7I;
import X.C1478810oTc;
import X.C1480900oWz;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS59S0100000_22;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.IEntranceContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes16.dex */
public final class PreviewMediaAlertWidget extends AbsPreviewWidget implements IEntranceContext {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f5688t;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public String q;
    public C0Q7I r;
    public Fragment s;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewActivityCenterWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3897;
    }

    @Override // com.bytedance.android.live.room.IEntranceContext
    public final boolean isPreviewScene() {
        return true;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.room.IEntranceContext
    public final String getLiveType() {
        return C0C7G.LIZ(LiveMode.MEDIA);
    }

    public final StartLiveViewModel zh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, f5688t[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewMediaAlertWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        f5688t = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LiveMode value;
        TextView textView;
        super.onCreate();
        CompoundButton compoundButton = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.xpw);
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_START_SYNC_XT_CHECKED;
        Boolean boolLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        compoundButton.setChecked(boolLIZ.booleanValue());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.xod);
        Boolean boolLIZ2 = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
        UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, boolLIZ2.booleanValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.xpw), new CompoundButton.OnCheckedChangeListener() { // from class: X.0aRK
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                Object obj;
                if (compoundButton2.isPressed()) {
                    PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_START_SYNC_XT_CHECK_SELECTED;
                    Boolean bool = Boolean.TRUE;
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, bool);
                }
                UtilityKotlinExtentionsKt.LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.contentView, R.id.xod), z);
                PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_START_SYNC_XT_CHECKED;
                Boolean boolValueOf = Boolean.valueOf(z);
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, boolValueOf);
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                HashMap map = new HashMap();
                map.put("live_type", "media");
                map.put("event_page", "live_take_page");
                String str = "on";
                if (!z) {
                    obj = "on";
                } else {
                    obj = "off";
                }
                map.put("from_status", obj);
                if (!z) {
                    str = "off";
                }
                map.put("to_status", str);
                map.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                iLiveLoggerLIZLLL.sendLog("livesdk_takepage_to_xitou_click", map, new Object[0]);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0lu_res_0x7f0aad42), new ACListenerS40S0100000_2(this, 257));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.e5__res_0x7f0a257a), new ACListenerS59S0100000_22(this, 5));
        xh();
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = zh().vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.MEDIA && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cc7)) != null) {
            textView.setText(this.context.getResources().getText(R.string.__res_0x7f11939d));
        }
        Jg().bl1(new ALambdaS906S0100000_22(this, 74));
    }

    public final void Bh(Throwable th) {
        String strLJJIII;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            strLJJIII = apiServerException.getPrompt();
            if (TextUtils.isEmpty(strLJJIII)) {
                strLJJIII = apiServerException.getErrorMsg();
            }
        } else {
            strLJJIII = null;
        }
        if (TextUtils.isEmpty(strLJJIII)) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa34);
        }
        this.q = null;
        C0Q7I c0q7i = this.r;
        Intrinsics.checkNotNull(c0q7i);
        ((C1480900oWz) c0q7i).LIZIZ();
        Fragment fragment = this.s;
        Intrinsics.checkNotNull(fragment);
        C1478810oTc.LIZIZ(fragment.getContext(), strLJJIII);
        zh().Ql1().setValue(Boolean.FALSE);
    }

    public static final void Ah(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, PreviewMediaAlertWidget previewMediaAlertWidget) {
        if (booleanRef.element && booleanRef2.element) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewMediaAlertWidget.contentView, R.id._1b3_res_0x7f0ab213).setVisibility(8);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewMediaAlertWidget.contentView, R.id._1b3_res_0x7f0ab213).setVisibility(0);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (Intrinsics.areEqual(LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE.INSTANCE.getValue(), Boolean.TRUE)) {
            C0Q7I c0q7i = this.r;
            if (c0q7i != null) {
                ((C1480900oWz) c0q7i).LJIILJJIL(i, i2, intent);
                return;
            }
            return;
        }
        C0Q7I c0q7i2 = this.r;
        if (c0q7i2 == null) {
            return;
        }
        ((C1480900oWz) c0q7i2).LJIILIIL(i, i2, intent);
    }
}
