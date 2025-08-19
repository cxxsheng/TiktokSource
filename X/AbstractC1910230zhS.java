package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1910230zhS extends RecyclerView.ViewHolder {
    public final DitoViewModel a;
    public BaseDitoView b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1910230zhS(RoundFrameLayout view, DitoViewModel viewModel) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.c = -1;
    }
}
