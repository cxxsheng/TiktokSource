package com.bytedance.android.livesdk.interactivity.base.im;

import X.AbstractC1611600rvn;
import X.C1408970mey;
import X.C1578870r50;
import X.C1579200r5X;
import X.C1579210r5Y;
import X.C1579230r5a;
import X.C1579240r5b;
import X.C1579270r5e;
import X.C1580640r7r;
import X.C1580670r7u;
import X.C1603000rhv;
import X.C1621530sBo;
import X.C1DHJ;
import X.C2258511DLi;
import X.C924920a4F;
import X.InterfaceC1580420r7V;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel;
import com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.test.ILiveTestService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSDecoder;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSMessage;
import com.ss.ugc.live.sdk.message.wrsc.data.Common;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.ss.ugc.live.sdk.message.wrsc.data.WebcastRoomDataSyncKeyValue;
import com.ss.ugc.live.sdk.message.wrsc.data.WebcastRoomDataSyncMessage;
import com.ss.ugc.live.sdk.message.wrsc.utils.WrdsUtils;
import com.ss.ugc.live.sdk.msg.data.HeartbeatPacket;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelIMManager implements InterfaceC1580420r7V, OnMessageDuplicateListener {
    public final long a;
    public final C1579210r5Y b;
    public final Set<Long> c;
    public final C1580670r7u d;
    public final C1579240r5b e;
    public final C1579200r5X f;
    public final C1DHJ g;
    public final Set<C1579270r5e> h;
    public final Set<C1579230r5a> i;

    public final void LJ() {
        C1579210r5Y c1579210r5Y = this.b;
        long j = this.a;
        c1579210r5Y.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop fetch message, roomId is ");
        sb.append(j);
        c1579210r5Y.LIZ(StringBuilderCache.release(sb));
        this.g.stopMessage(true);
    }

    @Override // X.InterfaceC1580420r7V
    public final void removeMessageListener(OnMessageListener listener) {
        C1579270r5e next;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DHJ c1dhj = this.g;
        Iterator<C1579270r5e> it = this.h.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.b, listener)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1579270r5e c1579270r5e = next;
        if (c1579270r5e != null) {
            listener = c1579270r5e;
        }
        c1dhj.removeMessageListener(listener);
    }

    public final <T extends C1580640r7r> T LIZJ(long j, Function0<? extends T> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        T tInvoke = factory.invoke();
        tInvoke.Yk1(this.d.LIZIZ(j));
        return tInvoke;
    }

    public final Disposable LIZLLL(final int i, final OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g.addMessageListener(i, listener);
        Disposable disposableLIZ = Disposables.LIZ(new Action() { // from class: X.0r5f
            @Override // io.reactivex.functions.Action
            public final void run() {
                this.a.g.removeMessageListener(i, listener);
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }

    public final void LIZ(long j, ChatChannel listener) {
        C1579230r5a next;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<C1579230r5a> it = this.i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1579230r5a c1579230r5a = next;
                if (c1579230r5a.a == j && Intrinsics.areEqual(c1579230r5a.b, listener)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1579230r5a c1579230r5a2 = next;
        if (c1579230r5a2 == null) {
            c1579230r5a2 = new C1579230r5a(j, listener);
            this.i.add(c1579230r5a2);
        }
        this.g.addFirstRequestMessageListener(c1579230r5a2);
    }

    public final void LIZIZ(long j, int i, OnMessageListener listener) {
        C1579270r5e next;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<C1579270r5e> it = this.h.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1579270r5e c1579270r5e = next;
                if (c1579270r5e.a == j && Intrinsics.areEqual(c1579270r5e.b, listener)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1579270r5e c1579270r5e2 = next;
        if (c1579270r5e2 == null) {
            c1579270r5e2 = new C1579270r5e(j, listener);
            this.h.add(c1579270r5e2);
        }
        this.g.addMessageListener(i, c1579270r5e2);
    }

    public RoomChannelIMManager(Context context, long j, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = j;
        final C1579210r5Y c1579210r5Y = new C1579210r5Y();
        this.b = c1579210r5Y;
        this.c = new LinkedHashSet();
        final C1580670r7u c1580670r7u = new C1580670r7u(j);
        this.d = c1580670r7u;
        C1579240r5b c1579240r5b = new C1579240r5b(this);
        this.e = c1579240r5b;
        C1579200r5X c1579200r5X = new C1579200r5X(new ALambdaS916S0100000_32(this, 537), new ALambdaS916S0100000_32(this, 538));
        this.f = c1579200r5X;
        List outerInterceptors = CollectionsKt__CollectionsKt.mutableListOf(c1579240r5b, c1579200r5X);
        Intrinsics.checkNotNullParameter(outerInterceptors, "outerInterceptors");
        IInterceptor listener = ((ILiveTestService) ServiceManager.LJIIJ(ILiveSdkProjectModeService.class)).getMsgInterceptor();
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(outerInterceptors);
        arrayList.add(new C1603000rhv("room_channel_message"));
        if (listener != null) {
            arrayList.add(listener);
        }
        ArrayList arrayList2 = new ArrayList();
        if (listener instanceof OnInterceptListener) {
            arrayList2.add(listener);
        }
        Intrinsics.checkNotNull(currentUserIdStr);
        C2258511DLi c2258511DLi = new C2258511DLi(context, j, currentUserIdStr, z, arrayList, arrayList2, c1579210r5Y);
        if (listener instanceof OnRoomDataSyncListener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (!c1580670r7u.LIZJ.contains(listener)) {
                c1580670r7u.LIZJ.add(listener);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(C1578870r50.LIZ);
        Map<String, Class> channelWRDSDataMap = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getChannelWRDSDataMap();
        if (channelWRDSDataMap != null) {
            linkedHashMap.putAll(channelWRDSDataMap);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            C924920a4F.LIZ((String) entry.getKey(), (Class) entry.getValue());
        }
        ArrayList arrayList3 = new ArrayList();
        final int intType = MessageType.ROOM_DATA_SYNC_MESSAGE.getIntType();
        final C1621530sBo c1621530sBo = new C1621530sBo();
        arrayList3.add(new AbstractC1611600rvn<WRDSMessage>(intType, c1621530sBo, c1580670r7u, c1579210r5Y) { // from class: X.0rvm
            public final int a;
            public final IWRDSDecoder b;
            public final InterfaceC1580680r7v c;
            public final ILogger d;
            public final String e;

            @Override // X.C1DHV
            public final boolean needPluginMessageEnqueue() {
                return false;
            }

            @Override // X.C1DHV
            public final String pluginMessageMethod() {
                return "WebcastRoomDataSyncMessage";
            }

            @Override // X.C1DHV
            public final void processHeartbeatPacket(HeartbeatPacket.Builder packetBuilder) {
                Intrinsics.checkNotNullParameter(packetBuilder, "packetBuilder");
            }

            @Override // X.C1DHV
            public final int pluginMessageIntType() {
                return this.a;
            }

            @Override // X.AbstractC1611600rvn
            public final void onPluginMessage(IMessage iMessage) {
                WRDSMessage message = (WRDSMessage) iMessage;
                Intrinsics.checkNotNullParameter(message, "message");
                ILogger iLogger = this.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("wrds message update and notify, key with value: ");
                sb.append(WrdsUtils.retrieveWrdsKeyInfo(message));
                sb.append(", channelId[");
                sb.append(message.getChannelId());
                sb.append("], messageId[");
                sb.append(message.getMessageId());
                sb.append(']');
                C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
                this.c.LIZ(message, this.d);
            }

            @Override // X.C1DGR
            public final IMessage decode(SdkMessage sdkMessage) {
                Intrinsics.checkNotNullParameter(sdkMessage, "sdkMessage");
                Long l = null;
                if (!TextUtils.equals(this.e, sdkMessage.method)) {
                    return null;
                }
                WebcastRoomDataSyncMessage webcastRoomDataSyncMessageDecode = WebcastRoomDataSyncMessage.ADAPTER.decode(sdkMessage.payload);
                ILogger iLogger = this.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("wrds message received, key with value: ");
                sb.append(WrdsUtils.retrieveWrdsKeyInfo(webcastRoomDataSyncMessageDecode));
                sb.append(", channelId[");
                Common common = webcastRoomDataSyncMessageDecode.common;
                if (common != null) {
                    l = common.channel_id;
                }
                sb.append(l);
                sb.append("], messageId[");
                sb.append(webcastRoomDataSyncMessageDecode.common.msg_id);
                sb.append(']');
                C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                WebcastRoomDataSyncKeyValue.Builder builder = new WebcastRoomDataSyncKeyValue.Builder();
                builder.payload(webcastRoomDataSyncMessageDecode.payload);
                builder.bizLogID(webcastRoomDataSyncMessageDecode.bizLogID);
                builder.version(webcastRoomDataSyncMessageDecode.version);
                builder.msgID(sdkMessage.msg_id);
                WebcastRoomDataSyncKeyValue webcastRoomDataSyncKeyValueBuild = builder.build();
                String str = webcastRoomDataSyncMessageDecode.syncKey;
                if (str != null && str.length() != 0 && webcastRoomDataSyncKeyValueBuild != null) {
                    Object objDecode = this.b.decode(str, webcastRoomDataSyncKeyValueBuild);
                    Long roomID = webcastRoomDataSyncMessageDecode.roomID;
                    Intrinsics.checkNotNullExpressionValue(roomID, "roomID");
                    linkedHashMap2.put(str, new RoomDataSync(roomID.longValue(), str, webcastRoomDataSyncKeyValueBuild, objDecode));
                }
                int i = this.a;
                Intrinsics.checkNotNull(webcastRoomDataSyncMessageDecode);
                return new WRDSMessage(i, sdkMessage, webcastRoomDataSyncMessageDecode, linkedHashMap2);
            }

            {
                Intrinsics.checkNotNullParameter(c1621530sBo, "wrdsDecoder");
                Intrinsics.checkNotNullParameter(c1580670r7u, "wrdsConsumer");
                Intrinsics.checkNotNullParameter(c1579210r5Y, "logger");
                this.a = intType;
                this.b = c1621530sBo;
                this.c = c1580670r7u;
                this.d = c1579210r5Y;
                this.e = "WebcastRoomDataSyncMessage";
            }
        });
        this.g = C1408970mey.LIZIZ(c2258511DLi, arrayList3);
        this.h = new LinkedHashSet();
        this.i = new LinkedHashSet();
        C1579210r5Y c1579210r5Y2 = this.b;
        long j2 = this.a;
        c1579210r5Y2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create, roomId is ");
        sb.append(j2);
        c1579210r5Y2.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener
    public final void onMessageDuplicated(long j, int i, int i2, long j2) {
        C1579210r5Y c1579210r5Y = this.b;
        c1579210r5Y.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message duplicated, messageId is ");
        sb.append(j);
        c1579210r5Y.LIZ(StringBuilderCache.release(sb));
    }
}
