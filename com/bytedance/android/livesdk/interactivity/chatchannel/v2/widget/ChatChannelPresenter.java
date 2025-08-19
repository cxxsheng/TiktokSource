package com.bytedance.android.livesdk.interactivity.chatchannel.v2.widget;

import X.AbstractC1443570nYm;
import X.AbstractC1578660r4f;
import X.C0ATI;
import X.C1579040r5H;
import X.C1579350r5m;
import X.C1579620r6D;
import X.C1579790r6U;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579090r5M;
import X.InterfaceC1579180r5V;
import Y.AComparatorS78S0000000_25;
import Y.AConsumerS119S0100000_32;
import android.os.Message;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdk.interactivity.chatchannel.v2.widget.ChatChannelPresenter;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelPresenter extends WidgetPresenter<InterfaceC1579090r5M> implements WeakHandler.IHandler {
    public final InterfaceC1579000r5D c;
    public final CompositeDisposable d;
    public final RoomContext e;
    public final DataCenter f;
    public final List<C1579350r5m> g;
    public boolean h;
    public final WeakHandler i;
    public final C1579040r5H j;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        ((ArrayList) this.g).clear();
        this.c.Sr0(this.j);
        QmiHandler.removeCallbacksAndMessages2(this.i, null);
    }

    public final C1579350r5m LJJJJLL(long j) {
        C1579350r5m next;
        Iterator<C1579350r5m> it = this.g.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZJ == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final void LJJJJZI(List<C1579350r5m> list) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS78S0000000_25(13));
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C1579350r5m) next).LJIIIZ) {
                if (next != null) {
                    arrayList.remove(next);
                    arrayList.add(0, next);
                }
            }
        }
        InterfaceC1579090r5M interfaceC1579090r5M = (InterfaceC1579090r5M) getViewInterface();
        if (interfaceC1579090r5M != null) {
            interfaceC1579090r5M.zr(arrayList);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1579090r5M interfaceC1579090r5M) {
        super.attachView((ChatChannelPresenter) interfaceC1579090r5M);
        List<InterfaceC1579180r5V> listI30 = this.c.I30();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listI30, 10));
        Iterator<T> it = listI30.iterator();
        while (it.hasNext()) {
            arrayList.add(LJJJJLI((InterfaceC1579180r5V) it.next()));
        }
        ((ArrayList) this.g).addAll(arrayList);
        LJJJJZI(this.g);
        this.i.sendEmptyMessage(10086);
        this.c.ic0(this.j);
        DisposableKt.bind(MiddlewareChatChannelUtilsKt.LIZ(this.c.x3(), new ALambdaS916S0100000_32(this, 582)), this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1579350r5m LJJJJLI(InterfaceC1579180r5V interfaceC1579180r5V) {
        long j;
        Object objLIZIZ = C1579790r6U.LIZIZ((AbstractC1443570nYm) this.c.x3().c);
        Disposable disposableSubscribe = interfaceC1579180r5V.LJIILL().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, interfaceC1579180r5V, 164), 286));
        if (disposableSubscribe != null) {
            DisposableKt.bind(disposableSubscribe, this.d);
        }
        DisposableKt.bind(interfaceC1579180r5V.getOwner().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, interfaceC1579180r5V, 165), 286)), this.d);
        DisposableKt.bind(interfaceC1579180r5V.getMemberCount().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, interfaceC1579180r5V, 166), 286)), this.d);
        DisposableKt.bind(interfaceC1579180r5V.LJ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, interfaceC1579180r5V, 167), 286)), this.d);
        DisposableKt.bind(interfaceC1579180r5V.getChannelName().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, interfaceC1579180r5V, 168), 286)), this.d);
        boolean zEquals = Long.valueOf(interfaceC1579180r5V.getChannelId()).equals(objLIZIZ);
        boolean zBooleanValue = ((Boolean) interfaceC1579180r5V.LJIILL().c).booleanValue();
        long channelId = interfaceC1579180r5V.getChannelId();
        List list = (List) interfaceC1579180r5V.LJ().c;
        User user = (User) interfaceC1579180r5V.getOwner().c;
        long jLongValue = ((Number) interfaceC1579180r5V.getMemberCount().c).longValue();
        String str = (String) interfaceC1579180r5V.getChannelName().c;
        C0ATI c0atiLJIIIIZZ = interfaceC1579180r5V.LJIIIIZZ();
        C1579620r6D c1579620r6DLIZJ = interfaceC1579180r5V.LJIL().a.LIZJ();
        if (c1579620r6DLIZJ != null) {
            j = c1579620r6DLIZJ.LJFF;
        } else {
            j = 0;
        }
        return new C1579350r5m(zBooleanValue, c0atiLJIIIIZZ, channelId, list, user, str, jLongValue, j, zEquals);
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object next;
        if (message == null) {
            return;
        }
        if (message.what == 10086 && this.h) {
            List<C1579350r5m> list = this.g;
            try {
                final ArrayList arrayList = new ArrayList(list);
                final ArrayList arrayList2 = (ArrayList) list;
                if (arrayList2.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS78S0000000_25(14));
                }
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C1579350r5m) next).LJIIIZ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1579350r5m c1579350r5m = (C1579350r5m) next;
                if (c1579350r5m != null) {
                    arrayList2.remove(c1579350r5m);
                    arrayList2.add(0, c1579350r5m);
                }
                DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(arrayList, arrayList2) { // from class: X.0r5k
                    public final List<C1579350r5m> a;
                    public final List<C1579350r5m> b;

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getNewListSize() {
                        return this.b.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getOldListSize() {
                        return this.a.size();
                    }

                    {
                        Intrinsics.checkNotNullParameter(arrayList, "oldDatas");
                        Intrinsics.checkNotNullParameter(arrayList2, "newDatas");
                        this.a = arrayList;
                        this.b = arrayList2;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areItemsTheSame(int i, int i2) {
                        if (this.a.get(i).LIZJ == this.b.get(i2).LIZJ) {
                            return true;
                        }
                        return false;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areContentsTheSame(int i, int i2) {
                        boolean z;
                        boolean z2;
                        C1579350r5m c1579350r5m2 = this.a.get(i);
                        C1579350r5m c1579350r5m3 = this.b.get(i2);
                        if (c1579350r5m2.LJIIJ == c1579350r5m3.LJIIJ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (c1579350r5m2.LJIIIZ == c1579350r5m3.LJIIIZ) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z && z2) {
                            return true;
                        }
                        return false;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                InterfaceC1579090r5M interfaceC1579090r5M = (InterfaceC1579090r5M) getViewInterface();
                if (interfaceC1579090r5M != null) {
                    interfaceC1579090r5M.U61(diffResultCalculateDiff);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.v2.w.ChatChannelPresenter", "sortTrayListWithDiff", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC1579090r5M interfaceC1579090r5M2 = (InterfaceC1579090r5M) getViewInterface();
                if (interfaceC1579090r5M2 != null) {
                    interfaceC1579090r5M2.zr(list);
                }
            }
            this.h = false;
        }
        this.i.sendEmptyMessageDelayed(10086, 1000L);
    }

    public final void LJJJJZ(int i, long j) {
        InterfaceC1579090r5M interfaceC1579090r5M;
        Iterator it = ((ArrayList) this.g).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((C1579350r5m) it.next()).LIZJ == j) {
                if (i2 >= 0 && (interfaceC1579090r5M = (InterfaceC1579090r5M) getViewInterface()) != null) {
                    interfaceC1579090r5M.Bm(i2, i);
                    return;
                }
                return;
            }
            i2++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0r5H] */
    public ChatChannelPresenter(InterfaceC1579000r5D chatChannelManager, CompositeDisposable compositeDisposable, RoomContext roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(chatChannelManager, "chatChannelManager");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        this.c = chatChannelManager;
        this.d = compositeDisposable;
        this.e = roomContext;
        this.f = dataCenter;
        this.g = new ArrayList();
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ChatChannelPresenter_<init>_handler");
        this.i = weakHandler;
        this.j = new AbstractC1578660r4f() { // from class: X.0r5H
            @Override // X.AbstractC1578660r4f
            public final void LIZIZ(long j) {
                Iterator it = ((ArrayList) this.a.g).iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (((C1579350r5m) it.next()).LIZJ == j) {
                        if (i >= 0) {
                            ((ArrayList) this.a.g).remove(i);
                            InterfaceC1579090r5M interfaceC1579090r5M = (InterfaceC1579090r5M) this.a.getViewInterface();
                            if (interfaceC1579090r5M != null) {
                                interfaceC1579090r5M.d21(i);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    i++;
                }
            }

            @Override // X.AbstractC1578660r4f
            public final void LIZJ(InterfaceC1579180r5V newChatChannel) {
                Intrinsics.checkNotNullParameter(newChatChannel, "newChatChannel");
                C1579350r5m c1579350r5mLJJJJLI = this.a.LJJJJLI(newChatChannel);
                Iterator it = ((ArrayList) this.a.g).iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (((C1579350r5m) it.next()).LIZJ == newChatChannel.getChannelId()) {
                        if (i >= 0) {
                            c1579350r5mLJJJJLI.LJIIIZ = ((C1579350r5m) ((ArrayList) this.a.g).get(i)).LJIIIZ;
                            ((ArrayList) this.a.g).set(i, c1579350r5mLJJJJLI);
                            InterfaceC1579090r5M interfaceC1579090r5M = (InterfaceC1579090r5M) this.a.getViewInterface();
                            if (interfaceC1579090r5M != null) {
                                interfaceC1579090r5M.Bm(i, 7);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    i++;
                }
            }

            @Override // X.AbstractC1578660r4f
            public final void LIZ(InterfaceC1579180r5V chatChannel, boolean z) {
                Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
                Iterator<C1579350r5m> it = this.a.g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C1579350r5m next = it.next();
                    if (next.LIZJ == chatChannel.getChannelId()) {
                        if (next != null) {
                            return;
                        }
                    }
                }
                ((ArrayList) this.a.g).add(this.a.LJJJJLI(chatChannel));
                ChatChannelPresenter chatChannelPresenter = this.a;
                chatChannelPresenter.LJJJJZI(chatChannelPresenter.g);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1578660r4f, X.InterfaceC1578860r4z
            public final void Vf(InterfaceC1579180r5V channel, int i) {
                Object next;
                long j;
                InterfaceC1579090r5M interfaceC1579090r5M;
                ChatChannelPresenter chatChannelPresenter;
                DataCenter dataCenter2;
                InterfaceC1579000r5D interfaceC1579000r5DLIZIZ;
                InterfaceC1579180r5V interfaceC1579180r5VPB;
                String string;
                PublishSubject<C1579320r5j> publishSubjectCg0;
                Intrinsics.checkNotNullParameter(channel, "channel");
                Iterator it = ((ArrayList) this.a.g).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C1579350r5m) next).LIZJ == channel.getChannelId()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1579350r5m c1579350r5m = (C1579350r5m) next;
                if (c1579350r5m == null) {
                    return;
                }
                boolean z = c1579350r5m.LJIIJ;
                c1579350r5m.LJII = i;
                C1579620r6D c1579620r6DLIZJ = channel.LJIL().a.LIZJ();
                long j2 = 0;
                if (c1579620r6DLIZJ != null) {
                    j = c1579620r6DLIZJ.LJFF;
                } else {
                    j = 0;
                }
                c1579350r5m.LJIIIIZZ = j;
                if (c1579350r5m.LJII > 0) {
                    long channelId = channel.getChannelId();
                    long jLJIIL = channel.LJIIL();
                    boolean zBooleanValue = ((Boolean) channel.LIZ().c).booleanValue();
                    C266750AQs c266750AQsLJIILIIL = channel.LJIILIIL();
                    if (c266750AQsLJIILIIL != null) {
                        j2 = c266750AQsLJIILIIL.LIZ;
                    }
                    C1579320r5j c1579320r5j = new C1579320r5j(channelId, jLJIIL, j2, channel.LIZLLL(), zBooleanValue);
                    InterfaceC1579360r5n interfaceC1579360r5nLJIIIIZZ = ChatChannelUtils.LJIIIIZZ(this.a.e);
                    if (interfaceC1579360r5nLJIIIIZZ != null && (publishSubjectCg0 = interfaceC1579360r5nLJIIIIZZ.Cg0()) != null) {
                        publishSubjectCg0.onNext(c1579320r5j);
                    }
                    c1579350r5m.LJIIJ = !c1579350r5m.LJIIIZ;
                } else {
                    c1579350r5m.LJIIJ = false;
                }
                boolean z2 = c1579350r5m.LJIIJ;
                if (z2 && z != z2 && (dataCenter2 = (chatChannelPresenter = this.a).f) != null && ChatChannelUtils.LJIIL(chatChannelPresenter.e, dataCenter2) && (interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(chatChannelPresenter.e)) != null && (interfaceC1579180r5VPB = interfaceC1579000r5DLIZIZ.PB(c1579350r5m.LIZJ)) != null) {
                    String strValueOf = String.valueOf(interfaceC1579180r5VPB.LJIIL());
                    C266750AQs c266750AQsLJIILIIL2 = interfaceC1579180r5VPB.LJIILIIL();
                    String str = "0";
                    if (c266750AQsLJIILIIL2 == null || (string = Long.valueOf(c266750AQsLJIILIIL2.LIZ).toString()) == null) {
                        string = "0";
                    }
                    if (((Boolean) interfaceC1579180r5VPB.LIZ().c).booleanValue()) {
                        str = ProfileManager.VERSION;
                    }
                    C1578900r53.LIZIZ(c1579350r5m.LJFF, "top_tab", strValueOf, str, string, String.valueOf(interfaceC1579180r5VPB.getChannelId()), String.valueOf(interfaceC1579180r5VPB.LIZLLL()));
                }
                if (c1579350r5m.LJIIIZ) {
                    return;
                }
                ChatChannelPresenter chatChannelPresenter2 = this.a;
                chatChannelPresenter2.h = true;
                int iIndexOf = ((ArrayList) chatChannelPresenter2.g).indexOf(c1579350r5m);
                if (iIndexOf > 0 && (interfaceC1579090r5M = (InterfaceC1579090r5M) this.a.getViewInterface()) != null) {
                    interfaceC1579090r5M.Bm(iIndexOf, 6);
                }
            }
        };
    }
}
