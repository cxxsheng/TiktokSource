package com.bytedance.android.live.broadcast.widget;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.text.StringsKt__StringsKt;

@ToolAreaItem(key = "ACTIVITY_ZONE")
/* loaded from: classes25.dex */
public final class PreviewActivityZoneWidget extends AbsPreviewWidget {
    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3867;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewActivityCenterWidget[");
        sb.append(hashCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZIZ(Jg().kl1(), new ALambdaS914S0100000_30(this, 353)));
        wh(new ALambdaS914S0100000_30(this, 354));
        vh(new ALambdaS861S0100000_30(this, 279));
    }

    public final void zh() {
        RoomCreateInfo.ActivityBanner activityBanner;
        String str;
        RoomCreateInfo value = Jg().kl1().getValue();
        if (value != null && (activityBanner = value.H) != null && (str = activityBanner.b) != null) {
            if (StringsKt__StringsKt.isBlank(str)) {
                str = "sslocal://webcast_webview?url=https%3a%2f%2fwebcast.amemv.com%2ffalcon%2fwebcast_douyin%2fpage%2fanchor_center_banner%2findex.html%3fenter_from%3dlive_takepage&pull_down_close=1&show_back=1&width_percent=100&height_percent=50&pull_down_indicator_color=white&type=popup&gravity=bottom&height=400&radius=8&hide_more=0&hide_nav_bar=0&hide_status_bar=0";
            }
            if (str.length() != 0) {
                Uri uri = Uri.parse(new UrlBuilder(str).build());
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                if (iBaseLiveActionHandler != null) {
                    iBaseLiveActionHandler.handle(this.context, uri);
                }
            }
        }
    }
}
