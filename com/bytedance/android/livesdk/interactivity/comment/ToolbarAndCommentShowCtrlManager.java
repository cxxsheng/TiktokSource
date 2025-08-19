package com.bytedance.android.livesdk.interactivity.comment;

import X.C1134904Pg;
import X.C1576030r0Q;
import X.InterfaceC1575840r07;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.SingleSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class ToolbarAndCommentShowCtrlManager implements InterfaceC1575840r07 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public C1576030r0Q LIZIZ;
    public SingleSubject<C1576030r0Q> LIZJ;

    public final C1576030r0Q LIZLLL() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new C1576030r0Q(0);
        }
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1575840r07
    public final void destroy() {
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZ.clear();
    }

    @Override // X.InterfaceC1575840r07
    public final void LIZ() {
        ALogger.i("ToolbarAndCommentShowCtrlManager", "notifyToolbarReady");
        C1576030r0Q c1576030r0QLIZLLL = LIZLLL();
        if (c1576030r0QLIZLLL != null) {
            c1576030r0QLIZLLL.LIZ = true;
        }
        LJFF();
    }

    @Override // X.InterfaceC1575840r07
    public final void LIZIZ() {
        ALogger.i("ToolbarAndCommentShowCtrlManager", "notifyCommentReady");
        C1576030r0Q c1576030r0QLIZLLL = LIZLLL();
        if (c1576030r0QLIZLLL != null) {
            c1576030r0QLIZLLL.LIZIZ = true;
        }
        LJFF();
    }

    @Override // X.InterfaceC1575840r07
    public final SingleSubject LIZJ() {
        if (this.LIZJ == null) {
            this.LIZJ = new SingleSubject<>();
        }
        SingleSubject<C1576030r0Q> singleSubject = this.LIZJ;
        if (singleSubject == null) {
            return new SingleSubject();
        }
        return singleSubject;
    }

    public final void LJ() {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1134904Pg.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 672), 300), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(158), 300)), this.LIZ);
    }

    public final void LJFF() {
        C1576030r0Q c1576030r0QLIZLLL = LIZLLL();
        if (c1576030r0QLIZLLL != null && c1576030r0QLIZLLL.LIZ && c1576030r0QLIZLLL.LIZIZ) {
            ALogger.i("ToolbarAndCommentShowCtrlManager", "notifyWidgetReady isAllReady");
            if (this.LIZJ == null) {
                this.LIZJ = new SingleSubject<>();
            }
            SingleSubject<C1576030r0Q> singleSubject = this.LIZJ;
            if (singleSubject != null) {
                singleSubject.onSuccess(c1576030r0QLIZLLL);
            }
        }
    }
}
