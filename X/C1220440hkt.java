package X;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.im.infra.utils.DuxUnitExtensionKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220440hkt extends RecyclerView.ItemDecoration {
    public final float a;

    public C1220440hkt() {
        this(0);
    }

    public C1220440hkt(int i) {
        this.a = DuxUnitExtensionKt.LIZ(4.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.getItemOffsets(outRect, i, parent);
        float f = this.a;
        outRect.set((int) f, 0, (int) f, 0);
    }
}
