package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.interactivity.comment.mention.MentionAvatarViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583290rC8 extends RecyclerView.Adapter<MentionAvatarViewHolder> {
    public final InterfaceC1583180rBx a;
    public final AbstractC1582200rAN b;
    public List<C1583150rBu> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C1583150rBu> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C1583290rC8(C1583130rBs selectedListener, AbstractC1582200rAN bridges) {
        Intrinsics.checkNotNullParameter(selectedListener, "selectedListener");
        Intrinsics.checkNotNullParameter(bridges, "bridges");
        this.a = selectedListener;
        this.b = bridges;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d4264, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        return new MentionAvatarViewHolder(viewInflate, this.a, this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r9, int r10) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1583290rC8.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
