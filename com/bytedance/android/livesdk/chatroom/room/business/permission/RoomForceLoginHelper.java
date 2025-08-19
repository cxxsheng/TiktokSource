package com.bytedance.android.livesdk.chatroom.room.business.permission;

import X.AbstractC904960ZVj;
import X.C1295704vQ;
import X.C1423605ax;
import X.C1634230sWI;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.LIVE_ROOM_FORCE_LOGIN;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public final class RoomForceLoginHelper implements IRoomForceLoginHelper {
    public static final RoomForceLoginHelper LIZ = new RoomForceLoginHelper();

    @Override // com.bytedance.android.livesdk.chatroom.room.business.permission.IRoomForceLoginHelper
    public final boolean enableForceLogin() {
        Boolean value = LIVE_ROOM_FORCE_LOGIN.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, io.reactivex.disposables.CompositeDisposable] */
    @Override // com.bytedance.android.livesdk.chatroom.room.business.permission.IRoomForceLoginHelper
    public final void invokeLogin(Context context, AbstractC904960ZVj abstractC904960ZVj) {
        InterfaceC918970Zue interfaceC918970Zue;
        Disposable disposableLIZJ;
        if (context == null) {
            RxBus.LIZJ().LIZ(new LiveEvent(59));
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CompositeDisposable();
        IMiddlewareUserCenter iMiddlewareUserCenterLIZIZ = C1423605ax.LIZIZ();
        MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
        builder.setEnterFrom("enter_login");
        builder.setFromType(-1);
        Observable<IBaseUser> observableLogin = iMiddlewareUserCenterLIZIZ.login(context, builder.build());
        if (observableLogin != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLogin.as(C1634230sWI.LJ(C1295704vQ.LIZIZ(context)))) != null && (disposableLIZJ = interfaceC918970Zue.LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(abstractC904960ZVj, (AbstractC904960ZVj) objectRef, (Ref.ObjectRef<CompositeDisposable>) 56), 211), new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(objectRef, (Ref.ObjectRef<CompositeDisposable>) 80), 211))) != null) {
            CompositeDisposable compositeDisposable = (CompositeDisposable) objectRef.element;
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableLIZJ);
            }
            UtilityKotlinExtentionsKt.LJIIZILJ(4000L, false, false, AFLambdaS299S0000000_3.get$arr$(158));
            return;
        }
        RxBus.LIZJ().LIZ(new LiveEvent(59));
    }
}
