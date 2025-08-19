package com.bytedance.android.livesdk.chatroom.replay.widget;

import X.C06YM;
import X.C06YQ;
import X.C1704906fE;
import X.C1706906fY;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679906bC;
import X.InterfaceC18375071m;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.common.MarqueeTextView;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSTitleIcon;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayTopTitleBarWidget extends LiveRecyclableWidget implements Observer<KVData>, InterfaceC18375071m {
    public MarqueeTextView a;
    public HSImageView b;
    public View c;
    public View d;
    public boolean e;
    public final ReplayTopTitleBarWidget$animationRunnable$1 f = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.replay.widget.ReplayTopTitleBarWidget$animationRunnable$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            MarqueeTextView marqueeTextView;
            ReplayTopTitleBarWidget replayTopTitleBarWidget = this.a;
            if (!replayTopTitleBarWidget.e && (marqueeTextView = replayTopTitleBarWidget.a) != null) {
                marqueeTextView.startMarqueeIfNeed(new ALambdaS887S0100000_3(replayTopTitleBarWidget, 395));
            }
        }
    };
    public C06YQ g;
    public InterfaceC1669606Yx h;

    @Override // X.InterfaceC18375071m
    public final void Vy() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4105;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean Ig() {
        Episode episodeLIZ;
        EpisodeBasicInfo episodeBasicInfo;
        VSTitleIcon titleIcon;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) == null || (episodeBasicInfo = episodeLIZ.episodeBasicInfo) == null || (titleIcon = episodeBasicInfo.getTitleIcon()) == null || !titleIcon.isAvailable()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        super.onDestroy();
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(this.dataCenter)) != null) {
            interfaceC1679906bCLIZ.unregisterReplaySwitchListener(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1669606Yx interfaceC1669606Yx;
        C06YM c06ymProvideVSPlayerViewControlService;
        MarqueeTextView marqueeTextView = this.a;
        if (marqueeTextView != null) {
            marqueeTextView.cancelAnimation();
        }
        MarqueeTextView marqueeTextView2 = this.a;
        if (marqueeTextView2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(marqueeTextView2, this.f);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        C06YQ c06yq = this.g;
        if (c06yq != null && (interfaceC1669606Yx = this.h) != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606Yx.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ymProvideVSPlayerViewControlService.LIZJ(c06yq.LIZ, true);
            c06ymProvideVSPlayerViewControlService.LJ(c06yq.LIZ);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        DataCenter dataCenter;
        MarqueeTextView marqueeTextView;
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual(kVData.getKey(), "cmd_widget_loaded") && (dataCenter = this.dataCenter) != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true) && (marqueeTextView = this.a) != null) {
            TimonTransmit.android_view_View_post(marqueeTextView, this.f);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1dk_res_0x7f0ab250);
        this.a = (MarqueeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1dj_res_0x7f0ab24f);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1dg_res_0x7f0ab24c);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1di_res_0x7f0ab24e);
    }

    @Override // X.InterfaceC18375071m
    public final void JO(C1706906fY c1706906fY) {
        String originText;
        MarqueeTextView marqueeTextView;
        String titleOpt;
        Episode episodeLIZ;
        MarqueeTextView marqueeTextView2 = this.a;
        String str = null;
        if (marqueeTextView2 != null) {
            originText = marqueeTextView2.getOriginText();
        } else {
            originText = null;
        }
        Episode episode = c1706906fY.LIZ;
        if (episode != null) {
            str = episode.title;
        }
        if (!TextUtils.equals(originText, str)) {
            MarqueeTextView marqueeTextView3 = this.a;
            if (marqueeTextView3 != null) {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter == null || (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) == null || (titleOpt = episodeLIZ.getTitleOpt()) == null) {
                    titleOpt = "";
                }
                marqueeTextView3.setTextWithEllipsisImmediately(titleOpt);
            }
            this.e = false;
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && DataCenterExtensionsKt.LIZLLL(dataCenter2, true) && (marqueeTextView = this.a) != null) {
                TimonTransmit.android_view_View_post(marqueeTextView, this.f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r22) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.widget.ReplayTopTitleBarWidget.onLoad(java.lang.Object[]):void");
    }
}
