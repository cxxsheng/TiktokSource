package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.common.utility.UIUtils;
import java.util.HashSet;
import java.util.Set;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeBottomToolBar, needDynamicControl = true, type = PlayerViewControl.Type.BOTTOM)
/* renamed from: X.06Xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1665206Xf extends LiveToolbarWidget {
    public final Set<ToolbarButton> a = new HashSet();

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget, X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        return super.canControlByPlayer(key);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public final boolean filterUnFoldToolbarButton(ToolbarButton toolbarButton) {
        if (isScreenPortrait()) {
            return false;
        }
        return ((HashSet) this.a).contains(toolbarButton);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object... objArr) {
        super.onInit(objArr);
        if (!VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
            ((HashSet) this.a).add(ToolbarButton.GIFT);
            ((HashSet) this.a).add(ToolbarButton.FAST_GIFT);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object... objArr) {
        super.onLoad(objArr);
        if (VSMediaUIConfigHelper.LIZJ(this.dataCenter) && isScreenLandscape()) {
            UIUtils.updateLayoutMargin(this.containerView, -3, -3, (int) UIUtils.dip2Px(getContext(), 16.0f), (int) UIUtils.dip2Px(getContext(), 16.0f));
        }
    }
}
