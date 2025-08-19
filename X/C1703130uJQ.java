package X;

import android.util.LongSparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703130uJQ extends RecyclerView.Adapter<AbstractC1703110uJO> {
    public final Function0<Unit> a;
    public final Function1<IMMember, Unit> b;
    public final Function1<IMMember, Unit> c;
    public List<IMMember> d;
    public LongSparseArray<Long> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            return new C1703100uJN(parent, this.a);
        }
        return new C1703120uJP(parent, this.b, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IMMember iMMember;
        long jLongValue;
        boolean z;
        AbstractC1703110uJO holder = (AbstractC1703110uJO) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i == 0) {
            iMMember = new IMMember();
        } else {
            iMMember = this.d.get(i - 1);
        }
        Long l = this.e.get(iMMember.getUid());
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (this.d.size() == i) {
            z = true;
        } else {
            z = false;
        }
        holder.h2(iMMember, jLongValue, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1703130uJQ(Function0<Unit> onSelectSilentMember, Function1<? super IMMember, Unit> onUnSilentMember, Function1<? super IMMember, Unit> onEnterPersonalDetail) {
        Intrinsics.checkNotNullParameter(onSelectSilentMember, "onSelectSilentMember");
        Intrinsics.checkNotNullParameter(onUnSilentMember, "onUnSilentMember");
        Intrinsics.checkNotNullParameter(onEnterPersonalDetail, "onEnterPersonalDetail");
        this.a = onSelectSilentMember;
        this.b = onUnSilentMember;
        this.c = onEnterPersonalDetail;
        this.d = new ArrayList();
        this.e = new LongSparseArray<>();
    }
}
