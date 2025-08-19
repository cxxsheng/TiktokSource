package com.bytedance.android.livesdk.chatroom.replay.element;

import X.C1678306aw;
import X.C1704406f9;
import X.InterfaceC1162704Zy;
import X.InterfaceC1668106Yi;
import X.InterfaceC1702406ep;
import Y.ACListenerS17S0200000_3;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayOrientationControlUIState;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.VideoOrientationControl, needDynamicControl = true, type = PlayerViewControl.Type.BOTTOM)
/* loaded from: classes34.dex */
public final class ReplayOrientationControlWidget extends LiveRecyclableWidget implements InterfaceC1668106Yi {
    public boolean a;
    public Long b = 0L;

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return false;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40ec;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        long id;
        ReplayDataContext replayDataContextLIZIZ;
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        InterfaceC1162704Zy<Episode> episode;
        Episode value;
        super.onResume();
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ2 != null && (episode = replayDataContextLIZIZ2.getEpisode()) != null && (value = episode.getValue()) != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        Long l = this.b;
        if (l == null || id != l.longValue()) {
            this.b = Long.valueOf(id);
        }
        if (!this.a && (replayDataContextLIZIZ = C1704406f9.LIZIZ(this.dataCenter)) != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
            interfaceC1702406epBl1.LIZ(new ALambdaS887S0100000_3(this, 274));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        this.a = false;
        View view = this.contentView;
        ImageView imageView = null;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m72)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS17S0200000_3(this, replayDataContextLIZIZ, 26));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.m72);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvLandScape");
        } else {
            imageView = imageView2;
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class).getClass();
        imageView.setImageResource(R.drawable.__res_0x7f0870cc);
    }
}
