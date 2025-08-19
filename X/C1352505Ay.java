package X;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.05Ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1352505Ay extends RecyclerView.ViewHolder {
    public final SparseArray<View> a;
    public final Map<String, Object> b;

    public C1352505Ay(View view) {
        super(view);
        this.b = new HashMap();
        this.a = new SparseArray<>();
        this.itemView.setTag(this);
    }
}
