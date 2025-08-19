package X;

import androidx.lifecycle.MutableLiveData;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0M9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C568060M9p<DATA> implements InterfaceC568440MBb<DATA> {
    public final MutableLiveData<Pair<DATA, Integer>> LIZ = new MutableLiveData<>();

    @Override // X.InterfaceC568440MBb
    public final MutableLiveData LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC568440MBb
    public final void LIZ(int i, Object obj) {
        if (obj != null) {
            this.LIZ.setValue(TuplesKt.to(obj, Integer.valueOf(i)));
        }
    }
}
