package com.bytedance.android.livesdk.interactivity.api.chatchannel;

import X.AbstractC1443570nYm;
import X.AbstractC1578660r4f;
import X.C1578850r4y;
import X.C1578920r55;
import X.C1579190r5W;
import X.C1579790r6U;
import X.C1580730r80;
import X.C1580750r82;
import X.InterfaceC1162204Zt;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1579360r5n;
import X.InterfaceC1580760r83;
import X.InterfaceC1580770r84;
import Y.AActionS415S0200000_32;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelLinkStateController extends ViewModel implements InterfaceC1580760r83, InterfaceC1580770r84, Observer<KVData> {
    public final RoomContext a;
    public final DataCenter b;
    public final List<C1580730r80> c;
    public final Set<InterfaceC1580770r84> d;
    public final Map<Long, CompositeDisposable> e;
    public final CompositeDisposable f;
    public long g;
    public final ChatChannelLinkStateController$chatChannelListener$1 h;
    public final C1580750r82 i;

    @Override // X.InterfaceC1580760r83
    public final boolean isBackground() {
        return this.i.a;
    }

    @Override // X.InterfaceC1580760r83
    public final boolean yW0() {
        for (C1580730r80 c1580730r80 : this.c) {
            if (c1580730r80.LIZLLL != ChannelLinkState.Idle) {
                if (c1580730r80 != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1580760r83
    public final boolean YP0() {
        boolean z;
        Long l;
        boolean zLJIIJJI = ChatChannelUtils.LJIIJJI(this.a);
        if (ChatChannelUtils.LIZ(this.a) == ContainerType.MultiTab) {
            z = true;
        } else {
            z = false;
        }
        if (zLJIIJJI) {
            if (!z || ((l = (Long) this.b.get("multi_selected_tab_id", (String) 0L)) != null && l.longValue() == 10)) {
                return true;
            }
            return false;
        }
        if (this.g > 0) {
            return true;
        }
        return false;
    }

    public final void Yk1() {
        List<C1580730r80> list = this.c;
        ArrayList arrayList = new ArrayList();
        for (C1580730r80 c1580730r80 : list) {
            if (c1580730r80.LIZLLL != ChannelLinkState.Idle) {
                arrayList.add(c1580730r80);
            }
        }
        if (arrayList.size() > 1) {
            C1578850r4y.LIZIZ("LinkStateError!!!!!!!");
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Zk1(ChannelLinkStateEvent.ExitRoom);
        this.d.clear();
        Iterator it = ((LinkedHashMap) this.e).entrySet().iterator();
        while (it.hasNext()) {
            CompositeDisposable compositeDisposable = (CompositeDisposable) ((Map.Entry) it.next()).getValue();
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
        }
        ((LinkedHashMap) this.e).clear();
        this.f.dispose();
        ((ArrayList) this.c).clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1580760r83
    public final boolean K91(long j) {
        C1579190r5W config;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ;
        InterfaceC1579180r5V interfaceC1579180r5VPB;
        PropertyOwner propertyOwnerLIZJ;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ2 = ChatChannelUtils.LIZIZ(this.a);
        if (interfaceC1579000r5DLIZIZ2 != null && (config = interfaceC1579000r5DLIZIZ2.getConfig()) != null && config.LJIIIIZZ && (interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(this.a)) != null && (interfaceC1579180r5VPB = interfaceC1579000r5DLIZIZ.PB(j)) != null && (propertyOwnerLIZJ = interfaceC1579180r5VPB.LIZJ()) != null && ((Boolean) propertyOwnerLIZJ.c).booleanValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1580760r83
    public final boolean eF0(long j) {
        InterfaceC1579180r5V interfaceC1579180r5VPB;
        PropertyOwner rtcInfo;
        AbstractC1443570nYm abstractC1443570nYm;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(this.a);
        if (interfaceC1579000r5DLIZIZ != null && (interfaceC1579180r5VPB = interfaceC1579000r5DLIZIZ.PB(j)) != null && (rtcInfo = interfaceC1579180r5VPB.getRtcInfo()) != null && (abstractC1443570nYm = (AbstractC1443570nYm) rtcInfo.c) != null && C1579790r6U.LIZIZ(abstractC1443570nYm) != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData t2 = (KVData) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (Intrinsics.areEqual(t2.getKey(), "multi_selected_tab_id")) {
            Long l = (Long) t2.getData();
            if (l != null && l.longValue() == 10) {
                Zk1(ChannelLinkStateEvent.SwitchToThisTab);
            } else {
                Zk1(ChannelLinkStateEvent.SwitchToOtherTab);
            }
        }
    }

    @Override // X.InterfaceC1580760r83
    public final boolean GL(long j) {
        InterfaceC1162204Zt<C1578920r55> state;
        C1578920r55 value;
        InterfaceC1162204Zt<C1578920r55> state2;
        C1578920r55 value2;
        if (ChatChannelUtils.LIZ(this.a) == ContainerType.MultiTab) {
            InterfaceC1579360r5n interfaceC1579360r5nLJII = ChatChannelUtils.LJII(this.a);
            if (interfaceC1579360r5nLJII != null && (state2 = interfaceC1579360r5nLJII.getState()) != null && (value2 = state2.getValue()) != null && value2.LIZ == PublicScreenAreaPageType.ChatChannel && value2.LIZIZ == j) {
                return true;
            }
            return false;
        }
        InterfaceC1579360r5n interfaceC1579360r5nLJIIIIZZ = ChatChannelUtils.LJIIIIZZ(this.a);
        if (interfaceC1579360r5nLJIIIIZZ != null && (state = interfaceC1579360r5nLJIIIIZZ.getState()) != null && (value = state.getValue()) != null && value.LIZ == PublicScreenAreaPageType.ChatChannel && value.LIZIZ == j) {
            return true;
        }
        return false;
        return false;
    }

    public final void Zk1(ChannelLinkStateEvent channelLinkStateEvent) {
        for (C1580730r80 c1580730r80 : this.c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LinkState[");
            sb.append(c1580730r80.LIZ);
            sb.append("]: state is ");
            sb.append(c1580730r80.LIZLLL.name());
            sb.append(", event is ");
            sb.append(channelLinkStateEvent.name());
            C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
            c1580730r80.onEvent(channelLinkStateEvent);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
    
        ((java.util.ArrayList) r9.c).add(new X.C1580730r80(r2, r9, r9));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bl1(X.C1578920r55 r10) {
        /*
            r9 = this;
            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType r0 = r10.LIZ
            int[] r1 = X.C1576770r1c.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L19
            r0 = 2
            if (r1 == r0) goto Lb6
            r0 = 3
            if (r1 != r0) goto Lb0
            com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent r0 = com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent.SwitchToEmpty
            r9.Zk1(r0)
        L18:
            return
        L19:
            long r1 = r10.LIZIZ
            com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent r7 = com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent.SwitchToOtherChannel
            java.util.List<X.0r80> r0 = r9.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r8 = r0.iterator()
        L25:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L6a
            java.lang.Object r6 = r8.next()
            X.0r80 r6 = (X.C1580730r80) r6
            long r3 = r6.LIZ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L25
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "LinkState["
            r5.append(r0)
            long r3 = r6.LIZ
            r5.append(r3)
            java.lang.String r0 = "]: state is "
            r5.append(r0)
            com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkState r0 = r6.LIZLLL
            java.lang.String r0 = r0.name()
            r5.append(r0)
            java.lang.String r0 = ", event is "
            r5.append(r0)
            java.lang.String r0 = r7.name()
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            X.C1578850r4y.LIZIZ(r0)
            r6.onEvent(r7)
            goto L25
        L6a:
            long r2 = r10.LIZIZ
            java.util.List<X.0r80> r0 = r9.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r6 = r0.iterator()
        L74:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r1 = r6.next()
            r0 = r1
            X.0r80 r0 = (X.C1580730r80) r0
            long r4 = r0.LIZ
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L74
            if (r1 != 0) goto L95
        L89:
            X.0r80 r1 = new X.0r80
            r1.<init>(r2, r9, r9)
            java.util.List<X.0r80> r0 = r9.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
        L95:
            long r1 = r10.LIZIZ
            com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent r0 = com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent.SwitchToThisChannel
            r9.al1(r1, r0)
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r9.a
            X.0r5D r2 = com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils.LIZIZ(r0)
            if (r2 == 0) goto L18
            long r0 = r10.LIZIZ
            X.0r5V r0 = r2.PB(r0)
            if (r0 == 0) goto L18
            r0.LJIJJ()
            return
        Lb0:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        Lb6:
            com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent r0 = com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent.SwitchToPublic
            r9.Zk1(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.api.chatchannel.ChatChannelLinkStateController.bl1(X.0r55):void");
    }

    @Override // X.InterfaceC1580770r84
    public final void Dd0(long j, ChannelLinkStateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Yk1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkStateCallback[");
        sb.append(j);
        sb.append("]: Start");
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        Iterator<InterfaceC1580770r84> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().Dd0(j, event);
        }
    }

    @Override // X.InterfaceC1580770r84
    public final void Kt(long j, ChannelLinkStateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Yk1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkStateCallback[");
        sb.append(j);
        sb.append("]: Pause");
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        Iterator<InterfaceC1580770r84> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().Kt(j, event);
        }
    }

    @Override // X.InterfaceC1580770r84
    public final void sW(long j, ChannelLinkStateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Yk1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkStateCallback[");
        sb.append(j);
        sb.append("]: Resume");
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        Iterator<InterfaceC1580770r84> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().sW(j, event);
        }
    }

    @Override // X.InterfaceC1580770r84
    public final void x31(long j, ChannelLinkStateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Yk1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkStateCallback[");
        sb.append(j);
        sb.append("]: Stop");
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        Iterator<InterfaceC1580770r84> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().x31(j, event);
        }
    }

    public final void al1(long j, ChannelLinkStateEvent channelLinkStateEvent) {
        C1580730r80 next;
        Iterator<C1580730r80> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZ == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1580730r80 c1580730r80 = next;
        if (c1580730r80 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LinkState[");
            sb.append(c1580730r80.LIZ);
            sb.append("]: state is ");
            sb.append(c1580730r80.LIZLLL.name());
            sb.append(", event is ");
            sb.append(channelLinkStateEvent.name());
            C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
            c1580730r80.onEvent(channelLinkStateEvent);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.android.livesdk.interactivity.api.chatchannel.ChatChannelLinkStateController$chatChannelListener$1] */
    public ChatChannelLinkStateController(Context context, RoomContext roomContext, DataCenter dataCenter) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = roomContext;
        this.b = dataCenter;
        this.c = new ArrayList();
        this.d = new LinkedHashSet();
        this.e = new LinkedHashMap();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f = compositeDisposable;
        this.h = new AbstractC1578660r4f() { // from class: com.bytedance.android.livesdk.interactivity.api.chatchannel.ChatChannelLinkStateController$chatChannelListener$1
            @Override // X.AbstractC1578660r4f
            public final void LIZIZ(long j) {
                this.a.al1(j, ChannelLinkStateEvent.ExitChannel);
                CompositeDisposable compositeDisposable2 = (CompositeDisposable) ((LinkedHashMap) this.a.e).get(Long.valueOf(j));
                if (compositeDisposable2 != null) {
                    compositeDisposable2.dispose();
                }
                this.a.e.remove(Long.valueOf(j));
            }

            @Override // X.AbstractC1578660r4f
            public final void LIZ(InterfaceC1579180r5V chatChannel, boolean z) {
                Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
                Disposable disposableSubscribe = chatChannel.LIZJ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this.a, chatChannel, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 257));
                Map<Long, CompositeDisposable> map = this.a.e;
                long channelId = chatChannel.getChannelId();
                LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                CompositeDisposable compositeDisposable2 = (CompositeDisposable) linkedHashMap.get(Long.valueOf(channelId));
                if (compositeDisposable2 == null) {
                    compositeDisposable2 = new CompositeDisposable();
                    linkedHashMap.put(Long.valueOf(channelId), compositeDisposable2);
                }
                RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable2);
                Disposable disposableSubscribe2 = chatChannel.getRtcInfo().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this.a, chatChannel, 148), 257));
                Map<Long, CompositeDisposable> map2 = this.a.e;
                long channelId2 = chatChannel.getChannelId();
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) map2;
                CompositeDisposable compositeDisposable3 = (CompositeDisposable) linkedHashMap2.get(Long.valueOf(channelId2));
                if (compositeDisposable3 == null) {
                    compositeDisposable3 = new CompositeDisposable();
                    linkedHashMap2.put(Long.valueOf(channelId2), compositeDisposable3);
                }
                RxUtilKt.LIZIZ(disposableSubscribe2, compositeDisposable3);
            }
        };
        C1580750r82 c1580750r82 = new C1580750r82(this);
        this.i = c1580750r82;
        roomContext.Sl1().LIZ(new ALambdaS916S0100000_32(this, 483));
        dataCenter.observe("multi_selected_tab_id", this);
        compositeDisposable.add(Disposables.LIZ(new AActionS592S0100000_32(this, 23)));
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(c1580750r82);
        }
        compositeDisposable.add(Disposables.LIZ(new AActionS415S0200000_32(context, this, 11)));
    }
}
