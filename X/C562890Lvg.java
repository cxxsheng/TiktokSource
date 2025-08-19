package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collection.CollectCategorySortPresenter;
import com.ss.android.ugc.aweme.collection.CollectionCategoryListViewV2;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562890Lvg extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C562890Lvg(ViewGroup parent, String str, String str2) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2a3f, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        CollectionCategoryListViewV2 collectionCategoryListViewV2 = (CollectionCategoryListViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oy3);
        collectionCategoryListViewV2.setMUid(str);
        collectionCategoryListViewV2.setMSecUid(str2);
        CollectCategorySortPresenter collectCategorySortPresenter = collectionCategoryListViewV2.a;
        collectCategorySortPresenter.b = collectionCategoryListViewV2.b;
        collectCategorySortPresenter.c = collectionCategoryListViewV2.c;
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(collectionCategoryListViewV2);
        if (lifecycleOwner != null) {
            collectCategorySortPresenter.h.observe(lifecycleOwner, collectCategorySortPresenter);
            Lifecycle lifecycle = lifecycleOwner.getLifecycle();
            if (lifecycle != null) {
                lifecycle.addObserver(collectCategorySortPresenter);
            }
        } else {
            collectCategorySortPresenter.h.observeForever(collectCategorySortPresenter);
        }
        EventBusWrapper.register(collectCategorySortPresenter);
        collectCategorySortPresenter.LJJJJLI();
    }
}
