package X;

import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;

/* renamed from: X.0xyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843820xyL<T> {
    public final DiffUtil.ItemCallback<T> LIZ;
    public final Executor LIZIZ;
    public final Executor LIZJ;

    public C1843820xyL(DiffUtil.ItemCallback itemCallback, Executor executor, Executor executor2) {
        this.LIZ = itemCallback;
        this.LIZIZ = executor;
        this.LIZJ = executor2;
    }
}
