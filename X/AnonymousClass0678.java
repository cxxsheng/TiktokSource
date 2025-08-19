package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0678, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0678 extends LiveWidget implements Observer<KVData> {
    public boolean a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("click_fans_red_packet_from_preview", this, true);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("click_fans_red_packet_from_preview_schema", this, true);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        ILiveActionHandler iLiveActionHandlerActionHandler;
        KVData kVData = (KVData) obj;
        if (!this.a) {
            String key2 = null;
            if (kVData != null) {
                key = kVData.getKey();
            } else {
                key = null;
            }
            if (!Intrinsics.areEqual(key, "click_fans_red_packet_from_preview")) {
                if (kVData != null) {
                    key2 = kVData.getKey();
                }
                if (!Intrinsics.areEqual(key2, "click_fans_red_packet_from_preview_schema")) {
                    return;
                }
            }
            DataCenter dataCenter = this.dataCenter;
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) dataCenter.get("click_fans_red_packet_from_preview", (String) bool);
            String str = (String) this.dataCenter.get("click_fans_red_packet_from_preview_schema", "");
            if (bool2.booleanValue()) {
                Intrinsics.checkNotNull(str);
                if (str.length() > 0) {
                    this.a = true;
                    DataCenter dataCenter2 = this.dataCenter;
                    if (dataCenter2 != null) {
                        dataCenter2.lambda$put$1("click_fans_red_packet_from_preview", bool);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FansRedPacket: handle schema: ");
                    sb.append(str);
                    ALogger.d("PreviewFansRedPacketLogger", StringBuilderCache.release(sb));
                    IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
                    if (iRoomService != null && (iLiveActionHandlerActionHandler = iRoomService.actionHandler()) != null) {
                        iLiveActionHandlerActionHandler.handle(getContext(), str);
                    }
                }
            }
        }
    }
}
