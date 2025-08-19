package com.bytedance.android.live.broadcast.banner.widget;

import X.C04QI;
import X.C1441520nVT;
import X.C1445770ncK;
import X.C1448470ngg;
import X.C1463550o50;
import X.C2359291HGy;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.banner.view.AutoScrollViewPager;
import com.bytedance.android.live.broadcast.model.StartLiveStyle;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewBannerWidget extends AbsPreviewWidget {
    public C1448470ngg p;
    public LiveMode q;
    public boolean r;
    public StartLiveStyle s;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewBannerWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3875;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() throws Resources.NotFoundException {
        super.onDestroy();
        this.q = null;
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id._1bw_res_0x7f0ab20c);
        if (viewPager != null) {
            viewPager.setAdapter(null);
        }
        this.p = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        IPreviewWidget.DefaultImpls.LIZ(this, Jg().bl1(new ALambdaS914S0100000_30(this, 20)));
    }

    public final void hide() {
        AutoScrollViewPager autoScrollViewPager = (AutoScrollViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id._1bw_res_0x7f0ab20c);
        if (autoScrollViewPager != null) {
            if (autoScrollViewPager.a) {
                autoScrollViewPager.c = false;
            }
            QmiHandler.removeCallbacksAndMessages2(autoScrollViewPager.d, null);
        }
        C1448470ngg c1448470ngg = this.p;
        if (c1448470ngg != null) {
            c1448470ngg.f = null;
        }
        dc();
        this.r = false;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        PreviewWidgetContext previewWidgetContextJg;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        super.onCreate();
        if (C1441520nVT.LJIIIZ(Jg().tl1().getValue().booleanValue(), Jg().sl1().getValue().booleanValue()) && (previewWidgetContextJg = Jg()) != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) previewWidgetContextJg.A.LIZ(previewWidgetContextJg, PreviewWidgetContext.I[24])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS890S0100000_6(this, 10), 23))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        Boolean boolValueOf;
        if (liveMode != null) {
            RoomCreateInfo value = Jg().kl1().getValue();
            if (value != null) {
                boolValueOf = Boolean.valueOf(C1445770ncK.LIZLLL(value, Jg().gl1().getValue()));
            } else {
                boolValueOf = null;
            }
            if (liveMode != LiveMode.THIRD_PARTY && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                IPreviewWidget.DefaultImpls.LIZ(this, Jg().bl1(new ALambdaS914S0100000_30(this, 20)));
            } else {
                hide();
            }
        }
    }

    public static void zh(String str, C1463550o50 c1463550o50, LiveMode liveMode) {
        int i;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        if (c1463550o50 != null) {
            HashMap map = new HashMap();
            Long l = c1463550o50.d;
            String str2 = null;
            if (l != null) {
                if (l.longValue() == 1) {
                    if (Intrinsics.areEqual(str, "CLICK")) {
                        str2 = "live_banner_click";
                    } else if (Intrinsics.areEqual(str, "EXPOSURE")) {
                        str2 = "live_banner_show";
                    }
                    map.put("event_page", "live_take_page");
                    String str3 = c1463550o50.c;
                    if (str3 != null) {
                        map.put("banner_id", str3);
                    }
                } else if (l.longValue() == 2) {
                    if (Intrinsics.areEqual(str, "CLICK")) {
                        str2 = "livesdk_live_mission_banner_click";
                    } else if (Intrinsics.areEqual(str, "EXPOSURE")) {
                        str2 = "livesdk_live_mission_banner_show";
                    }
                    map.put("event_page", "live_take_page");
                    String str4 = c1463550o50.c;
                    if (str4 != null) {
                        map.put("mission_id", str4);
                    }
                    String str5 = c1463550o50.e;
                    if (str5 != null) {
                        map.put("life_cycle", str5);
                    }
                }
            }
            if (liveMode == null) {
                i = -1;
            } else {
                i = C04QI.LIZ[liveMode.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        map.put("live_type", "game");
                    }
                } else {
                    map.put("live_type", "voice");
                }
            } else {
                map.put("live_type", UGCMonitor.TYPE_VIDEO);
            }
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                map.put("anchor_id", currentUserIdStr);
            }
            Map<String, String> map2 = c1463550o50.g;
            if (map2 != null) {
                map.putAll(map2);
            }
            if (str2 != null) {
                C2359291HGy.LIZLLL().sendLog(str2, map, new Object[0]);
            }
        }
    }
}
