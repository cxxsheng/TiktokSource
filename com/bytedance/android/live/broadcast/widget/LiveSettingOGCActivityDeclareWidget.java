package com.bytedance.android.live.broadcast.widget;

import X.C1441540nVV;
import X.C2359291HGy;
import X.C2473909fy;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

@ToolAreaItem(key = "OGC_ACTIVITY_DECLARE")
/* loaded from: classes52.dex */
public final class LiveSettingOGCActivityDeclareWidget extends AbsRecyclablePreviewWidget {
    public final Function0<Unit> o;
    public View p;
    public final Lazy q;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3eaa;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        dc();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSettingOGCActivityDeclareWidget");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget
    public final void th() {
        super.th();
        if (C1441540nVV.LIZ().booleanValue()) {
            C2359291HGy.LIZLLL().sendLog("livesdk_activity_declare_show", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", this.q.getValue()), TuplesKt.to("enter_from", "live_takepage"), TuplesKt.to("enter_from_merge", "direct_shoot")), new Object[0]);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.sh5);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public LiveSettingOGCActivityDeclareWidget(Function0<Unit> onShowPage) {
        Intrinsics.checkNotNullParameter(onShowPage, "onShowPage");
        this.o = onShowPage;
        this.q = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS298S0000000_2.get$arr$(17));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        if (C1441540nVV.LIZIZ()) {
            Ig().bl1(new ALambdaS890S0100000_6(this, 39));
        } else {
            Ig().bl1(new ALambdaS890S0100000_6(this, 40));
        }
    }

    public final void uh(RoomCreateInfo roomCreateInfo) {
        String str;
        C2473909fy c2473909fy;
        C2473909fy c2473909fy2;
        String str2 = null;
        if (roomCreateInfo != null && (c2473909fy2 = roomCreateInfo.P1) != null) {
            str = c2473909fy2.b;
        } else {
            str = null;
        }
        try {
            Uri uri = Uri.parse(new UrlBuilder(str).build());
            ILiveActionHandler iLiveActionHandler = (ILiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iLiveActionHandler != null) {
                iLiveActionHandler.handle(this.context, uri);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.liv364", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            String strLLIZ = LLIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onClick Error ");
            sb.append(e.getMessage());
            ALogger.e(strLLIZ, StringBuilderCache.release(sb));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_activity_declare_click", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", this.q.getValue()), TuplesKt.to("enter_from", "live_takepage"), TuplesKt.to("enter_from_merge", "direct_shoot")), new Object[0]);
        String strLLIZ2 = LLIZ();
        StringBuilder sb2 = new StringBuilder("onClick schema = ");
        if (roomCreateInfo != null && (c2473909fy = roomCreateInfo.P1) != null) {
            str2 = c2473909fy.b;
        }
        sb2.append(str2);
        ALogger.i(strLLIZ2, sb2.toString());
        this.o.invoke();
    }
}
