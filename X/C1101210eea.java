package X;

import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.ReceiveMsgMetrics;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.TraceStruct;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReceiveMsgExtra;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxySendMetrics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101210eea implements IMessageObserver {
    public final /* synthetic */ IMProxyMessageObserver a;

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String str, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadFrom(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadMsgByIndexV2(List<Message> list) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRegisterStickObserver(List<Message> list) {
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
    }

    public C1101210eea(IMProxyMessageObserver iMProxyMessageObserver) {
        this.a = iMProxyMessageObserver;
    }

    public final boolean equals(Object obj) {
        if (obj != null) {
            return obj.equals(this.a);
        }
        return false;
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
        if (message == null) {
            return;
        }
        this.a.onDelMessage(new C20441514ry(message));
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
        if (message == null) {
            return;
        }
        this.a.onRecallMessage(new C20441514ry(message));
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(int i, Message message) {
        if (message == null) {
            return;
        }
        this.a.onAddMessage(i, new C20441514ry(message));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver] */
    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
        ?? EmptyList;
        ?? r4 = this.a;
        if (list != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(new C20441514ry((Message) it.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        r4.onLoadNewer(EmptyList, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver] */
    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        ?? EmptyList;
        ?? r4 = this.a;
        if (list != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(new C20441514ry((Message) it.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        r4.onLoadOlder(EmptyList, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver] */
    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
        ?? EmptyList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null && (!list.isEmpty())) {
            for (Message message : list) {
                if (message.getOldExt() != null) {
                    String strValueOf = String.valueOf(message.getMsgId());
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Map<String, String> oldExt = message.getOldExt();
                    Intrinsics.checkNotNullExpressionValue(oldExt, "getOldExt(...)");
                    linkedHashMap2.putAll(oldExt);
                    linkedHashMap.put(strValueOf, linkedHashMap2);
                }
            }
        }
        ?? r4 = this.a;
        if (list != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(new C20441514ry((Message) it.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        r4.onUpdateMessage(EmptyList, linkedHashMap, i);
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        boolean z;
        long j;
        if (message == null) {
            return;
        }
        IMProxyMessageObserver iMProxyMessageObserver = this.a;
        C20441514ry c20441514ry = new C20441514ry(message);
        if (sendMsgMetrics != null) {
            z = sendMsgMetrics.is_ws;
            j = sendMsgMetrics.sdk_cost_time;
        } else {
            z = false;
            j = -1;
        }
        iMProxyMessageObserver.onSendMessage(i, c20441514ry, new IMProxySendMetrics(z, j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver] */
    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, final ReceiveMsgExtra receiveMsgExtra) {
        ?? EmptyList;
        ?? r4 = this.a;
        if (list != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(new C20441514ry((Message) it.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        r4.onGetMessage(EmptyList, i, new IMProxyReceiveMsgExtra(receiveMsgExtra) { // from class: X.0eeb
            public final ReceiveMsgExtra LIZ;

            {
                this.LIZ = receiveMsgExtra;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReceiveMsgExtra
            public final long getMetrics(int i2) {
                ReceiveMsgMetrics receiveMsgMetrics;
                TraceStruct traceStruct;
                Map<Integer, Long> map;
                Long l;
                ReceiveMsgExtra receiveMsgExtra2 = this.LIZ;
                if (receiveMsgExtra2 != null && (receiveMsgMetrics = receiveMsgExtra2.metrics) != null && (traceStruct = receiveMsgMetrics.traceStruct) != null && (map = traceStruct.innerStorage) != null && (l = map.get(Integer.valueOf(i2))) != null) {
                    return l.longValue();
                }
                return 0L;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver] */
    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String str) {
        ?? EmptyList;
        ?? r4 = this.a;
        if (list != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(new C20441514ry((Message) it.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        r4.onQueryMessage(EmptyList, i, str);
    }
}
