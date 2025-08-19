package X;

import android.os.Bundle;

/* renamed from: X.1CBA, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CBA implements C1CAU {
    public final int LIZ;
    public Bundle LIZIZ;

    @Override // X.C1CAU
    public final Bundle getArgs() {
        return this.LIZIZ;
    }

    @Override // X.C1CAU
    public final int getType() {
        return this.LIZ;
    }

    public C1CBA(int i) {
        this.LIZ = i;
    }

    public C1CBA(int i, Bundle bundle) {
        this.LIZ = i;
        this.LIZIZ = bundle;
    }
}
