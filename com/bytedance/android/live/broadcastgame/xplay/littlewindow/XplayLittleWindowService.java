package com.bytedance.android.live.broadcastgame.xplay.littlewindow;

import X.C07VH;
import X.C1461840o2F;
import X.C1464420o6P;
import X.C1464610o6i;
import X.C1467460oBJ;
import X.C1467470oBK;
import X.C183P;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1467050oAe;
import X.InterfaceC1467450oBI;
import X.InterfaceC1467490oBM;
import X.InterfaceC1616790s4A;
import X.InterfaceC639360Ovj;
import X.InterfaceC651700PaX;
import Y.AConsumerS117S0100000_30;
import android.graphics.Rect;
import com.bytedance.android.live.broadcastgame.api.xplay.LittleWindowPos;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class XplayLittleWindowService implements C07VH, InterfaceC639360Ovj {
    public final C1464610o6i a;
    public final C1461840o2F b;
    public final InterfaceC651700PaX c;
    public final InterfaceC1467450oBI d;
    public final InterfaceC1467050oAe e;
    public final CompositeDisposable f;
    public final C1467470oBK g;
    public InterfaceC1467490oBM h;
    public final C1467460oBJ i;
    public final Observable<Unit> j;

    @Override // X.InterfaceC639360Ovj
    public final Observable<Unit> LIZJ() {
        return this.j;
    }

    @Override // X.InterfaceC639360Ovj
    public final C1467460oBJ LIZLLL() {
        return this.i;
    }

    /* renamed from: com.bytedance.android.live.broadcastgame.xplay.littlewindow.XplayLittleWindowService$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<C1467470oBK> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0, C1467470oBK.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final C1467470oBK invoke() {
            return new C1467470oBK();
        }
    }

    @Override // X.InterfaceC639360Ovj
    public final LittleWindowPos LJFF() {
        return this.g.Zk1().getValue().LIZ;
    }

    @Override // X.InterfaceC639360Ovj
    public final boolean LJII() {
        return this.g.Zk1().getValue().LIZJ;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.f.dispose();
        this.i.LIZ();
    }

    @Override // X.InterfaceC639360Ovj
    public final Rect LIZIZ() {
        C1467470oBK c1467470oBK = this.g;
        C951570alE c951570alE = c1467470oBK.e;
        KProperty<?>[] kPropertyArr = C1467470oBK.i;
        boolean zBooleanValue = ((Boolean) ((InterfaceC1162304Zu) c951570alE.LIZ(c1467470oBK, kPropertyArr[3])).getValue()).booleanValue();
        if (zBooleanValue) {
            return null;
        }
        if (!zBooleanValue) {
            C1467470oBK c1467470oBK2 = this.g;
            return (Rect) ((InterfaceC1162304Zu) c1467470oBK2.d.LIZ(c1467470oBK2, kPropertyArr[2])).getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.C07VH
    public final void onStart() {
        this.e.LJIIIIZZ().addView(this.i, 0);
        this.b.al1().setValue(Boolean.TRUE);
        RxUtilKt.LIZIZ(this.b.al1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 738), 320)), this.f);
        RxUtilKt.LIZIZ(this.e.LJIIIZ().startWith((PublishSubject) Boolean.valueOf(this.e.LJIIJJI())).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 739), 320)), this.f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        r1 = new X.C1467480oBL();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r9 = this;
            java.util.Set<X.0PB3> r0 = X.C1467080oAh.LIZ
            java.util.Iterator r2 = r0.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r1 = r2.next()
            X.0PB3 r1 = (X.C0PB3) r1
            boolean r0 = r1 instanceof X.InterfaceC1467490oBM
            if (r0 == 0) goto L6
            X.0oBM r1 = (X.InterfaceC1467490oBM) r1
            if (r1 != 0) goto L1f
        L1a:
            X.0oBL r1 = new X.0oBL
            r1.<init>()
        L1f:
            r9.h = r1
            boolean r0 = r1.isEnable()
            r5 = 0
            r6 = 1
            if (r0 != r6) goto L94
            X.0oBJ r7 = r9.i
            X.0oBM r8 = r9.h
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            r7.getClass()
            java.lang.String r0 = "cameraDisplayProvider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.live.broadcastgame.xplay.littlewindow.LittleWindowLayout r0 = r7.e
            if (r0 != 0) goto L6e
            java.lang.String r1 = "LittleWindowLayer"
            java.lang.String r0 = "create cast little window"
            com.bytedance.android.live.broadcastgame.xplay.XplayLog.LIZJ(r1, r0)
            com.bytedance.android.live.broadcastgame.xplay.littlewindow.LittleWindowLayout r4 = new com.bytedance.android.live.broadcastgame.xplay.littlewindow.LittleWindowLayout
            android.content.Context r3 = r7.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            X.0oBK r2 = r7.b
            X.0o6i r1 = r7.c
            X.0o6P r0 = r7.d
            r4.<init>(r3, r2, r1, r0)
            r7.addView(r4)
            r7.e = r4
            X.0PaX r0 = r7.a
            X.0oBO r2 = r8.LJ(r0)
            com.bytedance.android.live.broadcastgame.xplay.littlewindow.LittleWindowLayer$createCastLittleWindow$1 r1 = new com.bytedance.android.live.broadcastgame.xplay.littlewindow.LittleWindowLayer$createCastLittleWindow$1
            r1.<init>(r2)
            android.view.ViewGroup r0 = r4.h
            r1.invoke(r0)
            r7.f = r2
        L6e:
            X.0o2F r0 = r9.b
            X.04Zt r0 = r0.al1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            X.0o6i r0 = r9.a
            X.0o8X r0 = r0.LJIIIZ
            if (r0 == 0) goto L8e
            boolean r0 = r0.LJII
            if (r0 != r6) goto L8e
            X.0oBJ r0 = r9.i
            r0.LIZIZ(r5)
            return
        L8e:
            X.0oBJ r0 = r9.i
            r0.LIZIZ(r1)
            return
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.xplay.littlewindow.XplayLittleWindowService.LIZ():void");
    }

    public XplayLittleWindowService(C1464610o6i newEnv, C1461840o2F xplayInternalContext, InterfaceC651700PaX inst, C1464420o6P xplayLogService, InterfaceC1467450oBI xplayCaptureService, InterfaceC1467050oAe xplayContainerService) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(xplayLogService, "xplayLogService");
        Intrinsics.checkNotNullParameter(xplayCaptureService, "xplayCaptureService");
        Intrinsics.checkNotNullParameter(xplayContainerService, "xplayContainerService");
        this.a = newEnv;
        this.b = xplayInternalContext;
        this.c = inst;
        this.d = xplayCaptureService;
        this.e = xplayContainerService;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f = compositeDisposable;
        Pair pairLIZ = C183P.LIZ(AnonymousClass1.INSTANCE);
        C1467470oBK c1467470oBK = (C1467470oBK) pairLIZ.getFirst();
        RxUtilKt.LIZIZ((Disposable) pairLIZ.getSecond(), compositeDisposable);
        this.g = c1467470oBK;
        this.i = new C1467460oBJ(newEnv.LIZ, inst, c1467470oBK, newEnv, xplayLogService);
        this.j = ((InterfaceC1616790s4A) c1467470oBK.f.LIZ(c1467470oBK, C1467470oBK.i[4])).onEvent();
    }
}
