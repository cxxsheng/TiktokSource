package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nGS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432210nGS {
    public final InterfaceC1432220nGT LIZ;
    public final RecyclerView.ItemDecoration LIZIZ;

    public C1432210nGS() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1432210nGS)) {
            return false;
        }
        C1432210nGS c1432210nGS = (C1432210nGS) obj;
        return Intrinsics.areEqual(this.LIZ, c1432210nGS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1432210nGS.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        RecyclerView.ItemDecoration itemDecoration = this.LIZIZ;
        return iHashCode + (itemDecoration == null ? 0 : itemDecoration.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCommonStickerListStyleConfig(itemViewProvider=");
        sb.append(this.LIZ);
        sb.append(", decor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0nGM] */
    public C1432210nGS(C04FH c04fh, int i) {
        RecyclerView.ItemDecoration itemDecoration;
        C04FH itemViewProvider = c04fh;
        itemViewProvider = (i & 1) != 0 ? new InterfaceC1432220nGT() { // from class: X.0nGM
            @Override // X.InterfaceC1432220nGT
            public final View LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C04F6(context);
            }
        } : itemViewProvider;
        if ((i & 2) != 0) {
            itemDecoration = new RecyclerView.ItemDecoration() { // from class: X.05S8
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    if (parent.getChildAdapterPosition(view) == 0) {
                        outRect.set(C1621630sBy.LIZJ(14.0f), 0, C1621630sBy.LIZJ(2.0f), 0);
                        return;
                    }
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        if (parent.getChildAdapterPosition(view) == adapter.getItemCount() - 1) {
                            outRect.set(C1621630sBy.LIZJ(2.0f), 0, C1621630sBy.LIZJ(14.0f), 0);
                            return;
                        }
                    }
                    outRect.set(C1621630sBy.LIZJ(2.0f), 0, C1621630sBy.LIZJ(2.0f), 0);
                }
            };
        } else {
            itemDecoration = null;
        }
        Intrinsics.checkNotNullParameter(itemViewProvider, "itemViewProvider");
        this.LIZ = itemViewProvider;
        this.LIZIZ = itemDecoration;
    }
}
