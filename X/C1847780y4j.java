package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847780y4j<T> {
    public static final Object LIZJ = new Object();
    public static ImThreadPoolExecutor LIZLLL;
    public final DiffUtil.ItemCallback<T> LIZ;
    public Executor LIZIZ;

    public C1847780y4j(DiffUtil.ItemCallback<T> mDiffCallback) {
        Intrinsics.checkNotNullParameter(mDiffCallback, "mDiffCallback");
        this.LIZ = mDiffCallback;
    }
}
