package com.bytedance.android.livesdk.chatroom.helper;

import X.C04YF;
import X.InterfaceC1162204Zt;
import X.InterfaceC956450at6;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS889S0100000_5;

/* loaded from: classes51.dex */
public final class LiveRoomEnvProvider implements InterfaceC956450at6 {
    public final DataCenter LIZ;
    public final Long LIZIZ;
    public final HashMap<String, Object> LIZJ = new HashMap<>();
    public final HashMap<String, Object> LIZLLL = new HashMap<>();
    public final HashMap<String, Object> LJ = new HashMap<>();
    public final HashMap<String, Object> LJFF = new HashMap<>();
    public final CompositeDisposable LJI = new CompositeDisposable();

    @Override // X.InterfaceC956450at6
    public final HashMap<String, Object> LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC956450at6
    public final void clear() {
        this.LJI.clear();
    }

    @Override // X.InterfaceC956450at6
    public final void LIZ() {
        long jLongValue;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        Disposable disposableSubscribe3;
        this.LIZJ.put("room", this.LIZLLL);
        this.LIZJ.put("user", this.LJ);
        this.LIZJ.put("anchor", this.LJFF);
        C04YF c04yf = MiddlewareRoomContext.y8;
        DataCenter dataCenter = this.LIZ;
        Long l = this.LIZIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(jLongValue, dataCenter);
        if (middlewareRoomContextLIZ == null) {
            return;
        }
        InterfaceC1162204Zt<Room> room = middlewareRoomContextLIZ.getRoom();
        Observable<Room> observableStartWith = room.onValueChanged().startWith((Observable<Room>) room.getValue());
        if (observableStartWith != null && (disposableSubscribe3 = observableStartWith.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 88), 16))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.LJI);
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJJJZI = middlewareRoomContextLIZ.LJJJJZI();
        Observable<Boolean> observableStartWith2 = interfaceC1162204ZtLJJJJZI.onValueChanged().startWith((Observable<Boolean>) interfaceC1162204ZtLJJJJZI.getValue());
        if (observableStartWith2 != null && (disposableSubscribe2 = observableStartWith2.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 89), 16))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LJI);
        }
        InterfaceC1162204Zt<User> user = middlewareRoomContextLIZ.getUser();
        Observable<User> observableStartWith3 = user.onValueChanged().startWith((Observable<User>) user.getValue());
        if (observableStartWith3 != null && (disposableSubscribe = observableStartWith3.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 90), 16))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJI);
        }
    }

    public LiveRoomEnvProvider(Long l, DataCenter dataCenter) {
        this.LIZ = dataCenter;
        this.LIZIZ = l;
    }
}
