package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554400Lhz<T> extends C554390Lhy<T> {
    public final int LIZIZ;
    public boolean LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C554400Lhz(int i, List<T> list) {
        boolean z;
        super(list);
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZIZ = i;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
    }
}
