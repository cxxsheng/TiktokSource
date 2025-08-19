package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKF, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKF<T> extends C0XK5<T> {
    public final int LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XKF(List<? extends T> data, int i) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZJ = i;
    }
}
