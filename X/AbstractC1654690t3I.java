package X;

import Y.ARunnableS165S0200000_33;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;

/* renamed from: X.0t3I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1654690t3I<T> implements Observer<T> {
    public final boolean a;

    public abstract void LIZ(T t2);

    public AbstractC1654690t3I(boolean z) {
        this.a = z;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(T t2) {
        if (this.a) {
            QExecutor.INSTANCE.LIZIZ().post(new ARunnableS165S0200000_33(this, t2, 7));
        } else {
            LIZ(t2);
        }
    }
}
