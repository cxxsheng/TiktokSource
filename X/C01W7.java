package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Pair;

/* renamed from: X.01W7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01W7<T> implements Observer {
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        if (((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
        } else {
            throw null;
        }
    }
}
