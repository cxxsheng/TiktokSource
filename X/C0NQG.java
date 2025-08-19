package X;

import android.view.View;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NQG extends C0NOI {
    public static final C0NQQ r = new Object() { // from class: X.0NQQ
    };

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NQG(View itemView, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
    }
}
