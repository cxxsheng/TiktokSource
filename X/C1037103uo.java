package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1037103uo implements InterfaceC1103330ei0<String> {
    public final MutableLiveData<String> a = new MutableLiveData<>();

    @Override // X.InterfaceC1106010emK
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC1103330ei0
    public final String getValue() {
        return this.a.getValue();
    }

    @Override // X.InterfaceC1103330ei0
    public final void LIZLLL(Observer<String> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.removeObserver(observer);
    }

    @Override // X.InterfaceC1103330ei0
    public final void LJIIL(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observe(lifecycleOwner, observer);
    }
}
