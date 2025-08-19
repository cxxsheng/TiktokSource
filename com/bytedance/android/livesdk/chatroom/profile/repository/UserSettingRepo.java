package com.bytedance.android.livesdk.chatroom.profile.repository;

import X.C04YG;
import X.C0AI0;
import X.C1713006gX;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import Y.AConsumerS90S0100000_2;
import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "资料卡已迁移，profile目录中代码废弃")
/* loaded from: classes23.dex */
public final class UserSettingRepo {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[PHI: r11
      0x0045: PHI (r11v1 long) = (r11v0 long), (r11v3 long), (r11v3 long) binds: [B:12:0x0033, B:14:0x003d, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(kotlin.jvm.functions.Function1 r19, boolean r20) {
        /*
            r18 = this;
            java.lang.String r0 = "updateUICallback"
            r4 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.04YG r1 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0 = 3
            r6 = 0
            r11 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r1, r6, r11, r0)
            if (r0 == 0) goto La8
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto La8
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
        L1f:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            if (r0 == 0) goto L33
            X.0oe3 r0 = r0.user()
            if (r0 == 0) goto L33
            java.lang.String r6 = r0.getCurrentUserIdStr()
        L33:
            if (r1 == 0) goto L45
            long r11 = r1.getRoomId()
            com.bytedance.android.live.base.model.user.User r0 = r1.getOwner()
            if (r0 == 0) goto L45
            java.lang.String r13 = r0.getIdStr()
            if (r13 != 0) goto L47
        L45:
            java.lang.String r13 = "0"
        L47:
            r3 = r20
            if (r3 == 0) goto La5
            r16 = 1
        L4d:
            X.06gX r0 = X.C1713006gX.LIZLLL()
            r0.getClass()
            com.bytedance.android.live.network.LiveClient r2 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.profile.repository.NewProfileApi> r0 = com.bytedance.android.livesdk.chatroom.profile.repository.NewProfileApi.class
            java.lang.Object r5 = r2.getService(r0)
            com.bytedance.android.livesdk.chatroom.profile.repository.NewProfileApi r5 = (com.bytedance.android.livesdk.chatroom.profile.repository.NewProfileApi) r5
            r7 = 0
            r14 = 1
            r9 = r7
            io.reactivex.Single r2 = r5.postSetting(r6, r7, r9, r11, r13, r14, r16)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Single r2 = r2.subscribeOn(r0)
            java.lang.String r0 = "subscribeOn(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            io.reactivex.Single r6 = com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LJFF(r2)
            kotlin.jvm.internal.ALambdaS34S0210000_2 r2 = new kotlin.jvm.internal.ALambdaS34S0210000_2
            r0 = 0
            r2.<init>(r3, r4, r1, r0)
            Y.AConsumerS90S0100000_2 r5 = new Y.AConsumerS90S0100000_2
            r0 = 44
            r5.<init>(r2, r0)
            kotlin.jvm.internal.ALambdaS34S0210000_2 r2 = new kotlin.jvm.internal.ALambdaS34S0210000_2
            r0 = 1
            r2.<init>(r4, r1, r3, r0)
            Y.AConsumerS90S0100000_2 r1 = new Y.AConsumerS90S0100000_2
            r0 = 44
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r6.subscribe(r5, r1)
            java.lang.String r0 = "subscribe(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = r18
            io.reactivex.disposables.CompositeDisposable r0 = r0.LIZ
            r0.add(r1)
            return
        La5:
            r16 = 2
            goto L4d
        La8:
            r1 = r6
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.profile.repository.UserSettingRepo.LIZ(kotlin.jvm.functions.Function1, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b A[PHI: r1
      0x005b: PHI (r1v1 long) = (r1v0 long), (r1v8 long), (r1v8 long) binds: [B:19:0x0049, B:21:0x0053, B:23:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(kotlin.jvm.functions.Function1<? super X.C264480AHz, kotlin.Unit> r7, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "updateUICallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0 = 3
            r5 = 0
            r1 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r5, r1, r0)
            if (r0 == 0) goto Lb3
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto Lb3
            java.lang.Object r4 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r4 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r4
        L1d:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            if (r0 == 0) goto Lb0
            X.0oe3 r3 = r0.user()
        L2b:
            X.04QB r0 = com.bytedance.android.livesdk.TTLiveSDKContext.getHostService()
            if (r0 == 0) goto L47
            X.0ofK r0 = (X.C1486070ofK) r0
            X.0oe3 r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L47
            if (r3 == 0) goto L3f
            java.lang.String r5 = r3.getCurrentUserIdStr()
        L3f:
            com.bytedance.android.livesdk.user.UserCenter r0 = (com.bytedance.android.livesdk.user.UserCenter) r0
            java.lang.String r5 = r0.getSecUserId(r5)
            if (r5 != 0) goto L49
        L47:
            java.lang.String r5 = ""
        L49:
            if (r4 == 0) goto L5b
            long r1 = r4.getRoomId()
            com.bytedance.android.live.base.model.user.User r0 = r4.getOwner()
            if (r0 == 0) goto L5b
            java.lang.String r4 = r0.getIdStr()
            if (r4 != 0) goto L5d
        L5b:
            java.lang.String r4 = "0"
        L5d:
            X.06gX r0 = X.C1713006gX.LIZLLL()
            r0.getClass()
            com.bytedance.android.live.network.LiveClient r3 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.profile.repository.NewProfileApi> r0 = com.bytedance.android.livesdk.chatroom.profile.repository.NewProfileApi.class
            java.lang.Object r0 = r3.getService(r0)
            com.bytedance.android.livesdk.chatroom.profile.repository.NewProfileApi r0 = (com.bytedance.android.livesdk.chatroom.profile.repository.NewProfileApi) r0
            io.reactivex.Single r1 = r0.getSetting(r5, r1, r4)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Single r1 = r1.subscribeOn(r0)
            java.lang.String r0 = "subscribeOn(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            io.reactivex.Single r4 = com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LJFF(r1)
            kotlin.jvm.internal.ALambdaS475S0200000_2 r1 = new kotlin.jvm.internal.ALambdaS475S0200000_2
            r0 = 7
            r1.<init>(r7, r8, r0)
            Y.AConsumerS90S0100000_2 r3 = new Y.AConsumerS90S0100000_2
            r0 = 44
            r3.<init>(r1, r0)
            r0 = 43
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r2 = kotlin.jvm.internal.AFLambdaS354S0000000_2.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r2 = (kotlin.jvm.internal.AFLambdaS354S0000000_2) r2
            Y.AConsumerS90S0100000_2 r1 = new Y.AConsumerS90S0100000_2
            r0 = 44
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            java.lang.String r0 = "subscribe(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            io.reactivex.disposables.CompositeDisposable r0 = r6.LIZ
            r0.add(r1)
            return
        Lb0:
            r3 = r5
            goto L2b
        Lb3:
            r4 = r5
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.profile.repository.UserSettingRepo.LIZIZ(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    public final void LIZJ(long j, Function1 updateUICallback) {
        Room value;
        String currentUserIdStr;
        String idStr;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(updateUICallback, "updateUICallback");
        InterfaceC1485280oe3 interfaceC1485280oe3User = null;
        long roomId = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null) {
            interfaceC1485280oe3User = iUserService.user();
        }
        String str = "0";
        if (interfaceC1485280oe3User == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        if (value != null) {
            roomId = value.getRoomId();
            User owner = value.getOwner();
            if (owner != null && (idStr = owner.getIdStr()) != null) {
                str = idStr;
            }
        }
        C1713006gX.LIZLLL().getClass();
        Single<C941030aUE<C0AI0>> singleSubscribeOn = ((NewProfileApi) LiveClient.get().getService(NewProfileApi.class)).updateAnchorUserRelationSwitch(currentUserIdStr, roomId, str, 1L, j).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        Disposable disposableSubscribe = RxUtilKt.LJFF(singleSubscribeOn).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(updateUICallback, (Function1<? super Bitmap, Unit>) 74), 44), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(44), 44));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZ.add(disposableSubscribe);
    }
}
