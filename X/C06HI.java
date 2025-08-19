package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06HI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06HI extends LiveRecyclableWidget implements Observer<KVData> {
    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4163;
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
        this.dataCenter.removeObserver("cmd_player_view_measure_ready", this);
    }

    public final void Ig() {
        InterfaceC1162704Zy<C06KW> interfaceC1162704ZyGn1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null) {
            InterfaceC1162704Zy<C06KW> interfaceC1162704ZyGn12 = roomContextLIZLLL.gn1();
            if ((interfaceC1162704ZyGn12 == null || (interfaceC1162704ZyGn12.getValue() == null && roomContextLIZLLL != null)) && (interfaceC1162704ZyGn1 = roomContextLIZLLL.gn1()) != null) {
                interfaceC1162704ZyGn1.setValue(new C06KW() { // from class: X.06HJ
                    @Override // X.C06KW
                    public final WidgetInfo LIZ() {
                        return this.LIZ.getWidgetInfo(C06HI.class);
                    }

                    @Override // X.C06KW
                    public final WidgetInfo LIZIZ() {
                        return this.LIZ.getWidgetInfo(C06JX.class);
                    }
                });
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_player_view_measure_ready") && Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
            Ig();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1702406ep<C06HL> interfaceC1702406epYQ;
        InterfaceC1725406iX interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(this.dataCenter);
        if (interfaceC1725406iXLIZLLL != null && (interfaceC1702406epYQ = interfaceC1725406iXLIZLLL.YQ()) != null) {
            interfaceC1702406epYQ.LIZLLL(new C06HL() { // from class: X.06HK
                @Override // X.C06HL
                public final WidgetInfo LIZ() {
                    return this.LIZ.getWidgetInfo(C06HI.class);
                }
            });
        }
        if (Intrinsics.areEqual(this.dataCenter.get("cmd_player_view_measure_ready", (String) Boolean.FALSE), Boolean.TRUE)) {
            Ig();
        }
        this.dataCenter.observe("cmd_player_view_measure_ready", this);
    }
}
