package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKD<T> extends C0XK5<T> {
    public final int LIZJ;
    public final T LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0XKD(int i, Object obj, List data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZJ = i;
        this.LIZLLL = obj;
    }
}
