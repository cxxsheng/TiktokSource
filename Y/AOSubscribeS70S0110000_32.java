package Y;

import X.AbstractC1443570nYm;
import X.InterfaceC1630620sQT;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AOSubscribeS70S0110000_32 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<AbstractC1443570nYm<Object>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS70S0110000_32(View view, int i) {
        this.$t = i;
        this.z1 = true;
        this.l0 = view;
    }

    public static final void subscribe$0(AOSubscribeS70S0110000_32 aOSubscribeS70S0110000_32, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final AObjectS169S0100000_32 aObjectS169S0100000_32 = new AObjectS169S0100000_32(emitter, 0);
        final NextLiveData nextLiveData = (NextLiveData) aOSubscribeS70S0110000_32.l0;
        emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0s0G
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                nextLiveData.removeObserver(aObjectS169S0100000_32);
            }
        });
        ((NextLiveData) aOSubscribeS70S0110000_32.l0).observeForever(aObjectS169S0100000_32, aOSubscribeS70S0110000_32.z1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.02VM, android.view.View$OnAttachStateChangeListener] */
    public static final void subscribe$1(AOSubscribeS70S0110000_32 aOSubscribeS70S0110000_32, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (aOSubscribeS70S0110000_32.z1 && ViewCompat.isAttachedToWindow((View) aOSubscribeS70S0110000_32.l0)) {
            emitter.onNext(Boolean.TRUE);
        }
        final ?? r2 = new View.OnAttachStateChangeListener() { // from class: X.02VM
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                emitter.onNext(Boolean.TRUE);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                emitter.onNext(Boolean.FALSE);
            }
        };
        ((View) aOSubscribeS70S0110000_32.l0).addOnAttachStateChangeListener(r2);
        final View view = (View) aOSubscribeS70S0110000_32.l0;
        emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0s0B
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                view.removeOnAttachStateChangeListener(r2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS70S0110000_32(NextLiveData nextLiveData, NextLiveData<Object> nextLiveData2, boolean z) {
        this.$t = z ? 1 : 0;
        this.l0 = nextLiveData;
        this.z1 = nextLiveData2;
    }
}
