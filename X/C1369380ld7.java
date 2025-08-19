package X;

import Y.AOSubscribeS774S0100000_29;
import android.app.Application;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ld7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369380ld7 extends LogicComponent<InterfaceC1369230lcs> implements InterfaceC1882870yzK, InterfaceC680210QfQ, InterfaceC1369230lcs {
    public final ObjectContainer a;
    public final C0GU1 b;
    public final MutableLiveData<List<C1369290lcy>> c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "FilterDataComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC1369230lcs
    public final MutableLiveData hR() {
        return this.c;
    }

    @Override // X.InterfaceC1369230lcs
    public final void nL() {
        Observable observableCreate = Observable.create(new AOSubscribeS774S0100000_29(this, 7));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableObserveOn = observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 852);
        Observable observableDoOnNext = observableObserveOn.doOnNext(new Consumer(aLambdaS913S0100000_29) { // from class: X.0276
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS913S0100000_29, "function");
                this.a = aLambdaS913S0100000_29;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        });
        final ALambdaS913S0100000_29 aLambdaS913S0100000_292 = new ALambdaS913S0100000_29(this, 853);
        Consumer consumer = new Consumer(aLambdaS913S0100000_292) { // from class: X.0276
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS913S0100000_292, "function");
                this.a = aLambdaS913S0100000_292;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        };
        final AFLambdaS383S0000000_25 aFLambdaS383S0000000_25 = AFLambdaS383S0000000_25.get$arr$(578);
        observableDoOnNext.subscribe(consumer, new Consumer(aFLambdaS383S0000000_25) { // from class: X.0276
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS383S0000000_25, "function");
                this.a = aFLambdaS383S0000000_25;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        });
        ToolsLogger.LIZ.LJI(C1370650lfA.LIZIZ, "refreshPanelData", "start refreshPanelData");
    }

    public C1369380ld7(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        this.b = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
        this.c = new MutableLiveData<>();
    }

    @Override // X.InterfaceC1369230lcs
    public final void OZ0(C1369260lcv effectInfo, final Function1<? super String, Unit> success, Function0<Unit> process, final Function1<? super String, Unit> failed) {
        Intrinsics.checkNotNullParameter(effectInfo, "effectInfo");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(failed, "failed");
        this.b.downloadEffect(String.valueOf(effectInfo.LIZ), new IFetchEffectListener() { // from class: X.0ldO
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                String unzipPath;
                Effect effect2 = effect;
                if (effect2 != null && (unzipPath = effect2.getUnzipPath()) != null && unzipPath.length() != 0) {
                    if (this.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                        failed.invoke("lifecycle.currentState == Lifecycle.State.DESTROYED");
                        return;
                    } else {
                        success.invoke(unzipPath);
                        return;
                    }
                }
                failed.invoke("filter unzipPath isNullOrEmpty");
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<String, Unit> function1 = failed;
                String msg = e.getMsg();
                Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                function1.invoke(msg);
            }
        });
        process.invoke();
    }
}
