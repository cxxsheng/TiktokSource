package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19451610wh extends RecyclerView.Adapter<AbstractC19451510wg> {
    public final C2238541Ccj a;
    public List<? extends User> b;
    public String c = "";
    public InterfaceC19451810wj d;
    public Function1<? super User, Boolean> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends User> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C19451610wh(C2238541Ccj c2238541Ccj) {
        this.a = c2238541Ccj;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        User user;
        AbstractC19451510wg holder = (AbstractC19451510wg) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends User> list = this.b;
        if (list != null) {
            user = list.get(i);
        } else {
            user = null;
        }
        holder.bind(user, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C19451410wf c19451410wf = new C19451410wf(parent);
        c19451410wf.a = this.d;
        c19451410wf.b = this.e;
        c19451410wf.c = this.a;
        return c19451410wf;
    }
}
