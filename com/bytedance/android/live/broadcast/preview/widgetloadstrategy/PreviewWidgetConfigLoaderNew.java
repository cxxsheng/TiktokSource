package com.bytedance.android.live.broadcast.preview.widgetloadstrategy;

import X.C0QKM;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1441500nVR;
import X.InterfaceC1443190nYA;
import X.InterfaceC1443200nYB;
import X.InterfaceC1444520naJ;
import X.InterfaceC1444570naO;
import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.comp.impl.XmlIdLayoutManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class PreviewWidgetConfigLoaderNew {
    public final WidgetManager LIZ;
    public final Lazy LIZIZ;
    public final Map<String, Widget> LIZJ;
    public final ArrayList<InterfaceC1444570naO> LIZLLL;
    public final ArrayList<InterfaceC1444520naJ> LJ;

    public final Widget LIZ(String identity) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        return (Widget) ((LinkedHashMap) this.LIZJ).get(identity);
    }

    public PreviewWidgetConfigLoaderNew(WidgetManager widgetManager) {
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        this.LIZ = widgetManager;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(159));
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new ArrayList<>();
        this.LJ = new ArrayList<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, io.reactivex.disposables.Disposable] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetConfigLoaderNew$loadTask$1$1$2$1] */
    public final void LIZIZ(List<? extends C0QKM> list, StartLiveScene sceneContext, long j, final long j2, final Runnable runnable) {
        final Widget widget;
        C0QKM c0qkm;
        int iIntValue;
        InterfaceC1443190nYA interfaceC1443190nYA;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(sceneContext, "sceneContext");
        WidgetManager widgetManager = this.LIZ;
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Fragment fragment = sceneContext.c;
        if (!(fragment instanceof Fragment)) {
            fragment = null;
        }
        final ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C0QKM) obj).LIZIZ().LIZIZ()) {
                arrayList.add(obj);
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final C0QKM c0qkm2 = (C0QKM) it.next();
            if (fragment != null && fragment.isDetached()) {
                return;
            }
            System.currentTimeMillis();
            Widget widgetLIZ = c0qkm2.LIZIZ().LIZ(sceneContext);
            if (widgetLIZ != 0 && !widgetLIZ.isViewValid()) {
                Iterator<InterfaceC1444570naO> it2 = this.LIZLLL.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZ(c0qkm2, widgetLIZ);
                }
                if (widgetLIZ instanceof InterfaceC1441500nVR) {
                    ((InterfaceC1441500nVR) widgetLIZ).t5(sceneContext);
                }
                if ((widgetLIZ instanceof InterfaceC1443190nYA) && (interfaceC1443190nYA = (InterfaceC1443190nYA) widgetLIZ) != 0) {
                    widget = widgetLIZ;
                    c0qkm = c0qkm2;
                    interfaceC1443190nYA.V6(new InterfaceC1443200nYB() { // from class: com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetConfigLoaderNew$loadTask$1$1$2$1
                        @Override // X.InterfaceC1443200nYB
                        public final void onLoad() {
                            Disposable disposable;
                            this.LIZ.LIZJ.put(c0qkm2.LIZ().LIZ(), widget);
                            intRef.element++;
                            ArrayList<InterfaceC1444520naJ> arrayList2 = this.LIZ.LJ;
                            C0QKM c0qkm3 = c0qkm2;
                            Widget widget2 = widget;
                            Iterator<InterfaceC1444520naJ> it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                it3.next().LIZ(c0qkm3, widget2);
                            }
                            if (intRef.element == arrayList.size() && !booleanRef.element) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("load Finished. ");
                                sb.append(c0qkm2.LIZ().LIZ());
                                sb.append(" is last one.");
                                ALogger.i("PreviewWidgetConfigLoaderNew", StringBuilderCache.release(sb));
                                Disposable disposable2 = objectRef.element;
                                if (disposable2 != null && !disposable2.isDisposed() && (disposable = objectRef.element) != null) {
                                    ((CompositeDisposable) this.LIZ.LIZIZ.getValue()).remove(disposable);
                                }
                                if (j2 != 0) {
                                    Observable observableDelay = Observable.just("").delay(j2, TimeUnit.MILLISECONDS);
                                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                                    RxUtilKt.LIZIZ(observableDelay.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS903S0100000_19(runnable, 23), 138)), (CompositeDisposable) this.LIZ.LIZIZ.getValue());
                                } else {
                                    Runnable runnable2 = runnable;
                                    if (runnable2 == null) {
                                        return;
                                    }
                                    runnable2.run();
                                }
                            }
                        }
                    });
                } else {
                    widget = widgetLIZ;
                    c0qkm = c0qkm2;
                }
                if (c0qkm.getLayoutManager() instanceof XmlIdLayoutManager) {
                    XmlIdLayoutManager layoutManager = c0qkm.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.bytedance.android.livesdk.comp.impl.XmlIdLayoutManager");
                    Integer num = layoutManager.LIZ;
                    if (num != null && (iIntValue = num.intValue()) > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load ");
                        sb.append(c0qkm.LIZ().LIZ());
                        sb.append(" with layout.");
                        ALogger.i("PreviewWidgetConfigLoaderNew", StringBuilderCache.release(sb));
                        if (widgetManager != null) {
                            widgetManager.load(iIntValue, widget);
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load ");
                sb2.append(c0qkm.LIZ().LIZ());
                sb2.append(" direct.");
                ALogger.i("PreviewWidgetConfigLoaderNew", StringBuilderCache.release(sb2));
                if (widgetManager != null) {
                    widgetManager.load(widget);
                }
            }
        }
        Observable observableDelay = Observable.just("").delay(j, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        objectRef.element = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS477S0200000_4(booleanRef, runnable, 2), 138));
        ((CompositeDisposable) this.LIZIZ.getValue()).add((Disposable) objectRef.element);
    }
}
