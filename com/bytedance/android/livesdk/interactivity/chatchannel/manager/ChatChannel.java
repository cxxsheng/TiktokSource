package com.bytedance.android.livesdk.interactivity.chatchannel.manager;

import X.AbstractC1443570nYm;
import X.C0ATI;
import X.C1443580nYn;
import X.C1578850r4y;
import X.C1579190r5W;
import X.C1579610r6C;
import X.C1579620r6D;
import X.C1579780r6T;
import X.C1579790r6U;
import X.C1580610r7o;
import X.C1621630sBy;
import X.C266750AQs;
import X.C636650OrM;
import X.C936980aNh;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1579480r5z;
import X.InterfaceC1579550r66;
import X.InterfaceC1579560r67;
import X.InterfaceC1579600r6B;
import X.InterfaceC925620a5N;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.api.RoomChannelRetrofitApi;
import com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue;
import com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelRtcExtInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannel implements InterfaceC1579180r5V, OnMessageListener, ILiveChatChannelLogger, OnFirstRequestMessageListener {
    public static final String D = C1621630sBy.LJJIII(R.string.__res_0x7f11ae41);
    public final PropertyOwner<Boolean> A;
    public final PropertyOwner<String> B;
    public C1580610r7o C;
    public final long a;
    public final long b;
    public long c;
    public final RoomChannelRtcExtInfo d;
    public final long e;
    public final long f;
    public long g;
    public final C0ATI h;
    public final C266750AQs i;
    public final boolean j;
    public final boolean k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final List<User> f6595m;
    public final boolean n;
    public InterfaceC1579000r5D o;
    public final C1579610r6C p;
    public final CompositeDisposable q;
    public boolean r;
    public final PropertyOwner<AbstractC1443570nYm<RoomChannelRtcExtInfo>> s;

    /* renamed from: t, reason: collision with root package name */
    public final PropertyOwner<Boolean> f6596t;
    public final PropertyOwner<String> u;
    public final PropertyOwner<Long> v;
    public final PropertyOwner<User> w;
    public final PropertyOwner<List<User>> x;
    public final PropertyOwner<Boolean> y;
    public final PropertyOwner<Boolean> z;

    public ChatChannel() {
        throw null;
    }

    @Override // X.InterfaceC1579180r5V
    public final String LIZIZ() {
        return this.l;
    }

    @Override // X.InterfaceC1579180r5V
    public final long LIZLLL() {
        return this.f;
    }

    @Override // X.InterfaceC1579180r5V
    public final long LJII() {
        return this.c;
    }

    @Override // X.InterfaceC1579180r5V
    public final C0ATI LJIIIIZZ() {
        return this.h;
    }

    @Override // X.InterfaceC1579180r5V
    public final long LJIIIZ() {
        return this.g;
    }

    @Override // X.InterfaceC1579180r5V
    public final PropertyOwner<String> LJIIJJI() {
        return this.B;
    }

    @Override // X.InterfaceC1579180r5V
    public final long LJIIL() {
        return this.e;
    }

    @Override // X.InterfaceC1579180r5V
    public final C266750AQs LJIILIIL() {
        return this.i;
    }

    @Override // X.InterfaceC1579180r5V
    public final boolean LJIILJJIL() {
        return this.j;
    }

    @Override // X.InterfaceC1579180r5V
    public final boolean LJIIZILJ() {
        return this.k;
    }

    @Override // X.InterfaceC1579180r5V
    public final C1579610r6C LJIL() {
        return this.p;
    }

    @Override // X.InterfaceC1579180r5V, X.InterfaceC2381851I5s
    public final long getChannelId() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger
    public final long getLogChannelId() {
        return this.a;
    }

    @Override // X.InterfaceC1579180r5V
    public final long getMaxMemberCount() {
        return this.b;
    }

    @Override // X.InterfaceC1579180r5V, X.InterfaceC2381851I5s
    public final PropertyOwner LIZ() {
        PropertyOwner<Boolean> propertyOwner = this.f6596t;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // X.InterfaceC1579180r5V
    public final PropertyOwner LIZJ() {
        PropertyOwner<Boolean> propertyOwner = this.z;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // X.InterfaceC1579180r5V
    public final PropertyOwner LJ() {
        PropertyOwner<List<User>> propertyOwner = this.x;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // X.InterfaceC1579180r5V
    public final PropertyOwner LJIILL() {
        PropertyOwner<Boolean> propertyOwner = this.y;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // X.InterfaceC1579180r5V
    public final void LJIJ() {
        this.c = 0L;
    }

    @Override // X.InterfaceC1579180r5V
    public final PropertyOwner LJIJJLI() {
        PropertyOwner<Boolean> propertyOwner = this.A;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // X.InterfaceC1579180r5V
    public final PropertyOwner getChannelName() {
        PropertyOwner<String> propertyOwner = this.u;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // X.InterfaceC1579180r5V, X.InterfaceC2381851I5s
    public final PropertyOwner getMemberCount() {
        PropertyOwner<Long> propertyOwner = this.v;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // X.InterfaceC1579180r5V
    public final PropertyOwner getOwner() {
        PropertyOwner<User> propertyOwner = this.w;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // X.InterfaceC1579180r5V
    public final PropertyOwner getRtcInfo() {
        PropertyOwner<AbstractC1443570nYm<RoomChannelRtcExtInfo>> propertyOwner = this.s;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger
    public final String getLogChannelName() {
        PropertyOwner<String> propertyOwner = this.u;
        propertyOwner.getClass();
        return propertyOwner.c;
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger
    public final boolean getLogIsChannelOwner() {
        PropertyOwner<Boolean> propertyOwner = this.f6596t;
        propertyOwner.getClass();
        return propertyOwner.c.booleanValue();
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger
    public final long getLogMemberCount() {
        PropertyOwner<Long> propertyOwner = this.v;
        propertyOwner.getClass();
        return propertyOwner.c.longValue();
    }

    @Override // X.InterfaceC2381851I5s
    public final PropertyOwner getOwnerExt() {
        PropertyOwner<User> propertyOwner = this.w;
        propertyOwner.getClass();
        Intrinsics.checkNotNull(propertyOwner, "null cannot be cast to non-null type com.bytedance.android.live.core.arch.mvvm.Property<com.bytedance.android.live.base.model.user.IBaseUser>");
        return propertyOwner;
    }

    @Override // X.InterfaceC1579180r5V
    public final boolean LJFF() {
        if (this.f6596t.c.booleanValue() && this.n) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger
    public final String LJIILLIIL() {
        PropertyOwner<User> propertyOwner = this.w;
        propertyOwner.getClass();
        String idStr = propertyOwner.c.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        return idStr;
    }

    @Override // com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger
    public final String getLogChannelOwnerSecUid() {
        PropertyOwner<User> propertyOwner = this.w;
        propertyOwner.getClass();
        String secUid = propertyOwner.c.getSecUid();
        if (secUid == null) {
            return "";
        }
        return secUid;
    }

    @Override // X.InterfaceC1579180r5V
    public final boolean LJIJI() {
        if (!this.f6596t.c.booleanValue()) {
            if (this.k && this.A.c.booleanValue() && !this.j) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1579180r5V
    public final void LJIJJ() {
        InterfaceC1579000r5D interfaceC1579000r5D;
        C1579190r5W config;
        InterfaceC1579000r5D interfaceC1579000r5D2 = this.o;
        if ((interfaceC1579000r5D2 != null && (config = interfaceC1579000r5D2.getConfig()) != null && !config.LJIIIIZZ) || !this.r || C1579790r6U.LIZIZ(this.s.c) != null || (interfaceC1579000r5D = this.o) == null) {
            return;
        }
        this.r = false;
        RoomChannelRetrofitApi roomChannelRetrofitApiApi = interfaceC1579000r5D.api();
        long roomId = interfaceC1579000r5D.getRoomId();
        long j = this.a;
        String idStr = this.w.c.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        RxUtilKt.LIZIZ(roomChannelRetrofitApiApi.getRtcInfo(roomId, 2, j, idStr).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 556), 278), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 557), 278)), this.q);
    }

    @Override // X.InterfaceC1579180r5V
    public final void LJI(long j) {
        this.g = j;
    }

    @Override // X.InterfaceC1579180r5V
    public final void LJIIJ(InterfaceC1579000r5D manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(this, "channel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove item success, channelInfo is ");
        sb.append(C1578850r4y.LIZ(this));
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        C1579610r6C c1579610r6C = this.p;
        c1579610r6C.getClass();
        InterfaceC925620a5N interfaceC925620a5NLIZJ = C936980aNh.LIZJ();
        if (interfaceC925620a5NLIZJ != null) {
            interfaceC925620a5NLIZJ.i("MessageListManager", "MessageListManager dispose");
        }
        c1579610r6C.g.dispose();
        QmiHandler.removeMessages2(c1579610r6C.b, 20113);
        c1579610r6C.h.set(false);
        this.q.dispose();
        manager.gF().removeMessageListener(this);
        this.o = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0123  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r8) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0026 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFirstMessage(java.util.List<com.ss.ugc.live.sdk.message.data.IMessage> r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel.onFirstMessage(java.util.List, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [X.0r60] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0r68] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0r6A] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0OrR] */
    public ChatChannel(long j, String token, long j2, long j3, RoomChannelRtcExtInfo roomChannelRtcExtInfo, long j4, long j5, C0ATI c0ati, C266750AQs c266750AQs, boolean z, boolean z2, RoomChannelRtcExtInfo roomChannelRtcExtInfo2, boolean z3, String channelName, String str, long j6, List topUserList, User ownerUser, boolean z4, boolean z5) {
        Object c1579780r6T;
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(topUserList, "topUserList");
        Intrinsics.checkNotNullParameter(ownerUser, "ownerUser");
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = roomChannelRtcExtInfo;
        this.e = j4;
        this.f = j5;
        this.g = 0L;
        this.h = c0ati;
        this.i = c266750AQs;
        this.j = z;
        this.k = z2;
        this.l = str;
        this.f6595m = topUserList;
        this.n = z5;
        final ?? r7 = new InterfaceC1579550r66() { // from class: X.0r68
            @Override // X.InterfaceC1579550r66
            public final void LIZ() {
            }

            @Override // X.InterfaceC1579550r66
            public final void getMaxCount() {
            }
        };
        final ?? r9 = new InterfaceC1579600r6B() { // from class: X.0OrR
            @Override // X.InterfaceC1579600r6B
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1579600r6B
            public final int LIZ() {
                boolean z6 = C636650OrM.LIZ;
                return C636650OrM.LJIIL;
            }

            @Override // X.InterfaceC1579600r6B
            public final int getMaxCount() {
                boolean z6 = C636650OrM.LIZ;
                return C636650OrM.LJIIJJI;
            }
        };
        final ?? r8 = new Object() { // from class: X.0r6A
        };
        final List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1579560r67() { // from class: X.0r62
            public final LimitQueue LIZ = new LimitQueue(50);

            @Override // X.InterfaceC1579560r67
            public final boolean LIZ(InterfaceC1579640r6F data) {
                Intrinsics.checkNotNullParameter(data, "data");
                long id = data.getId();
                boolean z6 = data instanceof AbstractViewOnClickListenerC1579690r6K;
                if (z6 && this.LIZ.contains(Long.valueOf(id))) {
                    return true;
                }
                long id2 = data.getId();
                if (z6) {
                    AbstractViewOnClickListenerC1579690r6K abstractViewOnClickListenerC1579690r6K = (AbstractViewOnClickListenerC1579690r6K) data;
                    if ((abstractViewOnClickListenerC1579690r6K.LJFF() || abstractViewOnClickListenerC1579690r6K.b) && id2 != -1) {
                        this.LIZ.add(Long.valueOf(id2));
                        return false;
                    }
                    return false;
                }
                return false;
            }
        }, new InterfaceC1579560r67() { // from class: X.0r61
            public final LimitQueue LIZ = new LimitQueue(512);

            @Override // X.InterfaceC1579560r67
            public final boolean LIZ(InterfaceC1579640r6F message) {
                Intrinsics.checkNotNullParameter(message, "message");
                long id = message.getId();
                if (id == -1) {
                    return false;
                }
                boolean zContains = this.LIZ.contains(Long.valueOf(id));
                if (zContains) {
                    return true;
                }
                this.LIZ.add(Long.valueOf(id));
                return zContains;
            }
        });
        boolean z6 = C636650OrM.LIZ;
        final C1579620r6D c1579620r6D = new C1579620r6D();
        this.p = new C1579610r6C(new InterfaceC1579480r5z() { // from class: X.0r60
            @Override // X.InterfaceC1579480r5z
            public final InterfaceC1579600r6B LIZ() {
                return r9;
            }

            @Override // X.InterfaceC1579480r5z
            public final InterfaceC1579550r66 LIZIZ() {
                return r7;
            }

            @Override // X.InterfaceC1579480r5z
            public final C1579620r6D LIZJ() {
                return c1579620r6D;
            }

            @Override // X.InterfaceC1579480r5z
            public final C1579590r6A LIZLLL() {
                return r8;
            }

            @Override // X.InterfaceC1579480r5z
            public final List<InterfaceC1579560r67> getInterceptors() {
                return listMutableListOf;
            }
        });
        this.q = new CompositeDisposable();
        this.r = true;
        if (roomChannelRtcExtInfo2 != null) {
            c1579780r6T = new C1579780r6T(roomChannelRtcExtInfo2);
        } else {
            c1579780r6T = C1443580nYn.LIZ;
        }
        this.s = new PropertyOwner<>(c1579780r6T);
        this.f6596t = new PropertyOwner<>(Boolean.valueOf(z3));
        this.u = new PropertyOwner<>(channelName);
        this.v = new PropertyOwner<>(Long.valueOf(j6));
        this.w = new PropertyOwner<>(ownerUser);
        this.x = new PropertyOwner<>(topUserList);
        this.y = new PropertyOwner<>(Boolean.valueOf(z4));
        this.z = new PropertyOwner<>(Boolean.FALSE);
        this.A = new PropertyOwner<>(Boolean.TRUE);
        this.B = new PropertyOwner<>("");
    }
}
