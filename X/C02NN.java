package X;

import androidx.collection.RenamedLruCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02NN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02NN<T> extends RenamedLruCache<String, T> {
    public final Function1<T, Unit> LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C02NN(int i, Function1<? super T, Unit> putRemovedListener) {
        super(i);
        Intrinsics.checkNotNullParameter(putRemovedListener, "putRemovedListener");
        this.LIZ = putRemovedListener;
    }

    @Override // androidx.collection.RenamedLruCache
    public final void entryRemoved(boolean z, String key, Object oldValue, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        super.entryRemoved(z, key, oldValue, obj);
        if (z && obj != null) {
            this.LIZ.invoke(obj);
        }
    }
}
