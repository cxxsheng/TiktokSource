package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0r8B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1580840r8B implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1580810r88 a;

    public RunnableC1580840r8B(C1580810r88 c1580810r88) {
        this.a = c1580810r88;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.a.c;
        if (recyclerView != null) {
            UtilityKotlinExtentionsKt.LJIL(recyclerView);
        }
    }
}
