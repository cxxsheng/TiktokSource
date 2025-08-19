package com.bytedance.alligator.tools.now.camera.shoot.beauty;

import X.C1769960w3D;
import X.C1771850w6G;
import X.C1772870w7u;
import Y.AConsumerS122S0100000_35;
import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.shoot.BaseFeatureComponent;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.recorder.beauty.MomentCameraBeautyController;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController;
import com.ss.android.ugc.aweme.services.camera.effect.IMomentBeautyRepo;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes30.dex */
public final class NowCameraBeautyComponent extends BaseFeatureComponent {
    public final NowShootViewModel LIZJ;
    public final CoroutineScope LIZLLL;
    public final CompositeDisposable LJ;
    public final Lazy LJFF;
    public ImageView LJI;

    public final IMomentCameraBeautyController LIZIZ() {
        NowCameraRecorder nowCameraRecorder;
        NowCameraController nowCameraController = this.LIZJ.x;
        if (nowCameraController != null && (nowCameraRecorder = nowCameraController.b) != null) {
            return nowCameraRecorder.LIZJ();
        }
        return null;
    }

    public final void LIZJ() {
        int i;
        NowCameraRecorder nowCameraRecorder;
        PublishSubject<C1769960w3D> publishSubject;
        Disposable disposableSubscribe;
        NowCameraController nowCameraController = this.LIZJ.x;
        if (nowCameraController != null && (nowCameraRecorder = nowCameraController.b) != null && (publishSubject = nowCameraRecorder.LJIJI) != null) {
            final AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(13);
            Observable<C1769960w3D> observableFilter = publishSubject.filter(new Predicate(aFLambdaS393S0000000_35) { // from class: X.0w5F
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS393S0000000_35, "function");
                    this.a = aFLambdaS393S0000000_35;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null && (disposableSubscribe = observableFilter.subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 71), 4), new AConsumerS122S0100000_35(AFLambdaS393S0000000_35.get$arr$(14), 4))) != null) {
                this.LJ.add(disposableSubscribe);
            }
        }
        ImageView imageView = this.LJI;
        if (imageView != null) {
            Resources resources = this.LIZ.getResources();
            if (this.LIZJ.el1()) {
                i = R.string.__res_0x7f112352;
            } else {
                i = R.string.__res_0x7f112350;
            }
            imageView.setContentDescription(resources.getString(i));
        }
        ImageView imageView2 = this.LJI;
        if (imageView2 != null) {
            C1772870w7u.LJI(imageView2, new ALambdaS919S0100000_35(this, 72));
        }
        Disposable disposableSubscribe2 = ((IMomentBeautyRepo) this.LJFF.getValue()).observeResourceLoadResult().observeOn(Schedulers.io()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 73), 4), new AConsumerS122S0100000_35(AFLambdaS393S0000000_35.get$arr$(15), 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.LJ.add(disposableSubscribe2);
        C1771850w6G.LJIIIZ("beauty module, fetch start");
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, Dispatchers.getMain(), null, new NowCameraBeautyComponent$fetchData$1(this, null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new NowCameraBeautyComponent$init$1(this, null), 3, null);
    }

    public final void LIZLLL(boolean z) {
        Observable<Unit> observableLIZJ;
        Disposable disposableSubscribe;
        if (LIZIZ() == null) {
            return;
        }
        if (((ArrayList) this.LIZJ.l).isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("beauty switchToggle=");
            sb.append(z);
            sb.append(", effect is empty skip");
            C1771850w6G.LJIIIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("beauty switchToggle=");
        sb2.append(z);
        C1771850w6G.LJIIIZ(StringBuilderCache.release(sb2));
        if (z) {
            C1771850w6G.LJIIIZ("beauty module, prepare apply");
            NowCameraController nowCameraController = this.LIZJ.x;
            if (nowCameraController != null && (observableLIZJ = nowCameraController.LIZJ()) != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 74), 4), new AConsumerS122S0100000_35(AFLambdaS393S0000000_35.get$arr$(16), 4))) != null) {
                this.LJ.add(disposableSubscribe);
                return;
            }
            return;
        }
        C1771850w6G.LJIIIZ("beauty module, clear");
        IMomentCameraBeautyController iMomentCameraBeautyControllerLIZIZ = LIZIZ();
        if (iMomentCameraBeautyControllerLIZIZ == null) {
            return;
        }
        ((MomentCameraBeautyController) iMomentCameraBeautyControllerLIZIZ).clearBeauty();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraBeautyComponent(Context context, NowShootViewModel shootViewModel, CoroutineScope coroutineScope, CompositeDisposable compositeDisposable) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootViewModel, "shootViewModel");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        this.LIZJ = shootViewModel;
        this.LIZLLL = coroutineScope;
        this.LJ = compositeDisposable;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(25));
    }
}
