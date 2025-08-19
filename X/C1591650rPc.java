package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatDescNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.LimitedSizeHashMap;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;

/* renamed from: X.0rPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591650rPc implements OnFirstRequestMessageListener, OnMessageListener, Observer<KVData> {
    public final DataCenter a;
    public final IRoom b;
    public final List<String> c;
    public final IMessageManager d;
    public final OnFirstRequestMessageListener e;
    public final OnMessageListener f;
    public final Function0<Unit> g;
    public final LimitedSizeHashMap h;
    public final List<IMessage> i;
    public C1591690rPg j;
    public final List<IMessage> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3473m;
    public final int n;
    public final C1591670rPe o;
    public Disposable p;
    public final Lazy q;

    public final void LIZJ() throws JSONException {
        boolean z;
        IBaseLiveMessage iBaseLiveMessage;
        List<IMessage> list;
        C1591690rPg c1591690rPg;
        List<IMessage> list2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try process first fetch, historyFirstFetchDone: ");
        sb.append(this.l);
        sb.append(", realtimeFirstFetchDone: ");
        sb.append(this.f3473m);
        C1592040rQF.LIZJ(StringBuilderCache.release(sb));
        if (this.l) {
            if (this.f3473m) {
                ArrayList arrayList = new ArrayList();
                C1591690rPg c1591690rPg2 = this.j;
                boolean z2 = false;
                if (c1591690rPg2 != null) {
                    z = c1591690rPg2.LIZIZ;
                } else {
                    z = false;
                }
                if (((Boolean) this.q.getValue()).booleanValue()) {
                    C1591690rPg c1591690rPg3 = this.j;
                    if (c1591690rPg3 != null && (list = c1591690rPg3.LIZ) != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Long.valueOf(((IMessage) it.next()).getMessageId()));
                        }
                        List<IMessage> list3 = this.i;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        Iterator it2 = ((ArrayList) list3).iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(Long.valueOf(((IMessage) it2.next()).getMessageId()));
                        }
                        if (CollectionsKt___CollectionsKt.intersect(arrayList2, CollectionsKt___CollectionsKt.toSet(arrayList3)) != null && (!r9.isEmpty()) && (c1591690rPg = this.j) != null && (list2 = c1591690rPg.LIZ) != null) {
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj : list2) {
                                if (!r9.contains(Long.valueOf(((IMessage) obj).getMessageId()))) {
                                    arrayList4.add(obj);
                                }
                            }
                            this.j = new C1591690rPg(arrayList4, z);
                        }
                    }
                    List<IMessage> list4 = this.i;
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it3 = ((ArrayList) list4).iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        if (next instanceof ICommonChatMessage) {
                            arrayList5.add(next);
                        }
                    }
                    Iterator it4 = arrayList5.iterator();
                    while (it4.hasNext()) {
                        ((IPublicScreenMessage) it4.next()).getOrInitPublicAreaCommon().setFirstAggregateHistoryMessage(true);
                    }
                }
                C1591690rPg c1591690rPg4 = this.j;
                if (c1591690rPg4 != null) {
                    if (C1591610rPY.LIZJ() && !z) {
                        if (c1591690rPg4.LIZ.size() > this.n) {
                            z2 = true;
                        }
                        z = z2;
                    }
                    for (IMessage iMessage : c1591690rPg4.LIZ) {
                        iMessage.setIsFromFirstRequest(true);
                        if ((iMessage instanceof IBaseLiveMessage) && (iBaseLiveMessage = (IBaseLiveMessage) iMessage) != null) {
                            iBaseLiveMessage.setIsFirstHistoryMessage(true);
                        }
                        if (!this.h.containsKey(Long.valueOf(iMessage.getMessageId()))) {
                            arrayList.add(iMessage);
                            this.h.put(Long.valueOf(iMessage.getMessageId()), null);
                        }
                    }
                }
                Iterator it5 = ((ArrayList) this.i).iterator();
                while (it5.hasNext()) {
                    IMessage iMessage2 = (IMessage) it5.next();
                    if (!this.h.containsKey(Long.valueOf(iMessage2.getMessageId()))) {
                        arrayList.add(iMessage2);
                        this.h.put(Long.valueOf(iMessage2.getMessageId()), null);
                    }
                }
                this.e.onFirstMessage(arrayList, z);
                Iterator it6 = ((ArrayList) this.k).iterator();
                while (it6.hasNext()) {
                    this.f.onMessage((IMessage) it6.next());
                }
                this.g.invoke();
                for (String str : this.c) {
                    IMessageManager iMessageManager = this.d;
                    if (iMessageManager != null) {
                        iMessageManager.removeMessageListener(str, this);
                    }
                }
                C1592040rQF.LIZJ("trigger actual first message listener, dispatch temp realtime messages, then all ready with remove temp realtime listener");
                this.o.LIZ();
                return;
            }
            C1591370rPA.LIZ(PSRoomStatDescNode.PublicScreenReceiveFirstMessageType, "history");
            return;
        }
        if (this.f3473m) {
            C1591370rPA.LIZ(PSRoomStatDescNode.PublicScreenReceiveFirstMessageType, "realtime");
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && !iMessage.isFromFirstRequest()) {
            LIZ(iMessage);
        }
    }

    public final void LIZ(IMessage iMessage) {
        if (iMessage == null) {
            return;
        }
        if (this.l && this.f3473m) {
            this.f.onMessage(iMessage);
        } else {
            C1592040rQF.LIZJ("check and process realtime message, temp store");
            ((ArrayList) this.k).add(iMessage);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 743257336 && key.equals("data_first_history_message")) {
                Object data = kVData.getData();
                if (!(data instanceof C1591740rPl)) {
                    data = null;
                }
                C1591740rPl c1591740rPl = (C1591740rPl) data;
                if (c1591740rPl != null) {
                    LIZIZ(c1591740rPl.LIZ, c1591740rPl.LIZIZ);
                }
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener
    public final void onFirstMessage(List<IMessage> list, boolean z) throws JSONException {
        C1592040rQF.LIZJ("on realtime first message");
        ((ArrayList) this.i).clear();
        if (list != null) {
            ((ArrayList) this.i).addAll(list);
        }
        this.f3473m = true;
        C1591350rP8.LIZ.getClass();
        C1591360rP9 c1591360rP9 = C1591350rP8.LIZIZ;
        if (c1591360rP9 != null) {
            C1591370rPA.LIZLLL(PSRoomStatValueNode.ReceiveRealtimeMsgCostTime, System.currentTimeMillis() - c1591360rP9.LIZJ);
            PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), "ReceiveRealtimeMessage");
        }
        LIZJ();
    }

    public final void LIZIZ(C1591690rPg c1591690rPg, String str) throws JSONException {
        boolean z;
        String strTake;
        List<IMessage> list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on fetch first history messages done, has history message: ");
        boolean z2 = false;
        if (c1591690rPg != null && (list = c1591690rPg.LIZ) != null && (!list.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1592040rQF.LIZJ(StringBuilderCache.release(sb));
        C1591670rPe c1591670rPe = this.o;
        if (c1591690rPg != null) {
            z2 = true;
        }
        c1591670rPe.LIZIZ = z2;
        if (str != null) {
            strTake = StringsKt___StringsKt.take(str, 10);
        } else {
            strTake = null;
        }
        c1591670rPe.LIZJ = strTake;
        this.j = c1591690rPg;
        this.l = true;
        LIZJ();
    }

    public C1591650rPc(DataCenter dataCenter, IRoom iRoom, List msgTypes, IMessageManager iMessageManager, OnFirstRequestMessageListener actualOnFirstMessageList, C1591700rPh actualOnOtherRealtimeMessageList, Function0 onReady) {
        long id;
        Intrinsics.checkNotNullParameter(msgTypes, "msgTypes");
        Intrinsics.checkNotNullParameter(actualOnFirstMessageList, "actualOnFirstMessageList");
        Intrinsics.checkNotNullParameter(actualOnOtherRealtimeMessageList, "actualOnOtherRealtimeMessageList");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        this.a = dataCenter;
        this.b = iRoom;
        this.c = msgTypes;
        this.d = iMessageManager;
        this.e = actualOnFirstMessageList;
        this.f = actualOnOtherRealtimeMessageList;
        this.g = onReady;
        this.h = new LimitedSizeHashMap(128);
        this.i = new ArrayList();
        this.k = new ArrayList();
        this.n = C1591610rPY.LIZLLL();
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        this.o = new C1591670rPe(id);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 306));
        C1592040rQF.LIZJ("public screen first message processor init");
        if (iMessageManager != null) {
            iMessageManager.addFirstRequestMessageListener(this);
        }
        Iterator it = msgTypes.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            IMessageManager iMessageManager2 = this.d;
            if (iMessageManager2 != null) {
                iMessageManager2.addMessageListener(str, this);
            }
        }
    }
}
