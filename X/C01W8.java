package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01W8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01W8<T> implements Observer {
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        bool.booleanValue();
        throw null;
    }
}
