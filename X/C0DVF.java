package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DVF, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DVF extends ECViewFlipper.ECViewFlipperAdapter {
    public List<SearchSuggestWord> a = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
    public final int getFlipperItemCount() {
        return this.a.size();
    }

    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
    public final ECViewFlipper.ECViewFlipperHolder onCreateViewFlipperHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ECViewFlipper.ECViewFlipperHolder(new C046O(parent.getContext()));
    }

    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
    public final void onBindViewFlipperHolder(ECViewFlipper.ECViewFlipperHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SearchSuggestWord searchSuggestWord = (SearchSuggestWord) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        if (searchSuggestWord == null) {
            return;
        }
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.store.home.view.HotWordFlipperItemView");
        C046O c046o = (C046O) view;
        c046o.getClass();
        c046o.a.setText(searchSuggestWord.getWord());
        if (searchSuggestWord.getIcon() != null) {
            ImageHelper.LIZIZ(c046o.b, searchSuggestWord.getIcon(), null, null, null, null, null);
        }
    }
}
