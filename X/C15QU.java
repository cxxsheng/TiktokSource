package X;

import X.InterfaceC20556715Pe;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15QU, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C15QU<State extends InterfaceC20556715Pe> extends C15QW {
    public boolean LIZ;
    public MutableLiveData<State> LIZIZ;

    public final void LJ(Function1<? super State, ? extends State> block) {
        State stateInvoke;
        Intrinsics.checkNotNullParameter(block, "block");
        MutableLiveData<State> mutableLiveData = this.LIZIZ;
        MutableLiveData<State> mutableLiveData2 = null;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            mutableLiveData = null;
        }
        State value = mutableLiveData.getValue();
        if (value != null) {
            stateInvoke = block.invoke(value);
        } else {
            stateInvoke = null;
        }
        MutableLiveData<State> mutableLiveData3 = this.LIZIZ;
        if (mutableLiveData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
        } else {
            mutableLiveData2 = mutableLiveData3;
        }
        mutableLiveData2.setValue(stateInvoke);
    }

    public final void LIZLLL(State state, Function1<? super MutableLiveData<State>, Unit> cb) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (!this.LIZ) {
            this.LIZ = true;
            this.LIZIZ = new MutableLiveData<>(state);
        }
        MutableLiveData<State> mutableLiveData = this.LIZIZ;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            mutableLiveData = null;
        }
        cb.invoke(mutableLiveData);
    }
}
