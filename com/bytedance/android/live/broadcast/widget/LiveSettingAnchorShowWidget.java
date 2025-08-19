package com.bytedance.android.live.broadcast.widget;

import X.C05F3;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C2359291HGy;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

@ToolAreaItem(key = "PROGRAMME_LIST")
/* loaded from: classes52.dex */
public final class LiveSettingAnchorShowWidget extends AbsRecyclablePreviewWidget {
    public final Function0<Unit> o;
    public View p;
    public final Lazy q;
    public final Lazy r;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        dc();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        C1441520nVT.LIZIZ();
        return R.layout.__res_0x7f0d3ea9;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSettingAnchorShowWidget");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final void uh() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Uri uri = Uri.parse(new UrlBuilder((String) value).build());
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(this.context, uri);
        }
        if (C1441540nVV.LIZ().booleanValue()) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Map<String, String> mapLJFF = C1441520nVT.LJFF(this.i, "live_take_page", Ig().gl1().getValue());
            mapLJFF.put("enter_from", "live_takepage");
            iLiveLoggerLIZLLL.sendLog("livesdk_anchor_programlist_click", mapLJFF, new Object[0]);
        }
        this.o.invoke();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.anh);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1441520nVT.LIZIZ();
        this.i = "setting_panel";
    }

    public LiveSettingAnchorShowWidget(Function0<Unit> onShowPage) {
        Intrinsics.checkNotNullParameter(onShowPage, "onShowPage");
        this.o = onShowPage;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(8));
        this.r = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS298S0000000_2.get$arr$(16));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        if (C1441540nVV.LIZIZ()) {
            if (C1441540nVV.LIZJ()) {
                th();
            }
            this.h = new ALambdaS890S0100000_6(this, 37);
            this.k = new ALambdaS837S0100000_6(this, 54);
        } else {
            th();
            C1441520nVT.LIZIZ();
            View view = this.p;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 38)));
            }
        }
        if (C1441540nVV.LIZ().booleanValue()) {
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_programlist_show", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", this.r.getValue()), TuplesKt.to("enter_from", "live_takepage")), new Object[0]);
        }
    }
}
