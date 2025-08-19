package X;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: X.15aG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20586515aG extends LinearLayoutManager {
    public boolean a;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (this.a && super.canScrollHorizontally()) {
            return true;
        }
        return false;
    }

    public C20586515aG(Context context) {
        super(context, 0, false);
        this.a = true;
    }
}
