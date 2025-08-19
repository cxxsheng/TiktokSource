package com.bytedance.android.live.broadcastgame.opengame.performance;

import X.C07CT;
import X.C0AZH;
import X.C1458540nwv;
import X.C1462970o44;
import X.C1929407aL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1466200o9H;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenPlatformPerfRuntime implements C07CT {
    public final long a;
    public final Context b;
    public final InterfaceC1466200o9H c;
    public final Lazy d;
    public Disposable e;
    public final Lazy f;
    public final Lazy g;
    public String h;
    public String i;
    public String j;
    public boolean k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5721m;

    public final OpenPlatformPerfReporter LIZ() {
        return (OpenPlatformPerfReporter) this.f.getValue();
    }

    public final void LJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtPl1;
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS328S0000000_30.get$arr$(230));
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162204ZtPl1 = c1462970o44LIZ.pl1()) != null) {
            interfaceC1162204ZtPl1.setValue(Boolean.FALSE);
        }
        this.l = false;
        Disposable disposable = this.e;
        if (disposable != null) {
            ((CompositeDisposable) this.d.getValue()).remove(disposable);
        }
        this.h = "invalid";
    }

    public final void LIZIZ() {
        Observable observableLIZ;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe2;
        if (!this.f5721m) {
            this.f5721m = true;
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c1462970o44LIZ.H.LIZ(c1462970o44LIZ, C1462970o44.Q[17])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 613), 285))) != null) {
                ((CompositeDisposable) this.d.getValue()).add(disposableSubscribe2);
            }
            InterfaceC1466200o9H interfaceC1466200o9H = this.c;
            if (interfaceC1466200o9H != null && (observableLIZ = interfaceC1466200o9H.LIZ(C0AZH.class)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 21), 285), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(61), 285))) != null) {
                ((CompositeDisposable) this.d.getValue()).add(disposableSubscribe);
            }
        }
    }

    @Override // X.C07CT
    public final void addDisposable(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        ((CompositeDisposable) this.d.getValue()).add(d);
    }

    public final void LIZLLL(int i) {
        if (!this.k) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Disposable disposable = this.e;
                    if (disposable != null && disposable.isDisposed()) {
                        return;
                    }
                    LJ();
                    LIZ().LIZ();
                    return;
                }
                return;
            }
            OpenPlatformPerfReporter openPlatformPerfReporterLIZ = LIZ();
            ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 615);
            ALambdaS967S0100000_30 aLambdaS967S0100000_30 = new ALambdaS967S0100000_30(this, 41);
            openPlatformPerfReporterLIZ.getClass();
            if (openPlatformPerfReporterLIZ.c.length() != 0 && openPlatformPerfReporterLIZ.d.length() != 0) {
                Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                Disposable disposableSubscribe = ((OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class)).checkPerfTestStatus(openPlatformPerfReporterLIZ.c, openPlatformPerfReporterLIZ.b, openPlatformPerfReporterLIZ.d).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS478S0200000_5(aLambdaS914S0100000_30, (Function1<? super Integer, Unit>) aLambdaS967S0100000_30, (Function2<? super Integer, ? super Long, Unit>) 3), 284), new AConsumerS117S0100000_30((Function1) new ALambdaS886S0100000_2(aLambdaS914S0100000_30, (Function1<? super Bitmap, Unit>) 29), 284));
                Intrinsics.checkNotNull(disposableSubscribe);
                openPlatformPerfReporterLIZ.addDisposable(disposableSubscribe);
                return;
            }
            aLambdaS914S0100000_30.invoke(1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId: ");
            sb.append(openPlatformPerfReporterLIZ.c);
            sb.append(" or taskId: ");
            sb.append(openPlatformPerfReporterLIZ.d);
            sb.append(" is empty!!");
            ALogger.d("OpenPlatformPerfReporter", StringBuilderCache.release(sb));
            return;
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS328S0000000_30.get$arr$(229));
        LJ();
    }

    public OpenPlatformPerfRuntime(long j, Context context, InterfaceC1466200o9H interfaceC1466200o9H) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = j;
        this.b = context;
        this.c = interfaceC1466200o9H;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(226));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 387));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(227));
        this.h = "";
        this.i = "";
        this.j = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r13, java.lang.String r14, java.lang.String r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.performance.OpenPlatformPerfRuntime.LIZJ(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }
}
