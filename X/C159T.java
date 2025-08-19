package X;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;

/* renamed from: X.159T, reason: invalid class name */
/* loaded from: classes37.dex */
public class C159T extends GridLayoutManager {
    public boolean a;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (this.a && super.canScrollHorizontally()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (this.a && super.canScrollVertically()) {
            return true;
        }
        return false;
    }

    public C159T(Context context, int i) {
        super(context, i);
        this.a = true;
    }
}
