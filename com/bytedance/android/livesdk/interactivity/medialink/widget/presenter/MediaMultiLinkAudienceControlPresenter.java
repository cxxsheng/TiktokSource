package com.bytedance.android.livesdk.interactivity.medialink.widget.presenter;

import X.C17L5;
import X.C17L8;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.interactivity.medialink.logs.MediaMultiEnterRoomTracer;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MediaMultiLinkAudienceControlPresenter extends WidgetPresenter<C17L8> implements OnMessageListener, Observer<KVData> {
    public Room c;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    public final void LJJJJLI() {
        Long l;
        Map<String, Long> map = this.c.linkMap;
        if (map != null && map.containsKey("17") && (l = map.get("17")) != null) {
            long jLongValue = l.longValue();
            MediaMultiEnterRoomTracer.MultiLoadSource source = MediaMultiEnterRoomTracer.MultiLoadSource.RoomEnter;
            Intrinsics.checkNotNullParameter(source, "source");
            MediaMultiEnterRoomTracer.LIZIZ = System.currentTimeMillis();
            MediaMultiEnterRoomTracer.LIZ = source;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiLinkStart source=");
            sb.append(source);
            ALogger.w("MediaLinkEnterRoomTracer", StringBuilderCache.release(sb));
            ((C17L8) getViewInterface()).Pu(jLongValue, new C17L5() { // from class: X.17L7
            });
        }
    }

    public MediaMultiLinkAudienceControlPresenter(Room mRoom) {
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        this.c = mRoom;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C17L8 c17l8) {
        super.attachView((MediaMultiLinkAudienceControlPresenter) c17l8);
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_interact_update_room_done", this);
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
        LJJJJLI();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Room room;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 826318596 && key.equals("data_interact_update_room_done") && (room = (Room) kVData.getData()) != null) {
            this.c = room;
            LJJJJLI();
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (!(iMessage instanceof LinkerMessage)) {
            return;
        }
        LinkerMessage linkerMessage = (LinkerMessage) iMessage;
        if (linkerMessage.mScene == 17 && linkerMessage.mType == 6) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS568S0200000_43(this, iMessage, 29));
        }
    }
}
