package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lRH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362040lRH extends AbstractC1362090lRM<Emoji> {
    public final Context c;

    public C1362040lRH(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
        new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C1362010lRE(this, this.c, viewGroup);
    }
}
