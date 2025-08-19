package X;

import Y.ACallableS117S0200000_22;
import Y.AConsumerS277S0200000_22;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager;
import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.ErrorBackendGeneratedData;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Zyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C921460Zyf implements Function2<Object, Integer, Unit> {
    public int a;
    public int b;
    public final /* synthetic */ C921370ZyW c;

    public C921460Zyf(C921370ZyW c921370ZyW) {
        this.c = c921370ZyW;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.model.BackendGeneratedData LIZ(com.bytedance.android.livesdkapi.depend.model.live.room.BackendData r6) {
        /*
            r5 = this;
            X.0ZyW r0 = r5.c
            long r0 = r0.c
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r4 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.Mm1(r0)
            if (r4 == 0) goto L72
            X.04Zy r0 = r4.j50()
            java.lang.Object r3 = r0.getValue()
            com.bytedance.android.livesdkapi.model.BackendGeneratedData r3 = (com.bytedance.android.livesdkapi.model.BackendGeneratedData) r3
        L14:
            if (r3 != 0) goto L2b
        L16:
            com.bytedance.android.livesdkapi.model.BackendGeneratedData r3 = new com.bytedance.android.livesdkapi.model.BackendGeneratedData
            r3.<init>()
            if (r6 == 0) goto L25
            java.lang.String r0 = r6.logId
            r3.logId = r0
            java.lang.String r0 = r6.traceId
            r3.traceId = r0
        L25:
            X.0ZyW r0 = r5.c
            long r0 = r0.c
            r3.roomId = r0
        L2b:
            if (r4 == 0) goto L56
            X.04Zy r0 = r4.j50()
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L3e
            X.04Zy r0 = r4.j50()
            r0.setValue(r3)
        L3e:
            io.reactivex.subjects.BehaviorSubject<com.bytedance.android.livesdkapi.model.BackendGeneratedData> r0 = r4.f6249X
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L4b
            io.reactivex.subjects.BehaviorSubject<com.bytedance.android.livesdkapi.model.BackendGeneratedData> r0 = r4.f6249X
            r0.onNext(r3)
        L4b:
            if (r6 == 0) goto L55
            long r0 = r6.now
            r3.now = r0
            long r0 = r6.localBackendResponseTimeStamp
            r3.localBackendResponseTimeStamp = r0
        L55:
            return r3
        L56:
            kotlin.Lazy<com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager> r0 = com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager.LJII
            com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager r2 = X.C919500ZvV.LIZ()
            X.0ZyW r0 = r5.c
            long r0 = r0.c
            androidx.lifecycle.MutableLiveData r0 = r2.getPreEnterRoomBackendData(r0)
            if (r0 != 0) goto L4b
            com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager r0 = X.C919500ZvV.LIZ()
            androidx.lifecycle.MutableLiveData<com.bytedance.android.livesdkapi.model.BackendGeneratedData> r0 = r0.LIZLLL
            if (r0 == 0) goto L4b
            r0.setValue(r3)
            goto L4b
        L72:
            kotlin.Lazy<com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager> r0 = com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager.LJII
            com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager r2 = X.C919500ZvV.LIZ()
            X.0ZyW r0 = r5.c
            long r0 = r0.c
            androidx.lifecycle.MutableLiveData r0 = r2.getPreEnterRoomBackendData(r0)
            if (r0 == 0) goto L16
            java.lang.Object r3 = r0.getValue()
            com.bytedance.android.livesdkapi.model.BackendGeneratedData r3 = (com.bytedance.android.livesdkapi.model.BackendGeneratedData) r3
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C921460Zyf.LIZ(com.bytedance.android.livesdkapi.depend.model.live.room.BackendData):com.bytedance.android.livesdkapi.model.BackendGeneratedData");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(Object obj, Integer num) {
        Integer num2 = num;
        if (num2.intValue() > 0) {
            this.b = num2.intValue();
        }
        if (!(obj instanceof BackendData)) {
            return Unit.INSTANCE;
        }
        BackendData backendData = (BackendData) obj;
        if (backendData.isApiAllFailure) {
            MiddlewareRoomContext middlewareRoomContextMm1 = MiddlewareRoomContext.Mm1(this.c.c);
            if (middlewareRoomContextMm1 != null) {
                middlewareRoomContextMm1.j50().setValue(new ErrorBackendGeneratedData());
                middlewareRoomContextMm1.f6249X.onNext(new ErrorBackendGeneratedData());
            } else {
                Lazy<PreEnterRoomManager> lazy = PreEnterRoomManager.LJII;
                PreEnterRoomManager preEnterRoomManagerLIZ = C919500ZvV.LIZ();
                ErrorBackendGeneratedData errorBackendGeneratedData = new ErrorBackendGeneratedData();
                MutableLiveData<BackendGeneratedData> mutableLiveData = preEnterRoomManagerLIZ.LIZLLL;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(errorBackendGeneratedData);
                }
            }
            return Unit.INSTANCE;
        }
        this.c.H = new CompositeDisposable();
        this.c.H.add(Single.fromCallable(new ACallableS117S0200000_22(backendData, this, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS277S0200000_22(this, backendData, 0), new AConsumerS277S0200000_22(this, backendData, 1)));
        return null;
    }
}
