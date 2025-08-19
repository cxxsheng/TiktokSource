package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.userview.mate.AddMateStateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19366110iu implements InterfaceC19374810kJ<C19360110hw> {
    public final C19360110hw LIZ;
    public final AddMateStateType LIZIZ;
    public final AddMateStateType LIZJ;

    public C19366110iu() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19366110iu)) {
            return false;
        }
        C19366110iu c19366110iu = (C19366110iu) obj;
        return Intrinsics.areEqual(this.LIZ, c19366110iu.LIZ) && this.LIZIZ == c19366110iu.LIZIZ && this.LIZJ == c19366110iu.LIZJ;
    }

    public final int hashCode() {
        C19360110hw c19360110hw = this.LIZ;
        return ((((c19360110hw == null ? 0 : c19360110hw.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddMateState(data=");
        sb.append(this.LIZ);
        sb.append(", currentState=");
        sb.append(this.LIZIZ);
        sb.append(", lastState=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC19374810kJ
    public final InterfaceC1406270mac getData() {
        return this.LIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19366110iu(int i) {
        AddMateStateType addMateStateType = AddMateStateType.DEFAULT;
        this(null, addMateStateType, addMateStateType);
    }

    public C19366110iu(C19360110hw c19360110hw, AddMateStateType currentState, AddMateStateType lastState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(lastState, "lastState");
        this.LIZ = c19360110hw;
        this.LIZIZ = currentState;
        this.LIZJ = lastState;
    }
}
