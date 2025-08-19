package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LiveValue;

/* renamed from: X.0Qtf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C689040Qtf<T> implements LiveValue<T> {
    @Override // com.bytedance.als.LiveValue
    public void LIZ(C08VT<T> c08vt) {
    }

    @Override // com.bytedance.als.LiveValue
    public void observe(LifecycleOwner lifecycleOwner, C08VT<T> c08vt) {
    }

    public T getValue() {
        throw new RuntimeException("subclass must implement this method");
    }
}
