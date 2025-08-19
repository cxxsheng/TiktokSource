package X;

import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590920rOR {
    public final WeakHandler LIZ;
    public final RecyclerView LIZIZ;

    public final void LIZ(final RecyclerView.Adapter<?> adapter) {
        if (adapter == null) {
            return;
        }
        LIZIZ(new Runnable() { // from class: X.03p3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                adapter.notifyDataSetChanged();
            }
        }, "DataSetChanged");
    }

    public C1590920rOR(WeakHandler weakHandler, LiveMessageRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(weakHandler, "weakHandler");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = weakHandler;
        this.LIZIZ = recyclerView;
    }

    public final void LIZIZ(Runnable runnable, String str) {
        if (this.LIZIZ.isComputingLayout()) {
            C1591210rOu c1591210rOu = PublicScreenABHelper.LJJIIJZLJL;
            if (c1591210rOu.LIZIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Public Screen Data Update ");
                sb.append(str);
                sb.append(" called While Layout or Scroll");
                SafetyGuard.ensureNotReachHere(StringBuilderCache.release(sb));
                if (!c1591210rOu.LIZJ) {
                    return;
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 7;
                messageObtain.obj = runnable;
                this.LIZ.sendMessage(messageObtain);
                return;
            }
        }
        runnable.run();
    }
}
