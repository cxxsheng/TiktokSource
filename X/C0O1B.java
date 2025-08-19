package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1B, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O1B<V extends View> {
    public final String LIZ;
    public final InterfaceC616950O1q<V> LIZIZ;

    public C0O1B(String viewType, InterfaceC616950O1q<V> viewMaker) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(viewMaker, "viewMaker");
        this.LIZ = viewType;
        this.LIZIZ = viewMaker;
    }
}
