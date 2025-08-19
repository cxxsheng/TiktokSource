package X;

import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS5S0100200_6;

/* renamed from: X.0CFJ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFJ {
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public boolean LIZIZ;

    public final void LIZ(int i, long j) {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).updateLinkerPosition(value.getId(), value.getId(), j, i).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(78), 4)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS5S0100200_6(this, j, jCurrentTimeMillis, 0), 118), new AConsumerS94S0100000_6((Function1) new ALambdaS5S0100200_6(this, j, jCurrentTimeMillis, 1), 118)));
    }
}
