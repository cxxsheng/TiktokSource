package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AK9, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AK9<T> extends C1AK8<T> {
    public abstract boolean LIZIZ(T t2, T t3);

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(T t2) {
        if (t2 != null && getValue() != null) {
            T value = getValue();
            Intrinsics.checkNotNull(value);
            if (LIZIZ(value, t2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("post same value, value: ");
                sb.append(getValue());
                sb.append(", newValue: ");
                sb.append(t2);
                C1AKA.LIZ("UniqueLiveData", StringBuilderCache.release(sb));
                return;
            }
        }
        super.postValue(t2);
    }

    @Override // X.C1AK8, androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        if (t2 != null && getValue() != null) {
            T value = getValue();
            Intrinsics.checkNotNull(value);
            if (LIZIZ(value, t2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set same value, value: ");
                sb.append(getValue());
                sb.append(", newValue: ");
                sb.append(t2);
                C1AKA.LIZ("UniqueLiveData", StringBuilderCache.release(sb));
                return;
            }
        }
        super.setValue(t2);
    }
}
