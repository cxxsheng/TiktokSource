package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0keN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331720keN extends C1331690keK {
    @Override // X.C1331690keK, X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (getBasicItemCount() == 0) {
            return 0;
        }
        return super.getItemCount();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1331720keN(String eventLabel, InterfaceC1477705jg onClickListener, InterfaceC869940Xxl<AbstractC1331410kds<?>> onViewAttachedToWindowListener, DetailAwemeListFragment.DetailAwemeListProvider provider, RecyclerView recyclerView) {
        super(eventLabel, onClickListener, onViewAttachedToWindowListener, provider, recyclerView);
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        Intrinsics.checkNotNullParameter(onViewAttachedToWindowListener, "onViewAttachedToWindowListener");
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
