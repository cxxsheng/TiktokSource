package X;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.filter.component.panel.FilterMultiSelectPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0guT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187940guT {
    public final RecyclerView LIZ;
    public final LinearLayout LIZIZ;
    public final FilterMultiSelectPanel.FilterMultiSelectAdapter LIZJ;

    public C1187940guT(RecyclerView view, LinearLayout viewBg, FilterMultiSelectPanel.FilterMultiSelectAdapter adapter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewBg, "viewBg");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = view;
        this.LIZIZ = viewBg;
        this.LIZJ = adapter;
    }
}
