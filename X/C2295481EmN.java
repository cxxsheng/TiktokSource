package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295481EmN<T> {
    public final T LIZ;
    public final int LIZIZ;
    public final Exception LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2295481EmN(Object obj, int i, Exception exc, String taskGroup) {
        Intrinsics.checkNotNullParameter(taskGroup, "taskGroup");
        this.LIZ = obj;
        this.LIZIZ = i;
        this.LIZJ = exc;
    }

    public /* synthetic */ C2295481EmN(RecyclerView.ViewHolder viewHolder, int i, Exception exc, int i2) {
        this(viewHolder, i, (i2 & 4) != 0 ? null : exc, (i2 & 16) != 0 ? "" : null);
    }
}
