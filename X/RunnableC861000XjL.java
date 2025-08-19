package X;

import android.content.Context;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC861000XjL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchMixVideoViewHolder a;

    public RunnableC861000XjL(SearchMixVideoViewHolder searchMixVideoViewHolder) {
        this.a = searchMixVideoViewHolder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getContext() != null) {
            SearchMixVideoViewHolder searchMixVideoViewHolder = this.a;
            if (searchMixVideoViewHolder.n4 != null) {
                Context context = searchMixVideoViewHolder.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "access$getContext(...)");
                int iIntValue = (C2303808td.LIZ(context).getFirst().intValue() - (((int) C850710XIs.LIZIZ(16)) * 2)) - this.a.n4.getWidth();
                SearchMixVideoViewHolder searchMixVideoViewHolder2 = this.a;
                SearchTouchDelegate searchTouchDelegateO5 = searchMixVideoViewHolder2.o5(searchMixVideoViewHolder2.n4);
                if (searchTouchDelegateO5 != null) {
                    SearchTouchDelegate.LIZIZ(searchTouchDelegateO5, this.a.n4, 0, 0, iIntValue, 0, null, null, false, false, 480);
                }
            }
        }
    }
}
