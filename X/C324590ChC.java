package X;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ChC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324590ChC<T> {
    public final DiffUtil.ItemCallback<T> LIZ;

    public C324590ChC(DiffUtil.ItemCallback<T> mDiffCallback) {
        Intrinsics.checkNotNullParameter(mDiffCallback, "mDiffCallback");
        this.LIZ = mDiffCallback;
    }
}
