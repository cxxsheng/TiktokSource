package com.bytedance.android.livesdk.admin.presenter;

import X.C07IJ;
import X.C07IR;
import X.C1486070ofK;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1881607Il;
import X.C288390BBy;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.admin.api.AdminApi2;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS74S0110000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AdminPresenter {
    public final C07IR LIZ;

    public AdminPresenter(C07IR c07ir) {
        this.LIZ = c07ir;
    }

    public final void LIZIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        C1713006gX.LIZLLL().getClass();
        Observable<C288390BBy<C1881607Il, C07IJ>> observableFetchAdministrators = ((AdminApi2) LiveClient.get().getService(AdminApi2.class)).fetchAdministrators(userId, ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getSecUserId(userId), ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LIZ.getSecUid());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableFetchAdministrators.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 151), 73), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 152), 73));
    }

    public final void LIZ(long j, final String userId, String str, String anchorId, String enterMethod, final boolean z) {
        int i;
        User owner;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        String secUid = null;
        if (currentRoom != null && (owner = currentRoom.getOwner()) != null && UserIdCompat.Companion.compareEqual(owner.getIdStr(), anchorId)) {
            secUid = owner.getSecUid();
        }
        C1713006gX.LIZLLL().getClass();
        AdminApi2 adminApi2 = (AdminApi2) LiveClient.get().getService(AdminApi2.class);
        if (z) {
            i = 3;
        } else {
            i = 2;
        }
        Observable<C941030aUE<Object>> observableUpdateAdmin = adminApi2.updateAdmin(i, userId, str, anchorId, secUid, j, "room", enterMethod);
        Intrinsics.checkNotNullExpressionValue(observableUpdateAdmin, "updateAdmin(...)");
        Observable<C941030aUE<Object>> observableSubscribeOn = observableUpdateAdmin.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS91S0100000_3((Function1) new Function1<C941030aUE<Object>, Unit>() { // from class: com.bytedance.android.livesdk.admin.presenter.AdminPresenter$admin$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<Object> c941030aUE) {
                User user = new User();
                user.setIdStr(userId);
                C07IR c07ir = this.LIZ;
                if (c07ir != null) {
                    c07ir.LLFF(user, z);
                }
                return Unit.INSTANCE;
            }
        }, 73), new AConsumerS91S0100000_3((Function1) new ALambdaS74S0110000_3(this, z, 4), 73));
    }
}
