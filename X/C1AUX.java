package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.1AUX, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AUX extends RecyclerView.ViewHolder {
    public boolean a;

    @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
    public final void resetInternal() {
        super.resetInternal();
        this.a = false;
    }

    public C1AUX(View view) {
        super(view);
    }
}
