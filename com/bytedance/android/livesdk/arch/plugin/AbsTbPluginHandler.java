package com.bytedance.android.livesdk.arch.plugin;

import X.AbstractC1622330sD6;
import X.C1621880sCN;
import X.C1622230sCw;
import X.C1622240sCx;
import X.InterfaceC1621890sCO;
import X.InterfaceC1622060sCf;
import X.InterfaceC1622440sDH;
import X.InterfaceC1622450sDI;
import X.InterfaceC1622660sDd;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.base.ObservableData;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AbsTbPluginHandler<Plugin extends InterfaceC1622660sDd> implements InterfaceC1622440sDH {
    public InterfaceC1622060sCf LIZ;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();

    @Override // X.InterfaceC1622440sDH
    public void LIZ() {
    }

    @Override // X.InterfaceC1622440sDH
    public void LIZJ() {
        this.LIZIZ.clear();
    }

    @Override // X.InterfaceC1622440sDH
    public void LIZLLL(InterfaceC1622060sCf tbContext) {
        Intrinsics.checkNotNullParameter(tbContext, "tbContext");
        this.LIZ = tbContext;
    }

    public final <T> void LJFF(Function1<? super InterfaceC1622450sDI, ? extends ObservableData<T>> source, Function1<? super T, Unit> action) {
        InterfaceC1622450sDI interfaceC1622450sDIUd;
        ObservableData<T> observableDataInvoke;
        Observable<T> observable;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC1622060sCf interfaceC1622060sCf = this.LIZ;
        if (interfaceC1622060sCf != null && (interfaceC1622450sDIUd = interfaceC1622060sCf.Ud()) != null && (observableDataInvoke = source.invoke(interfaceC1622450sDIUd)) != null && (observable = observableDataInvoke.LIZIZ) != null && (disposableSubscribe = observable.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((Function1) action, 133), 102), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(83), 102))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZIZ);
        }
    }

    public final void LJ(AbstractC1622330sD6 tbComp, Function1<? super Plugin, Unit> handle) {
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        Intrinsics.checkNotNullParameter(handle, "handle");
        List<InterfaceC1622660sDd> list = tbComp.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (LIZIZ((InterfaceC1622660sDd) next)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InterfaceC1622660sDd interfaceC1622660sDd = (InterfaceC1622660sDd) it2.next();
            String strLIZIZ = null;
            if ((interfaceC1622660sDd instanceof InterfaceC1622660sDd) && interfaceC1622660sDd != null) {
                handle.invoke(interfaceC1622660sDd);
            } else {
                InterfaceC1621890sCO.LIZ.getClass();
                InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
                if (interfaceC1621890sCOLIZ != null) {
                    Pair[] pairArr = new Pair[2];
                    ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = tbComp.LIZLLL();
                    if (toolbarMatchInterfaceLIZLLL != null) {
                        strLIZIZ = toolbarMatchInterfaceLIZLLL.LIZIZ();
                    }
                    pairArr[0] = TuplesKt.to("comp", strLIZIZ);
                    pairArr[1] = TuplesKt.to("plugin", interfaceC1622660sDd.getId().name());
                    Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                    SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                    simpleAlogArgsBuilder.LIZJ("can't handle plugin, plugin cast error");
                    if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                        for (Map.Entry entry : mapMapOf.entrySet()) {
                            simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                    C1622230sCw c1622230sCw = new C1622230sCw("can't handle plugin, plugin cast error");
                    if (mapMapOf != null && (true ^ mapMapOf.isEmpty())) {
                        for (Map.Entry entry2 : mapMapOf.entrySet()) {
                            c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
                }
                ALogger.i("AbsTbPluginHandler", "plugin cast error");
            }
        }
    }
}
