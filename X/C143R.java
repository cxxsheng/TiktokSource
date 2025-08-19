package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.ProfilePostHolderPreCreateExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.143R, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C143R {
    /* JADX WARN: Type inference failed for: r0v3, types: [X.143P] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.143Q, X.14LT] */
    public static final C143Q LIZ(final RecyclerView recyclerView, final AbstractC1328450kZ6 adapter, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (!ProfilePostHolderPreCreateExp.LIZ()) {
            recyclerView.getRecycledViewPool().setMaxRecycledViews(0, 6);
        }
        final ?? r0 = new C14LV() { // from class: X.143P
            @Override // X.C14LV
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                recyclerView.getRecycledViewPool().putRecycledView(viewHolder);
            }

            @Override // X.C14LV
            public final RecyclerView.ViewHolder LIZ(int i2) {
                if (i2 == 0) {
                    return adapter.createViewHolder(recyclerView, i2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failed to create type(");
                sb.append(i2);
                sb.append(") ViewHolder");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        };
        ?? r1 = new C14LT(r0) { // from class: X.143Q
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r0);
                Intrinsics.checkNotNullParameter(r0, "preloadHelper");
            }
        };
        r1.LJ(new C143W(0, i));
        return r1;
    }
}
