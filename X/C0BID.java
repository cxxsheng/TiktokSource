package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* renamed from: X.0BID, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BID implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ Function1<RecyclerView, Unit> b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.isComputingLayout()) {
            TimonTransmit.android_view_View_post(this.a, this);
        } else {
            this.b.invoke(this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0BID(RecyclerView recyclerView, Function1<? super RecyclerView, Unit> function1) {
        this.a = recyclerView;
        this.b = function1;
    }
}
