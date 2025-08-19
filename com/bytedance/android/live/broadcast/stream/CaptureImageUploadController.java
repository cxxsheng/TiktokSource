package com.bytedance.android.live.broadcast.stream;

import X.C0AT6;
import X.C1627510sLS;
import X.C1631590sS2;
import X.C183P;
import X.C636800Orb;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import android.os.Bundle;
import com.bytedance.android.live.broadcast.api.UpdateApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.VideoPlayDataContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.ss.avframework.livestreamv2.filter.VideoCatcher;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class CaptureImageUploadController {
    public Disposable LIZ;
    public Disposable LIZIZ;
    public Disposable LIZJ;
    public boolean LJ;
    public boolean LJFF;
    public InterfaceC639450Ovs LJI;
    public long LJII;
    public long LJIIIZ;
    public final CopyOnWriteArrayList<Pair<byte[], Long>> LIZLLL = new CopyOnWriteArrayList<>();
    public boolean LJIIIIZZ = true;
    public final long LJIIJ = 2;

    public boolean LIZ() {
        return true;
    }

    public Observable<Long> LIZJ() {
        Observable<Long> observableLIZLLL = C1631590sS2.LIZLLL(this.LJIIJ, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(observableLIZLLL, "interval(...)");
        return observableLIZLLL;
    }

    public final void LJ() {
        Disposable disposable;
        this.LJIIIIZZ = true;
        ALogger.d("CaptureImageUploadController", "pause");
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZIZ) != null) {
            disposable.dispose();
        }
    }

    public Bundle LIZIZ() {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putBoolean("outputPixelBufferOrigin", true);
        bundle.putBoolean("outputPixelBufferWithEffect", false);
        bundle.putInt("frameCount", 1);
        bundle.putBoolean("keepVideoCatcherAlive", true);
        return bundle;
    }

    public final void LJII() {
        long j = this.LJIIIZ - 1;
        this.LJIIIZ = j;
        if (j > 0) {
            return;
        }
        Disposable disposable = this.LIZ;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.LIZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LIZ = null;
        }
        Observable<Long> observableTimer = Observable.timer(1L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        this.LIZ = RxUtilKt.LJII(observableTimer, new ALambdaS899S0100000_15(this, 48));
    }

    public final void LJFF() {
        if (!this.LJ || !this.LJIIIIZZ) {
            return;
        }
        this.LJIIIIZZ = false;
        ALogger.d("CaptureImageUploadController", "resume");
        Observable<Long> observableLIZJ = LIZJ();
        final ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 46);
        Observable<Long> observableObserveOn = observableLIZJ.filter(new Predicate(aLambdaS899S0100000_15) { // from class: X.0OrX
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS899S0100000_15, "function");
                this.a = aLambdaS899S0100000_15;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).observeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        this.LIZIZ = RxUtilKt.LJII(observableObserveOn, new ALambdaS899S0100000_15(this, 47));
    }

    public final synchronized void LJIIIIZZ() {
        if (this.LJFF) {
            return;
        }
        if (this.LIZLLL.size() <= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload start cache size:");
        sb.append(this.LIZLLL.size());
        ALogger.d("CaptureImageUploadController", StringBuilderCache.release(sb));
        Pair<byte[], Long> pairRemove = this.LIZLLL.remove(0);
        LJIIIZ(pairRemove.getSecond().longValue(), pairRemove.getFirst());
    }

    public final void LJI(InterfaceC639450Ovs liveStream, long j) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.LJIIIZ++;
        Disposable disposable2 = this.LIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZ) != null) {
            disposable.dispose();
        }
        if (this.LJ) {
            return;
        }
        this.LJ = true;
        ALogger.d("CaptureImageUploadController", "start");
        this.LJI = liveStream;
        this.LJII = j;
        LJFF();
    }

    public final void LJIIIZ(long j, byte[] bArr) {
        String str;
        VideoPlayDataContext videoPlayDataContext;
        C636800Orb value;
        Disposable disposable;
        this.LJFF = true;
        Disposable disposable2 = this.LIZJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZJ) != null) {
            disposable.dispose();
        }
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("data", new TypedByteArray("application/octet-stream", bArr, String.valueOf(System.currentTimeMillis())));
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("VideoPlay");
        if (!(c1627510sLSLJFF instanceof VideoPlayDataContext) || (videoPlayDataContext = (VideoPlayDataContext) c1627510sLSLJFF) == null || (value = videoPlayDataContext.bl1().getValue()) == null || (str = value.LIZ) == null) {
            str = "0";
        }
        int i = C0AT6.LIZ;
        this.LIZJ = ((UpdateApi) LiveBroadcastBaseClient.LIZ(UpdateApi.class)).uploadOriginScreen(multipartTypedOutput, this.LJII, str).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(this, j, 1), 24), new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(this, j, 2), 24));
    }

    public void LIZLLL(boolean z, VideoCatcher catcher, long j) {
        Intrinsics.checkNotNullParameter(catcher, "catcher");
        if (z) {
            return;
        }
        Integer value = new SSettingKey<Integer>() { // from class: X.04VP
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        int iIntValue = value.intValue();
        Integer value2 = new SSettingKey<Integer>() { // from class: X.04VL
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        int iIntValue2 = value2.intValue();
        Float value3 = new SSettingKey<Float>() { // from class: X.01jf
            {
                Float.valueOf(0.4f);
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        this.LIZLLL.add(new Pair<>(catcher.getCompressedStream(iIntValue, iIntValue2, value3.floatValue()), Long.valueOf(j)));
        LJIIIIZZ();
    }
}
