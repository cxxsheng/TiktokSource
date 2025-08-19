package X;

import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.0reQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1600830reQ<T> implements Observer<KVData> {
    public T a;

    public abstract T LIZ(KVData kVData);

    public abstract boolean LIZIZ(T t2, T t3);

    public abstract void LIZJ(T t2);

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            T tLIZ = LIZ(kVData);
            T t2 = this.a;
            if (t2 == null) {
                this.a = tLIZ;
                LIZJ(tLIZ);
            } else {
                if (LIZIZ(t2, tLIZ)) {
                    return;
                }
                this.a = tLIZ;
                LIZJ(tLIZ);
            }
        }
    }
}
