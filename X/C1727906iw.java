package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.06iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1727906iw extends ViewOnClickListenerC1575330qzI {
    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d421e;
    }

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a285";
    }

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final void Eh() {
        super.Eh();
    }

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final int xh() {
        return UtilityKotlinExtentionsKt.LJIIJ(170);
    }

    @Override // X.ViewOnClickListenerC1575330qzI
    public final void gi() {
        this.b.setBackground(new C04DL());
    }

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        super.onInit(objArr);
    }

    @Override // X.ViewOnClickListenerC1575330qzI, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean zBooleanValue;
        IRoom value;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        Boolean bool;
        super.onLoad(objArr);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor")) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IRoomContextService roomContextService = getRoomContextService();
        if (roomContextService != null && (roomDataContext = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (LandscapePublicScreenUtils.isSpiltMode(zBooleanValue, value)) {
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(170);
            if (iLJIIJ % 2 != 0) {
                iLJIIJ--;
            }
            UIUtils.updateLayout(this.contentView, iLJIIJ, -3);
            UIUtils.updateLayoutMargin(this.contentView, 0, 0, 0, 0);
            UIUtils.updateLayoutMargin(this.containerView, 0, UtilityKotlinExtentionsKt.LJIIJ(8), 0, 0);
            UIUtils.updateLayout(this.b, -3, UtilityKotlinExtentionsKt.LJIIJ(38));
        }
    }
}
