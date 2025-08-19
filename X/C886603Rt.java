package X;

import java.util.Observable;

/* renamed from: X.03Rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C886603Rt<Value> extends Observable {
    public Value LIZ;

    @Override // java.util.Observable
    public final boolean hasChanged() {
        return true;
    }

    public final void LIZ(Value value) {
        this.LIZ = value;
        notifyObservers(value);
    }
}
