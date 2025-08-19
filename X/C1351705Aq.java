package X;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1351705Aq extends RecyclerView.ViewHolder {
    public final SparseArray<View> a;
    public final Map<String, Object> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1351705Aq(View view) {
        super(view);
        Intrinsics.checkNotNull(view);
        this.a = new SparseArray<>();
        this.b = new HashMap();
        this.itemView.setTag(this);
    }
}
