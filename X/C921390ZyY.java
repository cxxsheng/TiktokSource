package X;

import Y.ACallableS117S0200000_22;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager;
import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0ZyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C921390ZyY implements Function2<Object, Integer, Unit> {
    public final /* synthetic */ ILiveRoomBackendUtils a;
    public final /* synthetic */ C921370ZyW b;

    public C921390ZyY(C921370ZyW c921370ZyW, ILiveRoomBackendUtils iLiveRoomBackendUtils) {
        this.b = c921370ZyW;
        this.a = iLiveRoomBackendUtils;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(Object obj, Integer num) {
        if (!(obj instanceof BackendData)) {
            MiddlewareRoomContext middlewareRoomContextMm1 = MiddlewareRoomContext.Mm1(this.b.c);
            BackendGeneratedData backendGeneratedData = new BackendGeneratedData();
            backendGeneratedData.roomId = this.b.c;
            if (middlewareRoomContextMm1 != null) {
                middlewareRoomContextMm1.j50().setValue(backendGeneratedData);
                middlewareRoomContextMm1.f6249X.onNext(backendGeneratedData);
            } else {
                Lazy<PreEnterRoomManager> lazy = PreEnterRoomManager.LJII;
                MutableLiveData<BackendGeneratedData> mutableLiveData = C919500ZvV.LIZ().LIZLLL;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(backendGeneratedData);
                }
            }
            return Unit.INSTANCE;
        }
        this.b.H = new CompositeDisposable();
        this.b.H.add(Single.fromCallable(new ACallableS117S0200000_22(obj, this, 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22(this, 47), new Consumer<Throwable>() { // from class: X.01kL
            @Override // io.reactivex.functions.Consumer
            public final void accept(Throwable th) {
                String message;
                Throwable th2 = th;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("generateBackendWrapperData error: ");
                sb.append(th2);
                if (StringBuilderCache.release(sb) != null) {
                    message = th2.getMessage();
                } else {
                    message = "null";
                }
                ALogger.i("EnterRoomController", message);
            }
        }));
        return null;
    }
}
