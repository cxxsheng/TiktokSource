package com.bytedance.android.livesdk.interactivity.service.wrds;

import X.C0PBC;
import X.C12XH;
import X.C1423660n2f;
import X.C1608610rqy;
import X.C1611560rvj;
import X.C1611570rvk;
import X.C924920a4F;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS31S0000100_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class WRDSSettingItem<T> implements OnRoomDataSyncListener {
    public final String LIZ;
    public final PropertyOwner<C1611570rvk<T>> LIZIZ;
    public long LIZJ;
    public OnRoomDataSyncListener LIZLLL;
    public final Observable<T> LJ;
    public final Observable<C1608610rqy<T>> LJFF;

    @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
    public final void onClear() {
        this.LIZIZ.onComplete();
    }

    public final T LIZJ() {
        PropertyOwner<C1611570rvk<T>> propertyOwner = this.LIZIZ;
        propertyOwner.getClass();
        return propertyOwner.c.LIZJ;
    }

    public final Observable<T> LIZ() {
        Observable<T> observable = (Observable<T>) this.LIZIZ.filter(new C1423660n2f(AFLambdaS390S0000000_32.get$arr$(301))).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(302), 43));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        return observable;
    }

    public final Observable<C1608610rqy<T>> LIZIZ() {
        Observable<C1608610rqy<T>> observable = (Observable<C1608610rqy<T>>) this.LIZIZ.filter(new C1423660n2f(AFLambdaS390S0000000_32.get$arr$(303))).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(304), 43));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        return observable;
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
    public final void onRoomDataSync(RoomDataSync roomDataSync) {
        Intrinsics.checkNotNullParameter(roomDataSync, "roomDataSync");
        Object typedValue = roomDataSync.getTypedValue();
        if (typedValue == null && new SettingKey<Boolean>() { // from class: X.082g
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            String key = roomDataSync.getKey();
            Intrinsics.checkNotNullParameter(key, "key");
            Class<T> cls = (Class) ((HashMap) C924920a4F.LIZ).get(key);
            if (cls != null) {
                try {
                    IProtoDecoder<T> protoDecoder = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getProtoDecoder(cls);
                    if (protoDecoder != null) {
                        ProtoReader protoReader = new ProtoReader();
                        protoReader.setup(new C12XH(roomDataSync.m1038getRawValue()));
                        typedValue = protoDecoder.decode(protoReader);
                        if (typedValue == null) {
                            typedValue = null;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.int.se.wrd.wrd2", "orodsy", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        this.LIZIZ.LIZJ(new C1611570rvk<>(roomDataSync.getVersion(), typedValue, roomDataSync.getBizLogId()));
    }

    public WRDSSettingItem(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        PropertyOwner<C1611570rvk<T>> propertyOwner = new PropertyOwner<>(new C1611570rvk(0L, null, ""));
        this.LIZIZ = propertyOwner;
        Observable<T> observable = (Observable<T>) C0PBC.LIZJ(propertyOwner).filter(new C1423660n2f(AFLambdaS390S0000000_32.get$arr$(299))).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(300), 43));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        this.LJ = observable;
        Observable<C1608610rqy<T>> observable2 = (Observable<C1608610rqy<T>>) C0PBC.LIZJ(propertyOwner).filter(new C1423660n2f(AFLambdaS390S0000000_32.get$arr$(305))).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(306), 43));
        Intrinsics.checkNotNullExpressionValue(observable2, "map(...)");
        this.LJFF = observable2;
    }

    public final Observable<T> LIZLLL(long j, long j2) {
        Observable<C1611570rvk<T>> observableTimeout;
        if (j2 <= 0) {
            observableTimeout = this.LIZIZ.filter(new C1423660n2f(new ALambdaS31S0000100_32(j, 7)));
            Intrinsics.checkNotNull(observableTimeout);
        } else {
            T tLIZJ = LIZJ();
            PropertyOwner<C1611570rvk<T>> propertyOwner = this.LIZIZ;
            propertyOwner.getClass();
            if (propertyOwner.c.LIZ >= j && tLIZJ != null) {
                observableTimeout = C0PBC.LIZJ(this.LIZIZ).filter(new C1423660n2f(AFLambdaS390S0000000_32.get$arr$(308)));
            } else {
                observableTimeout = this.LIZIZ.filter(new C1423660n2f(new ALambdaS31S0000100_32(j, 8))).timeout(j2, TimeUnit.MILLISECONDS);
            }
            Intrinsics.checkNotNull(observableTimeout);
        }
        C1611560rvj c1611560rvj = new C1611560rvj(this.LIZ, this.LIZJ);
        Observable<T> observableObserveOn = observableTimeout.doOnSubscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(c1611560rvj, j, 35), 406)).doOnNext(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1611560rvj, 907), 406)).doOnError(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1611560rvj, 908), 406)).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(307), 43)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
