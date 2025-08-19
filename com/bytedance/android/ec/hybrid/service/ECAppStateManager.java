package com.bytedance.android.ec.hybrid.service;

import X.InterfaceC589480MxT;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECAppStateManager {
    public final Set<InterfaceC589480MxT> LIZ = new LinkedHashSet();

    public final void LIZ(InterfaceC589480MxT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.add(listener);
    }

    public final void LIZIZ(boolean z) {
        Iterator<InterfaceC589480MxT> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJI(z);
        }
    }

    public final void LIZJ(int i, int i2) {
        Iterator<InterfaceC589480MxT> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(i, i2);
        }
    }
}
