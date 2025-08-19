package com.bytedance.android.live.broadcast.widget;

import X.C1413090mlc;
import X.C2359291HGy;
import X.InterfaceC1443390nYU;
import X.InterfaceC1448630ngw;
import X.InterfaceC1448670nh0;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.dialog.ForenoticeSettingDialog;
import com.bytedance.android.live.broadcast.viewmodel.ForenoticeEntryViewModel;
import com.bytedance.android.live.broadcast.widget.ForenoticeEntryWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes25.dex */
public final class ForenoticeEntryWidget extends LiveRecyclableWidget {
    public final int a;
    public final ForenoticeEntryViewModel b;
    public final InterfaceC1443390nYU c;
    public final Function0<Unit> d;
    public final Lazy e;
    public TextView f;
    public View g;
    public TextView h;
    public TextView i;
    public View j;
    public View k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f5671m;
    public TextView n;
    public TextView o;
    public View p;
    public LiveSwitchButton q;
    public TextView r;
    public ScheduledSettingInfo s;

    /* renamed from: t, reason: collision with root package name */
    public View f5672t;
    public LiveSwitchButton u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e37;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC1448670nh0 Ig() {
        return (InterfaceC1448670nh0) this.e.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.s = null;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
    }

    public final void Kg() {
        String str;
        ScheduledSettingInfo value = this.b.e.getValue();
        if (value != null) {
            HashMap map = new HashMap();
            if (value.getPushSwitch() == 1) {
                str = "to_open";
            } else {
                str = "to_close";
            }
            map.put("status", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_notice_status", map, new Object[0]);
        }
    }

    public final void Lg() {
        this.d.invoke();
        C1413090mlc c1413090mlc = ForenoticeSettingDialog.Companion;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int i = this.a;
        ScheduledSettingInfo scheduledSettingInfo = this.s;
        String str = this.b.j;
        InterfaceC1448630ngw interfaceC1448630ngw = new InterfaceC1448630ngw() { // from class: X.0ngy
            @Override // X.InterfaceC1448630ngw
            public final void LIZ(ScheduledSettingInfo scheduledInfo) {
                Intrinsics.checkNotNullParameter(scheduledInfo, "scheduledInfo");
            }

            @Override // X.InterfaceC1448630ngw
            public final void onCancel() {
            }

            @Override // X.InterfaceC1448630ngw
            public final void LIZIZ(ScheduledSettingInfo scheduledInfo) {
                Intrinsics.checkNotNullParameter(scheduledInfo, "scheduledInfo");
                ForenoticeEntryWidget forenoticeEntryWidget = this.LIZ;
                forenoticeEntryWidget.s = scheduledInfo;
                forenoticeEntryWidget.b.e.setValue(scheduledInfo);
                NextLiveData<Boolean> nextLiveData = this.LIZ.b.d;
                Boolean bool = Boolean.TRUE;
                nextLiveData.setValue(bool);
                this.LIZ.b.h.postValue(bool);
            }
        };
        c1413090mlc.getClass();
        C1413090mlc.LIZ(context, i, scheduledSettingInfo, str, interfaceC1448630ngw);
    }

    public final void th() {
        View view = this.g;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.j;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(Ig().LJIIIZ()));
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJIL(textView2);
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 247));
        }
    }

    public final void Jg() {
        String str;
        int i;
        String str2;
        ScheduledSettingInfo value = this.b.e.getValue();
        if (value != null) {
            if (value.getMasterSwitch()) {
                str = "live_announce_open";
            } else {
                str = "live_announce_close";
            }
            HashMap map = new HashMap();
            String str3 = this.b.j;
            if (str3 != null) {
                map.put("enter_from", str3);
            }
            if (value.getAnchorScheduledDays() == 0) {
                i = 0;
            } else {
                i = 1;
            }
            map.put("is_cycle", String.valueOf(i));
            map.put("event_page", "live_take_page");
            String anchorScheduledTime = value.getAnchorScheduledTime();
            if (anchorScheduledTime != null && new Regex("\\d{4}").matches(anchorScheduledTime)) {
                StringBuilder sb = new StringBuilder(anchorScheduledTime);
                sb.insert(2, Constants.COLON_SEPARATOR);
                map.put("live_announce_time", sb.toString());
            }
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.SHOW_LIVE_FORNOTICE_DECORATION;
            if (pluginProperty.LIZ().booleanValue() && value.getProfileSwitch()) {
                str2 = "both";
            } else if (value.getProfileSwitch()) {
                str2 = "personal_homepage";
            } else {
                if (pluginProperty.LIZ().booleanValue()) {
                    str2 = "live_sticker";
                }
                C2359291HGy.LIZLLL().sendLog(str, map, new Object[0]);
            }
            map.put("live_announce_page", str2);
            C2359291HGy.LIZLLL().sendLog(str, map, new Object[0]);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        View view = this.g;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.j;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.b.f.observe(this, new AObjectS167S0100000_30(this, 24));
        this.b.g.observe(this, new AObjectS167S0100000_30(this, 25));
        this.b.Zk1();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.f = (TextView) findViewById(R.id._2mr_res_0x7f0aba0e);
        this.g = findViewById(R.id.ft0);
        this.h = (TextView) findViewById(R.id.ft2);
        this.i = (TextView) findViewById(R.id.ft1);
        this.j = findViewById(R.id.r_h_res_0x7f0a78db);
        this.k = findViewById(R.id.wwr);
        this.l = (TextView) findViewById(R.id.r_n_res_0x7f0a78e1);
        this.f5671m = (TextView) findViewById(R.id.r_k_res_0x7f0a78de);
        this.n = (TextView) findViewById(R.id.r_m_res_0x7f0a78e0);
        this.o = (TextView) findViewById(R.id.r_i_res_0x7f0a78dc);
        this.p = findViewById(R.id.r_j_res_0x7f0a78dd);
        this.q = (LiveSwitchButton) findViewById(R.id.r_l_res_0x7f0a78df);
        this.r = (TextView) findViewById(R.id.ca7);
        this.f5672t = findViewById(R.id.ca5);
        this.u = (LiveSwitchButton) findViewById(R.id.ca6);
        View view = this.g;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 245));
        }
        View view2 = this.k;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 246));
        }
    }

    public ForenoticeEntryWidget(int i, ForenoticeEntryViewModel mViewModel, InterfaceC1443390nYU interfaceC1443390nYU, Function0<Unit> onShowPicker) {
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        Intrinsics.checkNotNullParameter(onShowPicker, "onShowPicker");
        this.a = i;
        this.b = mViewModel;
        this.c = interfaceC1443390nYU;
        this.d = onShowPicker;
        this.e = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 248));
    }
}
