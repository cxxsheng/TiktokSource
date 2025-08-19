package com.bytedance.alligator.tools.now.camera.shoot;

import X.AbstractC1765940vwj;
import X.C1765930vwi;
import X.C1769960w3D;
import X.C1771850w6G;
import X.C1771950w6Q;
import X.C777830UWk;
import X.InterfaceC1770840w4d;
import Y.AActionS595S0100000_35;
import Y.AConsumerS122S0100000_35;
import Y.AFunctionS467S0100000_35;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.utils.NowCameraAndroidSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.closefriends.runtime.util.MomentCameraEventBus;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NowCameraController implements InterfaceC1770840w4d, ByteXGenericLifecycleObserver {
    public NowCameraRecorder b;
    public Disposable e;
    public final /* synthetic */ NowFramePlaceholderController a = new NowFramePlaceholderController();
    public final Pair<Integer, Integer> c = TuplesKt.to(360, 480);
    public float d = 1.0f;

    @Override // X.InterfaceC1770840w4d
    public final void LIZ(long j, long j2, boolean z, boolean z2) {
        this.a.LIZ(j, j2, z, z2);
    }

    public final void LIZLLL(boolean z) {
        this.a.LIZIZ(z);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final boolean LJ() {
        NowCameraRecorder nowCameraRecorder = this.b;
        if (nowCameraRecorder != null && nowCameraRecorder.LJIJJ()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        C1771850w6G.LJII("close camera, checkRunning");
        NowCameraRecorder nowCameraRecorder = this.b;
        if (nowCameraRecorder != null) {
            nowCameraRecorder.LJI(false);
        }
        MomentCameraEventBus.LIZ.onNext(CollectionsKt__CollectionsKt.emptyList());
    }

    public final boolean LJFF() {
        NowCameraFacing nowCameraFacingLJIIIZ;
        NowCameraRecorder nowCameraRecorder = this.b;
        if (nowCameraRecorder != null && (nowCameraFacingLJIIIZ = nowCameraRecorder.LJIIIZ()) != null) {
            return nowCameraFacingLJIIIZ.isBack();
        }
        return true;
    }

    public final void destroy() {
        C1771850w6G.LJII("destroy camera");
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
        NowCameraRecorder nowCameraRecorder = this.b;
        if (nowCameraRecorder != null) {
            nowCameraRecorder.LJII();
        }
        this.b = null;
        NowFramePlaceholderController nowFramePlaceholderController = this.a;
        nowFramePlaceholderController.getClass();
        C1771850w6G.LJII("recycleHolderFrameBitmap");
        nowFramePlaceholderController.LIZJ(null);
        nowFramePlaceholderController.LIZLLL();
        nowFramePlaceholderController.a = null;
        Disposable disposable2 = nowFramePlaceholderController.d;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        nowFramePlaceholderController.d = null;
        Disposable disposable3 = nowFramePlaceholderController.e;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        nowFramePlaceholderController.e = null;
        nowFramePlaceholderController.f = null;
    }

    public final Observable<Unit> LIZJ() {
        NowCameraRecorder nowCameraRecorder = this.b;
        if (nowCameraRecorder == null) {
            Observable<Unit> observableError = Observable.error(new RuntimeException("camera not init"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        if (nowCameraRecorder.LJIJI()) {
            Observable<Unit> observableJust = Observable.just(Unit.INSTANCE);
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
        PublishSubject<C1769960w3D> publishSubject = nowCameraRecorder.LJIJI;
        final AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(5);
        Observable map = publishSubject.filter(new Predicate(aFLambdaS393S0000000_35) { // from class: X.0w4b
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS393S0000000_35, "function");
                this.a = aFLambdaS393S0000000_35;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).take(1L).map(new AFunctionS467S0100000_35(AFLambdaS393S0000000_35.get$arr$(6), 0));
        Intrinsics.checkNotNull(map);
        return map;
    }

    public final void LJI() {
        if (LJ()) {
            NowCameraAndroidSettings.LIZ.getClass();
            Observable observableTimeout = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.alligator.tools.now.camera.shoot.NowCameraController$shotScreenAndSaveFrame$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Result<AbstractC1765940vwj>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    NowCameraController nowCameraController = this.LIZ;
                    Integer first = nowCameraController.c.getFirst();
                    NowCameraController nowCameraController2 = this.LIZ;
                    nowCameraController.LJIIIIZZ(first, Integer.valueOf((int) (nowCameraController2.d * nowCameraController2.c.getFirst().floatValue())), new ALambdaS919S0100000_35(emitter, (ObservableEmitter<Result<AbstractC1765940vwj>>) 48));
                }
            }).timeout(NowCameraAndroidSettings.LIZ().LIZLLL(), TimeUnit.MILLISECONDS);
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("shot screen timeout failed"));
            Result.m1866constructorimpl(objCreateFailure);
            Observable observableOnErrorReturnItem = observableTimeout.onErrorReturnItem(Result.m1865boximpl(objCreateFailure));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturnItem, "onErrorReturnItem(...)");
            this.e = observableOnErrorReturnItem.observeOn(AndroidSchedulers.mainThread()).doOnDispose(new AActionS595S0100000_35(this, 0)).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 46), 0), new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 47), 0));
            return;
        }
        LIZIZ();
    }

    public final void LJII(NowCameraFacing facing, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(facing, "facing");
        NowCameraRecorder nowCameraRecorder = this.b;
        if (nowCameraRecorder == null) {
            return;
        }
        boolean zLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open camera facing=");
        sb.append(facing);
        sb.append(" showFrame=");
        sb.append(z);
        sb.append(" cameraRunning=");
        sb.append(zLJ);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        if (zLJ && facing == nowCameraRecorder.LJIIIZ()) {
            String str = C1771950w6Q.LIZ;
            C1771950w6Q.LIZLLL(-1, true);
        } else {
            if (z) {
                LIZ(0L, 0L, false, true);
            }
            nowCameraRecorder.LJJI(facing, z2, null);
        }
    }

    public final void LJIIIIZZ(Integer num, Integer num2, Function1<? super C1765930vwi, Unit> callback) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.c.getFirst().intValue();
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = this.c.getSecond().intValue();
        }
        C777830UWk c777830UWk = new C777830UWk(iIntValue, iIntValue2, 0, 0, true, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shotScreenForHolder shot screen: width:");
        sb.append(iIntValue);
        sb.append(", height:");
        sb.append(iIntValue2);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        NowCameraRecorder nowCameraRecorder = this.b;
        if (nowCameraRecorder != null) {
            nowCameraRecorder.LJJIII(c777830UWk, new ALambdaS919S0100000_35(callback, (Function1<? super C1765930vwi, Unit>) 49));
        }
    }
}
