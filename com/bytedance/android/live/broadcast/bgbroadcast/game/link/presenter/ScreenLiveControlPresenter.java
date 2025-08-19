package com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter;

import X.C2359291HGy;
import X.InterfaceC1610640ruF;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ScreenLiveControlPresenter extends WidgetPresenter<InterfaceC1610640ruF> implements OnMessageListener, Observer<KVData> {
    public Room c;
    public final IMessage d;
    public final Lazy e;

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
        if (map != null && map.containsKey("14") && (l = map.get("14")) != null) {
            long jLongValue = l.longValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadScreenLiveWidget, channelId=");
            sb.append(jLongValue);
            ALogger.i("ttlive_anchor_link", StringBuilderCache.release(sb));
            InterfaceC1610640ruF interfaceC1610640ruF = (InterfaceC1610640ruF) getViewInterface();
            if (interfaceC1610640ruF != null) {
                interfaceC1610640ruF.iq(jLongValue);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1610640ruF interfaceC1610640ruF) {
        super.attachView((ScreenLiveControlPresenter) interfaceC1610640ruF);
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_interact_update_room_done", this);
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
        LJJJJLI();
        IMessage iMessage = this.d;
        if (iMessage != null) {
            onMessage(iMessage);
        }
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
        Integer numValueOf;
        List<AnchorLinkUser> list;
        if (!(iMessage instanceof LinkerMessage)) {
            return;
        }
        LinkerMessage linkerMessage = (LinkerMessage) iMessage;
        if (linkerMessage.mScene == 14 && linkerMessage.mType == 6 && !((Boolean) this.e.getValue()).booleanValue()) {
            InterfaceC1610640ruF interfaceC1610640ruF = (InterfaceC1610640ruF) getViewInterface();
            if (interfaceC1610640ruF != null) {
                interfaceC1610640ruF.iq(linkerMessage.mLinkerId);
            }
            LinkerEnterContent linkerEnterContent = linkerMessage.mEnter;
            if (linkerEnterContent != null && (list = linkerEnterContent.mLinkUsers) != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            HashMap map = new HashMap();
            map.put("connection_type", "anchor");
            map.put("anchor_connect_status", String.valueOf(numValueOf));
            C2359291HGy.LIZLLL().sendLog("livesdk_connection_transform", map, Room.class);
        }
    }

    public ScreenLiveControlPresenter(Room mRoom, IMessage iMessage) {
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        this.c = mRoom;
        this.d = iMessage;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 8));
    }
}
