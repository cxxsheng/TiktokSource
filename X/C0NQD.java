package X;

import android.view.View;
import com.bytedance.android.shopping.store.home.entity.Module;
import com.bytedance.android.shopping.store.hybridproduct.module.ShopMemberModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQD, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NQD extends C0NOI {
    public static final C0NQA s = new C0NQA();
    public final QUIManager r;

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        C0NV1 c0nv1 = C0NV4.j;
        if (!(obj instanceof C0NV4)) {
            if (!(obj instanceof Module)) {
                obj = null;
            }
            Module module = (Module) obj;
            if (module == null) {
                obj = null;
            } else {
                c0nv1.getClass();
                obj = C0NV1.LIZ(module);
            }
        }
        C0NV4 c0nv4 = (C0NV4) obj;
        if (c0nv4 == null) {
            return;
        }
        this.r.bind(ShopMemberModule.class, c0nv4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NQD(QUIManager uiManager, View itemView, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.r = uiManager;
    }
}
