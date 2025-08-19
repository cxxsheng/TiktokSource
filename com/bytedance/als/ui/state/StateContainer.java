package com.bytedance.als.ui.state;

import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes46.dex */
public class StateContainer<STATE> {
    public STATE LIZ;
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;
    public final RenamedArrayMap<KProperty1<?, ?>, LiveState<?>> LIZLLL;
    public final LiveState<STATE> LJ;

    public final STATE getState() {
        return this.LIZ;
    }

    public void LIZIZ(final Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZIZ.post(new Runnable() { // from class: X.1EHV
            public final /* synthetic */ boolean c = true;

            /* JADX WARN: Type inference failed for: r0v3, types: [STATE, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                StateContainer this$0 = this.a;
                Function1 block2 = block;
                boolean z = this.c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(block2, "$block");
                this$0.LIZ = block2.invoke(this$0.LIZ);
                this$0.LIZ(z);
            }
        });
    }

    public final <V> LiveState<V> get(KProperty1<? super STATE, ? extends V> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return getState(property);
    }

    public StateContainer(STATE state) {
        this.LIZ = state;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StateContainer_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        this.LIZLLL = new RenamedArrayMap<>();
        this.LJ = new LiveState<>(new ALambdaS880S0100000_49(this, 10));
    }

    public final void LIZ(boolean z) {
        this.LIZJ = true;
        try {
            Collection<LiveState<?>> collectionValues = this.LIZLLL.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "mLiveStateMap.values");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((LiveState) it.next()).LIZIZ(z);
            }
            if (true ^ this.LJ.LIZJ.isEmpty()) {
                this.LJ.LIZIZ(z);
            }
        } finally {
            this.LIZJ = false;
        }
    }

    public final synchronized <V> LiveState<V> getState(KProperty1<? super STATE, ? extends V> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        LiveState<V> liveState = (LiveState) this.LIZLLL.get(property);
        if (liveState != null) {
            return liveState;
        }
        LiveState<V> liveState2 = new LiveState<>(new ALambdaS574S0200000_49(property, this, 3));
        this.LIZLLL.put(property, liveState2);
        return liveState2;
    }
}
