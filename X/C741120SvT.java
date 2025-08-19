package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.effect.EffectModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SvT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741120SvT extends DiffUtil.Callback {
    public final List<EffectModel> a;
    public final List<EffectModel> b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C741120SvT(List<? extends EffectModel> old, List<? extends EffectModel> list) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(list, "new");
        this.a = old;
        this.b = list;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.a.get(i), this.b.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.a.get(i).name, this.b.get(i2).name);
    }
}
