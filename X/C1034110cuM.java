package X;

import androidx.recyclerview.widget.DiffUtil;
import java.util.List;

/* renamed from: X.0cuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034110cuM extends DiffUtil.Callback {
    public final List a;
    public final List b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }

    public C1034110cuM(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return this.a.get(i).equals(this.b.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return this.a.get(i).equals(this.b.get(i2));
    }
}
