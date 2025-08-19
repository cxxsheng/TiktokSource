package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1044100dAT<T> implements InterfaceC1049190dIg<T> {
    public final MutableLiveData<T> a = new MutableLiveData<>();

    public final void LIZ(T t2) {
        this.a.setValue(t2);
    }

    @Override // X.InterfaceC1049190dIg
    public final void e3(LifecycleOwner lifecycleOwner, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observe(lifecycleOwner, observer);
    }
}
