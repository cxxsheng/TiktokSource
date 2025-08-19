package X;

import Y.ACListenerS30S1100000_3;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vs.model.VSRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSPremiereToast;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1637306Mm extends LiveRecyclableWidget {
    public HSImageView a;
    public TextView b;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3b73;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (HSImageView) findViewById(R.id.icon);
        this.b = (TextView) findViewById(R.id.text);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        String str;
        String str2;
        EpisodeExtraInfo episodeExtra;
        IImageModel iImageModel;
        Drawable background;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        IRoom iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter);
        View view = this.contentView;
        if (view != null && (background = view.getBackground()) != null) {
            background.setAlpha(61);
        }
        VSRoom vSRoom = (VSRoom) iRoomLJ.castTo(VSRoom.class);
        VSPremiereToast vSPremiereToast = null;
        if (vSRoom != null && (episodeExtra = vSRoom.getEpisodeExtra()) != null && (vSPremiereToast = episodeExtra.vsPremiereToast) != null && (iImageModel = vSPremiereToast.icon) != null && iImageModel.isValid()) {
            ImageUtil.LJ(this.a, iImageModel, 0);
        } else {
            HSImageView hSImageView = this.a;
            if (hSImageView != null) {
                hSImageView.setActualImageResource(R.drawable.__res_0x7f0872e1);
            }
        }
        TextView textView = this.b;
        if (textView != null) {
            if (vSPremiereToast == null || (str2 = vSPremiereToast.playerTopText) == null) {
                str2 = "非实时画面";
            }
            textView.setText(str2);
        }
        if (vSPremiereToast == null || (str = vSPremiereToast.playerToastText) == null) {
            str = "该内容为提前录制，首次在抖音播出";
        }
        View view2 = this.contentView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS30S1100000_3(this, str, 5));
        }
    }
}
