package com.bytedance.android.live.room.discovery;

import X.C1621630sBy;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1684206bt;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveSceneWidget extends RowRecyclableWidget implements Observer<KVData> {
    public HSImageView a;
    public TextView b;
    public Room c;
    public boolean d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d412f;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a167";
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.dataCenter.lambda$put$1("data_live_scene_shown", Boolean.FALSE);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (HSImageView) findViewById(R.id.v13);
        this.b = (TextView) findViewById(R.id.wwo);
    }

    public final void Ig(String str) {
        String ownerUserIdString;
        HashMap map = new HashMap();
        Room room = this.c;
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        map.put("anchor_id", ownerUserIdString);
        map.put("button_type", str);
        map.put("page_type", "live");
        C2359291HGy.LIZLLL().sendLog("livesdk_activity_entrance_page_show", map, new C274780Aj3(), Room.class);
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
        if (Intrinsics.areEqual(key, "data_keyboard_status") && kVData.getData() != null) {
            Object data = kVData.getData();
            Intrinsics.checkNotNull(data);
            boolean zBooleanValue = ((Boolean) data).booleanValue();
            int i = 8;
            if (!this.d) {
                View view = this.contentView;
                if (view != null) {
                    view.setVisibility(8);
                }
                notifyWidgetEnableState(false);
                return;
            }
            View view2 = this.contentView;
            if (view2 == null) {
                return;
            }
            if (zBooleanValue) {
                notifyWidgetEnableState(false);
            } else {
                notifyWidgetEnableState(true);
                i = 0;
            }
            view2.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        long roomId;
        InterfaceC918970Zue interfaceC918970Zue;
        this.c = (Room) this.dataCenter.get("data_room", (String) null);
        this.d = false;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        boolean zIsPortrait = DataCenterExtensionsKt.common(dataCenter).isPortrait();
        if (!zIsPortrait) {
            this.contentView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f087141));
        } else {
            this.contentView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f087140));
        }
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(8);
        }
        notifyWidgetEnableState(false);
        if (!zIsPortrait) {
            UIUtils.updateLayoutMargin(this.contentView, 0, -3, C1621630sBy.LIZJ(8.0f), -3);
        } else {
            UIUtils.updateLayoutMargin(this.contentView, 0, -3, 0, -3);
        }
        HSImageView hSImageView = this.a;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        InterfaceC1684206bt interfaceC1684206bt = (InterfaceC1684206bt) this.dataCenter.get("data_in_room_banner_manager", (String) null);
        if (interfaceC1684206bt != null) {
            Room room = this.c;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            Observable observableLIZ = interfaceC1684206bt.LIZ(0, roomId);
            if (observableLIZ != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLIZ.as(autoDispose())) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 102), 50));
            }
        }
        this.dataCenter.observe("data_keyboard_status", this);
    }

    public final void Jg(String str, String str2) {
        String ownerUserIdString;
        HashMap map = new HashMap();
        Room room = this.c;
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        map.put("anchor_id", ownerUserIdString);
        map.put("entrance_type", str2);
        C2359291HGy.LIZLLL().sendLog(str, map, new C274780Aj3(), Room.class);
    }
}
