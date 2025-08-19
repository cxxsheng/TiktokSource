package com.bytedance.android.livesdk.interactivity.api.chatchannel.utils;

import X.AbstractC1443570nYm;
import X.C07QX;
import X.C0AQ5;
import X.C1578090r3k;
import X.C1578490r4O;
import X.C1578850r4y;
import X.C1578880r51;
import X.C1578890r52;
import X.C1579400r5r;
import X.C1579790r6U;
import X.C941030aUE;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1578860r4z;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1580710r7y;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.api.IUserHonor;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.RoomChatChannelCreator;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS110S0400000_32;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChatChannelCreator implements InterfaceC1578860r4z, C07QX, Observer<KVData> {
    public final RoomContext a;
    public final DataCenter b;
    public final Context c;
    public CompositeDisposable d;
    public Disposable e;
    public Long f;
    public Long g;
    public Long h;
    public Long i;
    public Long j;
    public Long k;
    public boolean l;

    @Override // X.InterfaceC1578860r4z
    public final void D1(long j) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void Mb() {
    }

    @Override // X.InterfaceC1578860r4z
    public final void P6() {
    }

    @Override // X.InterfaceC1578860r4z
    public final void V8(long j) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void h0(long j) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void u2() {
    }

    @Override // X.C07QX
    public final void LIZ() {
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = LIZIZ();
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.kl0();
        }
        this.b.removeObserver(this);
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.l = false;
    }

    public final InterfaceC1579000r5D LIZIZ() {
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epMS;
        InterfaceC1580710r7y interfaceC1580710r7yLIZ = C1578490r4O.LIZ(this.a);
        if (interfaceC1580710r7yLIZ != null && (interfaceC1702406epMS = interfaceC1580710r7yLIZ.MS()) != null) {
            return interfaceC1702406epMS.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1578860r4z
    public final void Dg(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void F0(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void S9(List<? extends InterfaceC1579180r5V> channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
    }

    @Override // X.InterfaceC1578860r4z
    public final void af(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void f3(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void i6(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void p6(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void L1(long j) {
        Long l = this.f;
        if (l != null && j == l.longValue()) {
            C1578850r4y.LIZIZ("quit failed while quit and join");
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
        }
    }

    public final void LIZJ(long j) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Disposable disposableSubscribe;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && !interfaceC1485280oe3User.isLogin()) {
            Bundle bundle = new Bundle();
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                Context context = this.c;
                MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                builder.setEnterFrom("");
                builder.setBundle(bundle);
                Observable<IBaseUser> observableLogin = iMiddlewareUserCenterUser.login(context, builder.build());
                if (observableLogin != null && (disposableSubscribe = observableLogin.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(this, j, 14), 259), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(153), 259))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.d);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = LIZIZ();
        if (interfaceC1579000r5DLIZIZ == null) {
            return;
        }
        interfaceC1579000r5DLIZIZ.EY0(j);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IUser iUser;
        InterfaceC1702406ep<Integer> interfaceC1702406epK70;
        int level;
        InterfaceC1702406ep<Long> interfaceC1702406epMl;
        long followerCount;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1741164106 && key.equals("data_user_in_room") && (iUser = (IUser) kVData.getData()) != null) {
            InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
            if (interfaceC1583400rCJLJ != null && (interfaceC1702406epMl = interfaceC1583400rCJLJ.ml()) != null) {
                IFollowInfo followInfoExt = iUser.getFollowInfoExt();
                if (followInfoExt != null) {
                    followerCount = followInfoExt.getFollowerCount();
                } else {
                    followerCount = 0;
                }
                interfaceC1702406epMl.LIZLLL(Long.valueOf(followerCount));
            }
            InterfaceC1583400rCJ interfaceC1583400rCJLJ2 = C1578090r3k.LJ();
            if (interfaceC1583400rCJLJ2 != null && (interfaceC1702406epK70 = interfaceC1583400rCJLJ2.k70()) != null) {
                IUserHonor userHonor = iUser.getUserHonor();
                if (userHonor != null) {
                    level = userHonor.getLevel();
                } else {
                    level = 0;
                }
                interfaceC1702406epK70.LIZLLL(Integer.valueOf(level));
            }
        }
    }

    public final void LIZLLL(Room room) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(room, "room");
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.d = new CompositeDisposable();
        InterfaceC1162704Zy<Room> interactionDataPrepared = this.a.getInteractionDataPrepared();
        if (interactionDataPrepared.getValue() != null) {
            Object model = ModelXCastToKt.toModel(interactionDataPrepared.getValue());
            Intrinsics.checkNotNull(model);
            LJFF((Room) model);
        } else {
            Disposable disposableSubscribe = interactionDataPrepared.onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS475S0200000_2(this, (RoomChatChannelCreator) interactionDataPrepared, (InterfaceC1162704Zy<Room>) 11), 259));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.d);
            }
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && !interfaceC1485280oe3User.isLogin()) {
            this.e = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 486), 259));
        }
    }

    public final void LJFF(Room room) {
        RoomRetrofitApi roomRetrofitApi;
        Observable<C941030aUE<Room>> roomInfoByScene;
        Observable<R> map;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        RoomContext roomContext = this.a;
        InterfaceC1580710r7y interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContext);
        if (interfaceC1580710r7yLIZ == null || this.l) {
            return;
        }
        ALambdaS110S0400000_32 aLambdaS110S0400000_32 = new ALambdaS110S0400000_32(room, roomContext, this, interfaceC1580710r7yLIZ, 4);
        C0AQ5 c0aq5 = room.roomChannel;
        boolean z = true;
        if (c0aq5 != null && c0aq5.LIZ == 1) {
            aLambdaS110S0400000_32.invoke(c0aq5);
            return;
        }
        RoomAuthStatus roomAuthStatus = room.mRoomAuthStatus;
        if (roomAuthStatus == null || !roomAuthStatus.isEnableRoomChannel()) {
            z = false;
        }
        if (z) {
            LiveClient liveClient = LiveClient.get();
            if (liveClient != null && (roomRetrofitApi = (RoomRetrofitApi) liveClient.getService(RoomRetrofitApi.class)) != null && (roomInfoByScene = roomRetrofitApi.getRoomInfoByScene(room.getId(), "enter_room_channel")) != null && (map = roomInfoByScene.map(new AFunctionS464S0100000_32((Function1) AFLambdaS357S0000000_5.get$arr$(58), 21))) != 0 && (observableSubscribeOn = map.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                RxUtilKt.LIZIZ(observableObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS889S0100000_5(aLambdaS110S0400000_32, (Function1<? super IBaseUser, Unit>) 110), 259), new AConsumerS119S0100000_32((Function1) new ALambdaS889S0100000_5(aLambdaS110S0400000_32, (Function1<? super IBaseUser, Unit>) 111), 259)), this.d);
                return;
            } else {
                aLambdaS110S0400000_32.invoke(null);
                return;
            }
        }
        aLambdaS110S0400000_32.invoke(null);
    }

    @Override // X.InterfaceC1578860r4z
    public final void F1(long j, C1578880r51 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC1578860r4z
    public final void Vc(InterfaceC1579180r5V channel, C1579400r5r c1579400r5r) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void Vf(InterfaceC1579180r5V channel, int i) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void Ab(long j, C1578890r52 response) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(response, "response");
        Long l = this.f;
        if (l != null && j == l.longValue()) {
            this.f = null;
            Long l2 = this.g;
            if (l2 != null) {
                long jLongValue2 = l2.longValue();
                this.g = null;
                LIZJ(jLongValue2);
                return;
            }
            Long l3 = this.h;
            if (l3 != null) {
                long jLongValue3 = l3.longValue();
                InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = LIZIZ();
                if (interfaceC1579000r5DLIZIZ != null) {
                    Long l4 = this.i;
                    if (l4 != null) {
                        jLongValue = l4.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    interfaceC1579000r5DLIZIZ.jE0(jLongValue3, jLongValue, this.j, this.k);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1578860r4z
    public final void Bb(long j, Throwable th) {
        ApiServerException apiServerException;
        String prompt;
        PropertyOwner propertyOwnerX3;
        AbstractC1443570nYm abstractC1443570nYm;
        InterfaceC1579180r5V interfaceC1579180r5V;
        Long lValueOf;
        boolean z = th instanceof ApiServerException;
        if (z) {
            ApiException apiException = (ApiException) th;
            if (apiException != null && apiException.getErrorCode() == 4003129) {
                InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = LIZIZ();
                if (interfaceC1579000r5DLIZIZ != null && (propertyOwnerX3 = interfaceC1579000r5DLIZIZ.x3()) != null && (abstractC1443570nYm = (AbstractC1443570nYm) propertyOwnerX3.c) != null && (interfaceC1579180r5V = (InterfaceC1579180r5V) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null && (lValueOf = Long.valueOf(interfaceC1579180r5V.getChannelId())) != null) {
                    LJ(this, lValueOf.longValue(), Long.valueOf(j), null, null, null, null, 60);
                    return;
                }
                C1578850r4y.LIZIZ("join failed because hasJoinChannel is true. but no channelId available");
                this.f = null;
                this.g = null;
                return;
            }
            if (!z || (apiServerException = (ApiServerException) th) == null || (prompt = apiServerException.getPrompt()) == null) {
                return;
            }
            ToastUtil.centerToast(prompt);
        }
    }

    public RoomChatChannelCreator(RoomContext roomContext, DataCenter dataCenter, Context context) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = roomContext;
        this.b = dataCenter;
        this.c = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // X.InterfaceC1578860r4z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M4(long r21, long r23, java.lang.Long r25, java.lang.Long r26, java.lang.Throwable r27) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.RoomChatChannelCreator.M4(long, long, java.lang.Long, java.lang.Long, java.lang.Throwable):void");
    }

    public static void LJ(final RoomChatChannelCreator roomChatChannelCreator, final long j, Long l, Long l2, Long l3, Long l4, Long l5, int i) {
        final Long l6 = l4;
        final Long l7 = l3;
        final Long l8 = l2;
        final Long l9 = l;
        final Long l10 = null;
        if ((i & 2) != 0) {
            l9 = null;
        }
        if ((i & 4) != 0) {
            l8 = null;
        }
        if ((i & 8) != 0) {
            l7 = null;
        }
        if ((i & 16) != 0) {
            l6 = null;
        }
        if ((i & 32) == 0) {
            l10 = l5;
        }
        roomChatChannelCreator.getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder(roomChatChannelCreator.c, 0);
        builder.LIZ.LIZ = 4;
        builder.LJ(2.0f);
        builder.LJFF(R.string.__res_0x7f11933d);
        builder.LIZIZ(1, R.string.__res_0x7f11933e, new DialogInterface.OnClickListener() { // from class: X.0r7Y
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZIZ(0, R.string.__res_0x7f11933f, new DialogInterface.OnClickListener() { // from class: X.0r7X
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.a.f = Long.valueOf(j);
                RoomChatChannelCreator roomChatChannelCreator2 = this.a;
                roomChatChannelCreator2.g = l9;
                roomChatChannelCreator2.h = l8;
                roomChatChannelCreator2.i = l7;
                roomChatChannelCreator2.j = l6;
                roomChatChannelCreator2.k = l10;
                InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = roomChatChannelCreator2.LIZIZ();
                if (interfaceC1579000r5DLIZIZ != null) {
                    interfaceC1579000r5DLIZIZ.J31(j);
                }
                dialogInterface.dismiss();
            }
        });
        builder.LIZ.LJIIJ = false;
        builder.LJII();
    }
}
