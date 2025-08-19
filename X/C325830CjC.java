package X;

import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325830CjC<T> {
    public final DiffUtil.ItemCallback<T> LIZ;
    public Executor LIZIZ;

    public C325830CjC(DiffUtil.ItemCallback<T> mDiffCallback) {
        Intrinsics.checkNotNullParameter(mDiffCallback, "mDiffCallback");
        this.LIZ = mDiffCallback;
    }
}
