package X;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.filter.component.panel.HeadLineFilterMultiSelectPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0guU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187950guU {
    public final RecyclerView LIZ;
    public final LinearLayout LIZIZ;
    public final HeadLineFilterMultiSelectPanel.FilterMultiSelectAdapter LIZJ;

    public C1187950guU(RecyclerView view, LinearLayout viewBg, HeadLineFilterMultiSelectPanel.FilterMultiSelectAdapter adapter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewBg, "viewBg");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = view;
        this.LIZIZ = viewBg;
        this.LIZJ = adapter;
    }
}
