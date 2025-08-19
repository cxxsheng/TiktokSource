package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.shopping.store.home.module.kol.ECShopRootKolModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NYF extends C0NYD {
    @Override // X.C0NYD, com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase, X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/home/ECStoreTabKitFragmentRed";
    }

    @Override // X.C0NYD, com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase, X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECStoreTabKitFragmentRed";
    }

    @Override // X.C0NYD
    public final <T extends QUIModule> Class<T> CV() {
        return ECShopRootKolModule.class;
    }

    @Override // X.C0NYD
    public final QUIModule BV(ViewGroup viewGroup) {
        int i;
        if (zV().i) {
            i = R.layout.__res_0x7f0d0e79;
        } else {
            i = R.layout.__res_0x7f0d0e78;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new ECShopRootKolModule(C0NU4.LJFF(contextRequireContext, i, viewGroup), this, zV().i);
    }
}
