package com.bytedance.android.livesdk.interactivity.chatchannel.manager;

import X.AbstractC1443570nYm;
import X.AbstractC1579450r5w;
import X.AbstractC1602990rhu;
import X.AnonymousClass0784;
import X.C0AQ5;
import X.C1443580nYn;
import X.C1576730r1Y;
import X.C1578600r4Z;
import X.C1578720r4l;
import X.C1578730r4m;
import X.C1578830r4w;
import X.C1578840r4x;
import X.C1578850r4y;
import X.C1578900r53;
import X.C1578980r5B;
import X.C1579050r5I;
import X.C1579060r5J;
import X.C1579100r5N;
import X.C1579140r5R;
import X.C1579150r5S;
import X.C1579160r5T;
import X.C1579170r5U;
import X.C1579190r5W;
import X.C1579200r5X;
import X.C1579210r5Y;
import X.C1579240r5b;
import X.C1579250r5c;
import X.C1579320r5j;
import X.C1579580r69;
import X.C1579620r6D;
import X.C1579700r6L;
import X.C1579790r6U;
import X.C1580020r6r;
import X.C1580030r6s;
import X.C1580070r6w;
import X.C1580610r7o;
import X.C1580670r7u;
import X.C1584160rDX;
import X.C1585380rFV;
import X.C1635900sYz;
import X.C17X2;
import X.C1873907Fm;
import X.C1917407Wf;
import X.C1917507Wg;
import X.C1DHJ;
import X.C20675715oe;
import X.C2359291HGy;
import X.C2442709aw;
import X.C266750AQs;
import X.C930330aCy;
import X.C941030aUE;
import X.C944890aaS;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1576830r1i;
import X.InterfaceC1578860r4z;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1579360r5n;
import X.InterfaceC1614080rzn;
import X.InterfaceC1702406ep;
import Y.AConsumerS116S0100000_29;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS462S0100000_29;
import Y.AOSubscribeS780S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.config.LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.api.RoomChannelRetrofitApi;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelInviteMessageItem;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdk.interactivity.api.ext.DataContextExtKt;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityTraceMonitor;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.android.livesdk.interactivity.base.im.RoomChannelIMManager;
import com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.model.RoomAnchorFansChannelMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS10S0100200_32;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.ALambdaS2S0300200_32;
import kotlin.jvm.internal.ALambdaS31S0000100_32;
import kotlin.jvm.internal.ALambdaS40S0200100_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS9S0200200_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelManager extends ViewModel implements InterfaceC1579000r5D, OnMessageListener {
    public static final /* synthetic */ int z = 0;
    public final RoomContext a;
    public final DataCenter b;
    public final Context c;
    public final C1579190r5W d;
    public final long e;
    public final List<InterfaceC1578860r4z> f;
    public final List<InterfaceC1579180r5V> g;
    public final HashMap<String, Object> h;
    public final RoomChannelRetrofitApi i;
    public final C1578600r4Z j;
    public final AnonymousClass0784 k;
    public final C1579050r5I l;

    /* renamed from: m, reason: collision with root package name */
    public final ChatChannelAnimManager f6599m;
    public final ChatChannelGreetingManager n;
    public final RoomChannelIMManager o;
    public final PropertyOwner<AbstractC1443570nYm<InterfaceC1579180r5V>> p;
    public InterfaceC1579180r5V q;
    public C1579700r6L r;
    public C1579700r6L s;

    /* renamed from: t, reason: collision with root package name */
    public Map<Long, ? extends C1579700r6L> f6600t;
    public boolean u;
    public boolean v;
    public final Set<Long> w;
    public final Set<Long> x;
    public final CompositeDisposable y;

    @Override // X.InterfaceC1579000r5D
    public final List<InterfaceC1579180r5V> I30() {
        return this.g;
    }

    @Override // X.InterfaceC1579000r5D
    public final AnonymousClass0784 Yd() {
        return this.k;
    }

    @Override // X.InterfaceC1579000r5D
    public final RoomChannelRetrofitApi api() {
        return this.i;
    }

    @Override // X.InterfaceC1579000r5D
    public final C1579050r5I ee() {
        return this.l;
    }

    @Override // X.InterfaceC1579000r5D
    public final ChatChannelGreetingManager f61() {
        return this.n;
    }

    @Override // X.InterfaceC1579000r5D
    public final ChatChannelAnimManager fG() {
        return this.f6599m;
    }

    @Override // X.InterfaceC1579000r5D
    public final RoomChannelIMManager gF() {
        return this.o;
    }

    @Override // X.InterfaceC1579000r5D
    public final C1579190r5W getConfig() {
        return this.d;
    }

    @Override // X.InterfaceC1579000r5D, X.InterfaceC1580430r7W
    public final long getRoomId() {
        return this.e;
    }

    @Override // X.InterfaceC1579000r5D
    public final C1578600r4Z getWidgetManager() {
        return this.j;
    }

    @Override // X.InterfaceC1580430r7W
    public final RoomChannelIMManager vl() {
        return this.o;
    }

    @Override // X.InterfaceC1579000r5D
    public final void kl0() {
        gl1("onRoomDestroy");
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        gl1("onCleared");
    }

    @Override // X.InterfaceC1579000r5D
    public final PropertyOwner x3() {
        PropertyOwner<AbstractC1443570nYm<InterfaceC1579180r5V>> propertyOwner = this.p;
        propertyOwner.getClass();
        return propertyOwner;
    }

    public final void ll1() {
        if (((ArrayList) this.g).isEmpty()) {
            this.o.LJ();
        }
    }

    public final void el1() {
        C1579700r6L c1579700r6L;
        if (this.u && (c1579700r6L = this.r) != null && !CollectionsKt___CollectionsKt.contains(this.x, Long.valueOf(c1579700r6L.LIZIZ))) {
            ChatChannel chatChannelIl1 = il1(this.r);
            if (chatChannelIl1 != null) {
                cl1(new ALambdaS916S0100000_32((InterfaceC1579180r5V) chatChannelIl1, 579));
                return;
            }
            ChatChannel chatChannelZk1 = Zk1(this, this.r, false, 0L, 4);
            if (chatChannelZk1 == null) {
                return;
            }
            Yk1(chatChannelZk1);
        }
    }

    public final void fl1() {
        C1579700r6L c1579700r6L;
        if (this.v && (c1579700r6L = this.s) != null && !CollectionsKt___CollectionsKt.contains(this.x, Long.valueOf(c1579700r6L.LIZIZ))) {
            ChatChannel chatChannelIl1 = il1(this.s);
            if (chatChannelIl1 != null) {
                cl1(new ALambdaS916S0100000_32((InterfaceC1579180r5V) chatChannelIl1, 580));
                return;
            }
            ChatChannel chatChannelZk1 = Zk1(this, this.s, false, 0L, 4);
            if (chatChannelZk1 == null) {
                return;
            }
            Yk1(chatChannelZk1);
        }
    }

    public final void kl1() {
        C1DHJ c1dhj = this.o.g;
        if (!(c1dhj instanceof IMessageManagerV2) || c1dhj == null || !c1dhj.isRunning()) {
            RoomChannelIMManager roomChannelIMManager = this.o;
            C1579210r5Y c1579210r5Y = roomChannelIMManager.b;
            long j = roomChannelIMManager.a;
            c1579210r5Y.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start fetch message, roomId is ");
            sb.append(j);
            c1579210r5Y.LIZ(StringBuilderCache.release(sb));
            roomChannelIMManager.g.startMessage();
        }
    }

    @Override // X.InterfaceC1579000r5D
    public final InterfaceC1579180r5V IR() {
        Object next;
        long j;
        long j2;
        Iterator it = ((ArrayList) this.g).iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                C1579620r6D c1579620r6DLIZJ = ((InterfaceC1579180r5V) next).LJIL().a.LIZJ();
                if (c1579620r6DLIZJ != null) {
                    j = c1579620r6DLIZJ.LJFF;
                } else {
                    j = 0;
                }
                do {
                    Object next2 = it.next();
                    C1579620r6D c1579620r6DLIZJ2 = ((InterfaceC1579180r5V) next2).LJIL().a.LIZJ();
                    if (c1579620r6DLIZJ2 != null) {
                        j2 = c1579620r6DLIZJ2.LJFF;
                    } else {
                        j2 = 0;
                    }
                    if (j < j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it.hasNext());
            }
        }
        return (InterfaceC1579180r5V) next;
    }

    @Override // X.InterfaceC1579000r5D
    public final void onLoginSuccess() {
        RxUtilKt.LIZIZ(((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getRoomInfoByScene(this.e, "enter_room_channel").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 573), 280), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(155), 280)), this.y);
    }

    public final void dl1() {
        Map<Long, ? extends C1579700r6L> map = this.f6600t;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Long, ? extends C1579700r6L> entry : map.entrySet()) {
                if (this.w.contains(entry.getKey()) && !this.x.contains(Long.valueOf(entry.getValue().LIZIZ))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                ChatChannel chatChannelIl1 = il1((C1579700r6L) entry2.getValue());
                if (chatChannelIl1 != null) {
                    cl1(new ALambdaS916S0100000_32((InterfaceC1579180r5V) chatChannelIl1, 578));
                } else {
                    ChatChannel chatChannelZk1 = Zk1(this, (C1579700r6L) entry2.getValue(), false, 0L, 4);
                    if (chatChannelZk1 != null) {
                        Yk1(chatChannelZk1);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1579000r5D
    public final Observable<C941030aUE<C1580070r6w>> HK0(long j) {
        return this.i.inviteChannel(this.e, j);
    }

    @Override // X.InterfaceC1579000r5D
    public final void Sr0(InterfaceC1578860r4z listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.f).remove(listener);
    }

    public static void jl1(Throwable th) {
        ApiServerException apiServerException;
        String prompt;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null && (prompt = apiServerException.getPrompt()) != null) {
            ToastUtil.centerToast(prompt);
        }
    }

    @Override // X.InterfaceC1579000r5D
    public final void Bk0(C1578980r5B listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.f).contains(listener)) {
            return;
        }
        ((ArrayList) this.f).add(0, listener);
        listener.S9(this.g);
    }

    @Override // X.InterfaceC1579000r5D
    public final void L30(long j) {
        if (hl1(j, true) != null) {
            cl1(new ALambdaS31S0000100_32(j, 2));
        }
    }

    @Override // X.InterfaceC1579000r5D
    public final InterfaceC1579180r5V PB(long j) {
        Object next;
        Iterator<T> it = this.g.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC1579180r5V) next).getChannelId() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC1579180r5V) next;
    }

    public final void Yk1(ChatChannel chatChannel) {
        cl1(new ALambdaS916S0100000_32((InterfaceC1579180r5V) chatChannel, 566));
        if (((ArrayList) this.g).size() == 1) {
            g80(chatChannel.a);
        }
    }

    public final void cl1(Function1<? super InterfaceC1578860r4z, Unit> function1) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // X.InterfaceC1579000r5D
    public final void hL(AbstractC1579450r5w message) {
        Intrinsics.checkNotNullParameter(message, "message");
        RoomChannelIMManager roomChannelIMManager = this.o;
        roomChannelIMManager.getClass();
        roomChannelIMManager.g.insertMessage(message, true);
    }

    @Override // X.InterfaceC1579000r5D
    public final void ic0(InterfaceC1578860r4z listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f.contains(listener)) {
            return;
        }
        this.f.add(listener);
        listener.S9(this.g);
    }

    @Override // X.InterfaceC1579000r5D
    public final ChatChannel vj0(C1579700r6L roomChannelInfo) {
        Intrinsics.checkNotNullParameter(roomChannelInfo, "roomChannelInfo");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ChatChannel chatChannelZk1 = Zk1(this, roomChannelInfo, true, jCurrentTimeMillis, 8);
        if (chatChannelZk1 == null) {
            return null;
        }
        C1578850r4y.LJ(chatChannelZk1);
        C1578830r4w.LIZJ(chatChannelZk1, null, jCurrentTimeMillis);
        sI0(chatChannelZk1.a, PublicScreenAreaPageChangeSource.ChannelCreate);
        cl1(new ALambdaS916S0100000_32((InterfaceC1579180r5V) chatChannelZk1, 568));
        g80(chatChannelZk1.a);
        kl1();
        return chatChannelZk1;
    }

    @Override // X.InterfaceC1579000r5D
    public final void EY0(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        RxUtilKt.LIZIZ(this.i.accessChannel(this.e, j, 0L, 0L, 0L, 0L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(this, jCurrentTimeMillis, 18), 280), new AConsumerS119S0100000_32((Function1) new ALambdaS10S0100200_32(jCurrentTimeMillis, this, j, 1), 280)), this.y);
    }

    @Override // X.InterfaceC1579000r5D
    public final void J31(long j) {
        InterfaceC1579180r5V interfaceC1579180r5VPB = PB(j);
        if (interfaceC1579180r5VPB == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        RxUtilKt.LIZIZ(this.i.quitChannel(this.e, j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS9S0200200_32(this, j, jCurrentTimeMillis, interfaceC1579180r5VPB, 2), 280), new AConsumerS119S0100000_32((Function1) new ALambdaS9S0200200_32(j, interfaceC1579180r5VPB, jCurrentTimeMillis, this, 3), 280)), this.y);
    }

    @Override // X.InterfaceC1579000r5D
    public final void Tz(C1578720r4l c1578720r4l) {
        Integer value;
        boolean z2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH live_channel_audio_downgrade_switch = LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH.INSTANCE;
        Integer value2 = live_channel_audio_downgrade_switch.getValue();
        if ((value2 != null && value2.intValue() == 0) || ((value = live_channel_audio_downgrade_switch.getValue()) != null && value.intValue() == 1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        RxUtilKt.LIZIZ(this.i.createChannel(this.e, !z2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS40S0200100_32(this, jCurrentTimeMillis, c1578720r4l, 2), 280), new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(jCurrentTimeMillis, this, 16), 280)), this.y);
    }

    @Override // X.InterfaceC1579000r5D
    public final void g80(long j) {
        Long lValueOf;
        Object next;
        Long lValueOf2;
        Iterator it = ((ArrayList) this.g).iterator();
        while (true) {
            lValueOf = null;
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC1579180r5V) next).getChannelId() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1579180r5V interfaceC1579180r5V = (InterfaceC1579180r5V) next;
        this.q = interfaceC1579180r5V;
        if (interfaceC1579180r5V != null && !interfaceC1579180r5V.LJIIZILJ()) {
            if (C1576730r1Y.LIZIZ(this.b, this.a)) {
                long channelId = interfaceC1579180r5V.getChannelId();
                long jLJIIL = interfaceC1579180r5V.LJIIL();
                C266750AQs c266750AQsLJIILIIL = interfaceC1579180r5V.LJIILIIL();
                if (c266750AQsLJIILIIL != null) {
                    lValueOf2 = Long.valueOf(c266750AQsLJIILIIL.LIZ);
                } else {
                    lValueOf2 = null;
                }
                C266750AQs c266750AQsLJIILIIL2 = interfaceC1579180r5V.LJIILIIL();
                if (c266750AQsLJIILIIL2 != null) {
                    lValueOf = Long.valueOf(c266750AQsLJIILIIL2.LIZIZ);
                }
                jE0(channelId, jLJIIL, lValueOf2, lValueOf);
            }
        }
        this.p.onNext(C1579790r6U.LIZ(this.q));
    }

    @Override // X.InterfaceC1579000r5D
    public final void yT0(long j) {
        InterfaceC1579180r5V interfaceC1579180r5VPB = PB(j);
        if (interfaceC1579180r5VPB == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        RxUtilKt.LIZIZ(this.i.disbandChannel(this.e, j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS9S0200200_32(interfaceC1579180r5VPB, jCurrentTimeMillis, this, j, 0), 280), new AConsumerS119S0100000_32((Function1) new ALambdaS9S0200200_32(j, interfaceC1579180r5VPB, jCurrentTimeMillis, this, 1), 280)), this.y);
    }

    @Override // X.InterfaceC1579000r5D
    public final void RO(C0AQ5 c0aq5) {
        Map<Long, Boolean> map;
        if (c0aq5 != null) {
            bl1(c0aq5, "RoomObserver");
        }
        C1917507Wg c1917507Wg = C1917407Wf.LIZ;
        RoomContext roomContext = this.a;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        boolean z2 = !roomContext.isAnchor().getValue().booleanValue();
        boolean zLJ = C1917407Wf.LJ.LJ();
        boolean zIsEnableAnchorChannel = roomContext.getRoom().getValue().getRoomAuthStatus().isEnableAnchorChannel();
        boolean zIsEnableRoomChannel = roomContext.getRoom().getValue().getRoomAuthStatus().isEnableRoomChannel();
        if (z2 && zLJ && zIsEnableAnchorChannel && zIsEnableRoomChannel) {
            if (c0aq5 != null && (map = c0aq5.LJIIIIZZ) != null && (!map.isEmpty())) {
                for (Map.Entry<Long, Boolean> entry : map.entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue(), Boolean.TRUE)) {
                        Set<Long> set = this.w;
                        Long key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        set.add(key);
                    }
                    dl1();
                }
            }
            this.a.LJIIL().LIZ(new ALambdaS889S0100000_5(this, 112));
        }
    }

    public final void al1(long j) {
        C266750AQs c266750AQsLJIILIIL;
        List<InterfaceC1579180r5V> list = this.g;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1579180r5V interfaceC1579180r5V : list) {
            InterfaceC1579180r5V interfaceC1579180r5V2 = interfaceC1579180r5V;
            if (!interfaceC1579180r5V2.LJIIZILJ() && interfaceC1579180r5V2.LJIIL() == 2 && (c266750AQsLJIILIIL = interfaceC1579180r5V2.LJIILIIL()) != null && c266750AQsLJIILIIL.LIZ == j) {
                arrayList.add(interfaceC1579180r5V);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((InterfaceC1579180r5V) it.next()).getChannelId()));
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            InterfaceC1579180r5V interfaceC1579180r5VHl1 = hl1(((Number) it2.next()).longValue(), true);
            if (interfaceC1579180r5VHl1 != null) {
                cl1(new ALambdaS916S0100000_32(interfaceC1579180r5VHl1, 569));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ChatChannel il1(C1579700r6L c1579700r6L) {
        Object next;
        Iterator it = ((ArrayList) this.g).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InterfaceC1579180r5V interfaceC1579180r5V = (InterfaceC1579180r5V) next;
                if (c1579700r6L != null && interfaceC1579180r5V.getChannelId() == c1579700r6L.LIZIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1579180r5V interfaceC1579180r5V2 = (InterfaceC1579180r5V) next;
        if (interfaceC1579180r5V2 != null && !interfaceC1579180r5V2.LJIIZILJ() && (c1579700r6L == null || ((Number) interfaceC1579180r5V2.getMemberCount().c).longValue() != c1579700r6L.LJ)) {
            if (c1579700r6L == null) {
                C1578850r4y.LJIIIIZZ(0L, "info empty");
                return null;
            }
            long j = c1579700r6L.LIZIZ;
            if (j <= 0) {
                C1578850r4y.LJIIIIZZ(j, "info error");
                return null;
            }
            String str = ChatChannel.D;
            ChatChannel chatChannelLIZ = C1579580r69.LIZ(c1579700r6L, 0L, false);
            Iterator it2 = ((ArrayList) this.g).iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((InterfaceC1579180r5V) it2.next()).getChannelId() == c1579700r6L.LIZIZ) {
                    if (i >= 0) {
                        ((ArrayList) this.g).set(i, chatChannelLIZ);
                        return chatChannelLIZ;
                    }
                } else {
                    i++;
                }
            }
        }
        return null;
    }

    public final void gl1(String source) {
        ViewGroup viewGroup;
        long j = this.e;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy room channel, roomId is ");
        sb.append(j);
        sb.append(", source is ");
        sb.append(source);
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        this.y.dispose();
        ((ArrayList) this.f).clear();
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((InterfaceC1579180r5V) it.next()).LJIIJ(this);
        }
        ((ArrayList) this.g).clear();
        IMessageManager value = this.a.LJIIL().getValue();
        if (value != null) {
            value.removeMessageListener(this);
        }
        this.o.removeMessageListener(this);
        this.o.LJ();
        RoomChannelIMManager roomChannelIMManager = this.o;
        C1579210r5Y c1579210r5Y = roomChannelIMManager.b;
        long j2 = roomChannelIMManager.a;
        c1579210r5Y.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("destroy, roomId is ");
        sb2.append(j2);
        c1579210r5Y.LIZ(StringBuilderCache.release(sb2));
        roomChannelIMManager.c.clear();
        C1579240r5b c1579240r5b = roomChannelIMManager.e;
        Iterator it2 = ((LinkedHashMap) c1579240r5b.b).entrySet().iterator();
        while (it2.hasNext()) {
            C1579250r5c c1579250r5c = (C1579250r5c) ((Map.Entry) it2.next()).getValue();
            c1579250r5c.b.clear();
            c1579250r5c.c.clear();
        }
        ((LinkedHashMap) c1579240r5b.b).clear();
        roomChannelIMManager.f.c.clear();
        C1580670r7u c1580670r7u = roomChannelIMManager.d;
        for (Map.Entry entry : ((LinkedHashMap) c1580670r7u.LIZIZ).entrySet()) {
            ((LinkedHashMap) ((C930330aCy) entry.getValue()).c).clear();
            Iterator<Map.Entry<String, Set<OnRoomDataSyncListener>>> it3 = ((C930330aCy) entry.getValue()).d.entrySet().iterator();
            while (it3.hasNext()) {
                Iterator<T> it4 = it3.next().getValue().iterator();
                while (it4.hasNext()) {
                    ((OnRoomDataSyncListener) it4.next()).onClear();
                }
            }
        }
        c1580670r7u.LIZJ.clear();
        roomChannelIMManager.g.release();
        roomChannelIMManager.h.clear();
        this.w.clear();
        this.x.clear();
        C1578600r4Z c1578600r4Z = this.j;
        c1578600r4Z.getClass();
        DataCenter dataCenter = c1578600r4Z.b;
        if (dataCenter != null) {
            dataCenter.removeObserver(c1578600r4Z);
        }
        CompositeDisposable compositeDisposable = c1578600r4Z.e;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        c1578600r4Z.a = null;
        c1578600r4Z.b = null;
        c1578600r4Z.c = null;
        c1578600r4Z.d = null;
        AnonymousClass0784 anonymousClass0784 = this.k;
        CompositeDisposable compositeDisposable2 = anonymousClass0784.LIZLLL;
        if (compositeDisposable2 != null) {
            compositeDisposable2.dispose();
        }
        anonymousClass0784.LIZ = null;
        anonymousClass0784.LIZIZ = null;
        anonymousClass0784.LIZJ = null;
        C1579050r5I c1579050r5I = this.l;
        Disposable disposable = c1579050r5I.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        c1579050r5I.LIZ = null;
        c1579050r5I.LIZIZ = null;
        c1579050r5I.LIZJ = null;
        ChatChannelAnimManager chatChannelAnimManager = this.f6599m;
        chatChannelAnimManager.getClass();
        ChatChannelAnimManager.LIZJ("onManagerDestroy");
        int i = 0;
        chatChannelAnimManager.LIZLLL = false;
        chatChannelAnimManager.LIZIZ = null;
        ((PriorityQueue) chatChannelAnimManager.LIZ).clear();
        QmiHandler.removeCallbacksAndMessages2(chatChannelAnimManager.LIZIZ(), null);
        ChatChannelGreetingManager chatChannelGreetingManager = this.n;
        if (chatChannelGreetingManager != null) {
            chatChannelGreetingManager.s.clear();
            chatChannelGreetingManager.l = false;
            QmiHandler.removeCallbacks2(chatChannelGreetingManager.LJII(), chatChannelGreetingManager.LJFF());
            chatChannelGreetingManager.LJIIL(false);
            C1579060r5J c1579060r5J = chatChannelGreetingManager.u;
            if (c1579060r5J != null && (viewGroup = c1579060r5J.LIZIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, chatChannelGreetingManager.LJ());
            }
            chatChannelGreetingManager.u = null;
            do {
                chatChannelGreetingManager.f6598t[i] = null;
                i++;
            } while (i < 2);
        }
        Iterator<Map.Entry<String, Object>> it5 = this.h.entrySet().iterator();
        while (it5.hasNext()) {
            Object value2 = it5.next().getValue();
            if (value2 instanceof DialogFragment) {
                ((DialogFragment) value2).dismissAllowingStateLoss();
            } else if (value2 instanceof AppCompatDialog) {
                ((AppCompatDialog) value2).dismiss();
            }
        }
        this.h.clear();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(ILiveChatChannelLogger.class);
        if (filter != null) {
            filter.setData(null);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        ChatChannel chatChannelZk1;
        PublishSubject<C1579320r5j> publishSubjectCg0;
        C1585380rFV contactUserObjById;
        Activity activity;
        String string;
        ChatChannel chatChannelZk12;
        long j = 0;
        if (iMessage instanceof C1579150r5S) {
            C1579150r5S c1579150r5S = (C1579150r5S) iMessage;
            if (c1579150r5S.c) {
                C1579700r6L c1579700r6L = c1579150r5S.b;
                if (c1579700r6L != null && (chatChannelZk12 = Zk1(this, c1579700r6L, true, 0L, 12)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("join reply success, channelInfo is ");
                    sb.append(C1578850r4y.LIZ(chatChannelZk12));
                    C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
                    ToastUtil.centerToast(c1579150r5S.d);
                    sI0(chatChannelZk12.a, PublicScreenAreaPageChangeSource.ChannelReplyJoin);
                    cl1(new ALambdaS916S0100000_32((InterfaceC1579180r5V) chatChannelZk12, 574));
                    g80(chatChannelZk12.a);
                    kl1();
                    C1578730r4m.LJFF();
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(c1579150r5S.d)) {
                return;
            }
            C1579700r6L c1579700r6L2 = c1579150r5S.b;
            if (c1579700r6L2 != null) {
                j = c1579700r6L2.LIZIZ;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("join reply failed, channelId is ");
            sb2.append(j);
            C1578850r4y.LIZIZ(StringBuilderCache.release(sb2));
            ToastUtil.centerToast(c1579150r5S.d);
            return;
        }
        if (iMessage instanceof C2442709aw) {
            this.w.add(Long.valueOf(((C2442709aw) iMessage).a));
            dl1();
            return;
        }
        if (iMessage instanceof C1579170r5U) {
            InterfaceC1579180r5V interfaceC1579180r5VHl1 = hl1(C1579100r5N.LIZ((AbstractC1602990rhu) iMessage), true);
            if (interfaceC1579180r5VHl1 == null) {
                return;
            }
            if (interfaceC1579180r5VHl1.LJIIL() == 2) {
                this.x.add(Long.valueOf(interfaceC1579180r5VHl1.getChannelId()));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("kick out message_");
            C1579170r5U c1579170r5U = (C1579170r5U) iMessage;
            sb3.append(c1579170r5U.getMessageId());
            C1578850r4y.LJIIJJI(interfaceC1579180r5VHl1, StringBuilderCache.release(sb3));
            ToastUtil.centerToast(c1579170r5U.c);
            ll1();
            cl1(new ALambdaS916S0100000_32(interfaceC1579180r5VHl1, 575));
            return;
        }
        if (iMessage instanceof C1579140r5R) {
            InterfaceC1579180r5V interfaceC1579180r5VHl12 = hl1(C1579100r5N.LIZ((AbstractC1602990rhu) iMessage), true);
            if (interfaceC1579180r5VHl12 == null) {
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("disband message_");
            C1579140r5R c1579140r5R = (C1579140r5R) iMessage;
            sb4.append(c1579140r5R.getMessageId());
            C1578850r4y.LJFF(interfaceC1579180r5VHl12, StringBuilderCache.release(sb4));
            ToastUtil.centerToast(c1579140r5R.b);
            ll1();
            cl1(new ALambdaS916S0100000_32(interfaceC1579180r5VHl12, 576));
            return;
        }
        if (iMessage instanceof C1579160r5T) {
            C1579700r6L c1579700r6L3 = ((C1579160r5T) iMessage).b;
            if (c1579700r6L3 == null || (chatChannelZk1 = Zk1(this, c1579700r6L3, true, 0L, 12)) == null) {
                return;
            }
            cl1(new ALambdaS916S0100000_32((InterfaceC1579180r5V) chatChannelZk1, 577));
            if (((ArrayList) this.g).size() == 1) {
                g80(chatChannelZk1.a);
            }
            long j2 = chatChannelZk1.e;
            if (j2 == 2) {
                if (C1576730r1Y.LIZIZ(this.b, this.a)) {
                    String strValueOf = String.valueOf(chatChannelZk1.e);
                    PropertyOwner<Boolean> propertyOwner = chatChannelZk1.f6596t;
                    propertyOwner.getClass();
                    boolean zBooleanValue = propertyOwner.c.booleanValue();
                    C266750AQs c266750AQs = chatChannelZk1.i;
                    if (c266750AQs == null || (string = Long.valueOf(c266750AQs.LIZ).toString()) == null) {
                        string = "0";
                    }
                    C1578900r53.LIZ("create", false, zBooleanValue, chatChannelZk1.k, strValueOf, string, String.valueOf(chatChannelZk1.a), String.valueOf(chatChannelZk1.f));
                }
                sI0(chatChannelZk1.a, PublicScreenAreaPageChangeSource.ChannelCreate);
                C266750AQs c266750AQs2 = chatChannelZk1.i;
                if (c266750AQs2 != null && c266750AQs2.LIZ == 3) {
                    long j3 = c266750AQs2.LIZIZ;
                    if (j3 > 0) {
                        String strValueOf2 = String.valueOf(j3);
                        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
                        if (iLiveShareService != null && (contactUserObjById = iLiveShareService.getContactUserObjById(strValueOf2)) != null) {
                            C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(this.a.getRoom().getValue());
                            C1873907Fm c1873907Fm = new C1873907Fm(null);
                            ILiveShareService iLiveShareService2 = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
                            if (iLiveShareService2 != null) {
                                c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
                                Context context = this.c;
                                if (context instanceof Activity) {
                                    activity = (Activity) context;
                                } else {
                                    activity = null;
                                }
                                c1873907Fm.LIZIZ = activity;
                                c1873907Fm.LIZJ = contactUserObjById;
                                iLiveShareService2.share(c1873907Fm.LIZ(), "ChatChannel", LiveShareType.SHARE_IM, null);
                            }
                        }
                    }
                }
                g80(chatChannelZk1.a);
            } else {
                long j4 = chatChannelZk1.a;
                PropertyOwner<Boolean> propertyOwner2 = chatChannelZk1.f6596t;
                propertyOwner2.getClass();
                boolean zBooleanValue2 = propertyOwner2.c.booleanValue();
                C266750AQs c266750AQs3 = chatChannelZk1.i;
                if (c266750AQs3 != null) {
                    j = c266750AQs3.LIZ;
                }
                C1579320r5j c1579320r5j = new C1579320r5j(j4, j2, j, chatChannelZk1.f, zBooleanValue2);
                InterfaceC1579360r5n interfaceC1579360r5nLJIIIIZZ = ChatChannelUtils.LJIIIIZZ(this.a);
                if (interfaceC1579360r5nLJIIIIZZ != null && (publishSubjectCg0 = interfaceC1579360r5nLJIIIIZZ.Cg0()) != null) {
                    publishSubjectCg0.onNext(c1579320r5j);
                }
            }
            kl1();
            C1578730r4m.LJFF();
            return;
        }
        if (!(iMessage instanceof RoomAnchorFansChannelMessage)) {
            return;
        }
        RoomAnchorFansChannelMessage roomAnchorFansChannelMessage = (RoomAnchorFansChannelMessage) iMessage;
        this.r = roomAnchorFansChannelMessage.getFansClubChannel();
        if (roomAnchorFansChannelMessage.getFansClubChannel() != null) {
            el1();
        } else {
            al1(1L);
        }
        this.s = roomAnchorFansChannelMessage.getSubscribeChannel();
        if (roomAnchorFansChannelMessage.getSubscribeChannel() != null) {
            fl1();
        } else {
            al1(2L);
        }
        this.f6600t = roomAnchorFansChannelMessage.getFansGroupChannelMap();
        if (roomAnchorFansChannelMessage.getFansGroupChannelMap() != null) {
            dl1();
        } else {
            al1(3L);
        }
    }

    @Override // X.InterfaceC1579000r5D
    public final void Gk1(ChatChannel channel, int i) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        cl1(new ALambdaS132S0101000_32(channel, i, 10));
    }

    @Override // X.InterfaceC1579000r5D
    public final void wz0(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.h.put(key, obj);
    }

    @Override // X.InterfaceC1579000r5D
    public final void sI0(long j, PublicScreenAreaPageChangeSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1579360r5n interfaceC1579360r5nLJII = ChatChannelUtils.LJII(this.a);
        if (interfaceC1579360r5nLJII != null) {
            interfaceC1579360r5nLJII.DQ(PublicScreenAreaPageType.ChatChannel, j, source);
        }
        InterfaceC1579360r5n interfaceC1579360r5nLJIIIIZZ = ChatChannelUtils.LJIIIIZZ(this.a);
        if (interfaceC1579360r5nLJIIIIZZ != null) {
            interfaceC1579360r5nLJIIIIZZ.DQ(PublicScreenAreaPageType.ChatChannel, j, source);
        }
    }

    @Override // X.InterfaceC1579000r5D
    public final void rm0(long j, List<? extends ChannelInviteMessageItem> inviteItems) {
        Intrinsics.checkNotNullParameter(inviteItems, "inviteItems");
        try {
            String json = GsonHelper.get().toJson(inviteItems);
            if (json != null) {
                RxUtilKt.LIZIZ(this.i.inviteMessage(this.e, j, json).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(258), 280), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(154), 280)), this.y);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.man.cha72", "noinv3res", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyInviteResult error, message is ");
            sb.append(e.getMessage());
            C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    public final void bl1(C0AQ5 c0aq5, String source) {
        int size;
        long j = this.e;
        List<C1579700r6L> list = c0aq5.LIZIZ;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        boolean z2 = c0aq5.LIZLLL;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init room channel, roomId is ");
        sb.append(j);
        sb.append(", channelSize is ");
        sb.append(size);
        sb.append(", createState is ");
        sb.append(z2);
        sb.append(",  source is ");
        sb.append(source);
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        List<C1579700r6L> list2 = c0aq5.LIZIZ;
        if (list2 != null && (!list2.isEmpty())) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                Zk1(this, (C1579700r6L) it.next(), false, 0L, 14);
            }
            if (!((ArrayList) this.g).isEmpty()) {
                cl1(new ALambdaS916S0100000_32(this, 571));
                kl1();
                g80(((InterfaceC1579180r5V) CollectionsKt___CollectionsKt.first((List) this.g)).getChannelId());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC1579180r5V hl1(long j, boolean z2) {
        Object next;
        String string;
        Iterator it = ((ArrayList) this.g).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC1579180r5V) next).getChannelId() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1579180r5V interfaceC1579180r5V = (InterfaceC1579180r5V) next;
        if (interfaceC1579180r5V == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove item failed, channelId is ");
            sb.append(j);
            sb.append(", reason is ");
            sb.append("unknown channelId");
            C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
            return null;
        }
        ((ArrayList) this.g).remove(interfaceC1579180r5V);
        interfaceC1579180r5V.LJIIJ(this);
        RoomChannelIMManager roomChannelIMManager = this.o;
        long channelId = interfaceC1579180r5V.getChannelId();
        roomChannelIMManager.c.remove(Long.valueOf(channelId));
        C1579240r5b c1579240r5b = roomChannelIMManager.e;
        C1579250r5c c1579250r5c = (C1579250r5c) ((LinkedHashMap) c1579240r5b.b).get(Long.valueOf(channelId));
        if (c1579250r5c != null) {
            c1579250r5c.b.clear();
            c1579250r5c.c.clear();
        }
        c1579240r5b.b.remove(Long.valueOf(channelId));
        roomChannelIMManager.b.LIZIZ(roomChannelIMManager.c);
        if (z2) {
            InterfaceC1579180r5V interfaceC1579180r5VIR = IR();
            if (interfaceC1579180r5VIR != null) {
                g80(interfaceC1579180r5VIR.getChannelId());
                if (C1576730r1Y.LIZIZ(this.b, this.a)) {
                    String strValueOf = String.valueOf(interfaceC1579180r5VIR.LJIIL());
                    boolean zBooleanValue = ((Boolean) interfaceC1579180r5VIR.LIZ().c).booleanValue();
                    C266750AQs c266750AQsLJIILIIL = interfaceC1579180r5VIR.LJIILIIL();
                    if (c266750AQsLJIILIIL == null || (string = Long.valueOf(c266750AQsLJIILIIL.LIZ).toString()) == null) {
                        string = "0";
                    }
                    C1578900r53.LIZ("quit", false, zBooleanValue, interfaceC1579180r5VIR.LJIIZILJ(), strValueOf, string, String.valueOf(interfaceC1579180r5VIR.getChannelId()), String.valueOf(interfaceC1579180r5VIR.LIZLLL()));
                }
            } else {
                g80(0L);
            }
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(ILiveChatChannelLogger.class);
        if (filter != null) {
            filter.setData(null);
        }
        return interfaceC1579180r5V;
    }

    @Override // X.InterfaceC1579000r5D
    public final Observable Ef1(int i, int i2, long j) {
        return this.i.getChannelUserList(this.e, j, i, i2);
    }

    @Override // X.InterfaceC1579000r5D
    public final Observable<C941030aUE<C1580030r6s>> Gr(long j, String userId, String secId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secId, "secId");
        return this.i.kickOutChannel(this.e, j, userId, secId);
    }

    @Override // X.InterfaceC1579000r5D
    public final void Tk1(final long j, final boolean z2, final boolean z3) {
        final InterfaceC1579180r5V interfaceC1579180r5VPB = PB(j);
        if (interfaceC1579180r5VPB == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        RxUtilKt.LIZIZ(this.i.updateSetting(this.e, j, z2, z3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<C941030aUE<C1580020r6r>, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager$updateSetting$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<C1580020r6r> c941030aUE) {
                long j2 = j;
                boolean z4 = z2;
                boolean z5 = z3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set setting success, channelId is ");
                sb.append(j2);
                sb.append(", linkState is ");
                sb.append(z4);
                sb.append(", inviteState is ");
                sb.append(z5);
                C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
                Boolean bool = C1578830r4w.LIZ;
                InterfaceC1579180r5V channel = interfaceC1579180r5VPB;
                boolean z6 = z2;
                boolean z7 = z3;
                String str = c941030aUE.logId;
                long j3 = jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(channel, "channel");
                long jLIZLLL = C1578830r4w.LIZLLL(Long.valueOf(j3));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1578830r4w.LJIIJ(linkedHashMap, channel);
                linkedHashMap.put("link_mic_switch", String.valueOf(z6));
                linkedHashMap.put("member_invite_switch", String.valueOf(z7));
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("log_id", str);
                C944890aaS c944890aaS = new C944890aaS(jLIZLLL, null, 0, linkedHashMap, 3);
                c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelSettingSet);
                Boolean reportTraceEnable = C1578830r4w.LIZ;
                Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
                if (reportTraceEnable.booleanValue()) {
                    c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelSettingSet);
                }
                return Unit.INSTANCE;
            }
        }, 280), new AConsumerS119S0100000_32((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager$updateSetting$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                long j2 = j;
                boolean z4 = z2;
                boolean z5 = z3;
                String reason = C1578840r4x.LIZ(th2);
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set setting failed, channelId is ");
                sb.append(j2);
                sb.append(", linkState is ");
                sb.append(z4);
                sb.append(", inviteState is ");
                sb.append(z5);
                sb.append(", reason is ");
                sb.append(reason);
                C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
                Boolean bool = C1578830r4w.LIZ;
                InterfaceC1579180r5V channel = interfaceC1579180r5VPB;
                boolean z6 = z2;
                boolean z7 = z3;
                long j3 = jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(channel, "channel");
                int iLJFF = C1578830r4w.LJFF(th2);
                String strLJI = C1578830r4w.LJI(th2);
                long jLIZLLL = C1578830r4w.LIZLLL(Long.valueOf(j3));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1578830r4w.LJIIJ(linkedHashMap, channel);
                linkedHashMap.put("link_mic_switch", String.valueOf(z6));
                linkedHashMap.put("member_invite_switch", String.valueOf(z7));
                linkedHashMap.put(MiPushCommandMessage.KEY_REASON, C1578830r4w.LJ(th2));
                C944890aaS c944890aaS = new C944890aaS(iLJFF, strLJI, jLIZLLL, linkedHashMap);
                c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelSettingSet);
                Boolean reportTraceEnable = C1578830r4w.LIZ;
                Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
                if (reportTraceEnable.booleanValue()) {
                    c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelSettingSet);
                }
                this.getClass();
                ChatChannelManager.jl1(th2);
                return Unit.INSTANCE;
            }
        }, 280)), this.y);
    }

    @Override // X.InterfaceC1579000r5D
    public final void jE0(long j, long j2, Long l, Long l2) {
        RxUtilKt.LIZIZ(this.i.accessChannel(this.e, 0L, Long.valueOf(j), Long.valueOf(j2), l, l2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS10S0100200_32(this, j, System.currentTimeMillis(), 0), 280), new AConsumerS119S0100000_32((Function1) new ALambdaS2S0300200_32(this, j, j2, l, l2, 1), 280)), this.y);
    }

    public ChatChannelManager(RoomContext roomContext, DataCenter dataCenter, Context context, C1579190r5W config) {
        ChatChannelGreetingManager chatChannelGreetingManager;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ0;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<? extends C17X2> profile;
        Disposable disposableLIZ2;
        RoomContext roomContext2;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyMm1;
        Disposable disposableLIZIZ;
        Disposable disposableLIZ3;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = roomContext;
        this.b = dataCenter;
        this.c = context;
        this.d = config;
        long roomId = roomContext.getRoom().getValue().getRoomId();
        this.e = roomId;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new HashMap<>();
        this.p = new PropertyOwner<>(C1443580nYn.LIZ);
        this.w = new LinkedHashSet();
        this.x = new LinkedHashSet();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.y = compositeDisposable;
        roomContext.LJIIL().LIZ(new ALambdaS916S0100000_32(this, 563));
        RoomChannelIMManager roomChannelIMManager = new RoomChannelIMManager(context, roomId, roomContext.isAnchor().getValue().booleanValue());
        roomChannelIMManager.g.addMessageListener(InteractivityMessageType.RoomChannelDisband.getMessageIntType(), this);
        roomChannelIMManager.g.addMessageListener(InteractivityMessageType.RoomChannelKickOut.getMessageIntType(), this);
        this.o = roomChannelIMManager;
        AnonymousClass0784 anonymousClass0784 = new AnonymousClass0784();
        this.k = anonymousClass0784;
        anonymousClass0784.LIZ = roomContext;
        anonymousClass0784.LIZIZ = dataCenter;
        anonymousClass0784.LIZJ = this;
        anonymousClass0784.LIZLLL = new CompositeDisposable();
        C1578600r4Z c1578600r4Z = new C1578600r4Z();
        this.j = c1578600r4Z;
        c1578600r4Z.LIZIZ(context, roomContext, this, dataCenter);
        C1579050r5I c1579050r5I = new C1579050r5I();
        this.l = c1579050r5I;
        if (!config.LJI) {
            c1579050r5I.LIZLLL = false;
        } else {
            List<String> listSubList = config.LJII;
            listSubList = listSubList.size() > 4 ? listSubList.subList(0, 4) : listSubList;
            if (!listSubList.isEmpty()) {
                c1579050r5I.LIZ = Observable.create(new AOSubscribeS780S0100000_42(listSubList, 0)).retryWhen(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(new AtomicInteger(0), 30), 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(c1579050r5I, 31), 9), new AConsumerS116S0100000_29((Function1) AFLambdaS390S0000000_32.get$arr$(256), 9));
            }
        }
        ChatChannelAnimManager chatChannelAnimManager = new ChatChannelAnimManager();
        this.f6599m = chatChannelAnimManager;
        ChatChannelAnimManager.LIZJ("onManagerInit");
        chatChannelAnimManager.LIZLLL = true;
        if (config.LJI) {
            chatChannelGreetingManager = new ChatChannelGreetingManager(context, roomContext, this, dataCenter);
            ChatChannelUtils.LJIILJJIL(chatChannelGreetingManager.b, new ALambdaS916S0100000_32(chatChannelGreetingManager, 559));
            InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epLJIILL = ChatChannelUtils.LJIILL(chatChannelGreetingManager.c);
            if (interfaceC1702406epLJIILL != null && (disposableLIZ3 = DataContextExtKt.LIZ(interfaceC1702406epLJIILL, new ALambdaS916S0100000_32(chatChannelGreetingManager, 560))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ3, chatChannelGreetingManager.s);
            }
            MiddlewareChatChannelUtilsKt.LIZ(chatChannelGreetingManager.a.x3(), new ALambdaS916S0100000_32(chatChannelGreetingManager, 561));
            if (PadConfigUtils.LIZJ() && chatChannelGreetingManager.a.getConfig().LIZ == ContainerType.MultiTab && (roomContext2 = chatChannelGreetingManager.c) != null && (interfaceC1162704ZyMm1 = roomContext2.mm1()) != null && (disposableLIZIZ = DataContextExtensionKt.LIZIZ(interfaceC1162704ZyMm1, new ALambdaS916S0100000_32(chatChannelGreetingManager, 562))) != null) {
                RxUtilKt.LIZIZ(disposableLIZIZ, chatChannelGreetingManager.s);
            }
        } else {
            chatChannelGreetingManager = null;
        }
        this.n = chatChannelGreetingManager;
        Object service = LiveClient.get().getService(RoomChannelRetrofitApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        this.i = (RoomChannelRetrofitApi) service;
        InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ != null && (profile = interfaceC1614080rznLIZJ.getProfile()) != null && (disposableLIZ2 = DataContextExtensionKt.LIZ(profile, new ALambdaS916S0100000_32(this, 564))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ2, compositeDisposable);
        }
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI != null && (interfaceC1162204ZtSQ0 = interfaceC1576830r1iLJIIJJI.sQ0()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtSQ0, new ALambdaS916S0100000_32(this, 565))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, compositeDisposable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ChatChannel Zk1(ChatChannelManager chatChannelManager, C1579700r6L c1579700r6L, boolean z2, long j, int i) {
        boolean z3;
        Disposable disposableSubscribe;
        C1580610r7o c1580610r7o;
        WRDSSettingItem wRDSSettingItem;
        Observable<T> observable;
        Disposable disposableSubscribe2;
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        if ((i & 8) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        chatChannelManager.getClass();
        ChatChannel channel = null;
        if (c1579700r6L == null) {
            C1578850r4y.LJIIIIZZ(0L, "info empty");
        } else {
            long j2 = c1579700r6L.LIZIZ;
            if (j2 <= 0) {
                C1578850r4y.LJIIIIZZ(j2, "info error");
                return null;
            }
            Iterator it = ((ArrayList) chatChannelManager.g).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((InterfaceC1579180r5V) next).getChannelId() == c1579700r6L.LIZIZ) {
                    if (next != null) {
                        C1578850r4y.LJIIIIZZ(c1579700r6L.LIZIZ, "repeat channelId");
                        return null;
                    }
                }
            }
            String str = ChatChannel.D;
            channel = C1579580r69.LIZ(c1579700r6L, j, z3);
            if (z2) {
                ((ArrayList) chatChannelManager.g).add(0, channel);
            } else {
                ((ArrayList) chatChannelManager.g).add(channel);
            }
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(ILiveChatChannelLogger.class);
            if (filter != null) {
                filter.setData(channel);
            }
            if (z3) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add item success, channelInfo is ");
                sb.append(C1578850r4y.LIZ(channel));
                C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
                channel.o = chatChannelManager;
                RoomChannelIMManager roomChannelIMManager = chatChannelManager.o;
                roomChannelIMManager.LIZ(channel.a, channel);
                roomChannelIMManager.LIZIZ(channel.a, InteractivityMessageType.RoomChannelRole.getMessageIntType(), channel);
                roomChannelIMManager.LIZIZ(channel.a, InteractivityMessageType.RoomChannelAccess.getMessageIntType(), channel);
                roomChannelIMManager.LIZIZ(channel.a, InteractivityMessageType.RoomChannelSystem.getMessageIntType(), channel);
                roomChannelIMManager.LIZIZ(channel.a, InteractivityMessageType.RoomChannelChat.getMessageIntType(), channel);
                roomChannelIMManager.LIZIZ(channel.a, InteractivityMessageType.RoomChannelEmojiChat.getMessageIntType(), channel);
                roomChannelIMManager.LIZIZ(channel.a, InteractivityMessageType.RoomChannelState.getMessageIntType(), channel);
                roomChannelIMManager.LIZIZ(channel.a, InteractivityMessageType.RoomChannelSocialGroup.getMessageIntType(), channel);
                roomChannelIMManager.LIZIZ(channel.a, InteractivityMessageType.RoomChannelGift.getMessageIntType(), channel);
                roomChannelIMManager.LIZIZ(channel.a, InteractivityMessageType.RoomChannelSecretChatStatus.getMessageIntType(), channel);
                if (chatChannelManager.d.LJI) {
                    roomChannelIMManager.LIZIZ(channel.a, InteractivityMessageType.RoomChannelInteractivityEmojiChat.getMessageIntType(), channel);
                }
                channel.C = (C1580610r7o) chatChannelManager.o.LIZJ(channel.a, AFLambdaS330S0000000_32.get$arr$(311));
                channel.A.LIZJ(Boolean.valueOf(channel.LJIJI()));
                if (!channel.j && (c1580610r7o = channel.C) != null && (wRDSSettingItem = (WRDSSettingItem) c1580610r7o.c.LIZ(c1580610r7o, C1580610r7o.d[0])) != null && (observable = wRDSSettingItem.LJ) != 0 && (disposableSubscribe2 = observable.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(channel, 555), 278))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe2, channel.q);
                }
                PublishSubject publishSubjectLIZ = channel.p.LIZ();
                if (publishSubjectLIZ != null && (disposableSubscribe = publishSubjectLIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(chatChannelManager, channel, 154), 278))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, channel.q);
                }
                RoomChannelIMManager roomChannelIMManager2 = chatChannelManager.o;
                long j3 = channel.a;
                roomChannelIMManager2.c.add(Long.valueOf(j3));
                C1579200r5X c1579200r5X = roomChannelIMManager2.f;
                LimitQueue limitQueue = c1579200r5X.c;
                ArrayList arrayList = new ArrayList();
                Iterator<E> it2 = limitQueue.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (C1579100r5N.LIZIZ((IMessage) next2) == j3) {
                        arrayList.add(next2);
                    }
                }
                List list = CollectionsKt___CollectionsKt.toList(arrayList);
                c1579200r5X.c.removeAll(list);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    c1579200r5X.b.invoke(it3.next());
                }
                roomChannelIMManager2.b.LIZIZ(roomChannelIMManager2.c);
                return channel;
            }
        }
        return channel;
    }
}
