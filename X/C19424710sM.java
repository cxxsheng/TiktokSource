package X;

import androidx.recyclerview.widget.DiffUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10sM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19424710sM extends DiffUtil.Callback {
    public final List<Object> a;
    public final List<Object> b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }

    public C19424710sM(List<? extends Object> oldList, List<? extends Object> newList) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.a = oldList;
        this.b = newList;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.a.get(i), this.b.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        if ((obj instanceof C19425310sS) && (obj2 instanceof C19425310sS)) {
            if (((C19425310sS) obj).LIZ.length() != 0 || ((C19425310sS) obj2).LIZ.length() != 0) {
                return false;
            }
        } else if ((!(obj instanceof C19425510sU) || !(obj2 instanceof C19425510sU)) && (!(obj instanceof C19425610sV) || !(obj2 instanceof C19425610sV))) {
            if ((obj instanceof C19425710sW) && (obj2 instanceof C19425710sW)) {
                return true;
            }
            return Intrinsics.areEqual(obj, obj2);
        }
        return true;
    }
}
