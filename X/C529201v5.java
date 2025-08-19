package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.01v5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C529201v5<T> implements Observer {
    public static final C529201v5<T> a = new C529201v5<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        EventBusWrapper.post(obj);
    }
}
