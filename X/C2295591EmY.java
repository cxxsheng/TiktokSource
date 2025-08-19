package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.async.Mode;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1EmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295591EmY extends CallableC2295521EmR<RecyclerView.ViewHolder> {
    public final InterfaceC2295641Emd<?> b;
    public final int c;
    public final RecyclerView d;
    public final Function0<Boolean> e;
    public final Function0<Unit> f;
    public final C2295531EmS<RecyclerView.ViewHolder> g;
    public final Mode h;
    public Future<?> i;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI() {
        C2295531EmS<RecyclerView.ViewHolder> c2295531EmS = this.g;
        int i = this.c;
        Future<?> future = this.i;
        if (!(future instanceof Future)) {
            future = null;
        }
        c2295531EmS.LIZIZ(i, future);
        this.f.invoke();
    }

    @Override // X.CallableC2295521EmR
    public final RecyclerView.ViewHolder LJFF() {
        C0Z7D c0z7d = new C0Z7D(new ALambdaS880S0100000_49(this, 278));
        if (this.b.LJJJJLI(c0z7d, this.c)) {
            if (this.h != Mode.NO_PRELOAD && c0z7d.LIZ.invoke().booleanValue()) {
                final ALambdaS574S0200000_49 aLambdaS574S0200000_49 = new ALambdaS574S0200000_49(c0z7d, this, 28);
                Mode mode = this.h;
                if (mode == Mode.ON_MAIN_THREAD) {
                    TimonTransmit.android_view_View_post(this.d, new Runnable(aLambdaS574S0200000_49) { // from class: X.1Emg
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 a;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS574S0200000_49, "function");
                            this.a = aLambdaS574S0200000_49;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.a.invoke();
                        }
                    });
                    return null;
                }
                if (mode != Mode.ON_ASYNC_THREAD) {
                    return null;
                }
                aLambdaS574S0200000_49.invoke();
                return null;
            }
            TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.1Emi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJI();
                }
            });
            return null;
        }
        TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.1Emj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
            }
        });
        return null;
    }

    @Override // X.CallableC2295521EmR
    public final void LIZLLL(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.1Emh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
            }
        });
    }

    public C2295591EmY(InterfaceC2295641Emd<?> loader, int i, RecyclerView recyclerView, Function0<Boolean> canContinue, Function0<Unit> onComplete, C2295531EmS<RecyclerView.ViewHolder> createTaskExecutor, Mode viewHolderCreateMode) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(createTaskExecutor, "createTaskExecutor");
        Intrinsics.checkNotNullParameter(viewHolderCreateMode, "viewHolderCreateMode");
        this.b = loader;
        this.c = i;
        this.d = recyclerView;
        this.e = canContinue;
        this.f = onComplete;
        this.g = createTaskExecutor;
        this.h = viewHolderCreateMode;
    }
}
