package X;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03n0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C988703n0<T> implements Observer {
    public static final C988703n0<T> a = new C988703n0<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        EventBusWrapper.post(obj);
    }
}
