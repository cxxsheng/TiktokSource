package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeStats;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeWatchCountInfo, needDynamicControl = true, type = PlayerViewControl.Type.ALPHA)
/* renamed from: X.06NL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06NL extends LiveRecyclableWidget implements InterfaceC1668106Yi, Observer<KVData> {
    public TextView a;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40c6;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return !DataCenterExtensionsKt.LIZLLL(dataCenter, true);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        TextView textView;
        View view = this.contentView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ad_res_0x7f0ab1d1);
        } else {
            textView = null;
        }
        this.a = textView;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        String upRightStatusStr;
        TextView textView = this.a;
        if (textView != null) {
            textView.setImportantForAccessibility(4);
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        EpisodeStats episodeStats = DataCenterExtensionsKt.LIZ(dataCenter).episodeTopRightStats;
        String upRightStatusStr2 = null;
        if (episodeStats != null) {
            upRightStatusStr = episodeStats.getUpRightStatusStr();
        } else {
            upRightStatusStr = null;
        }
        if (!TextUtils.isEmpty(upRightStatusStr)) {
            TextView textView2 = this.a;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            View view = this.contentView;
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView3 = this.a;
            if (textView3 != null) {
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                EpisodeStats episodeStats2 = DataCenterExtensionsKt.LIZ(dataCenter2).episodeTopRightStats;
                if (episodeStats2 != null) {
                    upRightStatusStr2 = episodeStats2.getUpRightStatusStr();
                }
                textView3.setText(upRightStatusStr2);
                return;
            }
            return;
        }
        TextView textView4 = this.a;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        View view2 = this.contentView;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }
}
