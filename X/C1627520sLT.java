package X;

import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.PortraitShortTermIndicatorWidget;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.VSShortTermIndicatorWidget, needDynamicControl = true, type = PlayerViewControl.Type.TOP)
/* renamed from: X.0sLT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627520sLT extends PortraitShortTermIndicatorWidget implements InterfaceC1668106Yi {
    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.PortraitShortTermIndicatorWidget, com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.PortraitShortTermIndicatorWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (LiveInfraSettingKeys.LIVE_DISABLE_ENHANCED_SHORT_TOUCH.getValue().booleanValue()) {
            return super.getLayoutId();
        }
        return R.layout.__res_0x7f0d3e56;
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        DataCenter dataCenter;
        Room room;
        Intrinsics.checkNotNullParameter(key, "key");
        if (PadConfigUtils.LIZJ() || (dataCenter = this.dataCenter) == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || !room.isMergeVSRoom()) {
            return false;
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        if (DataCenterExtensionsKt.isPortrait(dataCenter2, true)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.PortraitShortTermIndicatorWidget, com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public final List<Rect> th(List<? extends View> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (!this.j) {
            return super.th(views);
        }
        int measuredWidth = 0;
        for (View view : views) {
            if (!Intrinsics.areEqual(view.getParent(), Lg().LIZ)) {
                vh(view);
            }
            measuredWidth += view.getMeasuredWidth() + this.h;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(views, 10));
        int i = 0;
        for (View view2 : views) {
            int measuredWidth2 = view2.getMeasuredWidth();
            int i2 = i + measuredWidth2;
            int i3 = measuredWidth - i2;
            Rect rect = new Rect(i3, 0, measuredWidth2 + i3, view2.getMeasuredHeight());
            i = i2 + this.h;
            arrayList.add(rect);
        }
        return arrayList;
    }
}
