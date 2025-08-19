package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver;
import com.ss.android.ugc.aweme.profile.tab2.item_show.PageVisibleObserver$lifeObserver$1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974800bMh {
    public final RecyclerView LIZ;
    public final LifecycleOwner LIZIZ;
    public final ItemVisibleObserver LIZJ;

    public C974800bMh(RecyclerView recyclerView, AbstractC2262411Da8 lifecycleOwner, ItemVisibleObserver itemVisibleObserver) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(itemVisibleObserver, "itemVisibleObserver");
        this.LIZ = recyclerView;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = itemVisibleObserver;
        lifecycleOwner.getLifecycle().addObserver(new PageVisibleObserver$lifeObserver$1(this));
    }
}
