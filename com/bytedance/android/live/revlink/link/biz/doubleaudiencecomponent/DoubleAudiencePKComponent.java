package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.AbstractC20930516oe;
import X.C17AR;
import X.C20874216fZ;
import X.C20881316gi;
import X.C20882916gy;
import X.C20884716hG;
import X.C20885916hS;
import X.C20887216hf;
import X.C20900316jm;
import X.C658270Pl8;
import X.InterfaceC1487320ohL;
import X.InterfaceC20883516h4;
import X.InterfaceC20886016hT;
import X.InterfaceC20896116j6;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20912116lg;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class DoubleAudiencePKComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final InterfaceC1487320ohL b;
    public final C20882916gy c;
    public final String d;
    public final CompositeDisposable e;
    public final CompositeDisposable f;
    public boolean g;
    public final C20874216fZ h;
    public final boolean i;
    public final boolean j;
    public boolean k;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return getContext();
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.e.clear();
        this.a.getPerformanceMonitor().LIZIZ();
        this.k = false;
        if (this.j && this.g) {
            LIZ(0L, "widget_destroy");
        }
        this.f.dispose();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        LiveData<AbstractC20930516oe> liveDataN61;
        Disposable disposableLIZLLL;
        InterfaceC20912116lg interfaceC20912116lgLJJL;
        MutableLiveData mutableLiveDataIa0;
        Disposable disposableLIZLLL2;
        C20884716hG c20884716hGLJJLI = C20900316jm.LJJLI(this);
        c20884716hGLJJLI.getClass();
        c20884716hGLJJLI.LJIIJJI = System.currentTimeMillis();
        if (this.i && (interfaceC20912116lgLJJL = C20900316jm.LJJL(this)) != null && (mutableLiveDataIa0 = interfaceC20912116lgLJJL.Ia0()) != null && (disposableLIZLLL2 = C17AR.LIZLLL(mutableLiveDataIa0, new DoubleAudiencePKComponent$attach$1(this))) != null) {
            DisposableKt.bind(disposableLIZLLL2, this.e);
        }
        InterfaceC20912116lg interfaceC20912116lgLJJL2 = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL2 != null && (liveDataN61 = interfaceC20912116lgLJJL2.n61()) != null && (disposableLIZLLL = C17AR.LIZLLL(liveDataN61, new DoubleAudiencePKComponent$attach$2(this))) != null) {
            DisposableKt.bind(disposableLIZLLL, this.e);
        }
        this.a.getPerformanceMonitor().LIZ();
        C20900316jm.LJJLI(this).getClass();
        System.currentTimeMillis();
    }

    public static void LIZJ(boolean z) {
        String str;
        if (C20887216hf.LIZ.LIZ().getEnablePk()) {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                str = "livesdk_pk_start";
            } else {
                str = "livesdk_pk_end";
            }
            jSONObject.put("trigger_name", str);
            ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).triggerGiftAsyncSort(jSONObject);
            return;
        }
        ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).S31();
    }

    public final void LIZ(long j, String reason) {
        this.f.clear();
        if (j > 0) {
            Observable observableJust = Observable.just(1);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
            Scheduler schedulerComputation = Schedulers.computation();
            Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
            Observable observableDelay = observableJust.delay(j, TimeUnit.MILLISECONDS, schedulerComputation, false);
            Intrinsics.checkNotNullExpressionValue(observableDelay, "delay(delayMillis, TimeU…S, scheduler, delayError)");
            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
            DisposableKt.bind(observableDelay.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 333), 630)), this.f);
        } else {
            this.g = false;
            LIZJ(false);
        }
        C20874216fZ c20874216fZ = this.h;
        c20874216fZ.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, MiPushCommandMessage.KEY_REASON, reason);
        c20874216fZ.LIZ("reset_gift_to_broadcast", jSONObject);
    }

    public DoubleAudiencePKComponent(InterfaceC20900516jo context, InterfaceC1487320ohL roomService, C20882916gy bizDataContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        this.a = context;
        this.b = roomService;
        this.c = bizDataContext;
        this.d = "DoubleAudiencePKComponent";
        this.e = new CompositeDisposable();
        this.f = new CompositeDisposable();
        this.h = new C20874216fZ(context, roomService);
        C20887216hf c20887216hf = C20887216hf.LIZ;
        c20887216hf.getClass();
        ReadOnlyProperty readOnlyProperty = C20887216hf.LIZJ;
        KProperty<?>[] kPropertyArr = C20887216hf.LIZIZ;
        boolean z2 = false;
        if (!C20885916hS.LIZ((InterfaceC20886016hT) readOnlyProperty.getValue(c20887216hf, kPropertyArr[0])) && !c20887216hf.LIZ().getEnablePk()) {
            z = false;
        } else {
            z = true;
        }
        this.i = z;
        InterfaceC20886016hT interfaceC20886016hT = (InterfaceC20886016hT) readOnlyProperty.getValue(c20887216hf, kPropertyArr[0]);
        Intrinsics.checkNotNullParameter(interfaceC20886016hT, "<this>");
        if ((C20885916hS.LIZ(interfaceC20886016hT) && interfaceC20886016hT.getResetGiftAfterPk()) || (c20887216hf.LIZ().getEnablePk() && c20887216hf.LIZ().getEnablePkReset())) {
            z2 = true;
        }
        this.j = z2;
    }
}
