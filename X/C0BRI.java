package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BRI, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BRI extends RecyclerView.ItemDecoration {
    public static final C0BRJ c = new Object() { // from class: X.0BRJ
    };
    public final int a = C357840Dtj.LIZIZ(8);
    public final int b = C357840Dtj.LIZIZ(12);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        C0BRJ c0brj = c;
        c0brj.getClass();
        Object tag = view.getTag(R.string.__res_0x7f112990);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(tag, bool)) {
            return;
        }
        int i = this.a;
        outRect.left = i;
        outRect.right = i;
        c0brj.getClass();
        if (Intrinsics.areEqual(view.getTag(R.string.__res_0x7f11298e), bool)) {
            outRect.top = this.b;
        }
    }
}
